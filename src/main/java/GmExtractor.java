import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.DataFormatException;
import javax.imageio.ImageIO;

// $VF: renamed from: s
public class GmExtractor {
   // $VF: renamed from: a byte[]
   static byte[] ICO_HEADER = new byte[]{0, 0, 1, 0, 1, 0, 32, 32, 0, 0, 1, 0, 32, 0, -88, 16, 0, 0, 22, 0, 0, 0};

   // $VF: renamed from: F (h, j) java.lang.String[]
   private static String[] extractScripts(GmStreamReader reader, BinaryWriter writer) throws IOException, DataFormatException {
      System.out.println("Extracting scripts");
      copyBytes(4, reader, writer);
      int var2;
      String[] var3 = new String[var2 = reader.readInt()];
      writer.writeInt(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         if (!reader.readBool()) {
            writer.writeBool(false);
         } else {
            writer.writeBool(true);
            var3[var4] = reader.readString();
            writer.writeString(var3[var4]);
            copyBytes(4, reader, writer);
            byte[] var6 = new byte[reader.readInt()];
            reader.read(var6);
            var6 = GmFileUtils.inflate(var6, 0, var6.length);
            int[] var7 = GmFileUtils.buildPermutationTableGm7(12345)[1];
            int var8 = 0;

            for (int var10 = var8; var10 < var6.length; var10 = ++var8) {
               var6[var8] = (byte)var7[var6[var8] & 0xFF];
            }

            if (var6.length >= 8 && var6[4] == 47 && var6[5] == 47 && var6[6] == 32 && var6[7] == 46) {
               throw new IOException("Unexpected end of file reached");
            }

            writer.writeBytesRange(var6, 4, var6.length - 4);
         }
      }

      return var3;
   }

   // $VF: renamed from: f (h, j) java.lang.String[]
   private static String[] extractObjects(GmStreamReader reader, BinaryWriter writer) throws IOException {
      System.out.println("Extracting objects");
      copyBytes(4, reader, writer);
      int var2;
      String[] var3 = new String[var2 = reader.readInt()];
      writer.writeInt(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         if (!reader.readBool()) {
            writer.writeBool(false);
         } else {
            writer.writeBool(true);
            var3[var4] = reader.readString();
            writer.writeString(var3[var4]);
            copyBytes(36, reader, writer);

            for (int var5 = 0; var5 < 11; var5++) {
               int var6;
               for (int var8 = var6 = reader.readInt(); var8 != -1; var8 = var6 = reader.readInt()) {
                  writer.writeInt(var6);
                  copyActions(reader, writer);
               }

               writer.writeInt(-1);
            }
         }
      }

      return var3;
   }

