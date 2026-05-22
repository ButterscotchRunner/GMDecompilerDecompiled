import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

// $VF: renamed from: n
class MainActionListener implements ActionListener {
   @Override
   public void actionPerformed(ActionEvent e) {
      if (e.getSource() == GmDecompiler.helpButton) {
         String aboutMessage = "GM Decompiler v"
            + GmDecompiler.VERSION
            + "\n\n"
            + "This major update contains:\n"
            + "- Support for decompiling Instant Play games\n"
            + "(Games are auto-detected)\n"
            + "- Extraction of extensions from executables\n"
            + "(a bug has been fixed from 2.0)\n"
            + "- Extraction of a couple of other details,\n"
            + "such as the game icon\n"
            + "- A shiny new interface :3\n\n"
            + "This program was made using\n"
            + "publicly documented encryption\n"
            + "and compression algorithms,\n"
            + "information gleaned from documented\n"
            + "file formats, and some common sense.\n"
            + "I'd credit the relevant people, but\n"
            + "I'm sure they'd rather not have their\n"
            + "names mentioned here.\n\n"
            + "I decided to make this tool public\n"
            + "mainly because it was leaked, but also\n"
            + "to make a point about the gmk encryption.\n"
            + "The gmk encryption was designed to stop\n"
            + "3rd party projects, and has effectively\n"
            + "achieved nothing but an annoyance to\n"
            + "these projects. Furthermore, the documenting\n"
            + "of the gmk decryption scheme led to its\n"
            + "testing on executables and hence the making\n"
            + "of this tool.";
         JOptionPane.showMessageDialog(GmDecompiler.mainFrame, aboutMessage, "About", 1);
      } else if (e.getSource() == GmDecompiler.aboutButton) {
         GmDecompiler.showLicensePrompt();
      } else if (e.getSource() == GmDecompiler.loadButton) {
         GmDecompiler.onBrowse();
      } else if (e.getSource() == GmDecompiler.processButton) {
         GmDecompiler.progressDialog = new ProgressDialog();
         GmDecompiler.workerThread = new Thread() {
            // $VF: renamed from: run () void
            @Override
            public void run() {
               GmDecompiler.onProcess();
            }

            @Override
            public void interrupt() {
               System.out.println("interrupted");
               super.interrupt();
            }
         };
         GmDecompiler.workerThread.start();
      } else if (e.getSource() == GmDecompiler.typeCombo) {
         GmDecompiler.exeVersionCombo.setEnabled(GmDecompiler.typeCombo.getSelectedIndex() == GmDecompiler.FILE_TYPES[0].length - 1);
      } else if (e.getSource() == GmDecompiler.browseButton) {
         if (GmDecompiler.gameList.getSelectedIndex() == -1) {
            GmDecompiler.showError("Choose a game first");
         } else {
            String requiredExt;
            if (((DetectedGame)GmDecompiler.gameList.getSelectedValue()).getExtension().equals("g61")) {
               requiredExt = ".gm6";
               GmDecompiler.targetChooser.setFileFilter(GmDecompiler.gmFileFilter);
            } else {
               requiredExt = ".gmk";
               GmDecompiler.targetChooser.setFileFilter(GmDecompiler.gmExtFilter);
            }

            if (GmDecompiler.targetChooser.showSaveDialog(GmDecompiler.mainFrame) == 0) {
               if (GmDecompiler.targetChooser.getSelectedFile() != null) {
                  String targetPath = GmDecompiler.targetChooser.getSelectedFile().getAbsolutePath();
                  if (!targetPath.endsWith(requiredExt)) {
                     targetPath = targetPath + requiredExt;
                  }

                  GmDecompiler.targetField.setText(targetPath);
               }
            }
         }
      } else if (e.getSource() == GmDecompiler.decompileButton) {
         GmDecompiler.progressDialog = new ProgressDialog();
         GmDecompiler.workerThread = new Thread() {
            // $VF: renamed from: run () void
            @Override
            public void run() {
               if (GmDecompiler.gameList.getSelectedIndex() == -1) {
                  GmDecompiler.showError("Choose a game first");
               } else {
                  final DetectedGame game = (DetectedGame)GmDecompiler.gameList.getSelectedValue();

                  try {
                     GmDecompiler.progressDialog.show();
                     if (game.getExtension().equals("g61")) {
                        GmDecompiler.exeToGm6(game.file, new File(GmDecompiler.targetField.getText()));
                     } else {
                        GmDecompiler.exeToGmk(game.file, new File(GmDecompiler.targetField.getText()));
                     }

                     GmDecompiler.progressDialog.dispose();
                  } catch (Exception ex) {
                     GmDecompiler.showError(ex.getMessage());
                     GmDecompiler.progressDialog.dispose();
                     ex.printStackTrace();
                     return;
                  }

                  SwingUtilities.invokeLater(
                     new Runnable() {
                        // $VF: renamed from: run () void
                        @Override
                        public void run() {
                           JOptionPane.showMessageDialog(
                              GmDecompiler.mainFrame,
                              "Game successfully decompiled.\nYou'll need to get the other files from:\n"
                                 + GmFileUtils.parentDir(game.file).getAbsolutePath()
                           );
                        }
                     }
                  );
               }
            }
         };
         GmDecompiler.workerThread.start();
      }
   }
}
