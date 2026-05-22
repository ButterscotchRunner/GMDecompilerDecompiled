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
   static RememberingFileChooser field_18;
   // $VF: renamed from: m javax.swing.JList
   static JList field_19;
   // $VF: renamed from: L c
   static RememberingFileChooser field_20;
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
   static SimpleFileFilter field_26;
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
            "gmk",
            "gex",
            "dat",
            "g61",
            "g70",
            "exe"
      },
      {
            "GM7 Files (gmk)",
            "GM7 Extensions (gex)",
            "GM7 Extension Data (dat)",
            "GM6.1 Instant Play Data (g61)",
            "GM7 Instant Play Data (g70)",
            "GM Executable (exe)"
      }
   };
   // $VF: renamed from: D g
   static ProgressDialog field_36;
   // $VF: renamed from: d t
   static SimpleFileFilter field_37;
   // $VF: renamed from: C javax.swing.JButton
   static JButton field_38;
   // $VF: renamed from: c n
   static MainActionListener field_39 = new MainActionListener();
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
         method_62("File does not exist. Choose another one.");
      } else if (var0 == -1) {
         method_62("Please choose a valid file, or choose a file type manually");
      } else if (var0 == 5 && field_27.getSelectedIndex() == -1) {
         method_62("Please choose a valid exe, or choose the exe version manually");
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
                  method_59(method_65(), GmFileUtils.method_86(method_65(), ".gm6"));
                  break;
               case 4:
                  method_58(method_65(), GmFileUtils.method_86(method_65(), ".gmk"));
                  break;
               case 5:
                  method_60();
            }

            SwingUtilities.invokeLater(new Runnable() {
               // $VF: renamed from: run () void
               @Override
               public void run() {
                  GmDecompiler.field_36.dispose();
                  JOptionPane.showMessageDialog(GmDecompiler.field_30, "File processed successfully");
               }
            });
         } catch (Exception var2) {
            JOptionPane.showMessageDialog(field_30, var2.getMessage(), "Error", 0);
            field_36.dispose();
            var2.printStackTrace();
         }
      }
   }

   // $VF: renamed from: A (java.io.File, java.io.File) void
   static void method_58(File var0, File var1) throws IOException, DataFormatException {
      ExeStreamReader var2 = new ExeStreamReader(var0);
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      GmExtractor.method_16(var2, var3, false, var1);
      var2.close();
      ByteArrayInputStream var4 = new ByteArrayInputStream(var3.toByteArray());
      var3 = new ByteArrayOutputStream();
      BinaryWriter var5;
      (var5 = new BinaryWriter(var3)).method_39(1234321);
      var5.method_39(701);
      GmFileUtils.method_79(var4, var3, true);
      GmFileUtils.method_78(var1, var3.toByteArray());
   }

   // $VF: renamed from: a (java.io.File, java.io.File) void
   static void method_59(File var0, File var1) throws IOException, DataFormatException {
      ExeStreamReader var2 = new ExeStreamReader(var0);
      FileOutputStream var3 = new FileOutputStream(var1);
      GmExtractor.method_23(var2, var3, false);
      var2.close();
      var3.close();
   }

   // $VF: renamed from: D () void
   static void method_60() throws IOException, DataFormatException {
      FileInputStream var0 = new FileInputStream(method_65());
      switch (field_27.getSelectedIndex()) {
         case 0:
            FileOutputStream var6 = new FileOutputStream(GmFileUtils.method_86(method_65(), ".gmd"));
            GmExtractor.method_26(var0, var6);
            var0.close();
            var6.close();
            break;
         case 1:
            FileOutputStream var1 = new FileOutputStream(GmFileUtils.method_86(method_65(), ".gm6"));
            GmExtractor.method_23(var0, var1, true);
            var0.close();
            var1.close();
            break;
         case 2:
            ByteArrayOutputStream var2 = new ByteArrayOutputStream();
            BufferedInputStream var3;
            GmExtractor.method_16(var3 = new BufferedInputStream(var0), var2, true, method_65());
            var3.close();
            ByteArrayInputStream var4 = new ByteArrayInputStream(var2.toByteArray());
            var2 = new ByteArrayOutputStream();
            BinaryWriter var5;
            (var5 = new BinaryWriter(var2)).method_39(1234321);
            var5.method_39(701);
            GmFileUtils.method_79(var4, var2, true);
            GmFileUtils.method_76(method_65(), var2.toByteArray(), ".gmk");
            break;
         default:
            throw new IOException("This version exe not yet implemented");
      }
   }

   static {
      UIManager.put("swing.boldMetal", Boolean.FALSE);

      try {
         UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      field_32 = System.out;
      System.setOut(new PrintStream(new ByteArrayOutputStream()));
      field_18 = new RememberingFileChooser("gmdecompiler", "lastTarget");
      SimpleFileFilter var0 = new SimpleFileFilter(field_35[0], "All Supported Gm Files");
      field_18.addChoosableFileFilter(var0);

      int var1;
      for (int var10000 = var1 = 0; var10000 < field_35[0].length; var10000 = ++var1) {
         field_18.addChoosableFileFilter(new SimpleFileFilter(field_35[0][var1], field_35[1][var1]));
      }

      field_18.setFileFilter(var0);
      field_20 = new RememberingFileChooser("gmdecompiler", "lastIPOutput");
      field_20.addChoosableFileFilter(field_26 = new SimpleFileFilter("gm6", "GM6 Editable (gm6)"));
      field_20.addChoosableFileFilter(field_37 = new SimpleFileFilter("gmk", "GM7 Editable (gmk)"));
   }

   // $VF: renamed from: d () void
   static void method_61() throws IOException, DataFormatException {
      field_36.method_70(-1, "Decrypting");
      GmStreamReader var0;
      (var0 = new GmStreamReader(method_65())).skip(8L);
      var0.method_43(var0.method_44(), false);
      byte[] var1;
      (var1 = GmFileUtils.method_72(var0))[0] = -68;
      var1[4] = 1;
      String[] var2 = GmFileUtils.method_87(var0 = new GmStreamReader(new ByteArrayInputStream(var1)), true);
      GmFileUtils.method_81(method_65(), var1, 0, var0.method_56(), ".ged");
      GmFileUtils.method_85(method_65(), var0, var2);
   }

   // $VF: renamed from: a (java.lang.String) void
   static void method_62(final String var0) {
      SwingUtilities.invokeLater(new Runnable() {
         // $VF: renamed from: run () void
         @Override
         public void run() {
            JOptionPane.showMessageDialog(GmDecompiler.field_30, var0, "Error", 0);
         }
      });
   }

   public static void main(String[] var0) throws IOException {
      System.out
         .println(
            "\n################################################\n#                                              #\n#        ## #   #    ## ### ### ##  ###        #\n#       # # #   #   # #  #  # # # #  #         #\n#       ### #   #   ###  #  # # ##   #         #\n#       # # ### ### # #  #  ### # # ###        #\n#                                              #\n# Obfuscation by Allatori Obfuscator v2.3 DEMO #\n#                                              #\n#           http://www.allatori.com            #\n#                                              #\n################################################\n"
         );
      System.setOut(field_32);
      Preferences var1 = Preferences.userRoot().node("gmdecompiler");
      if ("0".equals(var1.get("hasAccepted", "0"))) {
         method_64();
      }

      var1.put("hasAccepted", "1");
      JPanel var2 = new JPanel();
      GroupLayout var3 = new GroupLayout(var2);
      var2.setLayout(var3);
      var3.setAutoCreateGaps(true);
      var3.setAutoCreateContainerGaps(true);
      field_21 = new JButton("License");
      field_21.addActionListener(field_39);
      field_29 = new JButton("About");
      field_29.addActionListener(field_39);
      field_23 = new JButton("Load");
      field_23.addActionListener(field_39);
      field_31 = new JButton("Load Instant Play");
      field_31.addActionListener(field_39);
      JLabel var4 = new JLabel("Target:");
      field_42 = new JTextField();
      JLabel var5 = new JLabel("Type:");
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
      JLabel var16 = new JLabel("Exe Version: ");
      field_27 = new JComboBox();
      field_27.addItem("5.3A");
      field_27.addItem("6.0/6.1");
      field_27.addItem("7.0");
      field_27.setSelectedIndex(-1);
      field_27.setEnabled(false);
      field_38 = new JButton("Process");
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
      field_25.addTab("Main", null, var2);
      JPanel var17 = new JPanel();
      GroupLayout var18 = new GroupLayout(var17);
      var17.setLayout(var18);
      var18.setAutoCreateGaps(true);
      var18.setAutoCreateContainerGaps(true);
      File[] var19 = new File(FileSystemView.getFileSystemView().getDefaultDirectory().getAbsolutePath() + "/YoYoGames").listFiles();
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
                  return var2x.endsWith("g61") || var2x.endsWith("g70");
               }
            })) != null && var15.length > 0) {
               var10.add(new DetectedGame(var15[0]));
            }
         }
      }

      JLabel var20 = new JLabel("Detected Games:");
      field_19 = new JList<>(var10.toArray());
      field_19.setSelectionMode(0);
      JLabel var21 = new JLabel("Output to:");
      field_40 = new JTextField();
      field_41 = new JButton("Browse");
      field_41.addActionListener(field_39);
      field_34 = new JButton("Decompile");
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
      field_25.addTab("Instant Play", null, var17);
      field_30 = new JFrame("GM Decompiler v" + field_28);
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
      field_36.method_70(-1, "Decrypting");
      File var0;
      if (!(var0 = GmFileUtils.method_86(method_65(), ".ged")).exists()) {
         throw new IOException(
            "Can't find the ged file. Make sure that for <name>.dat,\nthere is <name>.ged in the same folder."
         );
      }

      GmStreamReader var1;
      String[] var2 = GmFileUtils.method_87(var1 = new GmStreamReader(var0), false);
      var1.close();
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      BinaryWriter var4 = new BinaryWriter(var3);
      GmFileUtils.method_74(new GmStreamReader(method_65()), var4, 0, false, false);
      var4.method_35();
      var1 = new GmStreamReader(new ByteArrayInputStream(var3.toByteArray()));
      GmFileUtils.method_85(method_65(), var1, var2);
   }

   // $VF: renamed from: c () void
   static void method_64() {
      String var0 = "Before you use this software you MUST agree to the following license:\n\nBEGIN LICENSE\n\nCopyright (C) 2008 Clam\n\nThis software is provided AS-IS and may\nonly be redistributed on the condition\nthat no modifications are made to the\noriginal package.\nNo warranty, support, responsibility or\naccountability - either express or implied -\nis provided for any direct or indirect loss,\nharm, or damage caused as a result of using\nthis software. This includes any license\nviolations of other software that a user\nmay commit by using this software.\n\nEND LICENSE\n\nDo you agree to the terms and conditions in this license?";
      if (JOptionPane.showConfirmDialog(field_30, var0, "About", 0) == 1) {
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

            boolean var3 = var1.equals("exe");
            field_27.setEnabled(var3);
            if (var3) {
               method_68();
            }
         }
      }
   }

   // $VF: renamed from: A () void
   static void method_67() throws IOException {
      field_36.method_70(-1, "Decrypting");
      GmStreamReader var0 = new GmStreamReader(method_65());
      BinaryWriter var1 = new BinaryWriter(GmFileUtils.method_86(method_65(), ".gm7"));
      GmFileUtils.method_74(var0, var1, 8, true, true);
      var0.close();
      var1.method_36();
   }

   // $VF: renamed from: a () void
   static void method_68() {
      GmStreamReader var0 = null;

      try {
         (var0 = new GmStreamReader(method_65())).mark(Integer.MAX_VALUE);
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
