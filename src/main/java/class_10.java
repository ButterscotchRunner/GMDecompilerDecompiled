import java.awt.Image;
import java.awt.image.RenderedImage;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.Deflater;
import javax.imageio.ImageIO;

// $VF: renamed from: j
public class class_10 {
   // $VF: renamed from: a java.io.OutputStream
   private OutputStream field_13;

   public class_10(String var1) throws FileNotFoundException {
      this.field_13 = new BufferedOutputStream(new FileOutputStream(var1));
   }

   public class_10(OutputStream var1) {
      this.field_13 = var1;
   }

   public class_10(File var1) throws FileNotFoundException {
      this.field_13 = new BufferedOutputStream(new FileOutputStream(var1));
   }

   // $VF: renamed from: a (boolean) void
   public void method_28(boolean var1) throws IOException {
      this.method_39(var1 ? 1 : 0);
   }

   // $VF: renamed from: A (byte[]) void
   public void method_29(byte[] var1) throws IOException {
      this.method_40(var1, 0, var1.length);
   }

   // $VF: renamed from: B (int) void
   public void method_30(int var1) throws IOException {
      int var2;
      for (int var10000 = var2 = 0; var10000 < var1; var10000 = ++var2) {
         this.method_39(0);
      }
   }

   // $VF: renamed from: b (int) void
   public void method_31(int var1) throws IOException {
      this.field_13.write(var1);
   }

   // $VF: renamed from: a (byte[]) void
   public void method_32(byte[] var1) throws IOException {
      Deflater var2;
      (var2 = new Deflater()).setInput(var1);
      var2.finish();
      byte[] var3 = new byte[100];
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();

      for (Deflater var10000 = var2; !var10000.finished(); var10000 = var2) {
         int var5 = var2.deflate(var3);
         var4.write(var3, 0, var5);
      }

      this.method_39(var4.size());
      this.field_13.write(var4.toByteArray());
   }

   // $VF: renamed from: a (double) void
   public void method_33(double var1) throws IOException {
      long var3 = Double.doubleToLongBits(var1);
      this.field_13.write((int)(var3 & 255L));
      this.field_13.write((int)(var3 >> 8 & 255L));
      this.field_13.write((int)(var3 >> 16 & 255L));
      this.field_13.write((int)(var3 >> 24 & 255L));
      this.field_13.write((int)(var3 >> 32 & 255L));
      this.field_13.write((int)(var3 >> 40 & 255L));
      this.field_13.write((int)(var3 >> 48 & 255L));
      this.field_13.write((int)(var3 >> 56 & 255L));
   }

   // $VF: renamed from: a (java.awt.Image) void
   public void method_34(Image var1) throws IOException {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      ImageIO.write((RenderedImage)var1, class_19.method_88("tz%"), var2);
      this.method_32(var2.toByteArray());
   }

   // $VF: renamed from: A () void
   public void method_35() throws IOException {
      this.field_13.flush();
   }

   // $VF: renamed from: a () void
   public void method_36() throws IOException {
      this.field_13.flush();
      this.field_13.close();
   }

   // $VF: renamed from: A (int) void
   public void method_37(int var1) throws IOException {
      short var2 = (short)var1;
      this.method_31(var2 & 255);
      this.method_31(var2 >> 8 & 0xFF);
   }

   // $VF: renamed from: A (java.lang.String) void
   public void method_38(String var1) throws IOException {
      this.method_31(Math.min(var1.length(), 255));
      this.field_13.write(var1.getBytes(class_19.method_88("pcqx<")), 0, Math.min(var1.length(), 255));
   }

   // $VF: renamed from: a (int) void
   public void method_39(int var1) throws IOException {
      this.field_13.write(var1 & 0xFF);
      this.field_13.write(var1 >> 8 & 0xFF);
      this.field_13.write(var1 >> 16 & 0xFF);
      this.field_13.write(var1 >> 24 & 0xFF);
   }

   // $VF: renamed from: a (byte[], int, int) void
   public void method_40(byte[] var1, int var2, int var3) throws IOException {
      this.method_39(var3);
      this.field_13.write(var1, var2, var3);
   }

   // $VF: renamed from: a (java.lang.String) void
   public void method_41(String var1) throws IOException {
      this.method_39(var1.length());
      this.field_13.write(var1.getBytes(class_19.method_88("pcqx<")));
   }
}
