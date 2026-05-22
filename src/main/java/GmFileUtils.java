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
   static byte[] readAllBytes(InputStream var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();

      int var2;
      try {
         for (int var10000 = var2 = var0.read(); var10000 != -1; var10000 = var2 = var0.read()) {
            var1.write(var2);
         }
      } catch (Exception var3) {
      }

      var0.close();
      return var1.toByteArray();
   }

   // $VF: renamed from: a (java.io.File) java.io.File
   static File parentDir(File var0) {
      return siblingFile(var0, "");
   }

   // $VF: renamed from: a (h, j, int, boolean, boolean) void
   static void copyWithDecryption(GmStreamReader var0, BinaryWriter var1, int var2, boolean var3, boolean var4) throws IOException {
      int var5;
      if (var2 >= 0) {
         for (int var10000 = var5 = 0; var10000 < var2; var10000 = ++var5) {
            var1.writeByte(var0.read());
         }
      } else {
         var0.skip(-var2);
      }

      if (var3) {
         int var6 = var0.readInt();
         int var7 = var0.readInt();
         var0.skip(4 * var6);
         var5 = var0.readInt();
         var0.skip(4 * var7);
      } else {
         var5 = var0.readInt();
      }

      var1.writeByte(var0.read());
      var0.setDecryptionVersion(var5, var4);
      int var10 = 0;

      try {
         while (true) {
            var1.writeByte(var0.read());
            var10++;
         }
      } catch (Exception var8) {
      }
   }

   // $VF: renamed from: A (int) int[][]
   static int[][] buildPermutationTableGm6(int var0) {
      int[][] var1 = new int[2][256];

      int var2;
      for (int var10000 = var2 = 0; var10000 < 256; var10000 = var2) {
         var1[0][var2] = var2++;
      }

      for (int var7 = var2 = 1; var7 < 10001; var7 = ++var2) {
         int var3 = var2 * var0 % 254 + 1;
         int var4 = var1[0][var3];
         var1[0][var3] = var1[0][var3 + 1];
         var1[0][var3 + 1] = var4;
      }

      for (int var8 = var2 = 1; var8 < 256; var8 = var2) {
         var1[1][var1[0][var2]] = var2++;
      }

      return var1;
   }

   // $VF: renamed from: a (java.io.File, byte[], java.lang.String) void
   static void writeFileWithExt(File var0, byte[] var1, String var2) {
      writeFileRangeWithExt(var0, var1, 0, var1.length, var2);
   }

   // $VF: renamed from: A (byte[], int, int) byte[]
   static byte[] inflate(byte[] var0, int var1, int var2) throws DataFormatException {
      Inflater var3;
      (var3 = new Inflater()).setInput(var0, var1, var2);
      byte[] var4 = new byte[100];
      ByteArrayOutputStream var5 = new ByteArrayOutputStream();

      for (Inflater var10000 = var3; !var10000.finished(); var10000 = var3) {
         int var6 = var3.inflate(var4);
         var5.write(var4, 0, var6);
      }

      var3.end();
      return var5.toByteArray();
   }

   // $VF: renamed from: a (java.io.File, byte[]) void
   static void writeFile(File var0, byte[] var1) {
      writeFileRange(var0, var1, 0, var1.length);
   }

   // $VF: renamed from: a (java.io.InputStream, java.io.OutputStream, boolean) void
   static void writeGmkHeader(InputStream var0, OutputStream var1, boolean var2) throws IOException {
      BinaryWriter var3;
      (var3 = new BinaryWriter(var1)).writeInt(0);
      var3.writeInt(0);
      var3.writeInt(248);
      var1.write(var0.read());
      int var4 = 21;

      int var5;
      for (InputStream var10000 = var0; (var5 = var10000.read()) != -1; var10000 = var0) {
         var1.write(var5 + var4++ & 0xFF);
      }
   }

   // $VF: renamed from: A (java.io.File, java.lang.String) java.io.File
   static File siblingFile(File var0, String var1) {
      String var2;
      int var3;
      if ((var3 = (var2 = var0.getAbsolutePath()).lastIndexOf(File.separator)) != -1) {
         var2 = var2.substring(0, var3);
      }

      return new File(var2 + File.separator + var1);
   }

   // $VF: renamed from: a (java.io.File, byte[], int, int, java.lang.String) void
   static void writeFileRangeWithExt(File var0, byte[] var1, int var2, int var3, String var4) {
      writeFileRange(replaceExtension(var0, var4), var1, var2, var3);
   }

   // $VF: renamed from: a (java.io.File, byte[], int, int) void
   static void writeFileRange(File var0, byte[] var1, int var2, int var3) {
      FileOutputStream var4 = null;

      try {
         (var4 = new FileOutputStream(var0)).write(var1, var2, var3);
      } catch (IOException var14) {
         GmDecompiler.showError(var14.getMessage());
         var14.printStackTrace();
      } finally {
         try {
            if (var4 != null) {
               var4.close();
            }
         } catch (IOException var13) {
            GmDecompiler.showError(var13.getMessage());
            var13.printStackTrace();
         }
      }
   }

   // $VF: renamed from: a (byte[], int, int) byte[]
   static byte[] deflate(byte[] var0, int var1, int var2) {
      Deflater var3;
      (var3 = new Deflater()).setInput(var0, var1, var2);
      var3.finish();
      byte[] var4 = new byte[100];
      ByteArrayOutputStream var5 = new ByteArrayOutputStream();

      for (Deflater var10000 = var3; !var10000.finished(); var10000 = var3) {
         int var6 = var3.deflate(var4);
         var5.write(var4, 0, var6);
      }

      return var5.toByteArray();
   }

   // $VF: renamed from: a (int) int[][]
   static int[][] buildPermutationTableGm7(int var0) {
      int[][] var1 = new int[2][256];
      int var2 = 6 + var0 % 250;
      int var3 = var0 / 250;

      int var4;
      for (int var10000 = var4 = 0; var10000 < 256; var10000 = var4) {
         var1[0][var4] = var4++;
      }

      for (int var9 = var4 = 1; var9 < 10001; var9 = ++var4) {
         int var5 = 1 + (var4 * var2 + var3) % 254;
         int var6 = var1[0][var5];
         var1[0][var5] = var1[0][var5 + 1];
         var1[0][var5 + 1] = var6;
      }

      for (int var10 = var4 = 1; var10 < 256; var10 = var4) {
         var1[1][var1[0][var4]] = var4++;
      }

      return var1;
   }

   // $VF: renamed from: a (java.io.File, h, java.lang.String[]) void
   static void extractDeflatedFiles(File var0, GmStreamReader var1, String[] var2) throws IOException, DataFormatException {
      String var3;
      String var4 = (var3 = var0.getAbsolutePath()).substring(0, var3.lastIndexOf(File.separator) + 1);
      String[] var8 = var2;
      int var7 = var2.length;

      int var6;
      for (int var10000 = var6 = 0; var10000 < var7; var10000 = ++var6) {
         String var5 = var8[var6];
         int var9;
         byte[] var10 = new byte[var9 = var1.readInt()];
         var1.read(var10);
         byte[] var11 = inflate(var10, 0, var9);
         writeFile(new File(var4 + var5), var11);
      }
   }

   // $VF: renamed from: a (java.io.File, java.lang.String) java.io.File
   static File replaceExtension(File var0, String var1) {
      String var2;
      int var3;
      if ((var3 = (var2 = var0.getAbsolutePath()).lastIndexOf(46)) != -1) {
         var2 = var2.substring(0, var3);
      }

      var2 = var2 + var1;
      return new File(var2);
   }

   // $VF: renamed from: a (h, boolean) java.lang.String[]
   static String[] readExeExtensionInfo(GmStreamReader var0, boolean var1) throws IOException {
      var0.skip(8L);
      var0.skip(var0.readInt());
      var0.skip(var0.readInt());
      var0.skip(var0.readInt());
      var0.skip(var0.readInt());
      var0.skip(var0.readInt());
      var0.skip(var0.readInt());
      var0.skip(var0.readInt());
      String var2;
      int var3;
      if ((var3 = (var2 = var0.readString()).lastIndexOf(92)) != -1) {
         var2 = var2.substring(var3);
      }

      var0.skip(4L);
      int var4 = var0.readInt();

      int var5;
      for (int var10000 = var5 = 0; var10000 < var4; var10000 = ++var5) {
         var0.skip(var0.readInt());
      }

      var5 = var0.readInt();
      byte var6;
      String[] var7;
      if (!var2.equals("") && var1) {
         (var7 = new String[var5 + 1])[0] = var2;
         var6 = 1;
      } else {
         var7 = new String[var5];
         var6 = 0;
      }

      int var8;
      for (int var14 = var8 = var6; var14 < var7.length; var14 = ++var8) {
         var0.skip(4L);
         var7[var8] = var0.readString();
         var0.skip(var0.readInt());
         var0.skip(4L);
         var0.skip(var0.readInt());
         var0.skip(var0.readInt());
         int var9 = var0.readInt();

         int var10;
         for (int var15 = var10 = 0; var15 < var9; var15 = ++var10) {
            var0.skip(4L);
            var0.skip(var0.readInt());
            var0.skip(var0.readInt());
            var0.skip(4L);
            var0.skip(var0.readInt());
            var0.skip(80L);
         }

         var10 = var0.readInt();

         int var11;
         for (int var16 = var11 = 0; var16 < var10; var16 = ++var11) {
            var0.skip(4L);
            var0.skip(var0.readInt());
            var0.skip(var0.readInt());
            var0.skip(4L);
         }
      }

      return var7;
   }
}
