import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

// $VF: renamed from: n
class MainActionListener implements ActionListener {
   @Override
   public void actionPerformed(ActionEvent var1) {
      if (var1.getSource() == GmDecompiler.field_29) {
         String var2 = "GM Decompiler v"
            + GmDecompiler.field_28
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
         JOptionPane.showMessageDialog(GmDecompiler.field_30, var2, "About", 1);
      } else if (var1.getSource() == GmDecompiler.field_21) {
         GmDecompiler.method_64();
      } else if (var1.getSource() == GmDecompiler.field_23) {
         GmDecompiler.method_66();
      } else if (var1.getSource() == GmDecompiler.field_38) {
         GmDecompiler.field_36 = new ProgressDialog();
         GmDecompiler.field_22 = new Thread() {
            // $VF: renamed from: run () void
            @Override
            public void run() {
               GmDecompiler.method_57();
            }

            @Override
            public void interrupt() {
               System.out.println("interrupted");
               super.interrupt();
            }
         };
         GmDecompiler.field_22.start();
      } else if (var1.getSource() == GmDecompiler.field_33) {
         GmDecompiler.field_27.setEnabled(GmDecompiler.field_33.getSelectedIndex() == GmDecompiler.field_35[0].length - 1);
      } else if (var1.getSource() == GmDecompiler.field_41) {
         if (GmDecompiler.field_19.getSelectedIndex() == -1) {
            GmDecompiler.method_62("Choose a game first");
         } else {
            String var4;
            if (((DetectedGame)GmDecompiler.field_19.getSelectedValue()).method_27().equals("g61")) {
               var4 = ".gm6";
               GmDecompiler.field_20.setFileFilter(GmDecompiler.field_26);
            } else {
               var4 = ".gmk";
               GmDecompiler.field_20.setFileFilter(GmDecompiler.field_37);
            }

            if (GmDecompiler.field_20.showSaveDialog(GmDecompiler.field_30) == 0) {
               if (GmDecompiler.field_20.getSelectedFile() != null) {
                  String var5 = GmDecompiler.field_20.getSelectedFile().getAbsolutePath();
                  if (!var5.endsWith(var4)) {
                     var5 = var5 + var4;
                  }

                  GmDecompiler.field_40.setText(var5);
               }
            }
         }
      } else if (var1.getSource() == GmDecompiler.field_34) {
         GmDecompiler.field_36 = new ProgressDialog();
         GmDecompiler.field_22 = new Thread() {
            // $VF: renamed from: run () void
            @Override
            public void run() {
               if (GmDecompiler.field_19.getSelectedIndex() == -1) {
                  GmDecompiler.method_62("Choose a game first");
               } else {
                  final DetectedGame var2 = (DetectedGame)GmDecompiler.field_19.getSelectedValue();

                  try {
                     GmDecompiler.field_36.method_69();
                     if (var2.method_27().equals("g61")) {
                        GmDecompiler.method_59(var2.field_5, new File(GmDecompiler.field_40.getText()));
                     } else {
                        GmDecompiler.method_58(var2.field_5, new File(GmDecompiler.field_40.getText()));
                     }

                     GmDecompiler.field_36.dispose();
                  } catch (Exception var4) {
                     GmDecompiler.method_62(var4.getMessage());
                     GmDecompiler.field_36.dispose();
                     var4.printStackTrace();
                     return;
                  }

                  SwingUtilities.invokeLater(
                     new Runnable() {
                        // $VF: renamed from: run () void
                        @Override
                        public void run() {
                           JOptionPane.showMessageDialog(
                              GmDecompiler.field_30,
                              "Game successfully decompiled.\nYou'll need to get the other files from:\n"
                                 + GmFileUtils.method_73(var2.field_5).getAbsolutePath()
                           );
                        }
                     }
                  );
               }
            }
         };
         GmDecompiler.field_22.start();
      }
   }
}
