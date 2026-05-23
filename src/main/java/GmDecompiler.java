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

   static void updateProgress(int percent, String message) {
      if (progressDialog != null) {
         progressDialog.update(percent, message);
      } else {
         System.out.println("[" + percent + "%] " + message);
      }
   }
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
      int typeIdx = typeCombo.getSelectedIndex();
      if (getSourceFile() == null || !getSourceFile().exists()) {
         showError("File does not exist. Choose another one.");
      } else if (typeIdx == -1) {
         showError("Please choose a valid file, or choose a file type manually");
      } else if (typeIdx == 5 && exeVersionCombo.getSelectedIndex() == -1) {
         showError("Please choose a valid exe, or choose the exe version manually");
      } else {
         progressDialog.show();

         try {
            switch (typeIdx) {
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
         } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame, ex.getMessage(), "Error", 0);
            progressDialog.dispose();
            ex.printStackTrace();
         }
      }
   }

   // $VF: renamed from: A (java.io.File, java.io.File) void
   static void exeToGmk(File source, File target) throws IOException, DataFormatException {
      ExeStreamReader reader = new ExeStreamReader(source);
      ByteArrayOutputStream extracted = new ByteArrayOutputStream();
      GmExtractor.extractInstantPlay(reader, extracted, false, target);
      reader.close();
      ByteArrayInputStream extractedIn = new ByteArrayInputStream(extracted.toByteArray());
      ByteArrayOutputStream finalOut = new ByteArrayOutputStream();
      BinaryWriter writer = new BinaryWriter(finalOut);
      writer.writeInt(1234321);
      writer.writeInt(701);
      GmFileUtils.writeGmkHeader(extractedIn, finalOut, true);
      GmFileUtils.writeFile(target, finalOut.toByteArray());
   }

   // $VF: renamed from: a (java.io.File, java.io.File) void
   static void exeToGm6(File source, File target) throws IOException, DataFormatException {
      ExeStreamReader reader = new ExeStreamReader(source);
      FileOutputStream out = new FileOutputStream(target);
      GmExtractor.extractStandalone(reader, out, false);
      reader.close();
      out.close();
   }

   // $VF: renamed from: D () void
   static void convertExe() throws IOException, DataFormatException {
      FileInputStream in = new FileInputStream(getSourceFile());
      switch (exeVersionCombo.getSelectedIndex()) {
         case 0:
            FileOutputStream gmdOut = new FileOutputStream(GmFileUtils.replaceExtension(getSourceFile(), ".gmd"));
            GmExtractor.writeDecryptedData(in, gmdOut);
            in.close();
            gmdOut.close();
            break;
         case 1:
            FileOutputStream gm6Out = new FileOutputStream(GmFileUtils.replaceExtension(getSourceFile(), ".gm6"));
            GmExtractor.extractStandalone(in, gm6Out, true);
            in.close();
            gm6Out.close();
            break;
         case 2:
            ByteArrayOutputStream extracted = new ByteArrayOutputStream();
            BufferedInputStream buffered = new BufferedInputStream(in);
            GmExtractor.extractInstantPlay(buffered, extracted, true, getSourceFile());
            buffered.close();
            ByteArrayInputStream extractedIn = new ByteArrayInputStream(extracted.toByteArray());
            ByteArrayOutputStream finalOut = new ByteArrayOutputStream();
            BinaryWriter writer = new BinaryWriter(finalOut);
            writer.writeInt(1234321);
            writer.writeInt(701);
            GmFileUtils.writeGmkHeader(extractedIn, finalOut, true);
            GmFileUtils.writeFileWithExt(getSourceFile(), finalOut.toByteArray(), ".gmk");
            break;
         default:
            throw new IOException("This version exe not yet implemented");
      }
   }

   static {
      UIManager.put("swing.boldMetal", Boolean.FALSE);

      try {
         UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      } catch (Exception ex) {
         ex.printStackTrace();
      }

      originalOut = System.out;
      System.setOut(new PrintStream(new ByteArrayOutputStream()));
      sourceChooser = new RememberingFileChooser("gmdecompiler", "lastTarget");
      SimpleFileFilter allFilter = new SimpleFileFilter(FILE_TYPES[0], "All Supported Gm Files");
      sourceChooser.addChoosableFileFilter(allFilter);

      for (int i = 0; i < FILE_TYPES[0].length; i++) {
         sourceChooser.addChoosableFileFilter(new SimpleFileFilter(FILE_TYPES[0][i], FILE_TYPES[1][i]));
      }

      sourceChooser.setFileFilter(allFilter);
      targetChooser = new RememberingFileChooser("gmdecompiler", "lastIPOutput");
      targetChooser.addChoosableFileFilter(gmFileFilter = new SimpleFileFilter("gm6", "GM6 Editable (gm6)"));
      targetChooser.addChoosableFileFilter(gmExtFilter = new SimpleFileFilter("gmk", "GM7 Editable (gmk)"));
   }

   // $VF: renamed from: d () void
   static void decompileGex() throws IOException, DataFormatException {
      updateProgress(-1, "Decrypting");
      GmStreamReader reader = new GmStreamReader(getSourceFile());
      reader.skip(8L);
      reader.setDecryptionVersion(reader.readInt(), false);
      byte[] decrypted = GmFileUtils.readAllBytes(reader);
      decrypted[0] = -68;
      decrypted[4] = 1;
      GmStreamReader memReader = new GmStreamReader(new ByteArrayInputStream(decrypted));
      String[] fileNames = GmFileUtils.readExeExtensionInfo(memReader, true);
      GmFileUtils.writeFileRangeWithExt(getSourceFile(), decrypted, 0, memReader.getPosition(), ".ged");
      GmFileUtils.extractDeflatedFiles(getSourceFile(), memReader, fileNames);
   }

   // $VF: renamed from: a (java.lang.String) void
   static void showError(final String message) {
      SwingUtilities.invokeLater(new Runnable() {
         // $VF: renamed from: run () void
         @Override
         public void run() {
            JOptionPane.showMessageDialog(GmDecompiler.mainFrame, message, "Error", 0);
         }
      });
   }

   public static void main(String[] args) throws IOException {
      System.out
         .println(
            "\n################################################\n#                                              #\n#        ## #   #    ## ### ### ##  ###        #\n#       # # #   #   # #  #  # # # #  #         #\n#       ### #   #   ###  #  # # ##   #         #\n#       # # ### ### # #  #  ### # # ###        #\n#                                              #\n# Obfuscation by Allatori Obfuscator v2.3 DEMO #\n#                                              #\n#           http://www.allatori.com            #\n#                                              #\n################################################\n"
         );
      System.setOut(originalOut);
      Preferences prefs = Preferences.userRoot().node("gmdecompiler");
      if ("0".equals(prefs.get("hasAccepted", "0"))) {
         showLicensePrompt();
      }

      prefs.put("hasAccepted", "1");
      JPanel mainPanel = new JPanel();
      GroupLayout mainLayout = new GroupLayout(mainPanel);
      mainPanel.setLayout(mainLayout);
      mainLayout.setAutoCreateGaps(true);
      mainLayout.setAutoCreateContainerGaps(true);
      aboutButton = new JButton("License");
      aboutButton.addActionListener(uiActionListener);
      helpButton = new JButton("About");
      helpButton.addActionListener(uiActionListener);
      loadButton = new JButton("Load");
      loadButton.addActionListener(uiActionListener);
      loadInstantPlayButton = new JButton("Load Instant Play");
      loadInstantPlayButton.addActionListener(uiActionListener);
      JLabel targetLabel = new JLabel("Target:");
      sourceField = new JTextField();
      JLabel typeLabel = new JLabel("Type:");
      typeCombo = new JComboBox();

      for (String fileType : FILE_TYPES[0]) {
         typeCombo.addItem(fileType);
      }

      typeCombo.setSelectedIndex(-1);
      typeCombo.addActionListener(uiActionListener);
      JLabel versionLabel = new JLabel("Exe Version: ");
      exeVersionCombo = new JComboBox();
      exeVersionCombo.addItem("5.3A");
      exeVersionCombo.addItem("6.0/6.1");
      exeVersionCombo.addItem("7.0");
      exeVersionCombo.setSelectedIndex(-1);
      exeVersionCombo.setEnabled(false);
      processButton = new JButton("Process");
      processButton.addActionListener(uiActionListener);
      mainLayout.setHorizontalGroup(
         mainLayout.createParallelGroup()
            .addGroup(
               mainLayout.createSequentialGroup()
                  .addGroup(mainLayout.createParallelGroup(Alignment.TRAILING).addComponent(targetLabel).addComponent(typeLabel).addComponent(versionLabel))
                  .addGroup(
                     mainLayout.createParallelGroup()
                        .addComponent(sourceField, -1, 150, Integer.MAX_VALUE)
                        .addComponent(typeCombo, -2, -2, -2)
                        .addComponent(exeVersionCombo, -2, -2, -2)
                  )
                  .addComponent(loadButton, -1, -1, -1)
            )
            .addComponent(processButton, -1, -1, -1)
      );
      mainLayout.setVerticalGroup(
         mainLayout.createSequentialGroup()
            .addGroup(mainLayout.createParallelGroup().addComponent(targetLabel).addComponent(sourceField, -2, -2, -2).addComponent(loadButton))
            .addGap(15)
            .addGroup(mainLayout.createParallelGroup().addComponent(typeLabel).addComponent(typeCombo, -2, -2, -2))
            .addGroup(mainLayout.createParallelGroup().addComponent(versionLabel).addComponent(exeVersionCombo, -2, -2, -2))
            .addGap(0, 10, Integer.MAX_VALUE)
            .addComponent(processButton)
      );
      tabbedPane = new JTabbedPane();
      tabbedPane.addTab("Main", null, mainPanel);
      JPanel instantPanel = new JPanel();
      GroupLayout instantLayout = new GroupLayout(instantPanel);
      instantPanel.setLayout(instantLayout);
      instantLayout.setAutoCreateGaps(true);
      instantLayout.setAutoCreateContainerGaps(true);
      File[] yoyoDirs = new File(FileSystemView.getFileSystemView().getDefaultDirectory().getAbsolutePath() + "/YoYoGames").listFiles();
      ArrayList detectedGames = new ArrayList();
      if (yoyoDirs != null) {
         for (File gameDir : yoyoDirs) {
            File[] matches = gameDir.listFiles(new FilenameFilter() {
               @Override
               public boolean accept(File dir, String name) {
                  return name.endsWith("g61") || name.endsWith("g70");
               }
            });
            if (matches != null && matches.length > 0) {
               detectedGames.add(new DetectedGame(matches[0]));
            }
         }
      }

      JLabel gamesLabel = new JLabel("Detected Games:");
      gameList = new JList<>(detectedGames.toArray());
      gameList.setSelectionMode(0);
      JLabel outputLabel = new JLabel("Output to:");
      targetField = new JTextField();
      browseButton = new JButton("Browse");
      browseButton.addActionListener(uiActionListener);
      decompileButton = new JButton("Decompile");
      decompileButton.addActionListener(uiActionListener);
      JScrollPane gameListScroll = new JScrollPane(gameList);
      instantLayout.setHorizontalGroup(
         instantLayout.createParallelGroup()
            .addComponent(gamesLabel)
            .addComponent(gameListScroll)
            .addGroup(instantLayout.createSequentialGroup().addComponent(outputLabel).addComponent(targetField, -1, 150, Integer.MAX_VALUE).addComponent(browseButton))
            .addComponent(decompileButton)
      );
      instantLayout.setVerticalGroup(
         instantLayout.createSequentialGroup()
            .addComponent(gamesLabel)
            .addComponent(gameListScroll)
            .addGap(10)
            .addGroup(instantLayout.createParallelGroup().addComponent(outputLabel).addComponent(targetField, -2, -2, -2).addComponent(browseButton))
            .addGap(15, 15, Integer.MAX_VALUE)
            .addComponent(decompileButton)
      );
      tabbedPane.addTab("Instant Play", null, instantPanel);
      mainFrame = new JFrame("GM Decompiler v" + VERSION);
      mainFrame.setDefaultCloseOperation(3);
      GroupLayout rootLayout = new GroupLayout(mainFrame.getContentPane());
      rootLayout.setAutoCreateGaps(true);
      rootLayout.setAutoCreateContainerGaps(true);
      mainFrame.setLayout(rootLayout);
      rootLayout.setHorizontalGroup(
         rootLayout.createParallelGroup()
            .addGroup(rootLayout.createSequentialGroup().addComponent(aboutButton).addComponent(helpButton))
            .addComponent(tabbedPane, -1, -2, Integer.MAX_VALUE)
      );
      rootLayout.setVerticalGroup(
         rootLayout.createSequentialGroup()
            .addGroup(rootLayout.createParallelGroup().addComponent(aboutButton).addComponent(helpButton))
            .addComponent(tabbedPane, -1, -2, Integer.MAX_VALUE)
      );
      mainFrame.pack();
      mainFrame.setMinimumSize(mainFrame.getSize());
      mainFrame.setLocationByPlatform(true);
      mainFrame.setVisible(true);
   }

   // $VF: renamed from: C () void
   static void decompileGameData() throws IOException, DataFormatException {
      updateProgress(-1, "Decrypting");
      File gedFile = GmFileUtils.replaceExtension(getSourceFile(), ".ged");
      if (!gedFile.exists()) {
         throw new IOException(
            "Can't find the ged file. Make sure that for <name>.dat,\nthere is <name>.ged in the same folder."
         );
      }

      GmStreamReader gedReader = new GmStreamReader(gedFile);
      String[] fileNames = GmFileUtils.readExeExtensionInfo(gedReader, false);
      gedReader.close();
      ByteArrayOutputStream decryptedBuffer = new ByteArrayOutputStream();
      BinaryWriter bufferWriter = new BinaryWriter(decryptedBuffer);
      GmFileUtils.copyWithDecryption(new GmStreamReader(getSourceFile()), bufferWriter, 0, false, false);
      bufferWriter.flush();
      GmStreamReader bufferReader = new GmStreamReader(new ByteArrayInputStream(decryptedBuffer.toByteArray()));
      GmFileUtils.extractDeflatedFiles(getSourceFile(), bufferReader, fileNames);
   }

   // $VF: renamed from: c () void
   static void showLicensePrompt() {
      String licenseText = "Before you use this software you MUST agree to the following license:\n\nBEGIN LICENSE\n\nCopyright (C) 2008 Clam\n\nThis software is provided AS-IS and may\nonly be redistributed on the condition\nthat no modifications are made to the\noriginal package.\nNo warranty, support, responsibility or\naccountability - either express or implied -\nis provided for any direct or indirect loss,\nharm, or damage caused as a result of using\nthis software. This includes any license\nviolations of other software that a user\nmay commit by using this software.\n\nEND LICENSE\n\nDo you agree to the terms and conditions in this license?";
      if (JOptionPane.showConfirmDialog(mainFrame, licenseText, "About", 0) == 1) {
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
            String path = sourceChooser.getSelectedFile().getAbsolutePath();
            sourceField.setText(path);
            String extension = path.substring(path.length() - 3);

            for (int i = 0; i < FILE_TYPES[0].length; i++) {
               if (FILE_TYPES[0][i].equals(extension)) {
                  typeCombo.setSelectedIndex(i);
                  break;
               }

               if (i == FILE_TYPES[0].length - 1) {
                  typeCombo.setSelectedIndex(-1);
               }
            }

            boolean isExe = extension.equals("exe");
            exeVersionCombo.setEnabled(isExe);
            if (isExe) {
               autoDetectExeVersion();
            }
         }
      }
   }

   // $VF: renamed from: A () void
   static void decompileToGm7() throws IOException {
      updateProgress(-1, "Decrypting");
      GmStreamReader reader = new GmStreamReader(getSourceFile());
      BinaryWriter writer = new BinaryWriter(GmFileUtils.replaceExtension(getSourceFile(), ".gm7"));
      GmFileUtils.copyWithDecryption(reader, writer, 8, true, true);
      reader.close();
      writer.close();
   }

   // $VF: renamed from: a () void
   static void autoDetectExeVersion() {
      GmStreamReader reader = null;

      try {
         reader = new GmStreamReader(getSourceFile());
         reader.mark(Integer.MAX_VALUE);
         int b = reader.read();
         reader.reset();

         while (b != -1) {
            if (reader.readInt() == 1234321) {
               int version = reader.readInt();
               int versionIdx = Arrays.binarySearch(EXE_MAGIC_NUMBERS, version);
               if (versionIdx >= 0) {
                  exeVersionCombo.setSelectedIndex(versionIdx);
                  return;
               }
            }

            reader.reset();
            b = reader.read();
            reader.mark(Integer.MAX_VALUE);
         }

         exeVersionCombo.setSelectedIndex(-1);
      } catch (IOException ex) {
         typeCombo.setSelectedIndex(-1);
         exeVersionCombo.setSelectedIndex(-1);
      } finally {
         try {
            if (reader != null) {
               reader.close();
            }
         } catch (IOException closeEx) {
            showError(closeEx.getMessage());
            closeEx.printStackTrace();
         }
      }
   }
}
