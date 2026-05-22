import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.prefs.Preferences;
import java.util.zip.DataFormatException;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.GroupLayout.Alignment;
import javax.swing.filechooser.FileSystemView;

public class GmDecompiler {
   // $VF: renamed from: M c
   static class_17 field_18;
   // $VF: renamed from: m javax.swing.JList
   static JList field_19;
   // $VF: renamed from: L c
   static class_17 field_20;
   // $VF: renamed from: l javax.swing.JButton
   static JButton field_21;
   // $VF: renamed from: K java.lang.Thread
   static volatile Thread field_22;
   // $VF: renamed from: k javax.swing.JButton
   static JButton field_23;
   // $VF: renamed from: J int
   static int field_24 = 32832;
   // $VF: renamed from: j javax.swing.JTabbedPane
   static JTabbedPane field_25;
   // $VF: renamed from: I t
   static class_0 field_26;
   // $VF: renamed from: i javax.swing.JComboBox
   static JComboBox field_27;
   // $VF: renamed from: H java.lang.String
   static String field_28 = "2.1";
   // $VF: renamed from: h javax.swing.JButton
   static JButton field_29;
   // $VF: renamed from: G javax.swing.JFrame
   static JFrame field_30;
   // $VF: renamed from: g javax.swing.JButton
   static JButton field_31;
   // $VF: renamed from: F java.io.PrintStream
   static PrintStream field_32;
   // $VF: renamed from: f javax.swing.JComboBox
   static JComboBox field_33;
   // $VF: renamed from: E javax.swing.JButton
   static JButton field_34;
   // $VF: renamed from: e java.lang.String[][]
   static String[][] field_35 = new String[][]{
      {
            class_19.method_88("qz>"),
            class_19.method_88("qr-"),
            class_19.method_88("rv!"),
            class_19.method_88("q!d"),
            class_19.method_88("q e"),
            class_19.method_88("so0")
      },
      {
            class_19.method_88("]V.:Xrq\u007fa;9}{p|"),
            class_19.method_88("RY!5Tlfpsgwzwg:=bq~|"),
            class_19.method_88("RY!5Tlfpsgwzw4^tqu&=euv|"),
            class_19.method_88("NE<'<(Ggr|cgq(Vexq:M||\u007f)9o$8|"),
            class_19.method_88("IB:.Cazzgaq.Rc`w>K|z{/1i!?|"),
            class_19.method_88("AJ%Czbbszfojo'!cnb|")
      }
   };
   // $VF: renamed from: D g
   static class_16 field_36;
   // $VF: renamed from: d t
   static class_0 field_37;
   // $VF: renamed from: C javax.swing.JButton
   static JButton field_38;
   // $VF: renamed from: c n
   static class_6 field_39 = new class_6();
   // $VF: renamed from: B javax.swing.JTextField
   static JTextField field_40;
   // $VF: renamed from: b javax.swing.JButton
   static JButton field_41;
   // $VF: renamed from: A javax.swing.JTextField
   static JTextField field_42;
   // $VF: renamed from: a int[]
   static int[] field_43 = new int[]{-994568332, 600, 700};

   // $VF: renamed from: e () void
   static void method_57() {
      int var0 = field_33.getSelectedIndex();
      if (method_65() == null || !method_65().exists()) {
         method_62(class_19.method_88("S}zp1p}pn4pzm4\u007fmlgr;!Wjzbgk5hzea]qD5^zW{"));
      } else if (var0 == -1) {
         method_62(class_19.method_88("Dyrucp3wtzpg}5z4rtk}d5e}`p#4gg+w\\zXgU5R4Z|Sq\u0018aBdA5JuN`Bx@,"));
      } else if (var0 == 5 && field_27.getSelectedIndex() == -1) {
         method_62(class_19.method_88("yDOH^M\u000eJIGMZ@\bG\tOIV@Y\b[QT\u0004\u0012FG\bUAfGyL-\\fL!MzL%^c[jAuG=E\u007fGdI~E,"));
      } else {
         field_36.method_69();

         try {
            switch (var0) {
               case 0:
                  method_67();
                  break;
               case 1:
                  method_61();
                  break;
               case 2:
                  method_63();
                  break;
               case 3:
                  method_59(method_65(), class_18.method_86(method_65(), class_19.method_88(";s{c")));
                  break;
               case 4:
                  method_58(method_65(), class_18.method_86(method_65(), class_19.method_88(";s{>")));
                  break;
               case 5:
                  method_60();
            }

            SwingUtilities.invokeLater(new Runnable() {
               // $VF: renamed from: run () void
               @Override
               public void run() {
                  GmDecompiler.field_36.dispose();
                  JOptionPane.showMessageDialog(GmDecompiler.field_30, class_19.method_88("Hfak*\u007f{aejv}gk!}kl~ki|\u007f{zc,"));
               }
            });
         } catch (Exception var2) {
            JOptionPane.showMessageDialog(field_30, var2.getMessage(), class_19.method_88("Tb`~'"), 0);
            field_36.dispose();
            var2.printStackTrace();
         }
      }
   }

