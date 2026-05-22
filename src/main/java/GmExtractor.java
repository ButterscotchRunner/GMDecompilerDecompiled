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
   private static String[] method_0(GmStreamReader var0, BinaryWriter var1) throws IOException, DataFormatException {
      System.out.println("Extracting scripts");
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.readInt()];
      var1.writeInt(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (!var0.readBool()) {
            var1.writeBool(false);
         } else {
            var1.writeBool(true);
            var3[var4] = var0.readString();
            var1.writeString(var3[var4]);
            method_17(4, var0, var1);
            byte[] var6 = new byte[var0.readInt()];
            var0.read(var6);
            var6 = GmFileUtils.inflate(var6, 0, var6.length);
            int[] var7 = GmFileUtils.buildPermutationTableGm7(12345)[1];
            int var8 = 0;

            for (int var10 = var8; var10 < var6.length; var10 = ++var8) {
               var6[var8] = (byte)var7[var6[var8] & 0xFF];
            }

            if (var6.length >= 8 && var6[4] == 47 && var6[5] == 47 && var6[6] == 32 && var6[7] == 46) {
               throw new IOException("Unexpected end of file reached");
            }

            var1.writeBytesRange(var6, 4, var6.length - 4);
         }
      }

      return var3;
   }

   // $VF: renamed from: f (h, j) java.lang.String[]
   private static String[] method_1(GmStreamReader var0, BinaryWriter var1) throws IOException {
      System.out.println("Extracting objects");
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.readInt()];
      var1.writeInt(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (!var0.readBool()) {
            var1.writeBool(false);
         } else {
            var1.writeBool(true);
            var3[var4] = var0.readString();
            var1.writeString(var3[var4]);
            method_17(36, var0, var1);

            int var5;
            for (int var7 = var5 = 0; var7 < 11; var7 = ++var5) {
               int var6;
               for (int var8 = var6 = var0.readInt(); var8 != -1; var8 = var6 = var0.readInt()) {
                  var1.writeInt(var6);
                  method_15(var0, var1);
               }

               var1.writeInt(-1);
            }
         }
      }

      return var3;
   }

   // $VF: renamed from: E (h, j) java.lang.String[]
   private static String[] method_2(GmStreamReader var0, BinaryWriter var1) throws IOException {
      System.out.println("Extracting fonts");
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.readInt()];
      var1.writeInt(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (var0.readBool()) {
            var1.writeBool(true);
            var3[var4] = var0.readString();
            var1.writeString(var3[var4]);
            method_17(4, var0, var1);
            method_6(var0, var1);
            method_17(12, var0, var1);
            int var5 = var0.readInt();
            var1.writeInt(var5);
            int var6 = var0.readInt();
            var1.writeInt(var6);
            var0.skip(6144L);
            var0.skip(8L);
            int var7 = var0.readInt();
            var0.skip(var7);
         } else {
            var1.writeBool(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: e (h, j) java.lang.String[]
   private static String[] method_3(GmStreamReader var0, BinaryWriter var1) throws IOException {
      System.out.println("Extracting paths");
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.readInt()];
      var1.writeInt(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (var0.readBool()) {
            var1.writeBool(true);
            var3[var4] = var0.readString();
            var1.writeString(var3[var4]);
            method_17(16, var0, var1);
            var1.writeInt(-1);
            var1.writeInt(16);
            var1.writeInt(16);
            int var5 = var0.readInt();
            var1.writeInt(var5);
            method_17(var5 * 24, var0, var1);
         } else {
            var1.writeBool(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: D (h, j) java.lang.String[]
   private static String[] method_4(GmStreamReader var0, BinaryWriter var1) throws IOException, DataFormatException {
      System.out.println("Extracting backgrounds");
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.readInt()];
      var1.writeInt(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (!var0.readBool()) {
            var1.writeBool(false);
         } else {
            var1.writeBool(true);
            var3[var4] = var0.readString();
            var1.writeString(var3[var4]);
            method_17(24, var0, var1);
            var1.writeInt(0);
            var1.writeInt(16);
            var1.writeInt(16);

            int var5;
            for (int var9 = var5 = 0; var9 < 16; var9 = ++var5) {
               var1.writeByte(0);
            }

            boolean var8 = var0.readBool();
            var1.writeBool(var8);
            if (var8) {
               var0.skip(8L);
               int var6 = var0.readInt();
               int var7 = var0.readInt();
               var1.writeInt(10);
               method_22(var0, var1, var6, var7, var3[var4], 0);
            }
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, int) int
   static int method_5(GmStreamReader var0, int var1) throws IOException {
      int var2 = var1;
      int var3 = var0.read();

      int var4;
      while ((var4 = var0.read()) != -1) {
         boolean var5 = var3 == 120 && var4 == 156;
         var3 = var4;
         var2++;
         if (var5) {
            var0.reset();
            var0.mark(Integer.MAX_VALUE);
            var0.skip(var2 - 5);
            if ((var4 = var0.readInt()) > 0 && var4 < 67108864) {
               return var2;
            }

            var0.skip(2L);
         }
      }

      System.out.println("oh dear");
      return -1;
   }

   // $VF: renamed from: d (h, j) void
   static void method_6(GmStreamReader var0, BinaryWriter var1) throws IOException {
      int var2 = var0.readInt();
      var1.writeInt(var2);
      method_17(var2, var0, var1);
   }

   // $VF: renamed from: a (java.io.InputStream) java.lang.String
   static String method_7(InputStream var0) throws IOException {
      StringBuffer var2 = new StringBuffer();

      int var1;
      for (InputStream var10000 = var0; (var1 = var10000.read()) != 0; var10000 = var0) {
         var2.append((char)var1);
         var0.skip(1L);
      }

      return var2.toString();
   }

   // $VF: renamed from: C (h, j) java.lang.String[]
   private static String[] method_8(GmStreamReader var0, BinaryWriter var1) throws IOException {
      System.out.println("Extracting sounds");
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.readInt()];
      var1.writeInt(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (var0.readBool()) {
            var1.writeBool(true);
            var3[var4] = var0.readString();
            var1.writeString(var3[var4]);
            method_17(8, var0, var1);
            method_6(var0, var1);
            method_6(var0, var1);
            if (var0.readBool()) {
               var1.writeBool(true);
               method_6(var0, var1);
            } else {
               var1.writeBool(false);
            }

            method_17(24, var0, var1);
         } else {
            var1.writeBool(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, j, java.io.File) java.lang.String[]
   static String[] method_9(GmStreamReader var0, BinaryWriter var1, File var2) throws IOException, DataFormatException {
      int var3 = var0.readInt();
      File var4;
      if (!(var4 = GmFileUtils.siblingFile(var2, var2.getName() + "_extensions")).exists() && var3 > 0) {
         var4.mkdir();
      }

      String[] var5 = new String[var3];

      int var6;
      for (int var10000 = var6 = 0; var10000 < var3; var10000 = ++var6) {
         int var7 = var0.readInt();
         String var8 = var0.readString();
         var5[var6] = var8;
         BinaryWriter var9;
         (var9 = new BinaryWriter(new File(var4.getAbsolutePath() + File.separator + var8 + ".ged"))).writeInt(var7);
         var9.writeInt(1);
         var9.writeString(var8);
         method_6(var0, var9);
         var9.writePadding(8);
         int var10 = var0.readInt();
         var9.writeInt(var10);
         String[] var11 = new String[var10];
         int[] var12 = new int[var10];

         int var13;
         for (int var22 = var13 = 0; var22 < var10; var22 = ++var13) {
            method_17(4, var0, var9);
            var11[var13] = var0.readString();
            var9.writeString(var11[var13]);
            var9.writeString(var4.getAbsolutePath() + File.separator + var11[var13]);
            var12[var13] = var0.readInt();
            var9.writeInt(var12[var13]);
            method_6(var0, var9);
            method_6(var0, var9);
            int var14 = var0.readInt();
            var9.writeInt(var14);

            int var15;
            for (int var23 = var15 = 0; var23 < var14; var23 = ++var15) {
               method_17(4, var0, var9);
               method_6(var0, var9);
               method_6(var0, var9);
               method_17(4, var0, var9);
               var9.writePadding(1);
               method_17(80, var0, var9);
            }

            var15 = var0.readInt();
            var9.writeInt(var15);

            int var16;
            for (int var24 = var16 = 0; var24 < var15; var24 = ++var16) {
               method_17(4, var0, var9);
               method_6(var0, var9);
               method_6(var0, var9);
               var9.writeInt(0);
            }
         }

         var13 = var0.readInt();
         int var18 = var0.readInt();
         var0.setDecryptionVersion(var18, false);
         byte[][] var20 = method_20(var0, var10, var13);

         int var21;
         for (int var25 = var21 = 0; var25 < var10; var25 = ++var21) {
            GmFileUtils.writeFile(new File(var4.getAbsolutePath() + File.separator + var11[var21]), var20[var21]);
         }

         var0.setDecryptionVersion(-1, false);
         var9.close();
      }

      return var5;
   }

   // $VF: renamed from: c (h, j) java.lang.String[]
   private static String[] method_10(GmStreamReader var0, BinaryWriter var1) throws IOException {
      System.out.println("Extracting rooms");
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.readInt()];
      var1.writeInt(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (!var0.readBool()) {
            var1.writeBool(false);
         } else {
            var1.writeBool(true);
            var3[var4] = var0.readString();
            var1.writeString(var3[var4]);
            method_17(4, var0, var1);
            method_6(var0, var1);
            method_17(8, var0, var1);
            var1.writeInt(16);
            var1.writeInt(16);
            var1.writeBool(false);
            method_17(16, var0, var1);
            method_6(var0, var1);
            int var5 = var0.readInt();
            var1.writeInt(var5);
            method_17(var5 * 40, var0, var1);
            method_17(4, var0, var1);
            int var6 = var0.readInt();
            var1.writeInt(var6);
            method_17(56 * var6, var0, var1);
            int var7 = var0.readInt();
            var1.writeInt(var7);

            int var8;
            for (int var11 = var8 = 0; var11 < var7; var11 = ++var8) {
               method_17(16, var0, var1);
               method_6(var0, var1);
               var1.writeBool(false);
            }

            var8 = var0.readInt();
            var1.writeInt(var8);

            int var9;
            for (int var12 = var9 = 0; var12 < var8; var12 = ++var9) {
               method_17(36, var0, var1);
               var1.writeBool(false);
            }

            var1.writeInt(0);
            var1.writeInt(0);
            var1.writeInt(0);
            var1.writeInt(0);
            var1.writeInt(1);
            var1.writeInt(1);
            var1.writeInt(1);
            var1.writeInt(1);
            var1.writeInt(1);
            var1.writeInt(1);
            var1.writeInt(1);
            var1.writeInt(0);
            var1.writeInt(0);
            var1.writeInt(0);
         }
      }

      return var3;
   }

   // $VF: renamed from: B (h, j) void
   private static void method_11(GmStreamReader var0, BinaryWriter var1) throws IOException, DataFormatException {
      method_17(20, var0, var1);
      method_6(var0, var1);
      method_17(32, var0, var1);
      byte[] var2 = new byte[var0.readInt()];
      var0.read(var2);
      var2 = GmFileUtils.inflate(var2, 0, var2.length);
      var1.writeBytes(var2);
      method_17(4, var0, var1);
      int var3 = var0.readInt();

      int var4;
      for (int var10000 = var4 = 0; var10000 < var3; var10000 = ++var4) {
         var0.skip(var0.readInt());
      }

      var1.writeInt(0);
   }

   // $VF: renamed from: b (h, j) java.lang.String[]
   private static String[] method_12(GmStreamReader var0, BinaryWriter var1) throws IOException, DataFormatException {
      System.out.println("Extracting sprites");
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.readInt()];
      var1.writeInt(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (var0.readBool()) {
            var1.writeBool(true);
            var3[var4] = var0.readString();
            var1.writeString(var3[var4]);
            method_17(56, var0, var1);
            int var5 = var0.readInt();
            var1.writeInt(var5);

            int var6;
            for (int var9 = var6 = 0; var9 < var5; var9 = ++var6) {
               var0.skip(8L);
               int var7 = var0.readInt();
               int var8 = var0.readInt();
               var1.writeInt(10);
               method_22(var0, var1, var7, var8, var3[var4], var4);
            }
         } else {
            var1.writeBool(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, j, int, boolean, boolean, java.util.ArrayList, byte[]) void
   private static void method_13(GmStreamReader var0, BinaryWriter var1, int var2, boolean var3, boolean var4, ArrayList<String> var5, byte[] var6) throws IOException {
      System.out.println("Extracting settings");
      var0.skip(16L);
      method_17(8, var0, var1);
      var0.skip(4L);
      method_17(104, var0, var1);
      if (var0.readBool()) {
         var1.writeInt(2);

         byte var7;
         for (byte var10000 = var7 = 0; var10000 < 2; var10000 = ++var7) {
            if (var0.readBool()) {
               var1.writeInt(10);
               method_6(var0, var1);
            } else {
               var1.writeInt(-1);
            }
         }
      } else {
         var1.writeInt(0);
      }

      if (var0.readBool()) {
         var1.writeInt(1);
         var1.writeInt(10);
         method_6(var0, var1);
      } else {
         var1.writeInt(0);
      }

      method_17(12, var0, var1);
      if (var6 == null) {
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
            var6 = GmFileUtils.readAllBytes(var10);
         } else {
            var6 = new byte[0];
            System.out.println("icon not found, you'll need to manually add an icon to make the file valid");
         }
      }

      var1.writeBytes(var6);
      method_17(16, var0, var1);
      var1.writeInt(0);
      var1.writeInt(0);
      var1.writeDouble(20.6);
      var1.writeInt(0);
      int var11 = var0.readInt();
      var1.writeInt(var11);

      int var12;
      for (int var15 = var12 = 0; var15 < var11; var15 = ++var12) {
         method_6(var0, var1);
         method_6(var0, var1);
      }

      var1.writeInt(var5.size());

      Iterator var14;
      for (Iterator var16 = var14 = var5.iterator(); var16.hasNext(); var16 = var14) {
         String var13 = (String)var14.next();
         var1.writeString(var13);
      }

      var1.writeInt(var2);
      var1.writeBool(var3);
      var1.writeBool(var4);
   }

   // $VF: renamed from: A (h, j) java.lang.String[]
   private static String[] method_14(GmStreamReader var0, BinaryWriter var1) throws IOException {
      System.out.println("Extracting timelines");
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.readInt()];
      var1.writeInt(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (var0.readBool()) {
            var1.writeBool(true);
            var3[var4] = var0.readString();
            var1.writeString(var3[var4]);
            method_17(4, var0, var1);
            int var5 = var0.readInt();
            var1.writeInt(var5);

            int var6;
            for (int var7 = var6 = 0; var7 < var5; var7 = ++var6) {
               method_17(4, var0, var1);
               method_15(var0, var1);
            }
         } else {
            var1.writeBool(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, j) void
   static void method_15(GmStreamReader var0, BinaryWriter var1) throws IOException {
      method_17(4, var0, var1);
      int var2 = var0.readInt();
      var1.writeInt(var2);

      int var3;
      for (int var10000 = var3 = 0; var10000 < var2; var10000 = ++var3) {
         method_17(32, var0, var1);
         method_6(var0, var1);
         method_6(var0, var1);
         method_17(4, var0, var1);
         int var4 = var0.readInt();
         var1.writeInt(var4);
         method_17(var4 * 4, var0, var1);
         method_17(8, var0, var1);
         int var5 = var0.readInt();
         var1.writeInt(var5);

         int var6;
         for (int var7 = var6 = 0; var7 < var5; var7 = ++var6) {
            method_6(var0, var1);
         }

         method_17(4, var0, var1);
      }
   }

   // $VF: renamed from: a (java.io.InputStream, java.io.OutputStream, boolean, java.io.File) void
   static void extractInstantPlay(InputStream var0, OutputStream var1, boolean var2, File var3) throws IOException, DataFormatException {
      GmStreamReader var4 = var0 instanceof GmStreamReader ? (GmStreamReader)var0 : new GmStreamReader(var0);
      int[] var5 = new int[]{1752016, 1966052, 1966224, 1966388, 1966484, 1966736};
      byte[] var6 = (byte[])null;
      String[] var7 = (String[])null;
      if (var2) {
         var4.skip(var5[0]);
         var6 = new byte[4264];
         System.arraycopy(ICO_HEADER, 0, var6, 0, ICO_HEADER.length);
         var4.read(var6, ICO_HEADER.length, var6.length - ICO_HEADER.length);
         var4.skip(var5[1] - var5[0] - var6.length + ICO_HEADER.length);
         var7 = new String[5];
         var4.mark(Integer.MAX_VALUE);
         var7[0] = method_7(var4);
         var4.reset();
         var4.skip(var5[2] - var5[1]);
         var7[1] = method_7(var4);
         var4.reset();
         var4.skip(var5[3] - var5[1]);
         var7[2] = method_7(var4);
         var4.reset();
         var4.skip(var5[4] - var5[1]);
         var7[3] = method_7(var4);
         var4.reset();
         var4.skip(var5[5] - var5[1]);
         var7[4] = method_7(var4);
         var4.reset();
         var4.skip(1980000 - var5[1]);
      }

      BinaryWriter var8 = new BinaryWriter(var1);
      GmDecompiler.progressDialog.update(-1, "Extracting main settings block");
      byte[] var9 = method_21(var4, var7, var6);
      System.out.println("Skipping D3DX8.dll");
      var4.skip(var4.readInt());
      var4.skip(var4.readInt());
      String var10;
      var10 = (var10 = GmDecompiler.getSourceFile().getAbsolutePath()).substring(0, Math.max(0, var10.lastIndexOf(".exe")));
      GmDecompiler.progressDialog.update(-1, "Decompressing Data");
      int var11;
      byte[] var12 = new byte[var11 = var4.readInt()];
      var4.read(var12);
      var12 = GmFileUtils.inflate(var12, 0, var11);
      ByteArrayInputStream var13 = new ByteArrayInputStream(var12);
      GmStreamReader var14 = new GmStreamReader(var13);
      ByteArrayOutputStream var15 = new ByteArrayOutputStream();
      BinaryWriter var16 = new BinaryWriter(var15);
      GmFileUtils.copyWithDecryption(var14, var16, 0, true, true);
      var16.flush();
      byte[] var17 = var15.toByteArray();
      GmFileUtils.writeFileWithExt(GmDecompiler.getSourceFile(), var17, ".gmr");
      (var4 = new GmStreamReader(new ByteArrayInputStream(var17))).skip(4L);
      method_17(20, var4, var8);
      var8.flush();
      var1.write(var9);
      var4.skip(4L);
      GmDecompiler.progressDialog.update(-1, "Extracting Extensions");
      String[] var21 = method_9(var4, var8, var3);
      String[][] var23 = new String[9][];
      GmDecompiler.progressDialog.update(-1, "Reading Sounds");
      var23[0] = method_8(var4, var8);
      GmDecompiler.progressDialog.update(-1, "Reading Sprites");
      var23[1] = method_12(var4, var8);
      GmDecompiler.progressDialog.update(-1, "Reading Backgrounds");
      var23[2] = method_4(var4, var8);
      GmDecompiler.progressDialog.update(-1, "Reading Paths");
      var23[3] = method_3(var4, var8);
      var23[4] = method_0(var4, var8);
      GmDecompiler.progressDialog.update(-1, "Reading Scripts");

      try {
         Thread.sleep(2000L);
      } catch (InterruptedException var18) {
      }

      GmDecompiler.progressDialog.update(-1, "Reading Fonts");
      var23[5] = method_2(var4, var8);
      GmDecompiler.progressDialog.update(-1, "Reading Timelines");
      var23[6] = method_14(var4, var8);
      GmDecompiler.progressDialog.update(-1, "Reading Objects");
      var23[7] = method_1(var4, var8);
      GmDecompiler.progressDialog.update(-1, "Reading Rooms");
      var23[8] = method_10(var4, var8);
      GmDecompiler.progressDialog.update(-1, "Finalising");
      method_25(var4, var8, var21);
      method_19(var4, var8, var23, true);
   }

   // $VF: renamed from: a (int, h, j) void
   static void method_17(int var0, GmStreamReader var1, BinaryWriter var2) throws IOException {
      int var3;
      for (int var10000 = var3 = 0; var10000 < var0; var10000 = ++var3) {
         var2.writeByte(var1.read());
      }
   }

   // $VF: renamed from: a (j, int, int, java.lang.String, java.lang.String[]) void
   static void method_18(BinaryWriter var0, int var1, int var2, String var3, String[] var4) throws IOException {
      var0.writeInt(var1);
      var0.writeInt(var2);
      var0.writeInt(0);
      var0.writeString(var3);
      int var5 = 0;

      int var6;
      for (int var10000 = var6 = 0; var10000 < var4.length; var10000 = ++var6) {
         if (var4[var6] != null) {
            var5++;
         }
      }

      var0.writeInt(var5);

      for (int var8 = var6 = 0; var8 < var4.length; var8 = ++var6) {
         if (var4[var6] != null) {
            var0.writeInt(3);
            var0.writeInt(var2);
            var0.writeInt(var6);
            var0.writeString(var4[var6]);
            var0.writeInt(0);
         }
      }
   }

   // $VF: renamed from: a (h, j, java.lang.String[][], boolean) void
   private static void method_19(GmStreamReader var0, BinaryWriter var1, String[][] var2, boolean var3) throws IOException {
      method_17(4, var0, var1);
      int[] var4 = new int[var0.readInt()];

      int var5;
      for (int var10000 = var5 = 0; var10000 < var4.length; var10000 = ++var5) {
         var4[var5] = var0.readInt();
      }

      var1.writeInt(0);
      System.out.println("building tree");
      method_24(var1, 2, "Sprites", var2[1]);
      method_24(var1, 3, "Sounds", var2[0]);
      method_24(var1, 6, "Backgrounds", var2[2]);
      method_24(var1, 8, "Paths", var2[3]);
      method_24(var1, 7, "Scripts", var2[4]);
      method_24(var1, 9, "Fonts", var2[5]);
      method_24(var1, 12, "Time Lines", var2[6]);
      method_24(var1, 1, "Objects", var2[7]);
      var1.writeInt(1);
      var1.writeInt(4);
      var1.writeInt(0);
      var1.writeString("Rooms");
      var1.writeInt(var4.length);

      for (int var7 = var5 = 0; var7 < var4.length; var7 = ++var5) {
         var1.writeInt(3);
         var1.writeInt(4);
         var1.writeInt(var4[var5]);
         var1.writeString(var2[8][var4[var5]]);
         var1.writeInt(0);
      }

      method_18(var1, 3, 10, "Game Information", new String[0]);
      method_18(var1, 3, 11, "Global Game Settings", new String[0]);
      if (var3) {
         method_18(var1, 3, 13, "Extension Packages", new String[0]);
      }
   }

   // $VF: renamed from: a (h, int, int) byte[][]
   static byte[][] method_20(GmStreamReader var0, int var1, int var2) throws IOException, DataFormatException {
      if (var1 == 1) {
         var0.skip(4L);
         var0.mark(Integer.MAX_VALUE);
         byte[][] var8 = new byte[][]{var0.readDeflated(var2 - 8)};
         var0.reset();
         var0.skip(var2 - 8);
         return var8;
      }

      byte[][] var3 = new byte[var1][];
      int var4 = 0;

      int var5;
      for (int var10000 = var5 = 0; var10000 < var1; var10000 = ++var5) {
         if (var5 >= var1 - 1) {
            var0.skip(4L);
            var0.mark(Integer.MAX_VALUE);
            int var9 = var2 - var4 - 12;
            var3[var5] = var0.readDeflated(var9);
            var0.reset();
            var0.skip(var9);
         } else {
            var0.skip(4L);
            var0.mark(Integer.MAX_VALUE);
            int var6 = 1;
            var0.skip(1L);

            while (true) {
               var6 = method_5(var0, var6);

               try {
                  var0.reset();
                  var0.mark(Integer.MAX_VALUE);
                  var3[var5] = var0.readDeflated(var6 - 5);
                  var0.reset();
                  var0.skip(var6 - 5);
                  var4 += var6 - 5;
                  break;
               } catch (Exception var7) {
                  var0.reset();
                  var0.skip(var6);
               }
            }
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, java.lang.String[], byte[]) byte[]
   private static byte[] method_21(GmStreamReader var0, String[] var1, byte[] var2) throws IOException {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      BinaryWriter var4 = new BinaryWriter(var3);
      System.out.println("Extracting settings");
      var0.skip(12L);
      method_17(92, var0, var4);
      if (var0.readBool()) {
         var4.writeInt(2);

         byte var5;
         for (byte var10000 = var5 = 0; var10000 < 2; var10000 = ++var5) {
            if (var0.readBool()) {
               var4.writeInt(10);
               method_6(var0, var4);
            } else {
               var4.writeInt(-1);
            }
         }
      } else {
         var4.writeInt(0);
      }

      if (var0.readBool()) {
         var4.writeInt(1);
         var4.writeInt(10);
         method_6(var0, var4);
      } else {
         var4.writeInt(0);
      }

      method_17(12, var0, var4);
      if (var2 == null) {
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
            var2 = GmFileUtils.readAllBytes(var11);
         } else {
            var2 = new byte[0];
            System.out.println("icon not found, you'll need to manually add an icon to make the file valid");
         }
      }

      var4.writeBytes(var2);
      method_17(16, var0, var4);
      var4.writeInt(0);
      var4.writeInt(0);
      var4.writeDouble(20.6);
      var4.writeInt(0);
      int var12 = var0.readInt();
      var4.writeInt(var12);

      int var13;
      for (int var15 = var13 = 0; var15 < var12; var15 = ++var13) {
         method_6(var0, var4);
         method_6(var0, var4);
      }

      if (var1 != null) {
         String[] var10;
         int var9 = (var10 = var1[2].split("\\.")).length;

         int var8;
         for (int var16 = var8 = 0; var16 < var9; var16 = ++var8) {
            String var14 = var10[var8];
            var4.writeInt(Integer.parseInt(var14));
         }

         var4.writeString(var1[0]);
         var4.writeString(var1[4]);
         var4.writeString(var1[3]);
         var4.writeString(var1[1]);
      } else {
         var4.writePadding(8);
      }

      var4.flush();
      return var3.toByteArray();
   }

   // $VF: renamed from: a (h, j, int, int, java.lang.String, int) void
   static void method_22(GmStreamReader var0, BinaryWriter var1, int var2, int var3, String var4, int var5) throws IOException, DataFormatException {
      byte[] var6 = new byte[var0.readInt()];
      var0.read(var6);
      var6 = GmFileUtils.inflate(var6, 0, var6.length);
      BufferedImage var7;
      Graphics var8;
      (var8 = (var7 = new BufferedImage(var2, var3, 5)).getGraphics()).setColor(new Color(GmDecompiler.ICON_HEADER_COLOR));
      var8.fillRect(0, 0, var2, var3);

      byte var9;
      for (byte var10000 = var9 = 0; var10000 < var2 * var3 * 4; var10000 = var9) {
         int var10 = var9 / 4;
         if ((var6[var9 + 3] & 255) != 0) {
            var7.setRGB(var10 % var2, var10 / var2, var6[var9] & 255 | (var6[var9 + 1] & 255) << 8 | (var6[var9 + 2] & 255) << 16);
         }

         var9 += 4;
      }

      ByteArrayOutputStream var14 = new ByteArrayOutputStream();
      ImageIO.write(var7, "bmp", var14);
      var6 = GmFileUtils.deflate(var6 = var14.toByteArray(), 0, var6.length);
      var1.writeBytes(var6);
   }

   // $VF: renamed from: a (java.io.InputStream, java.io.OutputStream, boolean) void
   static void extractStandalone(InputStream var0, OutputStream var1, boolean var2) throws IOException, DataFormatException {
      GmDecompiler.progressDialog.update(-1, "Initialising");
      int[][] var3 = new int[][]{{0, 700000, 800000, 1420000, 1600000}, {-1, 457832, 486668, 1296488, 1393932}};
      GmStreamReader var4 = var0 instanceof GmStreamReader ? (GmStreamReader)var0 : new GmStreamReader(var0);
      var4.mark(Integer.MAX_VALUE);
      boolean var5 = false;
      int var6 = -1;
      int var7 = -1;

      int var8;
      for (int var10000 = var8 = 0; var10000 < var3[0].length; var10000 = ++var8) {
         int var9 = var3[0][var8] - (var8 == 0 ? 0 : var3[0][var8 - 1] + 8);
         var4.skip(var9);
         int var10 = var4.readInt();
         int var11 = var4.readInt();
         if (var10 == 1234321 && var11 == 600) {
            var5 = true;
            var6 = var3[0][var8];
            var7 = var3[1][var8];
            break;
         }
      }

      if (!var5) {
         throw new IOException("Not a recognised Gm6 exe");
      }

      byte[] var25 = (byte[])null;
      if (var2) {
         System.out.println("getting the game icon");
         var4.reset();
         var4.skip(var7);
         var25 = new byte[4264];
         System.arraycopy(ICO_HEADER, 0, var25, 0, ICO_HEADER.length);
         var4.read(var25, ICO_HEADER.length, var25.length - ICO_HEADER.length);
         var4.reset();
         var4.skip(var6 + 8);
      }

      GmDecompiler.progressDialog.update(-1, "Extracting Includes");
      int var26 = var4.readInt();
      boolean var27 = var4.readBool();
      boolean var28 = var4.readBool();
      String var12 = var4.readString();
      String var13 = GmFileUtils.parentDir(GmDecompiler.getSourceFile()).getAbsolutePath() + File.separator;
      ArrayList var14 = new ArrayList();

      for (String var35 = var12; !var35.equals("READY"); var35 = var12 = var4.readString()) {
         if (!var12.equals("D3DX8.dll")) {
            byte[] var15 = new byte[var4.readInt()];
            var4.read(var15);
            var15 = GmFileUtils.inflate(var15, 0, var15.length);
            var14.add(var13 + var12);
            System.out.println("Writing file: " + var12);
            GmFileUtils.writeFile(new File(var13 + var12), var15);
         } else {
            System.out.println("Skipping D3DX8.dll");
            var4.skip(var4.readInt());
         }
      }

      String var30;
      var30 = (var30 = GmDecompiler.getSourceFile().getAbsolutePath()).substring(0, Math.max(0, var30.lastIndexOf(".exe")));
      if (new File(var30 + ".gmr").exists()) {
         System.out.println("Previous gmr file being used");
         var4 = new GmStreamReader(new FileInputStream(new File(var30 + ".gmr")));
      } else {
         System.out.println("decompressing and decrypting");
         int var16;
         byte[] var17 = new byte[var16 = var4.readInt()];
         var4.read(var17);
         GmDecompiler.progressDialog.update(-1, "Decompressing Data");
         var17 = GmFileUtils.inflate(var17, 0, var16);
         ByteArrayInputStream var18 = new ByteArrayInputStream(var17);
         GmStreamReader var19 = new GmStreamReader(var18);
         ByteArrayOutputStream var20 = new ByteArrayOutputStream();
         BinaryWriter var21 = new BinaryWriter(var20);
         GmFileUtils.copyWithDecryption(var19, var21, -4, true, false);
         var21.flush();
         byte[] var22 = var20.toByteArray();
         var4 = new GmStreamReader(new ByteArrayInputStream(var22));
      }

      BinaryWriter var32 = new BinaryWriter(var1);
      GmDecompiler.progressDialog.update(-1, "Reading Game Settings");
      method_13(var4, var32, var26, var27, var28, var14, var25);
      String[][] var34 = new String[9][];
      GmDecompiler.progressDialog.update(-1, "Reading Sounds");
      var34[0] = method_8(var4, var32);
      GmDecompiler.progressDialog.update(-1, "Reading Sprites");
      var34[1] = method_12(var4, var32);
      GmDecompiler.progressDialog.update(-1, "Reading Backgrounds");
      var34[2] = method_4(var4, var32);
      GmDecompiler.progressDialog.update(-1, "Reading Paths");
      var34[3] = method_3(var4, var32);
      var34[4] = method_0(var4, var32);
      GmDecompiler.progressDialog.update(-1, "Reading Scripts");

      try {
         Thread.sleep(2000L);
      } catch (InterruptedException var23) {
      }

      GmDecompiler.progressDialog.update(-1, "Reading Fonts");
      var34[5] = method_2(var4, var32);
      GmDecompiler.progressDialog.update(-1, "Reading Timelines");
      var34[6] = method_14(var4, var32);
      GmDecompiler.progressDialog.update(-1, "Reading Objects");
      var34[7] = method_1(var4, var32);
      GmDecompiler.progressDialog.update(-1, "Reading Rooms");
      var34[8] = method_10(var4, var32);
      GmDecompiler.progressDialog.update(-1, "Finalising");
      method_11(var4, var32);
      method_19(var4, var32, var34, false);
   }

   // $VF: renamed from: a (j, int, java.lang.String, java.lang.String[]) void
   static void method_24(BinaryWriter var0, int var1, String var2, String[] var3) throws IOException {
      method_18(var0, 1, var1, var2, var3);
   }

   // $VF: renamed from: a (h, j, java.lang.String[]) void
   private static void method_25(GmStreamReader var0, BinaryWriter var1, String[] var2) throws IOException, DataFormatException {
      System.out.println("rebuilding second game info block");
      method_17(8, var0, var1);
      method_17(4, var0, var1);
      int var3 = var0.readInt();
      var1.writeInt(var3);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var3; var10000 = ++var4) {
         method_17(4, var0, var1);
         method_6(var0, var1);
         method_6(var0, var1);
         method_17(12, var0, var1);
         method_6(var0, var1);
         method_17(4, var0, var1);
         method_6(var0, var1);
         method_17(12, var0, var1);
      }

      var1.writeInt(700);
      var1.writeInt(var2.length);
      String[] var7 = var2;
      int var6 = var2.length;

      int var5;
      for (int var13 = var5 = 0; var13 < var6; var13 = ++var5) {
         String var8 = var7[var5];
         var1.writeString(var8);
      }

      method_17(12, var0, var1);
      method_6(var0, var1);
      method_17(32, var0, var1);
      byte[] var9 = new byte[var0.readInt()];
      var0.read(var9);
      byte[] var10 = GmFileUtils.inflate(var9, 0, var9.length);
      var1.writeBytes(var10);
      method_17(4, var0, var1);
      var5 = var0.readInt();

      for (int var14 = var6 = 0; var14 < var5; var14 = ++var6) {
         var0.skip(var0.readInt());
      }

      var1.writeInt(0);
   }

   // $VF: renamed from: a (java.io.InputStream, java.io.OutputStream) void
   static void writeDecryptedData(InputStream var0, OutputStream var1) throws IOException {
      GmDecompiler.progressDialog.update(-1, "Decrypting");
      GmStreamReader var2;
      (var2 = new GmStreamReader(var0)).skip(1500000L);
      if (var2.readInt() != 1230500) {
         throw new IOException("Not a gm5 exe");
      }

      var2.setDecryptionTable(GmFileUtils.buildPermutationTableGm6(var2.readInt())[1], false);
      var2.skip(4L);
      var2.skip(var2.readInt());

      try {
         while (true) {
            var1.write(var2.read());
         }
      } catch (IOException var4) {
      }
   }
}
