import java.io.File;

// $VF: renamed from: o
class DetectedGame {
   // $VF: renamed from: c double
   double sizeMb;
   // $VF: renamed from: B java.io.File
   File file;
   // $VF: renamed from: b java.lang.String
   String extension;
   // $VF: renamed from: A java.lang.String
   String gmVersion;
   // $VF: renamed from: a java.lang.String
   String baseName;

   // $VF: renamed from: a () java.lang.String
   public String getExtension() {
      return this.extension;
   }

   public DetectedGame(File file) {
      this.file = file;
      String path = file.getAbsolutePath();
      this.baseName = path.substring(path.lastIndexOf(File.separatorChar) + 1, path.lastIndexOf('.'));
      this.sizeMb = this.file.length() / 1048576.0;
      this.extension = path.substring(path.lastIndexOf('.') + 1);
      if (this.extension.equals("g61")) {
         this.gmVersion = "GM6";
      } else {
         this.gmVersion = "GM7";
      }
   }

   @Override
   public String toString() {
      return this.baseName + " (" + String.format("%.2f", this.sizeMb) + " MB) - " + this.gmVersion;
   }
}
