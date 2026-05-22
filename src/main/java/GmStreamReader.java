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
public class GmStreamReader extends InputStream {
   // $VF: renamed from: B java.io.BufferedInputStream
   protected BufferedInputStream bufferedStream;
   // $VF: renamed from: b int
   protected int position;
   // $VF: renamed from: A boolean
   protected boolean useOffset;
   // $VF: renamed from: a int[]
   protected int[] decryptionTable = null;

   // $VF: renamed from: f () java.awt.image.BufferedImage
   public BufferedImage readImage() throws IOException, DataFormatException {
      int var1 = this.readInt();
      return ImageIO.read(new ByteArrayInputStream(this.readDeflated(var1)));
   }

   // $VF: renamed from: a (int, boolean) void
   public void setDecryptionVersion(int var1, boolean var2) {
      this.useOffset = var2;
      if (var1 >= 0) {
         this.decryptionTable = GmFileUtils.buildPermutationTableGm7(var1)[1];
      } else {
         this.decryptionTable = null;
      }
   }

   // $VF: renamed from: E () int
   public int readInt() throws IOException {
      int var1 = this.read();
      int var2 = this.read();
      int var3 = this.read();
      int var4 = this.read();
      return var1 | var2 << 8 | var3 << 16 | var4 << 24;
   }

   public GmStreamReader(InputStream var1) {
      this.useOffset = false;
      this.position = 0;
      this.bufferedStream = var1 instanceof BufferedInputStream ? (BufferedInputStream)var1 : new BufferedInputStream(var1);
   }

   // $VF: renamed from: a (int, int) boolean
   public static boolean hasFlag(int var0, int var1) {
      return (var0 & var1) == var1;
   }

   @Override
   public synchronized void mark(int var1) {
      this.bufferedStream.mark(var1);
   }

   // $VF: renamed from: e () java.io.InputStream
   public InputStream getInputStream() {
      return this.bufferedStream;
   }

   // $VF: renamed from: a (int[], boolean) void
   public void setDecryptionTable(int[] var1, boolean var2) {
      this.decryptionTable = var1;
      this.useOffset = var2;
   }

   // $VF: renamed from: a (int) byte[]
   public byte[] readDeflated(int var1) throws IOException, DataFormatException {
      Inflater var2 = new Inflater();
      byte[] var3 = new byte[var1];
      this.read(var3, 0, var1);
      var2.setInput(var3);
      byte[] var4 = new byte[10485760];
      ByteArrayOutputStream var5 = new ByteArrayOutputStream(var1);

      for (Inflater var10000 = var2; !var10000.finished(); var10000 = var2) {
         int var6;
         if ((var6 = var2.inflate(var4)) == 0) {
            throw new IOException("needs moar input");
         }

         var5.write(var4, 0, var6);
      }

      var2.end();
      return var5.toByteArray();
   }

   // $VF: renamed from: D () boolean
   public boolean readBool() throws IOException {
      return this.readInt() != 0;
   }

   // $VF: renamed from: d () int
   public int read3ByteInt() throws IOException {
      int var1 = this.read();
      int var2 = this.read();
      int var3 = this.read();
      return var1 | var2 << 8 | var3 << 16;
   }

   @Override
   public synchronized void reset() throws IOException {
      this.bufferedStream.reset();
   }

   @Override
   public long skip(long var1) throws IOException {
      long var3;
      long var10000 = var3 = this.bufferedStream.skip(var1);

      while (var10000 < var1) {
         var10000 = var3 += this.bufferedStream.skip(var1 - var3);
      }

      this.position += (int)var1;
      return var3;
   }

   @Override
   public boolean markSupported() {
      return true;
   }

   // $VF: renamed from: C () java.io.BufferedInputStream
   public BufferedInputStream getBufferedInputStream() {
      return this.bufferedStream;
   }

   @Override
   public int read(byte[] var1) throws IOException {
      return this.read(var1, 0, var1.length);
   }

   // $VF: renamed from: c () int
   public int readShort() throws IOException {
      int var1 = this.read();
      int var2 = this.read();
      return var1 | var2 << 8;
   }

   @Override
   public int read() throws IOException {
      int var1;
      if ((var1 = this.bufferedStream.read()) == -1) {
         throw new IOException("Unexpected end of file");
      }

      if (this.decryptionTable != null) {
         var1 = this.decryptionTable[var1] - (this.useOffset ? this.position : 0) & 0xFF;
      }

      this.position++;
      return var1;
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      int var4;
      if ((var4 = this.bufferedStream.read(var1, var2, var3)) != var3) {
         throw new IOException("Unexpected end of file");
      }

      int var5;
      if (this.decryptionTable != null) {
         for (int var10000 = var5 = 0; var10000 < var4; var10000 = ++var5) {
            int var6 = var1[var2 + var5] & 255;
            int var7 = this.decryptionTable[var6] - (this.useOffset ? this.position - var5 : 0) & 0xFF;
            var1[var2 + var5] = (byte)var7;
         }
      }

      this.position += var4;
      return var4;
   }

   // $VF: renamed from: B () java.lang.String
   public String readByteString() throws IOException {
      byte[] var1 = new byte[this.read()];
      if (this.read(var1) < var1.length) {
         throw new IOException("Unexpected end of file");
      } else {
         return new String(var1);
      }
   }

   @Override
   public void close() throws IOException {
      this.bufferedStream.close();
   }

   public GmStreamReader(File var1) throws FileNotFoundException {
      this.useOffset = false;
      this.position = 0;
      this.bufferedStream = new BufferedInputStream(new FileInputStream(var1));
   }

   public GmStreamReader(String var1) throws FileNotFoundException {
      this.useOffset = false;
      this.position = 0;
      this.bufferedStream = new BufferedInputStream(new FileInputStream(var1));
   }

   // $VF: renamed from: b () java.lang.String
   public String readString() throws IOException {
      byte[] var2 = new byte[this.readInt()];
      long var3 = this.read(var2);
      if (var3 < var2.length) {
         throw new IOException("Unexpected end of file");
      } else {
         return new String(var2);
      }
   }

   // $VF: renamed from: A () double
   public double readDouble() throws IOException {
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
   public int getPosition() {
      return this.position;
   }
}
