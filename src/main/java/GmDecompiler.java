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
   static RememberingFileChooser sourceChooser;
   // $VF: renamed from: m javax.swing.JList
   static JList gameList;
   // $VF: renamed from: L c
   static RememberingFileChooser targetChooser;
   // $VF: renamed from: l javax.swing.JButton
   static JButton aboutButton;
   // $VF: renamed from: K java.lang.Thread
   static volatile Thread workerThread;
   // $VF: renamed from: k javax.swing.JButton
   static JButton loadButton;
   // $VF: renamed from: J int
   static int ICON_HEADER_COLOR = 32832;
   // $VF: renamed from: j javax.swing.JTabbedPane
   static JTabbedPane tabbedPane;
   // $VF: renamed from: I t
   static SimpleFileFilter gmFileFilter;
   // $VF: renamed from: i javax.swing.JComboBox
   static JComboBox exeVersionCombo;
   // $VF: renamed from: H java.lang.String
   static String VERSION = "2.1";
   // $VF: renamed from: h javax.swing.JButton
   static JButton helpButton;
   // $VF: renamed from: G javax.swing.JFrame
   static JFrame mainFrame;
   // $VF: renamed from: g javax.swing.JButton
   static JButton loadInstantPlayButton;
   // $VF: renamed from: F java.io.PrintStream
   static PrintStream originalOut;
   // $VF: renamed from: f javax.swing.JComboBox
   static JComboBox typeCombo;
   // $VF: renamed from: E javax.swing.JButton
   static JButton decompileButton;
   // $VF: renamed from: e java.lang.String[][]
   static String[][] FILE_TYPES = new String[][]{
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
   static ProgressDialog progressDialog;
   // $VF: renamed from: d t
   static SimpleFileFilter gmExtFilter;
   // $VF: renamed from: C javax.swing.JButton
   static JButton processButton;
   // $VF: renamed from: c n
   static MainActionListener uiActionListener = new MainActionListener();
   // $VF: renamed from: B javax.swing.JTextField
   static JTextField targetField;
   // $VF: renamed from: b javax.swing.JButton
   static JButton browseButton;
   // $VF: renamed from: A javax.swing.JTextField
   static JTextField sourceField;
   // $VF: renamed from: a int[]
   static int[] EXE_MAGIC_NUMBERS = new int[]{-994568332, 600, 700};

   // $VF: renamed from: e () void
   static void onProcess() {
      int var0 = typeCombo.getSelectedIndex();
      if (getSourceFile() == null || !getSourceFile().exists()) {
         showError("File does not exist. Choose another one.");
      } else if (var0 == -1) {
         showError("Please choose a valid file, or choose a file type manually");
      } else if (var0 == 5 && exeVersionCombo.getSelectedIndex() == -1) {
         showError("Please choose a valid exe, or choose the exe version manually");
      } else {
         progressDialog.show();

         try {
            switch (var0) {
               case 0:
                  decompileToGm7();
                  break;
               case 1:
                  decompileGex();
                  break;
               case 2:
                  decompileGameData();
                  break;
               case 3:
                  exeToGm6(getSourceFile(), GmFileUtils.replaceExtension(getSourceFile(), ".gm6"));
                  break;
               case 4:
                  exeToGmk(getSourceFile(), GmFileUtils.replaceExtension(getSourceFile(), ".gmk"));
                  break;
               case 5:
                  convertExe();
            }

            SwingUtilities.invokeLater(new Runnable() {
               // $VF: renamed from: run () void
               @Override
               public void run() {
                  GmDecompiler.progressDialog.dispose();
                  JOptionPane.showMessageDialog(GmDecompiler.mainFrame, "File processed successfully");
               }
            });
         } catch (Exception var2) {
            JOptionPane.showMessageDialog(mainFrame, var2.getMessage(), "Error", 0);
            progressDialog.dispose();
            var2.printStackTrace();
         }
      }
   }

   // $VF: renamed from: A (java.io.File, java.io.File) void
   static void exeToGmk(File var0, File var1) throws IOException, DataFormatException {
      ExeStreamReader var2 = new ExeStreamReader(var0);
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      GmExtractor.extractInstantPlay(var2, var3, false, var1);
      var2.close();
      ByteArrayInputStream var4 = new ByteArrayInputStream(var3.toByteArray());
      var3 = new ByteArrayOutputStream();
      BinaryWriter var5;
      (var5 = new BinaryWriter(var3)).writeInt(1234321);
      var5.writeInt(701);
      GmFileUtils.writeGmkHeader(var4, var3, true);
      GmFileUtils.writeFile(var1, var3.toByteArray());
   }

   // $VF: renamed from: a (java.io.File, java.io.File) void
   static void exeToGm6(File var0, File var1) throws IOException, DataFormatException {
      ExeStreamReader var2 = new ExeStreamReader(var0);
      FileOutputStream var3 = new FileOutputStream(var1);
      GmExtractor.extractStandalone(var2, var3, false);
      var2.close();
      var3.close();
   }

   // $VF: renamed from: D () void
   static void convertExe() throws IOException, DataFormatException {
      FileInputStream var0 = new FileInputStream(getSourceFile());
      switch (exeVersionCombo.getSelectedIndex()) {
         case 0:
            FileOutputStream var6 = new FileOutputStream(GmFileUtils.replaceExtension(getSourceFile(), ".gmd"));
            GmExtractor.writeDecryptedData(var0, var6);
            var0.close();
            var6.close();
            break;
         case 1:
            FileOutputStream var1 = new FileOutputStream(GmFileUtils.replaceExtension(getSourceFile(), ".gm6"));
            GmExtractor.extractStandalone(var0, var1, true);
            var0.close();
            var1.close();
            break;
         case 2:
            ByteArrayOutputStream var2 = new ByteArrayOutputStream();
            BufferedInputStream var3;
            GmExtractor.extractInstantPlay(var3 = new BufferedInputStream(var0), var2, true, getSourceFile());
            var3.close();
            ByteArrayInputStream var4 = new ByteArrayInputStream(var2.toByteArray());
            var2 = new ByteArrayOutputStream();
            BinaryWriter var5;
            (var5 = new BinaryWriter(var2)).writeInt(1234321);
            var5.writeInt(701);
            GmFileUtils.writeGmkHeader(var4, var2, true);
            GmFileUtils.writeFileWithExt(getSourceFile(), var2.toByteArray(), ".gmk");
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

      originalOut = System.out;
      System.setOut(new PrintStream(new ByteArrayOutputStream()));
      sourceChooser = new RememberingFileChooser("gmdecompiler", "lastTarget");
      SimpleFileFilter var0 = new SimpleFileFilter(FILE_TYPES[0], "All Supported Gm Files");
      sourceChooser.addChoosableFileFilter(var0);

      int var1;
      for (int var10000 = var1 = 0; var10000 < FILE_TYPES[0].length; var10000 = ++var1) {
         sourceChooser.addChoosableFileFilter(new SimpleFileFilter(FILE_TYPES[0][var1], FILE_TYPES[1][var1]));
      }

      sourceChooser.setFileFilter(var0);
      targetChooser = new RememberingFileChooser("gmdecompiler", "lastIPOutput");
      targetChooser.addChoosableFileFilter(gmFileFilter = new SimpleFileFilter("gm6", "GM6 Editable (gm6)"));
      targetChooser.addChoosableFileFilter(gmExtFilter = new SimpleFileFilter("gmk", "GM7 Editable (gmk)"));
   }

   // $VF: renamed from: d () void
   static void decompileGex() throws IOException, DataFormatException {
      progressDialog.update(-1, "Decrypting");
      GmStreamReader var0;
      (var0 = new GmStreamReader(getSourceFile())).skip(8L);
      var0.setDecryptionVersion(var0.readInt(), false);
      byte[] var1;
      (var1 = GmFileUtils.readAllBytes(var0))[0] = -68;
      var1[4] = 1;
      String[] var2 = GmFileUtils.readExeExtensionInfo(var0 = new GmStreamReader(new ByteArrayInputStream(var1)), true);
      GmFileUtils.writeFileRangeWithExt(getSourceFile(), var1, 0, var0.getPosition(), ".ged");
      GmFileUtils.extractDeflatedFiles(getSourceFile(), var0, var2);
   }

   // $VF: renamed from: a (java.lang.String) void
   static void showError(final String var0) {
      SwingUtilities.invokeLater(new Runnable() {
         // $VF: renamed from: run () void
         @Override
         public void run() {
            JOptionPane.showMessageDialog(GmDecompiler.mainFrame, var0, "Error", 0);
         }
      });
   }

   public static void main(String[] var0) throws IOException {
      System.out
         .println(
            "\n################################################\n#                                              #\n#        ## #   #    ## ### ### ##  ###        #\n#       # # #   #   # #  #  # # # #  #         #\n#       ### #   #   ###  #  # # ##   #         #\n#       # # ### ### # #  #  ### # # ###        #\n#                                              #\n# Obfuscation by Allatori Obfuscator v2.3 DEMO #\n#                                              #\n#           http://www.allatori.com            #\n#                                              #\n################################################\n"
         );
      System.setOut(originalOut);
      Preferences var1 = Preferences.userRoot().node("gmdecompiler");
      if ("0".equals(var1.get("hasAccepted", "0"))) {
         showLicensePrompt();
      }

      var1.put("hasAccepted", "1");
      JPanel var2 = new JPanel();
      GroupLayout var3 = new GroupLayout(var2);
      var2.setLayout(var3);
      var3.setAutoCreateGaps(true);
      var3.setAutoCreateContainerGaps(true);
      aboutButton = new JButton("License");
      aboutButton.addActionListener(uiActionListener);
      helpButton = new JButton("About");
      helpButton.addActionListener(uiActionListener);
      loadButton = new JButton("Load");
      loadButton.addActionListener(uiActionListener);
      loadInstantPlayButton = new JButton("Load Instant Play");
      loadInstantPlayButton.addActionListener(uiActionListener);
      JLabel var4 = new JLabel("Target:");
      sourceField = new JTextField();
      JLabel var5 = new JLabel("Type:");
      typeCombo = new JComboBox();
      String[] var9;
      int var8 = (var9 = FILE_TYPES[0]).length;

      int var7;
      for (int var10000 = var7 = 0; var10000 < var8; var10000 = ++var7) {
         String var6 = var9[var7];
         typeCombo.addItem(var6);
      }

      typeCombo.setSelectedIndex(-1);
      typeCombo.addActionListener(uiActionListener);
      JLabel var16 = new JLabel("Exe Version: ");
      exeVersionCombo = new JComboBox();
      exeVersionCombo.addItem("5.3A");
      exeVersionCombo.addItem("6.0/6.1");
      exeVersionCombo.addItem("7.0");
      exeVersionCombo.setSelectedIndex(-1);
      exeVersionCombo.setEnabled(false);
      processButton = new JButton("Process");
      processButton.addActionListener(uiActionListener);
      var3.setHorizontalGroup(
         var3.createParallelGroup()
            .addGroup(
               var3.createSequentialGroup()
                  .addGroup(var3.createParallelGroup(Alignment.TRAILING).addComponent(var4).addComponent(var5).addComponent(var16))
                  .addGroup(
                     var3.createParallelGroup()
                        .addComponent(sourceField, -1, 150, Integer.MAX_VALUE)
                        .addComponent(typeCombo, -2, -2, -2)
                        .addComponent(exeVersionCombo, -2, -2, -2)
                  )
                  .addComponent(loadButton, -1, -1, -1)
            )
            .addComponent(processButton, -1, -1, -1)
      );
      var3.setVerticalGroup(
         var3.createSequentialGroup()
            .addGroup(var3.createParallelGroup().addComponent(var4).addComponent(sourceField, -2, -2, -2).addComponent(loadButton))
            .addGap(15)
            .addGroup(var3.createParallelGroup().addComponent(var5).addComponent(typeCombo, -2, -2, -2))
            .addGroup(var3.createParallelGroup().addComponent(var16).addComponent(exeVersionCombo, -2, -2, -2))
            .addGap(0, 10, Integer.MAX_VALUE)
            .addComponent(processButton)
      );
      tabbedPane = new JTabbedPane();
      tabbedPane.addTab("Main", null, var2);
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
      gameList = new JList<>(var10.toArray());
      gameList.setSelectionMode(0);
      JLabel var21 = new JLabel("Output to:");
      targetField = new JTextField();
      browseButton = new JButton("Browse");
      browseButton.addActionListener(uiActionListener);
      decompileButton = new JButton("Decompile");
      decompileButton.addActionListener(uiActionListener);
      JScrollPane var22 = new JScrollPane(gameList);
      var18.setHorizontalGroup(
         var18.createParallelGroup()
            .addComponent(var20)
            .addComponent(var22)
            .addGroup(var18.createSequentialGroup().addComponent(var21).addComponent(targetField, -1, 150, Integer.MAX_VALUE).addComponent(browseButton))
            .addComponent(decompileButton)
      );
      var18.setVerticalGroup(
         var18.createSequentialGroup()
            .addComponent(var20)
            .addComponent(var22)
            .addGap(10)
            .addGroup(var18.createParallelGroup().addComponent(var21).addComponent(targetField, -2, -2, -2).addComponent(browseButton))
            .addGap(15, 15, Integer.MAX_VALUE)
            .addComponent(decompileButton)
      );
      tabbedPane.addTab("Instant Play", null, var17);
      mainFrame = new JFrame("GM Decompiler v" + VERSION);
      mainFrame.setDefaultCloseOperation(3);
      GroupLayout var23;
      (var23 = new GroupLayout(mainFrame.getContentPane())).setAutoCreateGaps(true);
      var23.setAutoCreateContainerGaps(true);
      mainFrame.setLayout(var23);
      var23.setHorizontalGroup(
         var23.createParallelGroup()
            .addGroup(var23.createSequentialGroup().addComponent(aboutButton).addComponent(helpButton))
            .addComponent(tabbedPane, -1, -2, Integer.MAX_VALUE)
      );
      var23.setVerticalGroup(
         var23.createSequentialGroup()
            .addGroup(var23.createParallelGroup().addComponent(aboutButton).addComponent(helpButton))
            .addComponent(tabbedPane, -1, -2, Integer.MAX_VALUE)
      );
      mainFrame.pack();
      mainFrame.setMinimumSize(mainFrame.getSize());
      mainFrame.setLocationByPlatform(true);
      mainFrame.setVisible(true);
   }

   // $VF: renamed from: C () void
   static void decompileGameData() throws IOException, DataFormatException {
      progressDialog.update(-1, "Decrypting");
      File var0;
      if (!(var0 = GmFileUtils.replaceExtension(getSourceFile(), ".ged")).exists()) {
         throw new IOException(
            "Can't find the ged file. Make sure that for <name>.dat,\nthere is <name>.ged in the same folder."
         );
      }

      GmStreamReader var1;
      String[] var2 = GmFileUtils.readExeExtensionInfo(var1 = new GmStreamReader(var0), false);
      var1.close();
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      BinaryWriter var4 = new BinaryWriter(var3);
      GmFileUtils.copyWithDecryption(new GmStreamReader(getSourceFile()), var4, 0, false, false);
      var4.flush();
      var1 = new GmStreamReader(new ByteArrayInputStream(var3.toByteArray()));
      GmFileUtils.extractDeflatedFiles(getSourceFile(), var1, var2);
   }

   // $VF: renamed from: c () void
   static void showLicensePrompt() {
      String var0 = "Before you use this software you MUST agree to the following license:\n\nBEGIN LICENSE\n\nCopyright (C) 2008 Clam\n\nThis software is provided AS-IS and may\nonly be redistributed on the condition\nthat no modifications are made to the\noriginal package.\nNo warranty, support, responsibility or\naccountability - either express or implied -\nis provided for any direct or indirect loss,\nharm, or damage caused as a result of using\nthis software. This includes any license\nviolations of other software that a user\nmay commit by using this software.\n\nEND LICENSE\n\nDo you agree to the terms and conditions in this license?";
      if (JOptionPane.showConfirmDialog(mainFrame, var0, "About", 0) == 1) {
         System.exit(0);
      }
   }

   // $VF: renamed from: B () java.io.File
   static File getSourceFile() {
      return new File(sourceField.getText());
   }

   // $VF: renamed from: b () void
   static void onBrowse() {
      if (sourceChooser.showOpenDialog(mainFrame) == 0) {
         if (sourceChooser.getSelectedFile() != null && sourceChooser.getSelectedFile().exists()) {
            String var0 = sourceChooser.getSelectedFile().getAbsolutePath();
            sourceField.setText(var0);
            String var1 = var0.substring(var0.length() - 3);

            int var2;
            for (int var10000 = var2 = 0; var10000 < FILE_TYPES[0].length; var10000 = ++var2) {
               if (FILE_TYPES[0][var2].equals(var1)) {
                  typeCombo.setSelectedIndex(var2);
                  break;
               }

               if (var2 == FILE_TYPES[0].length - 1) {
                  typeCombo.setSelectedIndex(-1);
               }
            }

            boolean var3 = var1.equals("exe");
            exeVersionCombo.setEnabled(var3);
            if (var3) {
               autoDetectExeVersion();
            }
         }
      }
   }

   // $VF: renamed from: A () void
   static void decompileToGm7() throws IOException {
      progressDialog.update(-1, "Decrypting");
      GmStreamReader var0 = new GmStreamReader(getSourceFile());
      BinaryWriter var1 = new BinaryWriter(GmFileUtils.replaceExtension(getSourceFile(), ".gm7"));
      GmFileUtils.copyWithDecryption(var0, var1, 8, true, true);
      var0.close();
      var1.close();
   }

   // $VF: renamed from: a () void
   static void autoDetectExeVersion() {
      GmStreamReader var0 = null;

      try {
         (var0 = new GmStreamReader(getSourceFile())).mark(Integer.MAX_VALUE);
         int var1 = var0.read();
         var0.reset();
         int var10000 = var1;

         while (var10000 != -1) {
            if (var0.readInt() == 1234321) {
               int var3 = var0.readInt();
               int var4 = Arrays.binarySearch(EXE_MAGIC_NUMBERS, var3);
               if (var4 >= 0) {
                  exeVersionCombo.setSelectedIndex(var4);
                  return;
               }
            }

            var0.reset();
            var1 = var0.read();
            var0.mark(Integer.MAX_VALUE);
            var10000 = var1;
         }

         exeVersionCombo.setSelectedIndex(-1);
      } catch (IOException var14) {
         typeCombo.setSelectedIndex(-1);
         exeVersionCombo.setSelectedIndex(-1);
      } finally {
         try {
            if (var0 != null) {
               var0.close();
            }
         } catch (IOException var13) {
            showError(var13.getMessage());
            var13.printStackTrace();
         }
      }
   }
}
