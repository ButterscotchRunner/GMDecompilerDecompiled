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

   public BinaryWriter(String path) throws FileNotFoundException {
      this.out = new BufferedOutputStream(new FileOutputStream(path));
   }

   public BinaryWriter(OutputStream out) {
      this.out = out;
   }

   public BinaryWriter(File file) throws FileNotFoundException {
      this.out = new BufferedOutputStream(new FileOutputStream(file));
   }

   // $VF: renamed from: a (boolean) void
   public void writeBool(boolean value) throws IOException {
      this.writeInt(value ? 1 : 0);
   }

   // $VF: renamed from: A (byte[]) void
   public void writeBytes(byte[] data) throws IOException {
      this.writeBytesRange(data, 0, data.length);
   }

   // $VF: renamed from: B (int) void
   public void writePadding(int count) throws IOException {
      for (int i = 0; i < count; i++) {
         this.writeInt(0);
      }
   }

   // $VF: renamed from: b (int) void
   public void writeByte(int value) throws IOException {
      this.out.write(value);
   }

   // $VF: renamed from: a (byte[]) void
   public void writeDeflated(byte[] data) throws IOException {
      Deflater deflater = new Deflater();
      deflater.setInput(data);
      deflater.finish();
      byte[] buffer = new byte[100];
      ByteArrayOutputStream compressed = new ByteArrayOutputStream();

      while (!deflater.finished()) {
         int written = deflater.deflate(buffer);
         compressed.write(buffer, 0, written);
      }

      this.writeInt(compressed.size());
      this.out.write(compressed.toByteArray());
   }

   // $VF: renamed from: a (double) void
   public void writeDouble(double value) throws IOException {
      long bits = Double.doubleToLongBits(value);
      this.out.write((int)(bits & 255L));
      this.out.write((int)(bits >> 8 & 255L));
      this.out.write((int)(bits >> 16 & 255L));
      this.out.write((int)(bits >> 24 & 255L));
      this.out.write((int)(bits >> 32 & 255L));
      this.out.write((int)(bits >> 40 & 255L));
      this.out.write((int)(bits >> 48 & 255L));
      this.out.write((int)(bits >> 56 & 255L));
   }

   // $VF: renamed from: a (java.awt.Image) void
   public void writeImage(Image image) throws IOException {
      ByteArrayOutputStream bmpBytes = new ByteArrayOutputStream();
      ImageIO.write((RenderedImage)image, "bmp", bmpBytes);
      this.writeDeflated(bmpBytes.toByteArray());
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
   public void writeShort(int value) throws IOException {
      short s = (short)value;
      this.writeByte(s & 255);
      this.writeByte(s >> 8 & 0xFF);
   }

   // $VF: renamed from: A (java.lang.String) void
   public void writeByteString(String s) throws IOException {
      this.writeByte(Math.min(s.length(), 255));
      this.out.write(s.getBytes("ascii"), 0, Math.min(s.length(), 255));
   }

   // $VF: renamed from: a (int) void
   public void writeInt(int value) throws IOException {
      this.out.write(value & 0xFF);
      this.out.write(value >> 8 & 0xFF);
      this.out.write(value >> 16 & 0xFF);
      this.out.write(value >> 24 & 0xFF);
   }

   // $VF: renamed from: a (byte[], int, int) void
   public void writeBytesRange(byte[] data, int offset, int length) throws IOException {
      this.writeInt(length);
      this.out.write(data, offset, length);
   }

   // $VF: renamed from: a (java.lang.String) void
   public void writeString(String s) throws IOException {
      this.writeInt(s.length());
      this.out.write(s.getBytes("ascii"));
   }
}
