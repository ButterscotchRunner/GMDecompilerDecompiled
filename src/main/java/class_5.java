import java.io.File;

// $VF: renamed from: o
class class_5 {
   // $VF: renamed from: c double
   double field_4;
   // $VF: renamed from: B java.io.File
   File field_5;
   // $VF: renamed from: b java.lang.String
   String field_6;
   // $VF: renamed from: A java.lang.String
   String field_7;
   // $VF: renamed from: a java.lang.String
   String field_8;

   // $VF: renamed from: a () java.lang.String
   public String method_27() {
      return this.field_6;
   }

   public class_5(File var1) {
      this.field_5 = var1;
      String var2 = var1.getAbsolutePath();
      this.field_8 = var2.substring(var2.lastIndexOf(File.separatorChar) + 1, var2.lastIndexOf(46));
      this.field_4 = this.field_5.length() / 1048576.0;
      this.field_6 = var2.substring(var2.lastIndexOf(46) + 1);
      if (this.field_6.equals(class_19.method_88("q!d"))) {
         this.field_7 = "GM6";
      } else {
         this.field_7 = "GM7";
      }
   }

   @Override
   public String toString() {
      return this.field_8 + class_19.method_88("4}") + String.format(class_19.method_88("0:$3"), this.field_4) + class_19.method_88("2^S;6>u") + this.field_7;
   }
}
