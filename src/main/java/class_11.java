import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import javax.imageio.ImageIO;

// $VF: renamed from: h
public class class_11 extends InputStream {
   // $VF: renamed from: B java.io.BufferedInputStream
   protected BufferedInputStream field_14;
   // $VF: renamed from: b int
   protected int field_15;
   // $VF: renamed from: A boolean
   protected boolean field_16;
   // $VF: renamed from: a int[]
   protected int[] field_17 = null;

   // $VF: renamed from: f () java.awt.image.BufferedImage
   public BufferedImage method_42() throws IOException, DataFormatException {
      int var1 = this.method_44();
      return ImageIO.read(new ByteArrayInputStream(this.method_48(var1)));
   }

   // $VF: renamed from: a (int, boolean) void
   public void method_43(int var1, boolean var2) {
      this.field_16 = var2;
      if (var1 >= 0) {
         this.field_17 = class_18.method_84(var1)[1];
      } else {
         this.field_17 = null;
      }
   }

   // $VF: renamed from: E () int
   public int method_44() throws IOException {
      int var1 = this.read();
      int var2 = this.read();
      int var3 = this.read();
      int var4 = this.read();
      return var1 | var2 << 8 | var3 << 16 | var4 << 24;
   }

   public class_11(InputStream var1) {
      this.field_16 = false;
      this.field_15 = 0;
      this.field_14 = var1 instanceof BufferedInputStream ? (BufferedInputStream)var1 : new BufferedInputStream(var1);
   }

   // $VF: renamed from: a (int, int) boolean
   public static boolean method_45(int var0, int var1) {
      return (var0 & var1) == var1;
   }

   @Override
   public synchronized void mark(int var1) {
      this.field_14.mark(var1);
   }

   // $VF: renamed from: e () java.io.InputStream
   public InputStream method_46() {
      return this.field_14;
   }

   // $VF: renamed from: a (int[], boolean) void
   public void method_47(int[] var1, boolean var2) {
      this.field_17 = var1;
      this.field_16 = var2;
   }

   // $VF: renamed from: a (int) byte[]
   public byte[] method_48(int var1) throws IOException, DataFormatException {
      Inflater var2 = new Inflater();
      byte[] var3 = new byte[var1];
      this.read(var3, 0, var1);
      var2.setInput(var3);
      byte[] var4 = new byte[10485760];
      ByteArrayOutputStream var5 = new ByteArrayOutputStream(var1);

      for (Inflater var10000 = var2; !var10000.finished(); var10000 = var2) {
         int var6;
         if ((var6 = var2.inflate(var4)) == 0) {
            throw new IOException(class_19.method_88("{qsqb4\u007fz|f>|wdo!"));
         }

         var5.write(var4, 0, var6);
      }

      var2.end();
      return var5.toByteArray();
   }

   // $VF: renamed from: D () boolean
   public boolean method_49() throws IOException {
      return this.method_44() != 0;
   }

   // $VF: renamed from: d () int
   public int method_50() throws IOException {
      int var1 = this.read();
      int var2 = this.read();
      int var3 = this.read();
      return var1 | var2 << 8 | var3 << 16;
   }

   @Override
   public synchronized void reset() throws IOException {
      this.field_14.reset();
   }

   @Override
   public long skip(long var1) throws IOException {
      long var3;
      long var10000 = var3 = this.field_14.skip(var1);

      while (var10000 < var1) {
         var10000 = var3 += this.field_14.skip(var1 - var3);
      }

      this.field_15 += (int)var1;
      return var3;
   }

   @Override
   public boolean markSupported() {
      return true;
   }

   // $VF: renamed from: C () java.io.BufferedInputStream
   public BufferedInputStream method_51() {
      return this.field_14;
   }

   @Override
   public int read(byte[] var1) throws IOException {
      return this.read(var1, 0, var1.length);
   }

   // $VF: renamed from: c () int
   public int method_52() throws IOException {
      int var1 = this.read();
      int var2 = this.read();
      return var1 | var2 << 8;
   }

   @Override
   public int read() throws IOException {
      int var1;
      if ((var1 = this.field_14.read()) == -1) {
         throw new IOException(class_19.method_88("A{rl`pp`yq?qvq;{b5a}l0"));
      }

      if (this.field_17 != null) {
         var1 = this.field_17[var1] - (this.field_16 ? this.field_15 : 0) & 0xFF;
      }

      this.field_15++;
      return var1;
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      int var4;
      if ((var4 = this.field_14.read(var1, var2, var3)) != var3) {
         throw new IOException(class_19.method_88("A{rl`pp`yq?qvq;{b5a}l0"));
      }

      int var5;
      if (this.field_17 != null) {
         for (int var10000 = var5 = 0; var10000 < var4; var10000 = ++var5) {
            int var6 = var1[var2 + var5] & 255;
            int var7 = this.field_17[var6] - (this.field_16 ? this.field_15 - var5 : 0) & 0xFF;
            var1[var2 + var5] = (byte)var7;
         }
      }

      this.field_15 += var4;
      return var4;
   }

   // $VF: renamed from: B () java.lang.String
   public String method_53() throws IOException {
      byte[] var1 = new byte[this.read()];
      if (this.read(var1) < var1.length) {
         throw new IOException(class_19.method_88("A{rl`pp`yq?qvq;{b5a}l0"));
      } else {
         return new String(var1);
      }
   }

   @Override
   public void close() throws IOException {
      this.field_14.close();
   }

   public class_11(File var1) throws FileNotFoundException {
      this.field_16 = false;
      this.field_15 = 0;
      this.field_14 = new BufferedInputStream(new FileInputStream(var1));
   }

   public class_11(String var1) throws FileNotFoundException {
      this.field_16 = false;
      this.field_15 = 0;
      this.field_14 = new BufferedInputStream(new FileInputStream(var1));
   }

   // $VF: renamed from: b () java.lang.String
   public String method_54() throws IOException {
      byte[] var2 = new byte[this.method_44()];
      long var3 = this.read(var2);
      if (var3 < var2.length) {
         throw new IOException(class_19.method_88("A{rl`pp`yq?qvq;{b5a}l0"));
      } else {
         return new String(var2);
      }
   }

   // $VF: renamed from: A () double
   public double method_55() throws IOException {
      int var1 = this.read();
      int var2 = this.read();
      int var3 = this.read();
      int var4 = this.read();
      int var5 = this.read();
      int var6 = this.read();
      int var7 = this.read();
      int var8 = this.read();
      return Double.longBitsToDouble(
         var1 | (long)var2 << 8 | (long)var3 << 16 | (long)var4 << 24 | (long)var5 << 32 | (long)var6 << 40 | (long)var7 << 48 | (long)var8 << 56
      );
   }

   // $VF: renamed from: a () int
   public int method_56() {
      return this.field_15;
   }
}
