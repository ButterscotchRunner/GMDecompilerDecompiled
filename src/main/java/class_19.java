// $VF: renamed from: a
public class class_19 {
   // $VF: renamed from: a (java.lang.String) java.lang.String
   public static String method_88(String var0) {
      char[] var10003 = new char[var0.length()];
      int var3;
      int var10002 = var3 = var10003.length - 1;
      char[] var1 = var10003;
      char var2 = 'U';

      while (var10002 >= 0) {
         char var10004 = (char)(var0.charAt(var3) ^ var2);
         var2 = (char)((char)(var3 ^ var2) & 63);
         var1[var3] = var10004;
         if (--var3 < 0) {
            break;
         }

         var10004 = (char)(var0.charAt(var3) ^ var2);
         var2 = (char)((char)(var3 ^ var2) & 63);
         var1[var3] = var10004;
         var10002 = --var3;
      }

      return new String(var1);
   }
}
