import java.awt.Font;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.Timer;
import javax.swing.border.Border;
import javax.swing.JOptionPane;
import javax.swing.JDialog;

public class CoupDisplay extends JFrame implements ActionListener {

    private final int WIDTH = 1000;
    private final int HEIGHT = 950;
    private ImagePanel imagePanel;
    private JTextPane textArea;
    private JTextPane textArea2;
    private String base;
    private int loopslot = 0;
    private String[] files;
    private Image[] allPics;
    private ArrayList<Image> pics;
    private Timer timer;

    private static final String imageBase = "images/";

    public static void main(String args[]) {
        Coup c = new Coup();
    }

    public CoupDisplay() {
        try {
            javax.swing.SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    createGUI();
                }
            });
        } catch (Exception e) {
            System.err.println("createGUI didn't successfully complete");
        }

        init();
    }

    public void init() {
        String curDir = System.getProperty("user.dir");

        base = curDir + "/" + imageBase;
        pics = new ArrayList<Image>();
        timer = new Timer(400, this);
        // timer.setInitialDelay(1000);

        getAllImages();

        setBackground();
        // setImage("angel");
        // setMessage("Hello, and Welcome!");
    }

    public void createGUI() {
        setMaximumSize(new Dimension(WIDTH, HEIGHT));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(WIDTH, HEIGHT));
        Container contentPane = this.getContentPane();
        contentPane.setLayout(new GridBagLayout());
        contentPane.setBackground(Color.white);

        imagePanel = new ImagePanel();
        int width = 270;
        int height = 350;
        imagePanel.setPreferredSize(new Dimension(width, height));
        imagePanel.setMinimumSize(new Dimension(width, height));
        imagePanel.setBorder(BorderFactory.createLineBorder(Color.black, 2));
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 1;
        c.gridy = 1;
        contentPane.add(imagePanel, c);

        textArea = new JTextPane();
        textArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setPreferredSize(new Dimension(width, height / 2));
        scroll.setSize(new Dimension(width, height / 2));
        textArea.setPreferredSize(new Dimension(width, height / 2));
        textArea.setSize(new Dimension(width, height / 2));
        Font f = new Font(Font.SANS_SERIF, Font.BOLD, 16);
        textArea.setFont(f);

        textArea2 = new JTextPane();
        textArea2.setEditable(false);
        JScrollPane scroll2 = new JScrollPane(textArea2);
        scroll2.setPreferredSize(new Dimension(width, height / 4));
        scroll2.setSize(new Dimension(width, height / 4));
        textArea2.setPreferredSize(new Dimension(width, height / 4));
        textArea2.setSize(new Dimension(width, height / 4));
        textArea2.setFont(f);

        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridwidth = 2;
        c.gridx = 0;
        c.gridy = 2;
        c.ipady = 20;
        contentPane.add(scroll, c);

        c.gridy = 3;
        contentPane.add(scroll2, c);

        setLocationRelativeTo(null);
        setVisible(true);
        // toFront();
        setAlwaysOnTop(true);
        setAlwaysOnTop(false);
    }

    private void setBackground() {
        Image backImage = createImage(base + "background.png", "");
        Border bkgrnd = new CentredBackgroundBorder(backImage);
        ((JComponent) getContentPane()).setBorder(bkgrnd);
    }

    public void setBackground2(String Input) {
        Image backImage = createImage(base + Input, "");
        Border bkgrnd = new CentredBackgroundBorder(backImage);
        ((JComponent) getContentPane()).setBorder(bkgrnd);
        getContentPane().repaint();
    }

    protected Image createImage(String path, String description) {
        return new ImageIcon(path, description).getImage();
    }

    public void setImage(String mood) {
        timer.stop();
        pics.clear();
        getImages(mood);
        timer.start();
    }

    public void actionPerformed(ActionEvent e) {
        loopslot++;

        if (loopslot >= pics.size()) {
            loopslot = 0;
        }

        imagePanel.repaint();

        if (loopslot == pics.size()) {
            timer.restart();
        }
    }

    public void getAllImages() {
        File dir = new File(base);
        files = dir.list();
        allPics = new Image[files.length];
        for (int i = 0; i < files.length; i++) {
            // System.err.println(files[i]);
            allPics[i] = createImage(base + files[i], "");

        }
        // System.err.println(pics.size());
    }

    public void getImages(final String role) {

        for (int i = 0; i < files.length; i++) {
            if (files[i].startsWith("card_" + role)) {
                pics.add(allPics[i]);
            }
        }
        // System.err.println(pics.size());
    }

    public void setMessage(String message) {
        String current = textArea.getText();
        textArea.setText(current + "\n" + message);
        textArea.select(current.length(), (current.length() + message.length() + 1));
    }

    public void setHP(int HP, int Sat) {
        textArea2.setText("You have: " + HP + " HP, \n" + "You have: " + Sat + " Saturation.");
    }

    // The following 2 methods are vibe-coded:
    public int showChoiceDialog(String question, String firstOption, String secondOption) {
        Object[] options = { firstOption, secondOption };
        JOptionPane pane = new JOptionPane(
                question,
                JOptionPane.QUESTION_MESSAGE,
                JOptionPane.DEFAULT_OPTION,
                null,
                options,
                options[0]);

        JDialog dialog = pane.createDialog(this, "Coup: The Card Game");
        dialog.setLocation(getX() + getWidth() + 10, getY() + 40);
        dialog.setVisible(true);

        Object choice = pane.getValue();
        if (firstOption.equals(choice)) {
            System.out.println(firstOption);
            return 0;
        } else if (secondOption.equals(choice)) {
            System.out.println(secondOption);
            return 1;
        }
        return -1;
    }

        public int showChoiceDialog7(String question, String firstOption, String secondOption, String thirdOption, String fourthOption, String fifthOption, String sixthOption, String seventhOption) {
        Object[] options = { firstOption, secondOption, thirdOption, fourthOption, fifthOption, sixthOption, seventhOption };
        JOptionPane pane = new JOptionPane(
                question,
                JOptionPane.QUESTION_MESSAGE,
                JOptionPane.DEFAULT_OPTION,
                null,
                options,
                options[0]);

        JDialog dialog = pane.createDialog(this, "Coup: The Card Game");
        dialog.setLocation(getX() + getWidth() + 10, getY() + 40);
        dialog.setVisible(true);

        Object choice = pane.getValue();
        if (firstOption.equals(choice)) {
            System.out.println(firstOption);
            return 0;
        } else if (secondOption.equals(choice)) {
            System.out.println(secondOption);
            return 1;
        } else if (thirdOption.equals(choice)) {
            System.out.println(thirdOption);
            return 2;
        }else if (fourthOption.equals(choice)) {
            System.out.println(fourthOption);
            return 3;
        }else if (fifthOption.equals(choice)) {
            System.out.println(fifthOption);
            return 4;
        }else if (sixthOption.equals(choice)) {
            System.out.println(sixthOption);
            return 5;
        }else if (seventhOption.equals(choice)) {
            System.out.println(seventhOption);
            return 6;
        }
        return -1;
    }

    public void showContinueDialog(String question) {
        Object[] options = { "Continue" };
        JOptionPane pane = new JOptionPane(
                question,
                JOptionPane.INFORMATION_MESSAGE,
                JOptionPane.DEFAULT_OPTION,
                null,
                options,
                options[0]);

        JDialog dialog = pane.createDialog(this, "Coup: The Card Game");
        dialog.setLocation(getX() + getWidth() + 10, getY() + 40);
        dialog.setVisible(true);
    }

    public class ImagePanel extends JPanel {
        public ImagePanel() {
            super();
        }

        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (pics.size() > 0) {
                g.drawImage(pics.get(loopslot), 0, 0, this.getWidth(), this.getHeight(), null);
            }
        }

    }

    public class CentredBackgroundBorder implements Border {
        private final Image image;

        public CentredBackgroundBorder(Image image) {
            this.image = image;
        }

        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.drawImage(image, 0, 0, CoupDisplay.this.getWidth(), CoupDisplay.this.getHeight(), null);
        }

        public Insets getBorderInsets(Component c) {
            return new Insets(0, 0, 0, 0);
        }

        public boolean isBorderOpaque() {
            return true;
        }
    }
}
