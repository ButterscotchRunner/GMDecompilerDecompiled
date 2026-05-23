import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.zip.DataFormatException;

public class GmDecompilerCli {
   public static void main(String[] args) throws Exception {
      if (args.length < 1) {
         System.err.println("Usage: GmDecompilerCli <path-to-exe>");
         System.exit(1);
      }

      File source = new File(args[0]);
      if (!source.exists()) {
         System.err.println("File does not exist: " + source.getAbsolutePath());
         System.exit(1);
      }

      System.out.println("Decompiling: " + source.getAbsolutePath());

      int versionIdx = detectExeVersion(source);
      if (versionIdx < 0) {
         throw new RuntimeException("Could not detect exe version for: " + source.getAbsolutePath());
      }

      System.out.println("Detected exe version index: " + versionIdx);

      convertExe(source, versionIdx);

      System.out.println("Done.");
   }

   static int detectExeVersion(File source) throws Exception {
      GmStreamReader reader = new GmStreamReader(source);
      try {
         reader.mark(Integer.MAX_VALUE);
         int b = reader.read();
         reader.reset();

         while (b != -1) {
            if (reader.readInt() == 1234321) {
               int version = reader.readInt();
               int versionIdx = Arrays.binarySearch(GmDecompiler.EXE_MAGIC_NUMBERS, version);
               if (versionIdx >= 0) {
                  return versionIdx;
               }
            }

            reader.reset();
            b = reader.read();
            reader.mark(Integer.MAX_VALUE);
         }

         return -1;
      } finally {
         reader.close();
      }
   }

   static void convertExe(File source, int versionIdx) throws Exception {
      FileInputStream in = new FileInputStream(source);
      switch (versionIdx) {
         case 0:
            FileOutputStream gmdOut = new FileOutputStream(GmFileUtils.replaceExtension(source, ".gmd"));
            GmExtractor.writeDecryptedData(in, gmdOut);
            in.close();
            gmdOut.close();
            break;
         case 1:
            FileOutputStream gm6Out = new FileOutputStream(GmFileUtils.replaceExtension(source, ".gm6"));
            GmExtractor.extractStandalone(in, gm6Out, true);
            in.close();
            gm6Out.close();
            break;
         case 2:
            ByteArrayOutputStream extracted = new ByteArrayOutputStream();
            BufferedInputStream buffered = new BufferedInputStream(in);
            GmExtractor.extractInstantPlay(buffered, extracted, true, source);
            buffered.close();
            ByteArrayInputStream extractedIn = new ByteArrayInputStream(extracted.toByteArray());
            ByteArrayOutputStream finalOut = new ByteArrayOutputStream();
            BinaryWriter writer = new BinaryWriter(finalOut);
            writer.writeInt(1234321);
            writer.writeInt(701);
            GmFileUtils.writeGmkHeader(extractedIn, finalOut, true);
            GmFileUtils.writeFileWithExt(source, finalOut.toByteArray(), ".gmk");
            break;
         default:
            throw new DataFormatException("This version exe not yet implemented");
      }
   }
}
