import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

// $VF: renamed from: b
public class GmFileUtils {
   // $VF: renamed from: a (java.io.InputStream) byte[]
   static byte[] readAllBytes(InputStream in) throws IOException {
      ByteArrayOutputStream out = new ByteArrayOutputStream();

      try {
         int b;
         while ((b = in.read()) != -1) {
            out.write(b);
         }
      } catch (Exception ignored) {
      }

      in.close();
      return out.toByteArray();
   }

   // $VF: renamed from: a (java.io.File) java.io.File
   static File parentDir(File file) {
      return siblingFile(file, "");
   }

   // $VF: renamed from: a (h, j, int, boolean, boolean) void
   static void copyWithDecryption(GmStreamReader reader, BinaryWriter writer, int headerLength, boolean readKeyAfterIndex, boolean useOffset) throws IOException {
      if (headerLength >= 0) {
         for (int i = 0; i < headerLength; i++) {
            writer.writeByte(reader.read());
         }
      } else {
         reader.skip(-headerLength);
      }

      int decryptionKey;
      if (readKeyAfterIndex) {
         int indexCount1 = reader.readInt();
         int indexCount2 = reader.readInt();
         reader.skip(4 * indexCount1);
         decryptionKey = reader.readInt();
         reader.skip(4 * indexCount2);
      } else {
         decryptionKey = reader.readInt();
      }

      writer.writeByte(reader.read());
      reader.setDecryptionVersion(decryptionKey, useOffset);

      try {
         while (true) {
            writer.writeByte(reader.read());
         }
      } catch (Exception eof) {
      }
   }

   // $VF: renamed from: A (int) int[][]
   static int[][] buildPermutationTableGm6(int seed) {
      int[][] tables = new int[2][256];

      for (int i = 0; i < 256; i++) {
         tables[0][i] = i;
      }

      for (int i = 1; i < 10001; i++) {
         int swapIndex = i * seed % 254 + 1;
         int tmp = tables[0][swapIndex];
         tables[0][swapIndex] = tables[0][swapIndex + 1];
         tables[0][swapIndex + 1] = tmp;
      }

      for (int i = 1; i < 256; i++) {
         tables[1][tables[0][i]] = i;
      }

      return tables;
   }

   // $VF: renamed from: a (java.io.File, byte[], java.lang.String) void
   static void writeFileWithExt(File file, byte[] data, String extension) {
      writeFileRangeWithExt(file, data, 0, data.length, extension);
   }

   // $VF: renamed from: A (byte[], int, int) byte[]
   static byte[] inflate(byte[] data, int offset, int length) throws DataFormatException {
      Inflater inflater = new Inflater();
      inflater.setInput(data, offset, length);
      byte[] buffer = new byte[100];
      ByteArrayOutputStream out = new ByteArrayOutputStream();

      while (!inflater.finished()) {
         int written = inflater.inflate(buffer);
         out.write(buffer, 0, written);
      }

      inflater.end();
      return out.toByteArray();
   }

   // $VF: renamed from: a (java.io.File, byte[]) void
   static void writeFile(File file, byte[] data) {
      writeFileRange(file, data, 0, data.length);
   }

   // $VF: renamed from: a (java.io.InputStream, java.io.OutputStream, boolean) void
   static void writeGmkHeader(InputStream in, OutputStream out, boolean unused) throws IOException {
      BinaryWriter writer = new BinaryWriter(out);
      writer.writeInt(0);
      writer.writeInt(0);
      writer.writeInt(248);
      out.write(in.read());
      int xorKey = 21;

      int b;
      while ((b = in.read()) != -1) {
         out.write(b + xorKey++ & 0xFF);
      }
   }

   // $VF: renamed from: A (java.io.File, java.lang.String) java.io.File
   static File siblingFile(File file, String siblingName) {
      String path = file.getAbsolutePath();
      int sep = path.lastIndexOf(File.separator);
      if (sep != -1) {
         path = path.substring(0, sep);
      }

      return new File(path + File.separator + siblingName);
   }

   // $VF: renamed from: a (java.io.File, byte[], int, int, java.lang.String) void
   static void writeFileRangeWithExt(File file, byte[] data, int offset, int length, String extension) {
      writeFileRange(replaceExtension(file, extension), data, offset, length);
   }

