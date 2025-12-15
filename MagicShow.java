import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class MagicShow extends JFrame {

    
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);
    
    
    private JLabel lblAnimImage;
    private JLabel lblStepImage;
    private JButton btnStartStop;
    private JButton btnStep;
    
   
    private BufferedImage originalImage;
    private Timer magicTimer;
    private float hueShift = 0.0f; 

    public MagicShow() {
        super("Computer Magic Show");
        setupFrame();
        
        
        JPanel introPanel = createIntroPanel();
        JPanel appPanel = createAppPanel();
        
        
        mainPanel.add(introPanel, "Intro");
        mainPanel.add(appPanel, "App");
        
        this.add(mainPanel);
    }

    private void setupFrame() {
        this.setSize(900, 650);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); 
        this.setResizable(false);
    }

   
    private JPanel createIntroPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout()); 
        panel.setBackground(new Color(25, 25, 35)); 

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        JLabel title = new JLabel("Let me show you the Computer Magic");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(147, 112, 219)); 
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnShow = createStyledButton("Show me the magic ✨");
        btnShow.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        
        content.add(title);
        content.add(Box.createRigidArea(new Dimension(0, 30)));
        content.add(btnShow);

        panel.add(content);

        
        btnShow.addActionListener(e -> cardLayout.show(mainPanel, "App"));

        return panel;
    }

    
    private JPanel createAppPanel() {
        JPanel panel = new JPanel(null); 
        panel.setBackground(new Color(30, 30, 40));

        
        JButton btnUpload = createStyledButton("Upload Image 📂");
        btnUpload.setBounds(350, 20, 200, 40);
        panel.add(btnUpload);

        
        lblAnimImage = createPlaceholderLabel(50, 80);
        panel.add(lblAnimImage);

        btnStartStop = createStyledButton("Start Animation");
        btnStartStop.setBounds(100, 450, 200, 40);
        panel.add(btnStartStop);

       
        lblStepImage = createPlaceholderLabel(500, 80);
        panel.add(lblStepImage);

        btnStep = createStyledButton("Magic Step");
        btnStep.setBounds(550, 450, 200, 40);
        panel.add(btnStep);

       
        
        
        btnUpload.addActionListener(e -> uploadImage());

        
        magicTimer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (originalImage != null) {
                    hueShift += 0.05f; 
                    if (hueShift > 1.0f) hueShift = 0.0f;
                    lblAnimImage.setIcon(new ImageIcon(applyMagicFilter(originalImage, hueShift)));
                }
            }
        });

        btnStartStop.addActionListener(e -> {
            if (originalImage == null) {
                JOptionPane.showMessageDialog(this, "Please upload an image first!");
                return;
            }
            if (magicTimer.isRunning()) {
                magicTimer.stop();
                btnStartStop.setText("Start Animation");
                btnStartStop.setBackground(new Color(72, 61, 139));
            } else {
                magicTimer.start();
                btnStartStop.setText("Stop");
                btnStartStop.setBackground(new Color(220, 20, 60)); 
            }
        });

        
        btnStep.addActionListener(e -> {
            if (originalImage == null) {
                JOptionPane.showMessageDialog(this, "Please upload an image first!");
                return;
            }
            
            float randomShift = (float) Math.random();
            lblStepImage.setIcon(new ImageIcon(applyMagicFilter(originalImage, randomShift)));
        });

        return panel;
    }

    
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(72, 61, 139)); 
        btn.setFocusPainted(false);
        btn.setBorder(new LineBorder(Color.WHITE, 1));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
       
        btn.setOpaque(true); 
        btn.setBorderPainted(true);
        return btn;
    }

    
    private JLabel createPlaceholderLabel(int x, int y) {
        JLabel lbl = new JLabel("No Image", SwingConstants.CENTER);
        lbl.setBounds(x, y, 350, 350);
        lbl.setBorder(new LineBorder(Color.GRAY, 2));
        lbl.setForeground(Color.GRAY);
        return lbl;
    }

    
    private void uploadImage() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Images", "jpg", "png", "jpeg"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File f = chooser.getSelectedFile();
                BufferedImage rawImg = ImageIO.read(f);
                
                originalImage = resizeImage(rawImg, 350, 350);
                
                
                lblAnimImage.setIcon(new ImageIcon(originalImage));
                lblStepImage.setIcon(new ImageIcon(originalImage));
                lblAnimImage.setText("");
                lblStepImage.setText("");
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error loading image");
            }
        }
    }

    
    private BufferedImage resizeImage(BufferedImage original, int w, int h) {
        Image tmp = original.getScaledInstance(w, h, Image.SCALE_SMOOTH);
        BufferedImage dimg = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = dimg.createGraphics();
        g2d.drawImage(tmp, 0, 0, null);
        g2d.dispose();
        return dimg;
    }

    
    private BufferedImage applyMagicFilter(BufferedImage src, float hueShift) {
        int w = src.getWidth();
        int h = src.getHeight();
        BufferedImage dest = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                int rgb = src.getRGB(x, y);
                
                
                int a = (rgb >> 24) & 0xFF;
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;

                
                float[] hsb = Color.RGBtoHSB(r, g, b, null);
                
                

                float newHue = (hsb[0] + hueShift) % 1.0f;
                
                
                int newRGB = Color.HSBtoRGB(newHue, hsb[1], hsb[2]);
                
                
                int finalColor = (a << 24) | (newRGB & 0x00FFFFFF);
                
                dest.setRGB(x, y, finalColor);
            }
        }
        return dest;
    }

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
            new MagicShow().setVisible(true);
        });
    }
}