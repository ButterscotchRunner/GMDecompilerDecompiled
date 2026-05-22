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
public class BinaryWriter {
   // $VF: renamed from: a java.io.OutputStream
   private OutputStream out;

   public BinaryWriter(String var1) throws FileNotFoundException {
      this.out = new BufferedOutputStream(new FileOutputStream(var1));
   }

   public BinaryWriter(OutputStream var1) {
      this.out = var1;
   }

   public BinaryWriter(File var1) throws FileNotFoundException {
      this.out = new BufferedOutputStream(new FileOutputStream(var1));
   }

   // $VF: renamed from: a (boolean) void
   public void writeBool(boolean var1) throws IOException {
      this.writeInt(var1 ? 1 : 0);
   }

   // $VF: renamed from: A (byte[]) void
   public void writeBytes(byte[] var1) throws IOException {
      this.writeBytesRange(var1, 0, var1.length);
   }

   // $VF: renamed from: B (int) void
   public void writePadding(int var1) throws IOException {
      int var2;
      for (int var10000 = var2 = 0; var10000 < var1; var10000 = ++var2) {
         this.writeInt(0);
      }
   }

   // $VF: renamed from: b (int) void
   public void writeByte(int var1) throws IOException {
      this.out.write(var1);
   }

   // $VF: renamed from: a (byte[]) void
   public void writeDeflated(byte[] var1) throws IOException {
      Deflater var2;
      (var2 = new Deflater()).setInput(var1);
      var2.finish();
      byte[] var3 = new byte[100];
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();

      for (Deflater var10000 = var2; !var10000.finished(); var10000 = var2) {
         int var5 = var2.deflate(var3);
         var4.write(var3, 0, var5);
      }

      this.writeInt(var4.size());
      this.out.write(var4.toByteArray());
   }

   // $VF: renamed from: a (double) void
   public void writeDouble(double var1) throws IOException {
      long var3 = Double.doubleToLongBits(var1);
      this.out.write((int)(var3 & 255L));
      this.out.write((int)(var3 >> 8 & 255L));
      this.out.write((int)(var3 >> 16 & 255L));
      this.out.write((int)(var3 >> 24 & 255L));
      this.out.write((int)(var3 >> 32 & 255L));
      this.out.write((int)(var3 >> 40 & 255L));
      this.out.write((int)(var3 >> 48 & 255L));
      this.out.write((int)(var3 >> 56 & 255L));
   }

   // $VF: renamed from: a (java.awt.Image) void
   public void writeImage(Image var1) throws IOException {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      ImageIO.write((RenderedImage)var1, "bmp", var2);
      this.writeDeflated(var2.toByteArray());
   }

   // $VF: renamed from: A () void
   public void flush() throws IOException {
      this.out.flush();
   }

   // $VF: renamed from: a () void
   public void close() throws IOException {
      this.out.flush();
      this.out.close();
   }

   // $VF: renamed from: A (int) void
   public void writeShort(int var1) throws IOException {
      short var2 = (short)var1;
      this.writeByte(var2 & 255);
      this.writeByte(var2 >> 8 & 0xFF);
   }

   // $VF: renamed from: A (java.lang.String) void
   public void writeByteString(String var1) throws IOException {
      this.writeByte(Math.min(var1.length(), 255));
      this.out.write(var1.getBytes("ascii"), 0, Math.min(var1.length(), 255));
   }

   // $VF: renamed from: a (int) void
   public void writeInt(int var1) throws IOException {
      this.out.write(var1 & 0xFF);
      this.out.write(var1 >> 8 & 0xFF);
      this.out.write(var1 >> 16 & 0xFF);
      this.out.write(var1 >> 24 & 0xFF);
   }

   // $VF: renamed from: a (byte[], int, int) void
   public void writeBytesRange(byte[] var1, int var2, int var3) throws IOException {
      this.writeInt(var3);
      this.out.write(var1, var2, var3);
   }

   // $VF: renamed from: a (java.lang.String) void
   public void writeString(String var1) throws IOException {
      this.writeInt(var1.length());
      this.out.write(var1.getBytes("ascii"));
   }
}
