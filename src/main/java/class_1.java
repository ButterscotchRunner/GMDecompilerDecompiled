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
public class class_1 {
   // $VF: renamed from: a byte[]
   static byte[] field_2 = new byte[]{0, 0, 1, 0, 1, 0, 32, 32, 0, 0, 1, 0, 32, 0, -88, 16, 0, 0, 22, 0, 0, 0};

   // $VF: renamed from: F (h, j) java.lang.String[]
   private static String[] method_0(class_11 var0, class_10 var1) throws IOException, DataFormatException {
      System.out.println(class_19.method_88("Qmcfqvg}rr?g{grdp&"));
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.method_44()];
      var1.method_39(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (!var0.method_49()) {
            var1.method_28(false);
         } else {
            var1.method_28(true);
            var3[var4] = var0.method_54();
            var1.method_41(var3[var4]);
            method_17(4, var0, var1);
            byte[] var6 = new byte[var0.method_44()];
            var0.read(var6);
            var6 = class_18.method_77(var6, 0, var6.length);
            int[] var7 = class_18.method_84(12345)[1];
            int var8 = 0;

            for (int var10 = var8; var10 < var6.length; var10 = ++var8) {
               var6[var8] = (byte)var7[var6[var8] & 0xFF];
            }

            if (var6.length >= 8 && var6[4] == 47 && var6[5] == 47 && var6[6] == 32 && var6[7] == 46) {
               throw new IOException(class_19.method_88("A{rl`pp`yq?qvq;{b5a}lp#fitl|m1"));
            }

            var1.method_40(var6, 4, var6.length - 4);
         }
      }