   // $VF: renamed from: E (h, j) java.lang.String[]
   private static String[] extractFonts(GmStreamReader reader, BinaryWriter writer) throws IOException {
      System.out.println("Extracting fonts");
      copyBytes(4, reader, writer);
      int var2;
      String[] var3 = new String[var2 = reader.readInt()];
      writer.writeInt(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         if (reader.readBool()) {
            writer.writeBool(true);
            var3[var4] = reader.readString();
            writer.writeString(var3[var4]);
            copyBytes(4, reader, writer);
            copyChunk(reader, writer);
            copyBytes(12, reader, writer);
            int var5 = reader.readInt();
            writer.writeInt(var5);
            int var6 = reader.readInt();
            writer.writeInt(var6);
            reader.skip(6144L);
            reader.skip(8L);
            int var7 = reader.readInt();
            reader.skip(var7);
         } else {
            writer.writeBool(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: e (h, j) java.lang.String[]
   private static String[] extractPaths(GmStreamReader reader, BinaryWriter writer) throws IOException {
      System.out.println("Extracting paths");
      copyBytes(4, reader, writer);
      int var2;
      String[] var3 = new String[var2 = reader.readInt()];
      writer.writeInt(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         if (reader.readBool()) {
            writer.writeBool(true);
            var3[var4] = reader.readString();
            writer.writeString(var3[var4]);
            copyBytes(16, reader, writer);
            writer.writeInt(-1);
            writer.writeInt(16);
            writer.writeInt(16);
            int var5 = reader.readInt();
            writer.writeInt(var5);
            copyBytes(var5 * 24, reader, writer);
         } else {
            writer.writeBool(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: D (h, j) java.lang.String[]
   private static String[] extractBackgrounds(GmStreamReader reader, BinaryWriter writer) throws IOException, DataFormatException {
      System.out.println("Extracting backgrounds");
      copyBytes(4, reader, writer);
      int var2;
      String[] var3 = new String[var2 = reader.readInt()];
      writer.writeInt(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         if (!reader.readBool()) {
            writer.writeBool(false);
         } else {
            writer.writeBool(true);
            var3[var4] = reader.readString();
            writer.writeString(var3[var4]);
            copyBytes(24, reader, writer);
            writer.writeInt(0);
            writer.writeInt(16);
            writer.writeInt(16);

            for (int var5 = 0; var5 < 16; var5++) {
               writer.writeByte(0);
            }

            boolean var8 = reader.readBool();
            writer.writeBool(var8);
            if (var8) {
               reader.skip(8L);
               int var6 = reader.readInt();
               int var7 = reader.readInt();
               writer.writeInt(10);
               writeImageFrame(reader, writer, var6, var7, var3[var4], 0);
            }
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, int) int
   static int findZlibStart(GmStreamReader reader, int n) throws IOException {
      int var2 = n;
      int var3 = reader.read();

      int var4;
      while ((var4 = reader.read()) != -1) {
         boolean var5 = var3 == 120 && var4 == 156;
         var3 = var4;
         var2++;
         if (var5) {
            reader.reset();
            reader.mark(Integer.MAX_VALUE);
            reader.skip(var2 - 5);
            if ((var4 = reader.readInt()) > 0 && var4 < 67108864) {
               return var2;
            }

            reader.skip(2L);
         }
      }

      System.out.println("oh dear");
      return -1;
   }

   // $VF: renamed from: d (h, j) void
   static void copyChunk(GmStreamReader reader, BinaryWriter writer) throws IOException {
      int var2 = reader.readInt();
      writer.writeInt(var2);
      copyBytes(var2, reader, writer);
   }

   // $VF: renamed from: a (java.io.InputStream) java.lang.String
   static String readNulTerminatedString(InputStream in) throws IOException {
      StringBuffer var2 = new StringBuffer();

      int var1;
      for (InputStream var10000 = in; (var1 = var10000.read()) != 0; var10000 = in) {
         var2.append((char)var1);
         in.skip(1L);
      }

      return var2.toString();
   }

   // $VF: renamed from: C (h, j) java.lang.String[]
   private static String[] extractSounds(GmStreamReader reader, BinaryWriter writer) throws IOException {
      System.out.println("Extracting sounds");
      copyBytes(4, reader, writer);
      int var2;
      String[] var3 = new String[var2 = reader.readInt()];
      writer.writeInt(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         if (reader.readBool()) {
            writer.writeBool(true);
            var3[var4] = reader.readString();
            writer.writeString(var3[var4]);
            copyBytes(8, reader, writer);
            copyChunk(reader, writer);
            copyChunk(reader, writer);
            if (reader.readBool()) {
               writer.writeBool(true);
               copyChunk(reader, writer);
            } else {
               writer.writeBool(false);
            }

            copyBytes(24, reader, writer);
         } else {
            writer.writeBool(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, j, java.io.File) java.lang.String[]
   static String[] extractExtensions(GmStreamReader reader, BinaryWriter writer, File file) throws IOException, DataFormatException {
      int var3 = reader.readInt();
      File var4;
      if (!(var4 = GmFileUtils.siblingFile(file, file.getName() + "_extensions")).exists() && var3 > 0) {
         var4.mkdir();
      }

      String[] var5 = new String[var3];

      for (int var6 = 0; var6 < var3; var6++) {
         int var7 = reader.readInt();
         String var8 = reader.readString();
         var5[var6] = var8;
         BinaryWriter var9;
         (var9 = new BinaryWriter(new File(var4.getAbsolutePath() + File.separator + var8 + ".ged"))).writeInt(var7);
         var9.writeInt(1);
         var9.writeString(var8);
         copyChunk(reader, var9);
         var9.writePadding(8);
         int var10 = reader.readInt();
         var9.writeInt(var10);
         String[] var11 = new String[var10];
         int[] var12 = new int[var10];

         for (int var13 = 0; var13 < var10; var13++) {
            copyBytes(4, reader, var9);
            var11[var13] = reader.readString();
            var9.writeString(var11[var13]);
            var9.writeString(var4.getAbsolutePath() + File.separator + var11[var13]);
            var12[var13] = reader.readInt();
            var9.writeInt(var12[var13]);
            copyChunk(reader, var9);
            copyChunk(reader, var9);
            int var14 = reader.readInt();
            var9.writeInt(var14);

            for (int i = 0; i < var14; i++) {
               copyBytes(4, reader, var9);
               copyChunk(reader, var9);
               copyChunk(reader, var9);
               copyBytes(4, reader, var9);
               var9.writePadding(1);
               copyBytes(80, reader, var9);
            }

            int var15 = reader.readInt();
            var9.writeInt(var15);

            for (int i = 0; i < var15; i++) {
               copyBytes(4, reader, var9);
               copyChunk(reader, var9);
               copyChunk(reader, var9);
               var9.writeInt(0);
            }
         }

         int var13 = reader.readInt();
         int var18 = reader.readInt();
         reader.setDecryptionVersion(var18, false);
         byte[][] var20 = readEncryptedChunks(reader, var10, var13);

         for (int var21 = 0; var21 < var10; var21++) {
            GmFileUtils.writeFile(new File(var4.getAbsolutePath() + File.separator + var11[var21]), var20[var21]);
         }

         reader.setDecryptionVersion(-1, false);
         var9.close();
      }

      return var5;
   }

   // $VF: renamed from: c (h, j) java.lang.String[]
   private static String[] extractRooms(GmStreamReader reader, BinaryWriter writer) throws IOException {
      System.out.println("Extracting rooms");
      copyBytes(4, reader, writer);
      int var2;
      String[] var3 = new String[var2 = reader.readInt()];
      writer.writeInt(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         if (!reader.readBool()) {
            writer.writeBool(false);
         } else {
            writer.writeBool(true);
            var3[var4] = reader.readString();
            writer.writeString(var3[var4]);
            copyBytes(4, reader, writer);
            copyChunk(reader, writer);
            copyBytes(8, reader, writer);
            writer.writeInt(16);
            writer.writeInt(16);
            writer.writeBool(false);
            copyBytes(16, reader, writer);
            copyChunk(reader, writer);
            int var5 = reader.readInt();
            writer.writeInt(var5);
            copyBytes(var5 * 40, reader, writer);
            copyBytes(4, reader, writer);
            int var6 = reader.readInt();
            writer.writeInt(var6);
            copyBytes(56 * var6, reader, writer);
            int var7 = reader.readInt();
            writer.writeInt(var7);

            for (int i = 0; i < var7; i++) {
               copyBytes(16, reader, writer);
               copyChunk(reader, writer);
               writer.writeBool(false);
            }

            int var8 = reader.readInt();
            writer.writeInt(var8);

            for (int i = 0; i < var8; i++) {
               copyBytes(36, reader, writer);
               writer.writeBool(false);
            }

            writer.writeInt(0);
            writer.writeInt(0);
            writer.writeInt(0);
            writer.writeInt(0);
            writer.writeInt(1);
            writer.writeInt(1);
            writer.writeInt(1);
            writer.writeInt(1);
            writer.writeInt(1);
            writer.writeInt(1);
            writer.writeInt(1);
            writer.writeInt(0);
            writer.writeInt(0);
            writer.writeInt(0);
         }
      }

      return var3;
   }

   // $VF: renamed from: B (h, j) void
   private static void extractMainSettings(GmStreamReader reader, BinaryWriter writer) throws IOException, DataFormatException {
      copyBytes(20, reader, writer);
      copyChunk(reader, writer);
      copyBytes(32, reader, writer);
      byte[] var2 = new byte[reader.readInt()];
      reader.read(var2);
      var2 = GmFileUtils.inflate(var2, 0, var2.length);
      writer.writeBytes(var2);
      copyBytes(4, reader, writer);
      int var3 = reader.readInt();

      for (int var4 = 0; var4 < var3; var4++) {
         reader.skip(reader.readInt());
      }

      writer.writeInt(0);
   }

   // $VF: renamed from: b (h, j) java.lang.String[]
   private static String[] extractSprites(GmStreamReader reader, BinaryWriter writer) throws IOException, DataFormatException {
      System.out.println("Extracting sprites");
      copyBytes(4, reader, writer);
      int var2;
      String[] var3 = new String[var2 = reader.readInt()];
      writer.writeInt(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         if (reader.readBool()) {
            writer.writeBool(true);
            var3[var4] = reader.readString();
            writer.writeString(var3[var4]);
            copyBytes(56, reader, writer);
            int var5 = reader.readInt();
            writer.writeInt(var5);

            for (int var6 = 0; var6 < var5; var6++) {
               reader.skip(8L);
               int var7 = reader.readInt();
               int var8 = reader.readInt();
               writer.writeInt(10);
               writeImageFrame(reader, writer, var7, var8, var3[var4], var4);
            }
         } else {
            writer.writeBool(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, j, int, boolean, boolean, java.util.ArrayList, byte[]) void
   private static void extractSettings(GmStreamReader reader, BinaryWriter writer, int n, boolean flag, boolean flag2, ArrayList<String> list, byte[] bytes) throws IOException {
      System.out.println("Extracting settings");
      reader.skip(16L);
      copyBytes(8, reader, writer);
      reader.skip(4L);
      copyBytes(104, reader, writer);
      if (reader.readBool()) {
         writer.writeInt(2);

         byte var7;
         for (byte var10000 = var7 = 0; var10000 < 2; var10000 = ++var7) {
            if (reader.readBool()) {
               writer.writeInt(10);
               copyChunk(reader, writer);
            } else {
               writer.writeInt(-1);
            }
         }
      } else {
         writer.writeInt(0);
      }

      if (reader.readBool()) {
         writer.writeInt(1);
         writer.writeInt(10);
         copyChunk(reader, writer);
      } else {
         writer.writeInt(0);
      }

      copyBytes(12, reader, writer);
      if (bytes == null) {
         InputStream var10 = null;
         File var8;
         if ((var8 = new File("./default.ico")).exists()) {
            var10 = new FileInputStream(var8);
         } else {
            URL var9;
            if ((var9 = GmDecompiler.class.getClassLoader().getResource("default.ico")) != null) {
               var10 = var9.openStream();
            }
         }

         if (var10 != null) {
            bytes = GmFileUtils.readAllBytes(var10);
         } else {
            bytes = new byte[0];
            System.out.println("icon not found, you'll need to manually add an icon to make the file valid");
         }
      }

      writer.writeBytes(bytes);
      copyBytes(16, reader, writer);
      writer.writeInt(0);
      writer.writeInt(0);
      writer.writeDouble(20.6);
      writer.writeInt(0);
      int var11 = reader.readInt();
      writer.writeInt(var11);

      for (int var12 = 0; var12 < var11; var12++) {
         copyChunk(reader, writer);
         copyChunk(reader, writer);
      }

      writer.writeInt(list.size());

      Iterator var14;
      for (Iterator var16 = var14 = list.iterator(); var16.hasNext(); var16 = var14) {
         String var13 = (String)var14.next();
         writer.writeString(var13);
      }

      writer.writeInt(n);
      writer.writeBool(flag);
      writer.writeBool(flag2);
   }

   // $VF: renamed from: A (h, j) java.lang.String[]
   private static String[] extractTimelines(GmStreamReader reader, BinaryWriter writer) throws IOException {
      System.out.println("Extracting timelines");
      copyBytes(4, reader, writer);
      int var2;
      String[] var3 = new String[var2 = reader.readInt()];
      writer.writeInt(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         if (reader.readBool()) {
            writer.writeBool(true);
            var3[var4] = reader.readString();
            writer.writeString(var3[var4]);
            copyBytes(4, reader, writer);
            int var5 = reader.readInt();
            writer.writeInt(var5);

            for (int var6 = 0; var6 < var5; var6++) {
               copyBytes(4, reader, writer);
               copyActions(reader, writer);
            }
         } else {
            writer.writeBool(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, j) void
   static void copyActions(GmStreamReader reader, BinaryWriter writer) throws IOException {
      copyBytes(4, reader, writer);
      int var2 = reader.readInt();
      writer.writeInt(var2);

      for (int var3 = 0; var3 < var2; var3++) {
         copyBytes(32, reader, writer);
         copyChunk(reader, writer);
         copyChunk(reader, writer);
         copyBytes(4, reader, writer);
         int var4 = reader.readInt();
         writer.writeInt(var4);
         copyBytes(var4 * 4, reader, writer);
         copyBytes(8, reader, writer);
         int var5 = reader.readInt();
         writer.writeInt(var5);

         for (int var6 = 0; var6 < var5; var6++) {
            copyChunk(reader, writer);
         }

         copyBytes(4, reader, writer);
      }
   }

   // $VF: renamed from: a (java.io.InputStream, java.io.OutputStream, boolean, java.io.File) void
   static void extractInstantPlay(InputStream in, OutputStream out, boolean isInstantPlay, File source) throws IOException, DataFormatException {
      GmStreamReader reader = in instanceof GmStreamReader ? (GmStreamReader)in : new GmStreamReader(in);
      int[] offsets = new int[]{1752016, 1966052, 1966224, 1966388, 1966484, 1966736};
      byte[] iconBytes = null;
      String[] strings = null;
      if (isInstantPlay) {
         reader.skip(offsets[0]);
         iconBytes = new byte[4264];
         System.arraycopy(ICO_HEADER, 0, iconBytes, 0, ICO_HEADER.length);
         reader.read(iconBytes, ICO_HEADER.length, iconBytes.length - ICO_HEADER.length);
         reader.skip(offsets[1] - offsets[0] - iconBytes.length + ICO_HEADER.length);
         strings = new String[5];
         reader.mark(Integer.MAX_VALUE);
         strings[0] = readNulTerminatedString(reader);
         reader.reset();
         reader.skip(offsets[2] - offsets[1]);
         strings[1] = readNulTerminatedString(reader);
         reader.reset();
         reader.skip(offsets[3] - offsets[1]);
         strings[2] = readNulTerminatedString(reader);
         reader.reset();
         reader.skip(offsets[4] - offsets[1]);
         strings[3] = readNulTerminatedString(reader);
         reader.reset();
         reader.skip(offsets[5] - offsets[1]);
         strings[4] = readNulTerminatedString(reader);
         reader.reset();
         reader.skip(1980000 - offsets[1]);
      }

      BinaryWriter writer = new BinaryWriter(out);
      GmDecompiler.progressDialog.update(-1, "Extracting main settings block");
      byte[] settingsBlock = extractSettingsBlock(reader, strings, iconBytes);
      System.out.println("Skipping D3DX8.dll");
      reader.skip(reader.readInt());
      reader.skip(reader.readInt());
      String sourcePath = GmDecompiler.getSourceFile().getAbsolutePath();
      sourcePath = sourcePath.substring(0, Math.max(0, sourcePath.lastIndexOf(".exe")));
      GmDecompiler.progressDialog.update(-1, "Decompressing Data");
      int compressedLen = reader.readInt();
      byte[] compressed = new byte[compressedLen];
      reader.read(compressed);
      byte[] decompressed = GmFileUtils.inflate(compressed, 0, compressedLen);
      GmStreamReader decryptReader = new GmStreamReader(new ByteArrayInputStream(decompressed));
      ByteArrayOutputStream decryptedBuf = new ByteArrayOutputStream();
      BinaryWriter decryptWriter = new BinaryWriter(decryptedBuf);
      GmFileUtils.copyWithDecryption(decryptReader, decryptWriter, 0, true, true);
      decryptWriter.flush();
      byte[] gmrBytes = decryptedBuf.toByteArray();
      GmFileUtils.writeFileWithExt(GmDecompiler.getSourceFile(), gmrBytes, ".gmr");
      reader = new GmStreamReader(new ByteArrayInputStream(gmrBytes));
      reader.skip(4L);
      copyBytes(20, reader, writer);
      writer.flush();
      out.write(settingsBlock);
      reader.skip(4L);
      GmDecompiler.progressDialog.update(-1, "Extracting Extensions");
      String[] extensionFiles = extractExtensions(reader, writer, source);
      String[][] resourceNames = new String[9][];
      GmDecompiler.progressDialog.update(-1, "Reading Sounds");
      resourceNames[0] = extractSounds(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Sprites");
      resourceNames[1] = extractSprites(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Backgrounds");
      resourceNames[2] = extractBackgrounds(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Paths");
      resourceNames[3] = extractPaths(reader, writer);
      resourceNames[4] = extractScripts(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Scripts");

      try {
         Thread.sleep(2000L);
      } catch (InterruptedException ignored) {
      }

      GmDecompiler.progressDialog.update(-1, "Reading Fonts");
      resourceNames[5] = extractFonts(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Timelines");
      resourceNames[6] = extractTimelines(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Objects");
      resourceNames[7] = extractObjects(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Rooms");
      resourceNames[8] = extractRooms(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Finalising");
      rebuildGameInfo(reader, writer, extensionFiles);
      buildResourceTree(reader, writer, resourceNames, true);
   }

   // $VF: renamed from: a (int, h, j) void
   static void copyBytes(int n, GmStreamReader reader, BinaryWriter writer) throws IOException {
      for (int var3 = 0; var3 < n; var3++) {
         writer.writeByte(reader.read());
      }
   }

   // $VF: renamed from: a (j, int, int, java.lang.String, java.lang.String[]) void
   static void writeResourceLeaf(BinaryWriter writer, int n, int n2, String s, String[] names) throws IOException {
      writer.writeInt(n);
      writer.writeInt(n2);
      writer.writeInt(0);
      writer.writeString(s);
      int nonNull = 0;

      for (int i = 0; i < names.length; i++) {
         if (names[i] != null) {
            nonNull++;
         }
      }

      writer.writeInt(nonNull);

      for (int i = 0; i < names.length; i++) {
         if (names[i] != null) {
            writer.writeInt(3);
            writer.writeInt(n2);
            writer.writeInt(i);
            writer.writeString(names[i]);
            writer.writeInt(0);
         }
      }
   }

   // $VF: renamed from: a (h, j, java.lang.String[][], boolean) void
   private static void buildResourceTree(GmStreamReader reader, BinaryWriter writer, String[][] var2, boolean flag) throws IOException {
      copyBytes(4, reader, writer);
      int[] var4 = new int[reader.readInt()];

      for (int i = 0; i < var4.length; i++) {
         var4[i] = reader.readInt();
      }

      writer.writeInt(0);
      System.out.println("building tree");
      writeResourceFolder(writer, 2, "Sprites", var2[1]);
      writeResourceFolder(writer, 3, "Sounds", var2[0]);
      writeResourceFolder(writer, 6, "Backgrounds", var2[2]);
      writeResourceFolder(writer, 8, "Paths", var2[3]);
      writeResourceFolder(writer, 7, "Scripts", var2[4]);
      writeResourceFolder(writer, 9, "Fonts", var2[5]);
      writeResourceFolder(writer, 12, "Time Lines", var2[6]);
      writeResourceFolder(writer, 1, "Objects", var2[7]);
      writer.writeInt(1);
      writer.writeInt(4);
      writer.writeInt(0);
      writer.writeString("Rooms");
      writer.writeInt(var4.length);

      for (int i = 0; i < var4.length; i++) {
         writer.writeInt(3);
         writer.writeInt(4);
         writer.writeInt(var4[i]);
         writer.writeString(var2[8][var4[i]]);
         writer.writeInt(0);
      }

      writeResourceLeaf(writer, 3, 10, "Game Information", new String[0]);
      writeResourceLeaf(writer, 3, 11, "Global Game Settings", new String[0]);
      if (flag) {
         writeResourceLeaf(writer, 3, 13, "Extension Packages", new String[0]);
      }
   }

   // $VF: renamed from: a (h, int, int) byte[][]
   static byte[][] readEncryptedChunks(GmStreamReader reader, int n, int n2) throws IOException, DataFormatException {
      if (n == 1) {
         reader.skip(4L);
         reader.mark(Integer.MAX_VALUE);
         byte[][] var8 = new byte[][]{reader.readDeflated(n2 - 8)};
         reader.reset();
         reader.skip(n2 - 8);
         return var8;
      }

      byte[][] var3 = new byte[n][];
      int var4 = 0;

      for (int var5 = 0; var5 < n; var5++) {
         if (var5 >= n - 1) {
            reader.skip(4L);
            reader.mark(Integer.MAX_VALUE);
            int var9 = n2 - var4 - 12;
            var3[var5] = reader.readDeflated(var9);
            reader.reset();
            reader.skip(var9);
         } else {
            reader.skip(4L);
            reader.mark(Integer.MAX_VALUE);
            int var6 = 1;
            reader.skip(1L);

            while (true) {
               var6 = findZlibStart(reader, var6);

               try {
                  reader.reset();
                  reader.mark(Integer.MAX_VALUE);
                  var3[var5] = reader.readDeflated(var6 - 5);
                  reader.reset();
                  reader.skip(var6 - 5);
                  var4 += var6 - 5;
                  break;
               } catch (Exception var7) {
                  reader.reset();
                  reader.skip(var6);
               }
            }
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, java.lang.String[], byte[]) byte[]
   private static byte[] extractSettingsBlock(GmStreamReader reader, String[] names, byte[] bytes) throws IOException {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      BinaryWriter var4 = new BinaryWriter(var3);
      System.out.println("Extracting settings");
      reader.skip(12L);
      copyBytes(92, reader, var4);
      if (reader.readBool()) {
         var4.writeInt(2);

         byte var5;
         for (byte var10000 = var5 = 0; var10000 < 2; var10000 = ++var5) {
            if (reader.readBool()) {
               var4.writeInt(10);
               copyChunk(reader, var4);
            } else {
               var4.writeInt(-1);
            }
         }
      } else {
         var4.writeInt(0);
      }

      if (reader.readBool()) {
         var4.writeInt(1);
         var4.writeInt(10);
         copyChunk(reader, var4);
      } else {
         var4.writeInt(0);
      }

      copyBytes(12, reader, var4);
      if (bytes == null) {
         InputStream var11 = null;
         File var6;
         if ((var6 = new File("./default.ico")).exists()) {
            var11 = new FileInputStream(var6);
         } else {
            URL var7;
            if ((var7 = GmDecompiler.class.getClassLoader().getResource("default.ico")) != null) {
               var11 = var7.openStream();
            }
         }

         if (var11 != null) {
            bytes = GmFileUtils.readAllBytes(var11);
         } else {
            bytes = new byte[0];
            System.out.println("icon not found, you'll need to manually add an icon to make the file valid");
         }
      }

      var4.writeBytes(bytes);
      copyBytes(16, reader, var4);
      var4.writeInt(0);
      var4.writeInt(0);
      var4.writeDouble(20.6);
      var4.writeInt(0);
      int var12 = reader.readInt();
      var4.writeInt(var12);

      for (int var13 = 0; var13 < var12; var13++) {
         copyChunk(reader, var4);
         copyChunk(reader, var4);
      }

      if (names != null) {
         String[] var10;
         int var9 = (var10 = names[2].split("\\.")).length;

         for (int var8 = 0; var8 < var9; var8++) {
            String var14 = var10[var8];
            var4.writeInt(Integer.parseInt(var14));
         }

         var4.writeString(names[0]);
         var4.writeString(names[4]);
         var4.writeString(names[3]);
         var4.writeString(names[1]);
      } else {
         var4.writePadding(8);
      }

      var4.flush();
      return var3.toByteArray();
   }

   // $VF: renamed from: a (h, j, int, int, java.lang.String, int) void
   static void writeImageFrame(GmStreamReader reader, BinaryWriter writer, int n, int n2, String s, int n3) throws IOException, DataFormatException {
      byte[] var6 = new byte[reader.readInt()];
      reader.read(var6);
      var6 = GmFileUtils.inflate(var6, 0, var6.length);
      BufferedImage var7;
      Graphics var8;
      (var8 = (var7 = new BufferedImage(n, n2, 5)).getGraphics()).setColor(new Color(GmDecompiler.ICON_HEADER_COLOR));
      var8.fillRect(0, 0, n, n2);

      byte var9;
      for (byte var10000 = var9 = 0; var10000 < n * n2 * 4; var10000 = var9) {
         int var10 = var9 / 4;
         if ((var6[var9 + 3] & 255) != 0) {
            var7.setRGB(var10 % n, var10 / n, var6[var9] & 255 | (var6[var9 + 1] & 255) << 8 | (var6[var9 + 2] & 255) << 16);
         }

         var9 += 4;
      }

      ByteArrayOutputStream var14 = new ByteArrayOutputStream();
      ImageIO.write(var7, "bmp", var14);
      var6 = GmFileUtils.deflate(var6 = var14.toByteArray(), 0, var6.length);
      writer.writeBytes(var6);
   }

   // $VF: renamed from: a (java.io.InputStream, java.io.OutputStream, boolean) void
   static void extractStandalone(InputStream in, OutputStream out, boolean readIcon) throws IOException, DataFormatException {
      GmDecompiler.progressDialog.update(-1, "Initialising");
      int[][] knownOffsets = new int[][]{{0, 700000, 800000, 1420000, 1600000}, {-1, 457832, 486668, 1296488, 1393932}};
      GmStreamReader reader = in instanceof GmStreamReader ? (GmStreamReader)in : new GmStreamReader(in);
      reader.mark(Integer.MAX_VALUE);
      boolean foundHeader = false;
      int gmrOffset = -1;
      int iconOffset = -1;

      for (int i = 0; i < knownOffsets[0].length; i++) {
         int delta = knownOffsets[0][i] - (i == 0 ? 0 : knownOffsets[0][i - 1] + 8);
         reader.skip(delta);
         int magic = reader.readInt();
         int version = reader.readInt();
         if (magic == 1234321 && version == 600) {
            foundHeader = true;
            gmrOffset = knownOffsets[0][i];
            iconOffset = knownOffsets[1][i];
            break;
         }
      }

      if (!foundHeader) {
         throw new IOException("Not a recognised Gm6 exe");
      }

      byte[] iconBytes = null;
      if (readIcon) {
         System.out.println("getting the game icon");
         reader.reset();
         reader.skip(iconOffset);
         iconBytes = new byte[4264];
         System.arraycopy(ICO_HEADER, 0, iconBytes, 0, ICO_HEADER.length);
         reader.read(iconBytes, ICO_HEADER.length, iconBytes.length - ICO_HEADER.length);
         reader.reset();
         reader.skip(gmrOffset + 8);
      }

      GmDecompiler.progressDialog.update(-1, "Extracting Includes");
      int includeCount = reader.readInt();
      boolean removeAtEnd = reader.readBool();
      boolean dontOverwrite = reader.readBool();
      String includeName = reader.readString();
      String parentDir = GmFileUtils.parentDir(GmDecompiler.getSourceFile()).getAbsolutePath() + File.separator;
      ArrayList<String> includes = new ArrayList<>();

      while (!includeName.equals("READY")) {
         if (!includeName.equals("D3DX8.dll")) {
            byte[] compressed = new byte[reader.readInt()];
            reader.read(compressed);
            byte[] decompressed = GmFileUtils.inflate(compressed, 0, compressed.length);
            includes.add(parentDir + includeName);
            System.out.println("Writing file: " + includeName);
            GmFileUtils.writeFile(new File(parentDir + includeName), decompressed);
         } else {
            System.out.println("Skipping D3DX8.dll");
            reader.skip(reader.readInt());
         }
         includeName = reader.readString();
      }

      String sourceNoExt = GmDecompiler.getSourceFile().getAbsolutePath();
      sourceNoExt = sourceNoExt.substring(0, Math.max(0, sourceNoExt.lastIndexOf(".exe")));
      if (new File(sourceNoExt + ".gmr").exists()) {
         System.out.println("Previous gmr file being used");
         reader = new GmStreamReader(new FileInputStream(new File(sourceNoExt + ".gmr")));
      } else {
         System.out.println("decompressing and decrypting");
         int compressedLen = reader.readInt();
         byte[] compressed = new byte[compressedLen];
         reader.read(compressed);
         GmDecompiler.progressDialog.update(-1, "Decompressing Data");
         byte[] decompressed = GmFileUtils.inflate(compressed, 0, compressedLen);
         GmStreamReader decryptReader = new GmStreamReader(new ByteArrayInputStream(decompressed));
         ByteArrayOutputStream decryptedBuf = new ByteArrayOutputStream();
         BinaryWriter decryptWriter = new BinaryWriter(decryptedBuf);
         GmFileUtils.copyWithDecryption(decryptReader, decryptWriter, -4, true, false);
         decryptWriter.flush();
         reader = new GmStreamReader(new ByteArrayInputStream(decryptedBuf.toByteArray()));
      }

      BinaryWriter writer = new BinaryWriter(out);
      GmDecompiler.progressDialog.update(-1, "Reading Game Settings");
      extractSettings(reader, writer, includeCount, removeAtEnd, dontOverwrite, includes, iconBytes);
      String[][] resourceNames = new String[9][];
      GmDecompiler.progressDialog.update(-1, "Reading Sounds");
      resourceNames[0] = extractSounds(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Sprites");
      resourceNames[1] = extractSprites(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Backgrounds");
      resourceNames[2] = extractBackgrounds(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Paths");
      resourceNames[3] = extractPaths(reader, writer);
      resourceNames[4] = extractScripts(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Scripts");

      try {
         Thread.sleep(2000L);
      } catch (InterruptedException ignored) {
      }

      GmDecompiler.progressDialog.update(-1, "Reading Fonts");
      resourceNames[5] = extractFonts(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Timelines");
      resourceNames[6] = extractTimelines(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Objects");
      resourceNames[7] = extractObjects(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Reading Rooms");
      resourceNames[8] = extractRooms(reader, writer);
      GmDecompiler.progressDialog.update(-1, "Finalising");
      extractMainSettings(reader, writer);
      buildResourceTree(reader, writer, resourceNames, false);
   }

   // $VF: renamed from: a (j, int, java.lang.String, java.lang.String[]) void
   static void writeResourceFolder(BinaryWriter writer, int n, String s, String[] names) throws IOException {
      writeResourceLeaf(writer, 1, n, s, names);
   }

   // $VF: renamed from: a (h, j, java.lang.String[]) void
   private static void rebuildGameInfo(GmStreamReader reader, BinaryWriter writer, String[] names) throws IOException, DataFormatException {
      System.out.println("rebuilding second game info block");
      copyBytes(8, reader, writer);
      copyBytes(4, reader, writer);
      int var3 = reader.readInt();
      writer.writeInt(var3);

      for (int var4 = 0; var4 < var3; var4++) {
         copyBytes(4, reader, writer);
         copyChunk(reader, writer);
         copyChunk(reader, writer);
         copyBytes(12, reader, writer);
         copyChunk(reader, writer);
         copyBytes(4, reader, writer);
         copyChunk(reader, writer);
         copyBytes(12, reader, writer);
      }

      writer.writeInt(700);
      writer.writeInt(names.length);
      String[] var7 = names;
      int var6 = names.length;

      for (int var5 = 0; var5 < var6; var5++) {
         String var8 = var7[var5];
         writer.writeString(var8);
      }

      copyBytes(12, reader, writer);
      copyChunk(reader, writer);
      copyBytes(32, reader, writer);
      byte[] var9 = new byte[reader.readInt()];
      reader.read(var9);
      byte[] var10 = GmFileUtils.inflate(var9, 0, var9.length);
      writer.writeBytes(var10);
      copyBytes(4, reader, writer);
      int trailing = reader.readInt();

      for (int i = 0; i < trailing; i++) {
         reader.skip(reader.readInt());
      }

      writer.writeInt(0);
   }

   // $VF: renamed from: a (java.io.InputStream, java.io.OutputStream) void
   static void writeDecryptedData(InputStream in, OutputStream out) throws IOException {
      GmDecompiler.progressDialog.update(-1, "Decrypting");
      GmStreamReader reader = new GmStreamReader(in);
      reader.skip(1500000L);
      if (reader.readInt() != 1230500) {
         throw new IOException("Not a gm5 exe");
      }

      reader.setDecryptionTable(GmFileUtils.buildPermutationTableGm6(reader.readInt())[1], false);
      reader.skip(4L);
      reader.skip(reader.readInt());

      try {
         while (true) {
            out.write(reader.read());
         }
      } catch (IOException ignored) {
      }
   }
}