   // $VF: renamed from: A (java.io.File, java.io.File) void
   static void method_58(File var0, File var1) throws IOException, DataFormatException {
      class_12 var2 = new class_12(var0);
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      class_1.method_16(var2, var3, false, var1);
      var2.close();
      ByteArrayInputStream var4 = new ByteArrayInputStream(var3.toByteArray());
      var3 = new ByteArrayOutputStream();
      class_10 var5;
      (var5 = new class_10(var3)).method_39(1234321);
      var5.method_39(701);
      class_18.method_79(var4, var3, true);
      class_18.method_78(var1, var3.toByteArray());
   }

   // $VF: renamed from: a (java.io.File, java.io.File) void
   static void method_59(File var0, File var1) throws IOException, DataFormatException {
      class_12 var2 = new class_12(var0);
      FileOutputStream var3 = new FileOutputStream(var1);
      class_1.method_23(var2, var3, false);
      var2.close();
      var3.close();
   }

   // $VF: renamed from: D () void
   static void method_60() throws IOException, DataFormatException {
      FileInputStream var0 = new FileInputStream(method_65());
      switch (field_27.getSelectedIndex()) {
         case 0:
            FileOutputStream var6 = new FileOutputStream(class_18.method_86(method_65(), class_19.method_88(";s{1")));
            class_1.method_26(var0, var6);
            var0.close();
            var6.close();
            break;
         case 1:
            FileOutputStream var1 = new FileOutputStream(class_18.method_86(method_65(), class_19.method_88(";s{c")));
            class_1.method_23(var0, var1, true);
            var0.close();
            var1.close();
            break;
         case 2:
            ByteArrayOutputStream var2 = new ByteArrayOutputStream();
            BufferedInputStream var3;
            class_1.method_16(var3 = new BufferedInputStream(var0), var2, true, method_65());
            var3.close();
            ByteArrayInputStream var4 = new ByteArrayInputStream(var2.toByteArray());
            var2 = new ByteArrayOutputStream();
            class_10 var5;
            (var5 = new class_10(var2)).method_39(1234321);
            var5.method_39(701);
            class_18.method_79(var4, var2, true);
            class_18.method_76(method_65(), var2.toByteArray(), class_19.method_88(";s{>"));
            break;
         default:
            throw new IOException(class_19.method_88("A|\u007ff1bwgn}q{9qbp%zia!mga-}ceeqgp[`S1"));
      }
   }