      return var3;
   }

   // $VF: renamed from: f (h, j) java.lang.String[]
   private static String[] method_1(class_11 var0, class_10 var1) throws IOException {
      System.out.println(class_19.method_88("Qmcfqvg}rr?{z\u007f~wp&"));
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.method_44()];
      var1.method_39(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (!var0.method_49()) {
            var1.method_28(false);
         } else {
            var1.method_28(true);
            var3[var4] = var0.method_54();
            var1.method_41(var3[var4]);
            method_17(36, var0, var1);

            int var5;
            for (int var7 = var5 = 0; var7 < 11; var7 = ++var5) {
               int var6;
               for (int var8 = var6 = var0.method_44(); var8 != -1; var8 = var6 = var0.method_44()) {
                  var1.method_39(var6);
                  method_15(var0, var1);
               }

               var1.method_39(-1);
            }
         }
      }

      return var3;
   }

   // $VF: renamed from: E (h, j) java.lang.String[]
   private static String[] method_2(class_11 var0, class_10 var1) throws IOException {
      System.out.println(class_19.method_88("Plbgpwf|ss>svzn&"));
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.method_44()];
      var1.method_39(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (var0.method_49()) {
            var1.method_28(true);
            var3[var4] = var0.method_54();
            var1.method_41(var3[var4]);
            method_17(4, var0, var1);
            method_6(var0, var1);
            method_17(12, var0, var1);
            int var5 = var0.method_44();
            var1.method_39(var5);
            int var6 = var0.method_44();
            var1.method_39(var6);
            var0.skip(6144L);
            var0.skip(8L);
            int var7 = var0.method_44();
            var0.skip(var7);
         } else {
            var1.method_28(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: e (h, j) java.lang.String[]
   private static String[] method_3(class_11 var0, class_10 var1) throws IOException {
      System.out.println(class_19.method_88("Plbgpwf|ss>ex`r&"));
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.method_44()];
      var1.method_39(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (var0.method_49()) {
            var1.method_28(true);
            var3[var4] = var0.method_54();
            var1.method_41(var3[var4]);
            method_17(16, var0, var1);
            var1.method_39(-1);
            var1.method_39(16);
            var1.method_39(16);
            int var5 = var0.method_44();
            var1.method_39(var5);
            method_17(var5 * 24, var0, var1);
         } else {
            var1.method_28(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: D (h, j) java.lang.String[]
   private static String[] method_4(class_11 var0, class_10 var1) throws IOException, DataFormatException {
      System.out.println(class_19.method_88("Qmcfqvg}rr?vyvpsvzrzd&"));
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.method_44()];
      var1.method_39(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (!var0.method_49()) {
            var1.method_28(false);
         } else {
            var1.method_28(true);
            var3[var4] = var0.method_54();
            var1.method_41(var3[var4]);
            method_17(24, var0, var1);
            var1.method_39(0);
            var1.method_39(16);
            var1.method_39(16);

            int var5;
            for (int var9 = var5 = 0; var9 < 16; var9 = ++var5) {
               var1.method_31(0);
            }

            boolean var8 = var0.method_49();
            var1.method_28(var8);
            if (var8) {
               var0.skip(8L);
               int var6 = var0.method_44();
               int var7 = var0.method_44();
               var1.method_39(10);
               method_22(var0, var1, var6, var7, var3[var4], 0);
            }
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, int) int
   static int method_5(class_11 var0, int var1) throws IOException {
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
            if ((var4 = var0.method_44()) > 0 && var4 < 67108864) {
               return var2;
            }

            var0.skip(2L);
         }
      }

      System.out.println(class_19.method_88("}{1vsr'"));
      return -1;
   }

   // $VF: renamed from: d (h, j) void
   static void method_6(class_11 var0, class_10 var1) throws IOException {
      int var2 = var0.method_44();
      var1.method_39(var2);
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
   private static String[] method_8(class_11 var0, class_10 var1) throws IOException {
      System.out.println(class_19.method_88("@|rw`gvlcc.vfqda&"));
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.method_44()];
      var1.method_39(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (var0.method_49()) {
            var1.method_28(true);
            var3[var4] = var0.method_54();
            var1.method_41(var3[var4]);
            method_17(8, var0, var1);
            method_6(var0, var1);
            method_6(var0, var1);
            if (var0.method_49()) {
               var1.method_28(true);
               method_6(var0, var1);
            } else {
               var1.method_28(false);
            }

            method_17(24, var0, var1);
         } else {
            var1.method_28(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, j, java.io.File) java.lang.String[]
   static String[] method_9(class_11 var0, class_10 var1, File var2) throws IOException, DataFormatException {
      int var3 = var0.method_44();
      File var4;
      if (!(var4 = class_18.method_80(var2, var2.getName() + class_19.method_88("Azej\u007fqjwyq&"))).exists() && var3 > 0) {
         var4.mkdir();
      }

      String[] var5 = new String[var3];

      int var6;
      for (int var10000 = var6 = 0; var10000 < var3; var10000 = ++var6) {
         int var7 = var0.method_44();
         String var8 = var0.method_54();
         var5[var6] = var8;
         class_10 var9;
         (var9 = new class_10(new File(var4.getAbsolutePath() + File.separator + var8 + class_19.method_88(";ss1")))).method_39(var7);
         var9.method_39(1);
         var9.method_41(var8);
         method_6(var0, var9);
         var9.method_30(8);
         int var10 = var0.method_44();
         var9.method_39(var10);
         String[] var11 = new String[var10];
         int[] var12 = new int[var10];

         int var13;
         for (int var22 = var13 = 0; var22 < var10; var22 = ++var13) {
            method_17(4, var0, var9);
            var11[var13] = var0.method_54();
            var9.method_41(var11[var13]);
            var9.method_41(var4.getAbsolutePath() + File.separator + var11[var13]);
            var12[var13] = var0.method_44();
            var9.method_39(var12[var13]);
            method_6(var0, var9);
            method_6(var0, var9);
            int var14 = var0.method_44();
            var9.method_39(var14);

            int var15;
            for (int var23 = var15 = 0; var23 < var14; var23 = ++var15) {
               method_17(4, var0, var9);
               method_6(var0, var9);
               method_6(var0, var9);
               method_17(4, var0, var9);
               var9.method_30(1);
               method_17(80, var0, var9);
            }

            var15 = var0.method_44();
            var9.method_39(var15);

            int var16;
            for (int var24 = var16 = 0; var24 < var15; var24 = ++var16) {
               method_17(4, var0, var9);
               method_6(var0, var9);
               method_6(var0, var9);
               var9.method_39(0);
            }
         }

         var13 = var0.method_44();
         int var18 = var0.method_44();
         var0.method_43(var18, false);
         byte[][] var20 = method_20(var0, var10, var13);

         int var21;
         for (int var25 = var21 = 0; var25 < var10; var25 = ++var21) {
            class_18.method_78(new File(var4.getAbsolutePath() + File.separator + var11[var21]), var20[var21]);
         }

         var0.method_43(-1, false);
         var9.method_36();
      }

      return var5;
   }

   // $VF: renamed from: c (h, j) java.lang.String[]
   private static String[] method_10(class_11 var0, class_10 var1) throws IOException {
      System.out.println(class_19.method_88("Plbgpwf|ss>gv{w&"));
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.method_44()];
      var1.method_39(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (!var0.method_49()) {
            var1.method_28(false);
         } else {
            var1.method_28(true);
            var3[var4] = var0.method_54();
            var1.method_41(var3[var4]);
            method_17(4, var0, var1);
            method_6(var0, var1);
            method_17(8, var0, var1);
            var1.method_39(16);
            var1.method_39(16);
            var1.method_28(false);
            method_17(16, var0, var1);
            method_6(var0, var1);
            int var5 = var0.method_44();
            var1.method_39(var5);
            method_17(var5 * 40, var0, var1);
            method_17(4, var0, var1);
            int var6 = var0.method_44();
            var1.method_39(var6);
            method_17(56 * var6, var0, var1);
            int var7 = var0.method_44();
            var1.method_39(var7);

            int var8;
            for (int var11 = var8 = 0; var11 < var7; var11 = ++var8) {
               method_17(16, var0, var1);
               method_6(var0, var1);
               var1.method_28(false);
            }

            var8 = var0.method_44();
            var1.method_39(var8);

            int var9;
            for (int var12 = var9 = 0; var12 < var8; var12 = ++var9) {
               method_17(36, var0, var1);
               var1.method_28(false);
            }

            var1.method_39(0);
            var1.method_39(0);
            var1.method_39(0);
            var1.method_39(0);
            var1.method_39(1);
            var1.method_39(1);
            var1.method_39(1);
            var1.method_39(1);
            var1.method_39(1);
            var1.method_39(1);
            var1.method_39(1);
            var1.method_39(0);
            var1.method_39(0);
            var1.method_39(0);
         }
      }

      return var3;
   }

   // $VF: renamed from: B (h, j) void
   private static void method_11(class_11 var0, class_10 var1) throws IOException, DataFormatException {
      method_17(20, var0, var1);
      method_6(var0, var1);
      method_17(32, var0, var1);
      byte[] var2 = new byte[var0.method_44()];
      var0.read(var2);
      var2 = class_18.method_77(var2, 0, var2.length);
      var1.method_29(var2);
      method_17(4, var0, var1);
      int var3 = var0.method_44();

      int var4;
      for (int var10000 = var4 = 0; var10000 < var3; var10000 = ++var4) {
         var0.skip(var0.method_44());
      }

      var1.method_39(0);
   }

   // $VF: renamed from: b (h, j) java.lang.String[]
   private static String[] method_12(class_11 var0, class_10 var1) throws IOException, DataFormatException {
      System.out.println(class_19.method_88("Qmcfqvg}rr?ghgr`a&"));
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.method_44()];
      var1.method_39(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (var0.method_49()) {
            var1.method_28(true);
            var3[var4] = var0.method_54();
            var1.method_41(var3[var4]);
            method_17(56, var0, var1);
            int var5 = var0.method_44();
            var1.method_39(var5);

            int var6;
            for (int var9 = var6 = 0; var9 < var5; var9 = ++var6) {
               var0.skip(8L);
               int var7 = var0.method_44();
               int var8 = var0.method_44();
               var1.method_39(10);
               method_22(var0, var1, var7, var8, var3[var4], var4);
            }
         } else {
            var1.method_28(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, j, int, boolean, boolean, java.util.ArrayList, byte[]) void
   private static void method_13(class_11 var0, class_10 var1, int var2, boolean var3, boolean var4, ArrayList<String> var5, byte[] var6) throws IOException {
      System.out.println(class_19.method_88("C\u007fqtcduo``-uos}ox`&"));
      var0.skip(16L);
      method_17(8, var0, var1);
      var0.skip(4L);
      method_17(104, var0, var1);
      if (var0.method_49()) {
         var1.method_39(2);

         byte var7;
         for (byte var10000 = var7 = 0; var10000 < 2; var10000 = ++var7) {
            if (var0.method_49()) {
               var1.method_39(10);
               method_6(var0, var1);
            } else {
               var1.method_39(-1);
            }
         }
      } else {
         var1.method_39(0);
      }

      if (var0.method_49()) {
         var1.method_39(1);
         var1.method_39(10);
         method_6(var0, var1);
      } else {
         var1.method_39(0);
      }

      method_17(12, var0, var1);
      if (var6 == null) {
         InputStream var10 = null;
         File var8;
         if ((var8 = new File(class_19.method_88("77~|{ykue6{z:"))).exists()) {
            var10 = new FileInputStream(var8);
         } else {
            URL var9;
            if ((var9 = GmDecompiler.class.getClassLoader().getResource(class_19.method_88("zz{\u007fosm0\u007f|:"))) != null) {
               var10 = var9.openStream();
            }
         }

         if (var10 != null) {
            var6 = class_18.method_72(var10);
         } else {
            var6 = new byte[0];
            System.out.println(class_19.method_88("}vxz0{|`<spavq74}zr3ly#zipk4|z+yU{Bu\\yJ4]q[4Y{\u001b}GzI4Tz\u0003yM~J4\\}N4r|{q0crxu1"));
         }
      }

      var1.method_29(var6);
      method_17(16, var0, var1);
      var1.method_39(0);
      var1.method_39(0);
      var1.method_33(20.6);
      var1.method_39(0);
      int var11 = var0.method_44();
      var1.method_39(var11);

      int var12;
      for (int var15 = var12 = 0; var15 < var11; var15 = ++var12) {
         method_6(var0, var1);
         method_6(var0, var1);
      }

      var1.method_39(var5.size());

      Iterator var14;
      for (Iterator var16 = var14 = var5.iterator(); var16.hasNext(); var16 = var14) {
         String var13 = (String)var14.next();
         var1.method_41(var13);
      }

      var1.method_39(var2);
      var1.method_28(var3);
      var1.method_28(var4);
   }

   // $VF: renamed from: A (h, j) java.lang.String[]
   private static String[] method_14(class_11 var0, class_10 var1) throws IOException {
      System.out.println(class_19.method_88("Plbgpwf|ss>apy\u007fylzc&"));
      method_17(4, var0, var1);
      int var2;
      String[] var3 = new String[var2 = var0.method_44()];
      var1.method_39(var2);

      int var4;
      for (int var10000 = var4 = 0; var10000 < var2; var10000 = ++var4) {
         if (var0.method_49()) {
            var1.method_28(true);
            var3[var4] = var0.method_54();
            var1.method_41(var3[var4]);
            method_17(4, var0, var1);
            int var5 = var0.method_44();
            var1.method_39(var5);

            int var6;
            for (int var7 = var6 = 0; var7 < var5; var7 = ++var6) {
               method_17(4, var0, var1);
               method_15(var0, var1);
            }
         } else {
            var1.method_28(false);
         }
      }

      return var3;
   }

   // $VF: renamed from: a (h, j) void
   static void method_15(class_11 var0, class_10 var1) throws IOException {
      method_17(4, var0, var1);
      int var2 = var0.method_44();
      var1.method_39(var2);

      int var3;
      for (int var10000 = var3 = 0; var10000 < var2; var10000 = ++var3) {
         method_17(32, var0, var1);
         method_6(var0, var1);
         method_6(var0, var1);
         method_17(4, var0, var1);
         int var4 = var0.method_44();
         var1.method_39(var4);
         method_17(var4 * 4, var0, var1);
         method_17(8, var0, var1);
         int var5 = var0.method_44();
         var1.method_39(var5);

         int var6;
         for (int var7 = var6 = 0; var7 < var5; var7 = ++var6) {
            method_6(var0, var1);
         }

         method_17(4, var0, var1);
      }
   }

   // $VF: renamed from: a (java.io.InputStream, java.io.OutputStream, boolean, java.io.File) void
   static void method_16(InputStream var0, OutputStream var1, boolean var2, File var3) throws IOException, DataFormatException {
      class_11 var4 = var0 instanceof class_11 ? (class_11)var0 : new class_11(var0);
      int[] var5 = new int[]{1752016, 1966052, 1966224, 1966388, 1966484, 1966736};
      byte[] var6 = (byte[])null;
      String[] var7 = (String[])null;
      if (var2) {
         var4.skip(var5[0]);
         var6 = new byte[4264];
         System.arraycopy(field_2, 0, var6, 0, field_2.length);
         var4.read(var6, field_2.length, var6.length - field_2.length);
         var4.skip(var5[1] - var5[0] - var6.length + field_2.length);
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

      class_10 var8 = new class_10(var1);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("Qmcfqvg}rr?yy|u4wps`i{dg,wc{k>"));
      byte[] var9 = method_21(var4, var7, var6);
      System.out.println(class_19.method_88("G~~d`|}s<Q,P@-5ph9"));
      var4.skip(var4.method_44());
      var4.skip(var4.method_44());
      String var10;
      var10 = (var10 = GmDecompiler.method_65().getAbsolutePath()).substring(0, Math.max(0, var10.lastIndexOf(class_19.method_88(";qn0"))));
      GmDecompiler.field_36.method_70(-1, class_19.method_88("Ppt{}eaqofvz\u007f5_up4"));
      int var11;
      byte[] var12 = new byte[var11 = var4.method_44()];
      var4.read(var12);
      var12 = class_18.method_77(var12, 0, var11);
      ByteArrayInputStream var13 = new ByteArrayInputStream(var12);
      class_11 var14 = new class_11(var13);
      ByteArrayOutputStream var15 = new ByteArrayOutputStream();
      class_10 var16 = new class_10(var15);
      class_18.method_74(var14, var16, 0, true, true);
      var16.method_35();
      byte[] var17 = var15.toByteArray();
      class_18.method_76(GmDecompiler.method_65(), var17, class_19.method_88(";s{'"));
      (var4 = new class_11(new ByteArrayInputStream(var17))).skip(4L);
      method_17(20, var4, var8);
      var8.method_35();
      var1.write(var9);
      var4.skip(4L);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("Dxvsdcrhgg*Dutkobi}o&"));
      String[] var21 = method_9(var4, var8, var3);
      String[][] var23 = new String[9][];
      GmDecompiler.field_36.method_70(-1, class_19.method_88("Fpvpy{t4Ozjz|&"));
      var23[0] = method_8(var4, var8);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("H~x~wuz:Akcsb~&"));
      var23[1] = method_12(var4, var8);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("Tbdbkif&Lfnmmufsxc&"));
      var23[2] = method_4(var4, var8);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("K}{}tvy9Ayfq&"));
      var23[3] = method_3(var4, var8);
      var23[4] = method_0(var4, var8);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("H~x~wuz:Axcsfo&"));

      try {
         Thread.sleep(2000L);
      } catch (InterruptedException var18) {
      }

      GmDecompiler.field_36.method_70(-1, class_19.method_88("K}{}tvy9Ww|m&"));
      var23[5] = method_2(var4, var8);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("Wagahje%Ymc`emd`&"));
      var23[6] = method_14(var4, var8);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("H~x~wuz:]y{\u007fuo&"));
      var23[7] = method_1(var4, var8);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("K}{}tvy9Cw}t&"));
      var23[8] = method_10(var4, var8);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("R|yu||`}r2"));
      method_25(var4, var8, var21);
      method_19(var4, var8, var23, true);
   }

   // $VF: renamed from: a (int, h, j) void
   static void method_17(int var0, class_11 var1, class_10 var2) throws IOException {
      int var3;
      for (int var10000 = var3 = 0; var10000 < var0; var10000 = ++var3) {
         var2.method_31(var1.read());
      }
   }

   // $VF: renamed from: a (j, int, int, java.lang.String, java.lang.String[]) void
   static void method_18(class_10 var0, int var1, int var2, String var3, String[] var4) throws IOException {
      var0.method_39(var1);
      var0.method_39(var2);
      var0.method_39(0);
      var0.method_41(var3);
      int var5 = 0;

      int var6;
      for (int var10000 = var6 = 0; var10000 < var4.length; var10000 = ++var6) {
         if (var4[var6] != null) {
            var5++;
         }
      }

      var0.method_39(var5);

      for (int var8 = var6 = 0; var8 < var4.length; var8 = ++var6) {
         if (var4[var6] != null) {
            var0.method_39(3);
            var0.method_39(var2);
            var0.method_39(var6);
            var0.method_41(var4[var6]);
            var0.method_39(0);
         }
      }
   }

   // $VF: renamed from: a (h, j, java.lang.String[][], boolean) void
   private static void method_19(class_11 var0, class_10 var1, String[][] var2, boolean var3) throws IOException {
      method_17(4, var0, var1);
      int[] var4 = new int[var0.method_44()];

      int var5;
      for (int var10000 = var5 = 0; var10000 < var4.length; var10000 = ++var5) {
         var4[var5] = var0.method_44();
      }

      var1.method_39(0);
      System.out.println(class_19.method_88("{msuyqp~1l`|0"));
      method_24(var1, 2, class_19.method_88("Acc{bv&"), var2[1]);
      method_24(var1, 3, class_19.method_88("Gzbzt&"), var2[0]);
      method_24(var1, 6, class_19.method_88("\\~~u}mvkx{&"), var2[2]);
      method_24(var1, 8, class_19.method_88("Aqfy&"), var2[3]);
      method_24(var1, 7, class_19.method_88("Apc{fg&"), var2[4]);
      method_24(var1, 9, class_19.method_88("W\u007f|e&"), var2[5]);
      method_24(var1, 12, class_19.method_88("@|zq0Yzzy&"), var2[6]);
      method_24(var1, 1, class_19.method_88("]q{wug&"), var2[7]);
      var1.method_39(1);
      var1.method_39(4);
      var1.method_39(0);
      var1.method_41(class_19.method_88("C\u007f}|&"));
      var1.method_39(var4.length);

      for (int var7 = var5 = 0; var7 < var4.length; var7 = ++var5) {
         var1.method_39(3);
         var1.method_39(4);
         var1.method_39(var4[var5]);
         var1.method_41(var2[8][var4[var5]]);
         var1.method_39(0);
      }

      method_18(var1, 3, 10, class_19.method_88("Ru{p1]|srfstm}u;"), new String[0]);
      method_18(var1, 3, 11, class_19.method_88("Rxywpx2R|y{5Jqnalza&"), new String[0]);
      if (var3) {
         method_18(var1, 3, 13, class_19.method_88("Qmcq~fz{r5Ou{~zsa&"), new String[0]);
      }
   }

   // $VF: renamed from: a (h, int, int) byte[][]
   static byte[][] method_20(class_11 var0, int var1, int var2) throws IOException, DataFormatException {
      if (var1 == 1) {
         var0.skip(4L);
         var0.mark(Integer.MAX_VALUE);
         byte[][] var8 = new byte[][]{var0.method_48(var2 - 8)};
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
            var3[var5] = var0.method_48(var9);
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
                  var3[var5] = var0.method_48(var6 - 5);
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
   private static byte[] method_21(class_11 var0, String[] var1, byte[] var2) throws IOException {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      class_10 var4 = new class_10(var3);
      System.out.println(class_19.method_88("C\u007fqtcduo``-uos}ox`&"));
      var0.skip(12L);
      method_17(92, var0, var4);
      if (var0.method_49()) {
         var4.method_39(2);

         byte var5;
         for (byte var10000 = var5 = 0; var10000 < 2; var10000 = ++var5) {
            if (var0.method_49()) {
               var4.method_39(10);
               method_6(var0, var4);
            } else {
               var4.method_39(-1);
            }
         }
      } else {
         var4.method_39(0);
      }

      if (var0.method_49()) {
         var4.method_39(1);
         var4.method_39(10);
         method_6(var0, var4);
      } else {
         var4.method_39(0);
      }

      method_17(12, var0, var4);
      if (var2 == null) {
         InputStream var11 = null;
         File var6;
         if ((var6 = new File(class_19.method_88("77~|{ykue6{z:"))).exists()) {
            var11 = new FileInputStream(var6);
         } else {
            URL var7;
            if ((var7 = GmDecompiler.class.getClassLoader().getResource(class_19.method_88("zz{\u007fosm0\u007f|:"))) != null) {
               var11 = var7.openStream();
            }
         }

         if (var11 != null) {
            var2 = class_18.method_72(var11);
         } else {
            var2 = new byte[0];
            System.out.println(class_19.method_88("}vxz0{|`<spavq74}zr3ly#zipk4|z+yU{Bu\\yJ4]q[4Y{\u001b}GzI4Tz\u0003yM~J4\\}N4r|{q0crxu1"));
         }
      }

      var4.method_29(var2);
      method_17(16, var0, var4);
      var4.method_39(0);
      var4.method_39(0);
      var4.method_33(20.6);
      var4.method_39(0);
      int var12 = var0.method_44();
      var4.method_39(var12);

      int var13;
      for (int var15 = var13 = 0; var15 < var12; var15 = ++var13) {
         method_6(var0, var4);
         method_6(var0, var4);
      }

      if (var1 != null) {
         String[] var10;
         int var9 = (var10 = var1[2].split(class_19.method_88("H{"))).length;

         int var8;
         for (int var16 = var8 = 0; var16 < var9; var16 = ++var8) {
            String var14 = var10[var8];
            var4.method_39(Integer.parseInt(var14));
         }

         var4.method_41(var1[0]);
         var4.method_41(var1[4]);
         var4.method_41(var1[3]);
         var4.method_41(var1[1]);
      } else {
         var4.method_30(8);
      }

      var4.method_35();
      return var3.toByteArray();
   }

   // $VF: renamed from: a (h, j, int, int, java.lang.String, int) void
   static void method_22(class_11 var0, class_10 var1, int var2, int var3, String var4, int var5) throws IOException, DataFormatException {
      byte[] var6 = new byte[var0.method_44()];
      var0.read(var6);
      var6 = class_18.method_77(var6, 0, var6.length);
      BufferedImage var7;
      Graphics var8;
      (var8 = (var7 = new BufferedImage(var2, var3, 5)).getGraphics()).setColor(new Color(GmDecompiler.field_24));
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
      ImageIO.write(var7, class_19.method_88("tz%"), var14);
      var6 = class_18.method_83(var6 = var14.toByteArray(), 0, var6.length);
      var1.method_29(var6);
   }

   // $VF: renamed from: a (java.io.InputStream, java.io.OutputStream, boolean) void
   static void method_23(InputStream var0, OutputStream var1, boolean var2) throws IOException, DataFormatException {
      GmDecompiler.field_36.method_70(-1, class_19.method_88("\\z\u007faxu~|n}p2"));
      int[][] var3 = new int[][]{{0, 700000, 800000, 1420000, 1600000}, {-1, 457832, 486668, 1296488, 1393932}};
      class_11 var4 = var0 instanceof class_11 ? (class_11)var0 : new class_11(var0);
      var4.mark(Integer.MAX_VALUE);
      boolean var5 = false;
      int var6 = -1;
      int var7 = -1;

      int var8;
      for (int var10000 = var8 = 0; var10000 < var3[0].length; var10000 = ++var8) {
         int var9 = var3[0][var8] - (var8 == 0 ? 0 : var3[0][var8 - 1] + 8);
         var4.skip(var9);
         int var10 = var4.method_44();
         int var11 = var4.method_44();
         if (var10 == 1234321 && var11 == 600) {
            var5 = true;
            var6 = var3[0][var8];
            var7 = var3[1][var8];
            break;
         }
      }

      if (!var5) {
         throw new IOException(class_19.method_88("[{b5p4`p~{y{pg\u007fq%Sk#!qz0"));
      }

      byte[] var25 = (byte[])null;
      if (var2) {
         System.out.println(class_19.method_88("fevulna!}ho!jacd1iqn;"));
         var4.reset();
         var4.skip(var7);
         var25 = new byte[4264];
         System.arraycopy(field_2, 0, var25, 0, field_2.length);
         var4.read(var25, field_2.length, var25.length - field_2.length);
         var4.reset();
         var4.skip(var6 + 8);
      }

      GmDecompiler.field_36.method_70(-1, class_19.method_88("C\u007fqtcduo``-Oddesrb&"));
      int var26 = var4.method_44();
      boolean var27 = var4.method_49();
      boolean var28 = var4.method_49();
      String var12 = var4.method_54();
      String var13 = class_18.method_73(GmDecompiler.method_65()).getAbsolutePath() + File.separator;
      ArrayList var14 = new ArrayList();

      for (String var35 = var12; !var35.equals(class_19.method_88("CUSU\f")); var35 = var12 = var4.method_54()) {
         if (!var12.equals(class_19.method_88("Y/ZE!2~q9"))) {
            byte[] var15 = new byte[var4.method_44()];
            var4.read(var15);
            var15 = class_18.method_77(var15, 0, var15.length);
            var14.add(var13 + var12);
            System.out.println(class_19.method_88("Cg~`y{t4z|sq\"u") + var12);
            class_18.method_78(new File(var13 + var12), var15);
         } else {
            System.out.println(class_19.method_88("G~~d`|}s<Q,P@-5ph9"));
            var4.skip(var4.method_44());
         }
      }

      String var30;
      var30 = (var30 = GmDecompiler.method_65().getAbsolutePath()).substring(0, Math.max(0, var30.lastIndexOf(class_19.method_88(";qn0"))));
      if (new File(var30 + class_19.method_88(";s{'")).exists()) {
         System.out.println(class_19.method_88("Efscx{gf=ssg9rsy`4dphze5xgk1"));
         var4 = new class_11(new FileInputStream(new File(var30 + class_19.method_88(";s{'"))));
      } else {
         System.out.println(class_19.method_88("qquz|d`pngw{~4{{a4bpbf{ey}`2"));
         int var16;
         byte[] var17 = new byte[var16 = var4.method_44()];
         var4.read(var17);
         GmDecompiler.field_36.method_70(-1, class_19.method_88("Ppt{}eaqofvz\u007f5_up4"));
         var17 = class_18.method_77(var17, 0, var16);
         ByteArrayInputStream var18 = new ByteArrayInputStream(var17);
         class_11 var19 = new class_11(var18);
         ByteArrayOutputStream var20 = new ByteArrayOutputStream();
         class_10 var21 = new class_10(var20);
         class_18.method_74(var19, var21, -4, true, false);
         var21.method_35();
         byte[] var22 = var20.toByteArray();
         var4 = new class_11(new ByteArrayInputStream(var22));
      }

      class_10 var32 = new class_10(var1);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("Secelna!Nagd-Skuei|f&"));
      method_13(var4, var32, var26, var27, var28, var14, var25);
      String[][] var34 = new String[9][];
      GmDecompiler.field_36.method_70(-1, class_19.method_88("Fpvpy{t4Ozjz|&"));
      var34[0] = method_8(var4, var32);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("H~x~wuz:Akcsb~&"));
      var34[1] = method_12(var4, var32);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("Tbdbkif&Lfnmmufsxc&"));
      var34[2] = method_4(var4, var32);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("K}{}tvy9Ayfq&"));
      var34[3] = method_3(var4, var32);
      var34[4] = method_0(var4, var32);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("H~x~wuz:Axcsfo&"));

      try {
         Thread.sleep(2000L);
      } catch (InterruptedException var23) {
      }

      GmDecompiler.field_36.method_70(-1, class_19.method_88("K}{}tvy9Ww|m&"));
      var34[5] = method_2(var4, var32);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("Wagahje%Ymc`emd`&"));
      var34[6] = method_14(var4, var32);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("H~x~wuz:]y{\u007fuo&"));
      var34[7] = method_1(var4, var32);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("K}{}tvy9Cw}t&"));
      var34[8] = method_10(var4, var32);
      GmDecompiler.field_36.method_70(-1, class_19.method_88("R|yu||`}r2"));
      method_11(var4, var32);
      method_19(var4, var32, var34, false);
   }

   // $VF: renamed from: a (j, int, java.lang.String, java.lang.String[]) void
   static void method_24(class_10 var0, int var1, String var2, String[] var3) throws IOException {
      method_18(var0, 1, var1, var2, var3);
   }

   // $VF: renamed from: a (h, j, java.lang.String[]) void
   private static void method_25(class_11 var0, class_10 var1, String[] var2) throws IOException, DataFormatException {
      System.out.println(class_19.method_88("GQT@XXV\\SS\u001eF\\WU[A\u0014ATLQ\u0002\\CRA\u0015KXEV>"));
      method_17(8, var0, var1);
      method_17(4, var0, var1);
      int var3 = var0.method_44();
      var1.method_39(var3);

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

      var1.method_39(700);
      var1.method_39(var2.length);
      String[] var7 = var2;
      int var6 = var2.length;

      int var5;
      for (int var13 = var5 = 0; var13 < var6; var13 = ++var5) {
         String var8 = var7[var5];
         var1.method_41(var8);
      }

      method_17(12, var0, var1);
      method_6(var0, var1);
      method_17(32, var0, var1);
      byte[] var9 = new byte[var0.method_44()];
      var0.read(var9);
      byte[] var10 = class_18.method_77(var9, 0, var9.length);
      var1.method_29(var10);
      method_17(4, var0, var1);
      var5 = var0.method_44();

      for (int var14 = var6 = 0; var14 < var5; var14 = ++var6) {
         var0.skip(var0.method_44());
      }

      var1.method_39(0);
   }

   // $VF: renamed from: a (java.io.InputStream, java.io.OutputStream) void
   static void method_26(InputStream var0, OutputStream var1) throws IOException {
      GmDecompiler.field_36.method_70(-1, class_19.method_88("Pptfieg}r2"));
      class_11 var2;
      (var2 = new class_11(var0)).skip(1500000L);
      if (var2.method_44() != 1230500) {
         throw new IOException(class_19.method_88("Wwn9|8yt$8wa0"));
      }

      var2.method_47(class_18.method_75(var2.method_44())[1], false);
      var2.skip(4L);
      var2.skip(var2.method_44());

      try {
         while (true) {
            var1.write(var2.read());
         }
      } catch (IOException var4) {
      }
   }
}