   // $VF: renamed from: a (java.io.File, byte[], int, int) void
   static void writeFileRange(File file, byte[] data, int offset, int length) {
      FileOutputStream out = null;

      try {
         out = new FileOutputStream(file);
         out.write(data, offset, length);
      } catch (IOException ex) {
         GmDecompiler.showError(ex.getMessage());
         ex.printStackTrace();
      } finally {
         try {
            if (out != null) {
               out.close();
            }
         } catch (IOException ex) {
            GmDecompiler.showError(ex.getMessage());
            ex.printStackTrace();
         }
      }
   }

   // $VF: renamed from: a (byte[], int, int) byte[]
   static byte[] deflate(byte[] data, int offset, int length) {
      Deflater deflater = new Deflater();
      deflater.setInput(data, offset, length);
      deflater.finish();
      byte[] buffer = new byte[100];
      ByteArrayOutputStream out = new ByteArrayOutputStream();

      while (!deflater.finished()) {
         int written = deflater.deflate(buffer);
         out.write(buffer, 0, written);
      }

      return out.toByteArray();
   }

   // $VF: renamed from: a (int) int[][]
   static int[][] buildPermutationTableGm7(int seed) {
      int[][] tables = new int[2][256];
      int a = 6 + seed % 250;
      int b = seed / 250;

      for (int i = 0; i < 256; i++) {
         tables[0][i] = i;
      }

      for (int i = 1; i < 10001; i++) {
         int swapIndex = 1 + (i * a + b) % 254;
         int tmp = tables[0][swapIndex];
         tables[0][swapIndex] = tables[0][swapIndex + 1];
         tables[0][swapIndex + 1] = tmp;
      }

      for (int i = 1; i < 256; i++) {
         tables[1][tables[0][i]] = i;
      }

      return tables;
   }

   // $VF: renamed from: a (java.io.File, h, java.lang.String[]) void
   static void extractDeflatedFiles(File targetFile, GmStreamReader reader, String[] fileNames) throws IOException, DataFormatException {
      String targetPath = targetFile.getAbsolutePath();
      String parentDir = targetPath.substring(0, targetPath.lastIndexOf(File.separator) + 1);

      for (String fileName : fileNames) {
         int length = reader.readInt();
         byte[] compressed = new byte[length];
         reader.read(compressed);
         byte[] decompressed = inflate(compressed, 0, length);
         writeFile(new File(parentDir + fileName), decompressed);
      }
   }

   // $VF: renamed from: a (java.io.File, java.lang.String) java.io.File
   static File replaceExtension(File file, String newExtension) {
      String path = file.getAbsolutePath();
      int dot = path.lastIndexOf('.');
      if (dot != -1) {
         path = path.substring(0, dot);
      }

      return new File(path + newExtension);
   }

   // $VF: renamed from: a (h, boolean) java.lang.String[]
   static String[] readExeExtensionInfo(GmStreamReader reader, boolean includeOwnFile) throws IOException {
      reader.skip(8L);
      reader.skip(reader.readInt());
      reader.skip(reader.readInt());
      reader.skip(reader.readInt());
      reader.skip(reader.readInt());
      reader.skip(reader.readInt());
      reader.skip(reader.readInt());
      reader.skip(reader.readInt());
      String ownFile = reader.readString();
      int backslash = ownFile.lastIndexOf('\\');
      if (backslash != -1) {
         ownFile = ownFile.substring(backslash);
      }

      reader.skip(4L);
      int packageCount = reader.readInt();

      for (int i = 0; i < packageCount; i++) {
         reader.skip(reader.readInt());
      }

      int extensionCount = reader.readInt();
      String[] files;
      int startIndex;
      if (!ownFile.equals("") && includeOwnFile) {
         files = new String[extensionCount + 1];
         files[0] = ownFile;
         startIndex = 1;
      } else {
         files = new String[extensionCount];
         startIndex = 0;
      }

      for (int i = startIndex; i < files.length; i++) {
         reader.skip(4L);
         files[i] = reader.readString();
         reader.skip(reader.readInt());
         reader.skip(4L);
         reader.skip(reader.readInt());
         reader.skip(reader.readInt());
         int functionCount = reader.readInt();

         for (int j = 0; j < functionCount; j++) {
            reader.skip(4L);
            reader.skip(reader.readInt());
            reader.skip(reader.readInt());
            reader.skip(4L);
            reader.skip(reader.readInt());
            reader.skip(80L);
         }

         int constantCount = reader.readInt();

         for (int j = 0; j < constantCount; j++) {
            reader.skip(4L);
            reader.skip(reader.readInt());
            reader.skip(reader.readInt());
            reader.skip(4L);
         }
      }

      return files;
   }
}
