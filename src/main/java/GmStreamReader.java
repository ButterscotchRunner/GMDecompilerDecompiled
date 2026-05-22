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
      int length = this.readInt();
      return ImageIO.read(new ByteArrayInputStream(this.readDeflated(length)));
   }

   // $VF: renamed from: a (int, boolean) void
   public void setDecryptionVersion(int version, boolean useOffset) {
      this.useOffset = useOffset;
      if (version >= 0) {
         this.decryptionTable = GmFileUtils.buildPermutationTableGm7(version)[1];
      } else {
         this.decryptionTable = null;
      }
   }

   // $VF: renamed from: E () int
   public int readInt() throws IOException {
      int b0 = this.read();
      int b1 = this.read();
      int b2 = this.read();
      int b3 = this.read();
      return b0 | b1 << 8 | b2 << 16 | b3 << 24;
   }

   public GmStreamReader(InputStream in) {
      this.useOffset = false;
      this.position = 0;
      this.bufferedStream = in instanceof BufferedInputStream ? (BufferedInputStream)in : new BufferedInputStream(in);
   }

   // $VF: renamed from: a (int, int) boolean
   public static boolean hasFlag(int value, int flag) {
      return (value & flag) == flag;
   }

   @Override
   public synchronized void mark(int readLimit) {
      this.bufferedStream.mark(readLimit);
   }

   // $VF: renamed from: e () java.io.InputStream
   public InputStream getInputStream() {
      return this.bufferedStream;
   }

   // $VF: renamed from: a (int[], boolean) void
   public void setDecryptionTable(int[] table, boolean useOffset) {
      this.decryptionTable = table;
      this.useOffset = useOffset;
   }

   // $VF: renamed from: a (int) byte[]
   public byte[] readDeflated(int length) throws IOException, DataFormatException {
      Inflater inflater = new Inflater();
      byte[] input = new byte[length];
      this.read(input, 0, length);
      inflater.setInput(input);
      byte[] buffer = new byte[10485760];
      ByteArrayOutputStream out = new ByteArrayOutputStream(length);

      while (!inflater.finished()) {
         int written = inflater.inflate(buffer);
         if (written == 0) {
            throw new IOException("needs moar input");
         }
         out.write(buffer, 0, written);
      }

      inflater.end();
      return out.toByteArray();
   }

   // $VF: renamed from: D () boolean
   public boolean readBool() throws IOException {
      return this.readInt() != 0;
   }

   // $VF: renamed from: d () int
   public int read3ByteInt() throws IOException {
      int b0 = this.read();
      int b1 = this.read();
      int b2 = this.read();
      return b0 | b1 << 8 | b2 << 16;
   }

   @Override
   public synchronized void reset() throws IOException {
      this.bufferedStream.reset();
   }

   @Override
   public long skip(long count) throws IOException {
      long skipped = this.bufferedStream.skip(count);

      while (skipped < count) {
         skipped += this.bufferedStream.skip(count - skipped);
      }

      this.position += (int)count;
      return skipped;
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
   public int read(byte[] buffer) throws IOException {
      return this.read(buffer, 0, buffer.length);
   }

   // $VF: renamed from: c () int
   public int readShort() throws IOException {
      int b0 = this.read();
      int b1 = this.read();
      return b0 | b1 << 8;
   }

   @Override
   public int read() throws IOException {
      int b = this.bufferedStream.read();
      if (b == -1) {
         throw new IOException("Unexpected end of file");
      }

      if (this.decryptionTable != null) {
         b = this.decryptionTable[b] - (this.useOffset ? this.position : 0) & 0xFF;
      }

      this.position++;
      return b;
   }

   @Override
   public int read(byte[] buffer, int offset, int length) throws IOException {
      int actuallyRead = this.bufferedStream.read(buffer, offset, length);
      if (actuallyRead != length) {
         throw new IOException("Unexpected end of file");
      }

      if (this.decryptionTable != null) {
         for (int i = 0; i < actuallyRead; i++) {
            int b = buffer[offset + i] & 255;
            int decrypted = this.decryptionTable[b] - (this.useOffset ? this.position - i : 0) & 0xFF;
            buffer[offset + i] = (byte)decrypted;
         }
      }

      this.position += actuallyRead;
      return actuallyRead;
   }

   // $VF: renamed from: B () java.lang.String
   public String readByteString() throws IOException {
      byte[] bytes = new byte[this.read()];
      if (this.read(bytes) < bytes.length) {
         throw new IOException("Unexpected end of file");
      } else {
         return new String(bytes);
      }
   }

   @Override
   public void close() throws IOException {
      this.bufferedStream.close();
   }

   public GmStreamReader(File file) throws FileNotFoundException {
      this.useOffset = false;
      this.position = 0;
      this.bufferedStream = new BufferedInputStream(new FileInputStream(file));
   }

   public GmStreamReader(String path) throws FileNotFoundException {
      this.useOffset = false;
      this.position = 0;
      this.bufferedStream = new BufferedInputStream(new FileInputStream(path));
   }

   // $VF: renamed from: b () java.lang.String
   public String readString() throws IOException {
      byte[] bytes = new byte[this.readInt()];
      long actuallyRead = this.read(bytes);
      if (actuallyRead < bytes.length) {
         throw new IOException("Unexpected end of file");
      } else {
         return new String(bytes);
      }
   }

   // $VF: renamed from: A () double
   public double readDouble() throws IOException {
      int b0 = this.read();
      int b1 = this.read();
      int b2 = this.read();
      int b3 = this.read();
      int b4 = this.read();
      int b5 = this.read();
      int b6 = this.read();
      int b7 = this.read();
      return Double.longBitsToDouble(
         b0 | (long)b1 << 8 | (long)b2 << 16 | (long)b3 << 24 | (long)b4 << 32 | (long)b5 << 40 | (long)b6 << 48 | (long)b7 << 56
      );
   }

   // $VF: renamed from: a () int
   public int getPosition() {
      return this.position;
   }
}