   static {
      UIManager.put(class_19.method_88("ilpty5\u007fu~\u007f\\\u007fbz9"), Boolean.FALSE);

      try {
         UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      field_32 = System.out;
      System.setOut(new PrintStream(new ByteArrayOutputStream()));
      field_18 = new class_17(class_19.method_88("ryrpr{\u007fetx{'"), class_19.method_88("xtd`Dtasy!"));
      class_0 var0 = new class_0(field_35[0], class_19.method_88("Uy{4C`cdsgkq|5\\y$Snxe&"));
      field_18.addChoosableFileFilter(var0);

      int var1;
      for (int var10000 = var1 = 0; var10000 < field_35[0].length; var10000 = ++var1) {
         field_18.addChoosableFileFilter(new class_0(field_35[0][var1], field_35[1][var1]));
      }

      field_18.setFileFilter(var0);
      field_20 = new class_17(class_19.method_88("ryrpr{\u007fetx{'"), class_19.method_88("yueaXD]`idk!"));
      field_20.addChoosableFileFilter(field_26 = new class_0(class_19.method_88("qzc"), class_19.method_88("SX!4Uqz`}wsq8=|y2|")));
      field_20.addChoosableFileFilter(field_37 = new class_0(class_19.method_88("qz>"), class_19.method_88("SX 4Uqz`}wsq8=|yo|")));
   }

   // $VF: renamed from: d () void
   static void method_61() throws IOException, DataFormatException {
      field_36.method_70(-1, class_19.method_88("Pptfieg}r2"));
      class_11 var0;
      (var0 = new class_11(method_65())).skip(8L);
      var0.method_43(var0.method_44(), false);
      byte[] var1;
      (var1 = class_18.method_72(var0))[0] = -68;
      var1[4] = 1;
      String[] var2 = class_18.method_87(var0 = new class_11(new ByteArrayInputStream(var1)), true);
      class_18.method_81(method_65(), var1, 0, var0.method_56(), class_19.method_88(";ss1"));
      class_18.method_85(method_65(), var0, var2);
   }

   // $VF: renamed from: a (java.lang.String) void
   static void method_62(final String var0) {
      SwingUtilities.invokeLater(new Runnable() {
         // $VF: renamed from: run () void
         @Override
         public void run() {
            JOptionPane.showMessageDialog(GmDecompiler.field_30, var0, class_19.method_88("Tb`~'"), 0);
         }
      });
   }

   public static void main(String[] var0) throws IOException {
      System.out
         .println(
            class_19.method_88(
               "\u0013;9:>;=:2;1:6;5:*;):.;-:\";!:&;%:\u001a;\u0019:\u001e;\u001d:\u0012;\u0011:\u0016;\u0015:\n\u0012\t9\r8\u000e9\u00018\u00029\u00058\u0006998:9=8>918295869)8*9-8.9!8\"9%8&9\u0019;0:\u001d8\u001e9\u00118\u00129\u0016;\u0016:\t8\n:\r8\u000e9\u0002;\u0002:\u0006;\u0006::;::>8>:2;295869)8)\u0013.8.9!8\"9&8%9\u001a8\u001a9\u001e8\u001e9\u00128\u00119\u0015;\u00169\n8\t9\u000e8\r9\u0001;\u00029\u00058\u0006998::\u0017;>918295;5:);*9-;.9!;!:%8%9\u0019;\u001a:\u001d;\u001d9\u00118\u00119\u00158\u00169\t8\n9\u000e\u0012\r9\u00018\u00029\u00058\u00059:89:>8=:2819686:)8):.8-9\"8!:&8&9\u00198\u001a9\u001d;4:\u00118\u00129\u00158\u00169\t8\n9\r8\u000e9\u00018\u00029\u00058\u0006998:9=8>918295869)8*9-8-\u0013\"8M{cmuzXlSvS8\\`\u0011Y^uTlYk@8e{Km]z@lMk\u0005n\u00147*8^\\PW>:\u001b;295869)8*9-8.9!8\"9%8&9\u00198\u001a9\u001d8\u001e9\u00118\u00129\u00158\u00169\t8\n9\r8\u000e9\u0002\u0012\u00019\u00058\u0006998:9=8vmeh(6:oan'yfullakh6avh8&9\u00198\u001a9\u001d8\u001e9\u0011;8:\u00158\u00169\t8\n9\r8\u000e9\u00018\u00029\u00058\u0006998:9=8>918295869)8*9-8.9!8!\u0013&;%:\u001a;\u0019:\u001e;\u001d:\u0012;\u0011:\u0016;\u0015:\n;\t:\u000e;\r:\u0002;\u0001:\u0006;\u0005::;9:>;=:2;1:_"
            )
         );
      System.setOut(field_32);
      Preferences var1 = Preferences.userRoot().node(class_19.method_88("ryrpr{\u007fetx{'"));
      if (class_19.method_88("e").equals(var1.get(class_19.method_88("v~n_y||nbz1"), class_19.method_88("e")))) {
         method_64();
      }

      var1.put(class_19.method_88("v~n_y||nbz1"), class_19.method_88("d"));
      JPanel var2 = new JPanel();
      GroupLayout var3 = new GroupLayout(var2);
      var2.setLayout(var3);
      var3.setAutoCreateGaps(true);
      var3.setAutoCreateContainerGaps(true);
      field_21 = new JButton(class_19.method_88("^zrwx`0"));
      field_21.addActionListener(field_39);
      field_29 = new JButton(class_19.method_88("Pr}d!"));
      field_29.addActionListener(field_39);
      field_23 = new JButton(class_19.method_88("Y{w1"));
      field_23.addActionListener(field_39);
      field_31 = new JButton(class_19.method_88("Ikga!Mlvye`q)Tfd,"));
      field_31.addActionListener(field_39);
      JLabel var4 = new JLabel(class_19.method_88("Frcusgo"));
      field_42 = new JTextField();
      JLabel var5 = new JLabel(class_19.method_88("Eibto"));
      field_33 = new JComboBox();
      String[] var9;
      int var8 = (var9 = field_35[0]).length;

      int var7;
      for (int var10000 = var7 = 0; var10000 < var8; var10000 = ++var7) {
         String var6 = var9[var7];
         field_33.addItem(var6);
      }

      field_33.setSelectedIndex(-1);
      field_33.addActionListener(field_39);
      JLabel var16 = new JLabel(class_19.method_88("\\`\u007f9K}ljxw|#u"));
      field_27 = new JComboBox();
      field_27.addItem(class_19.method_88(" :%\u0014"));
      field_27.addItem(class_19.method_88("$=!= =d"));
      field_27.addItem(class_19.method_88("!9e"));
      field_27.setSelectedIndex(-1);
      field_27.setEnabled(false);
      field_38 = new JButton(class_19.method_88("Ba~qs`&"));
      field_38.addActionListener(field_39);
      var3.setHorizontalGroup(
         var3.createParallelGroup()
            .addGroup(
               var3.createSequentialGroup()
                  .addGroup(var3.createParallelGroup(Alignment.TRAILING).addComponent(var4).addComponent(var5).addComponent(var16))
                  .addGroup(
                     var3.createParallelGroup()
                        .addComponent(field_42, -1, 150, Integer.MAX_VALUE)
                        .addComponent(field_33, -2, -2, -2)
                        .addComponent(field_27, -2, -2, -2)
                  )
                  .addComponent(field_23, -1, -1, -1)
            )
            .addComponent(field_38, -1, -1, -1)
      );
      var3.setVerticalGroup(
         var3.createSequentialGroup()
            .addGroup(var3.createParallelGroup().addComponent(var4).addComponent(field_42, -2, -2, -2).addComponent(field_23))
            .addGap(15)
            .addGroup(var3.createParallelGroup().addComponent(var5).addComponent(field_33, -2, -2, -2))
            .addGroup(var3.createParallelGroup().addComponent(var16).addComponent(field_27, -2, -2, -2))
            .addGap(0, 10, Integer.MAX_VALUE)
            .addComponent(field_38)
      );
      field_25 = new JTabbedPane();
      field_25.addTab(class_19.method_88("Xu\u007f;"), null, var2);
      JPanel var17 = new JPanel();
      GroupLayout var18 = new GroupLayout(var17);
      var17.setLayout(var18);
      var18.setAutoCreateGaps(true);
      var18.setAutoCreateContainerGaps(true);
      File[] var19 = new File(FileSystemView.getFileSystemView().getDefaultDirectory().getAbsolutePath() + class_19.method_88(";LxM\u007fRryy&")).listFiles();
      ArrayList var10 = new ArrayList();
      if (var19 != null) {
         File[] var14 = var19;
         int var13 = var19.length;

         int var12;
         for (int var24 = var12 = 0; var24 < var13; var24 = ++var12) {
            File var11;
            File[] var15;
            if ((var15 = (var11 = var14[var12]).listFiles(new FilenameFilter() {
               @Override
               public boolean accept(File var1, String var2x) {
                  return var2x.endsWith(class_19.method_88("q!d")) || var2x.endsWith(class_19.method_88("q e"));
               }
            })) != null && var15.length > 0) {
               var10.add(new class_5(var15[0]));
            }
         }
      }

      JLabel var20 = new JLabel(class_19.method_88("^~m\u007f}ox~2\\pwsho"));
      field_19 = new JList<>(var10.toArray());
      field_19.setSelectionMode(0);
      JLabel var21 = new JLabel(class_19.method_88("[`cdea3`so"));
      field_40 = new JTextField();
      field_41 = new JButton(class_19.method_88("Vgxcc0"));
      field_41.addActionListener(field_39);
      field_34 = new JButton(class_19.method_88("Yy}rtlsq0"));
      field_34.addActionListener(field_39);
      JScrollPane var22 = new JScrollPane(field_19);
      var18.setHorizontalGroup(
         var18.createParallelGroup()
            .addComponent(var20)
            .addComponent(var22)
            .addGroup(var18.createSequentialGroup().addComponent(var21).addComponent(field_40, -1, 150, Integer.MAX_VALUE).addComponent(field_41))
            .addComponent(field_34)
      );
      var18.setVerticalGroup(
         var18.createSequentialGroup()
            .addComponent(var20)
            .addComponent(var22)
            .addGap(10)
            .addGroup(var18.createParallelGroup().addComponent(var21).addComponent(field_40, -2, -2, -2).addComponent(field_41))
            .addGap(15, 15, Integer.MAX_VALUE)
            .addComponent(field_34)
      );
      field_25.addTab(class_19.method_88("\\zeapzf5Mx\u007f,"), null, var17);
      field_30 = new JFrame(class_19.method_88("]V9^{xrwbr}\u007fd;#") + field_28);
      field_30.setDefaultCloseOperation(3);
      GroupLayout var23;
      (var23 = new GroupLayout(field_30.getContentPane())).setAutoCreateGaps(true);
      var23.setAutoCreateContainerGaps(true);
      field_30.setLayout(var23);
      var23.setHorizontalGroup(
         var23.createParallelGroup()
            .addGroup(var23.createSequentialGroup().addComponent(field_21).addComponent(field_29))
            .addComponent(field_25, -1, -2, Integer.MAX_VALUE)
      );
      var23.setVerticalGroup(
         var23.createSequentialGroup()
            .addGroup(var23.createParallelGroup().addComponent(field_21).addComponent(field_29))
            .addComponent(field_25, -1, -2, Integer.MAX_VALUE)
      );
      field_30.pack();
      field_30.setMinimumSize(field_30.getSize());
      field_30.setLocationByPlatform(true);
      field_30.setVisible(true);
   }

   // $VF: renamed from: C () void
   static void method_63() throws IOException, DataFormatException {
      field_36.method_70(-1, class_19.method_88("Pptfieg}r2"));
      File var0;
      if (!(var0 = class_18.method_86(method_65(), class_19.method_88(";ss1"))).exists()) {
         throw new IOException(
            class_19.method_88(
               "Ijg-z+kclo!~nn%m\u007fo9lwgx$2Fpas+f\u007fXn\t~FjY*DdS*\u001aeDg_5\u0017n_\u007f\u0011\u0000FcTxS+\\y*7gkcn3$ene*oe%~rn9y\u007ffx*td}nsy{"
            )
         );
      }

      class_11 var1;
      String[] var2 = class_18.method_87(var1 = new class_11(var0), false);
      var1.close();
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      class_10 var4 = new class_10(var3);
      class_18.method_74(new class_11(method_65()), var4, 0, false, false);
      var4.method_35();
      var1 = new class_11(new ByteArrayInputStream(var3.toByteArray()));
      class_18.method_85(method_65(), var1, var2);
   }

   // $VF: renamed from: c () void
   static void method_64() {
      String var0 = class_19.method_88(
         "Wqpzcq2lra>`jq:am}u5r{dazu|p)me`\u0015YcFe4SrOq[5M{\u001aaMq\u0006sNxNzZ}@r\txCvpzep+\u001e\u0018WXSW[9XSV@ZUP\u000b\u001eAz}m||n|~5\u001dW\u001f5\u0003$\u0002-\u001dWRtT\u001e0AM}U5R{DaZu\\p\t}Y5efycxpwq=UM8PG:tkp&x`m\bzcxw5kq*gPp_fEf[wH`[q\u0019{T5Q|C5B{LqD`GzG\u001e^}t`6{~4\u007fzy}x|zun|jzu5`fg5`ujp)`e5A|S\u001f^f[rTz_y\u0019d[vNuAp\u000f\u001elz\rcOg[uDal86fddbzo`25kqiejzu|c}n|ym.z{\u001ekvV{C{EuP|Q}Jl\u00199\u001apL`NpS4Gm]fKfZ4Eg5}{e}}wq=9\u0014|j4jgjboqdp\"sbf.tgm*q\\fSvE4]g\u001d}PqPf_vQ4JzRg\u000e\u001fEu\\x\u00054Eg5pwxpsw5~ukf|p:tv4g5sqq`a`.zo4\u007ff\\zQ\u001fE|[f\u001dgQsMc[g@:\u0006AI}Q5DzMy\\pOf5uxl1x{vxzmp\u0013bsziur|nzq5br.z}|og\u0015gYsEcSgX4J}X`\u001at\u0005aUpS\u001eOtT4MzDyCa5vo5dg{{z4j}pg:fjrrb`fg;\u0007\u001eK[M4F\\vQxFt\u001e8QR4GzL4[rWqC5U{\u0002aEq\u000eaLfGf5uxq1w}{y}j|vzi5lz&ai}q5a}mpggoj"
      );
      if (JOptionPane.showConfirmDialog(field_30, var0, class_19.method_88("Pr}d!"), 0) == 1) {
         System.exit(0);
      }
   }

   // $VF: renamed from: B () java.io.File
   static File method_65() {
      return new File(field_42.getText());
   }

   // $VF: renamed from: b () void
   static void method_66() {
      if (field_18.showOpenDialog(field_30) == 0) {
         if (field_18.getSelectedFile() != null && field_18.getSelectedFile().exists()) {
            String var0 = field_18.getSelectedFile().getAbsolutePath();
            field_42.setText(var0);
            String var1 = var0.substring(var0.length() - 3);

            int var2;
            for (int var10000 = var2 = 0; var10000 < field_35[0].length; var10000 = ++var2) {
               if (field_35[0][var2].equals(var1)) {
                  field_33.setSelectedIndex(var2);
                  break;
               }

               if (var2 == field_35[0].length - 1) {
                  field_33.setSelectedIndex(-1);
               }
            }

            boolean var3 = var1.equals(class_19.method_88("so0"));
            field_27.setEnabled(var3);
            if (var3) {
               method_68();
            }
         }
      }
   }

   // $VF: renamed from: A () void
   static void method_67() throws IOException {
      field_36.method_70(-1, class_19.method_88("Pptfieg}r2"));
      class_11 var0 = new class_11(method_65());
      class_10 var1 = new class_10(class_18.method_86(method_65(), class_19.method_88(";s{b")));
      class_18.method_74(var0, var1, 8, true, true);
      var0.close();
      var1.method_36();
   }

   // $VF: renamed from: a () void
   static void method_68() {
      class_11 var0 = null;

      try {
         (var0 = new class_11(method_65())).mark(Integer.MAX_VALUE);
         int var1 = var0.read();
         var0.reset();
         int var10000 = var1;

         while (var10000 != -1) {
            if (var0.method_44() == 1234321) {
               int var3 = var0.method_44();
               int var4 = Arrays.binarySearch(field_43, var3);
               if (var4 >= 0) {
                  field_27.setSelectedIndex(var4);
                  return;
               }
            }

            var0.reset();
            var1 = var0.read();
            var0.mark(Integer.MAX_VALUE);
            var10000 = var1;
         }

         field_27.setSelectedIndex(-1);
      } catch (IOException var14) {
         field_33.setSelectedIndex(-1);
         field_27.setSelectedIndex(-1);
      } finally {
         try {
            if (var0 != null) {
               var0.close();
            }
         } catch (IOException var13) {
            method_62(var13.getMessage());
            var13.printStackTrace();
         }
      }
   }
}
