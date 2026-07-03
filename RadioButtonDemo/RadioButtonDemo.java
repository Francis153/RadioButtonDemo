import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * RadioButtonDemo
 * Uses five radio buttons (Bird, Cat, Dog, Rabbit, Pig) to let the user
 * choose which kind of pet is displayed. Selecting a button shows a
 * simple drawn icon of that pet and pops up a message box confirming
 * the choice.
 */
public class RadioButtonDemo extends JFrame {

    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private ButtonGroup petGroup;
    private PetPanel petDisplay;

    public RadioButtonDemo() {
        setTitle("RadioButtonDemo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ---- Left panel: radio buttons ----
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));
        radioPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        birdButton   = new JRadioButton("Bird");
        catButton    = new JRadioButton("Cat");
        dogButton    = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton    = new JRadioButton("Pig");

        // Group them so only one can be selected at a time
        petGroup = new ButtonGroup();
        petGroup.add(birdButton);
        petGroup.add(catButton);
        petGroup.add(dogButton);
        petGroup.add(rabbitButton);
        petGroup.add(pigButton);

        radioPanel.add(birdButton);
        radioPanel.add(Box.createVerticalStrut(8));
        radioPanel.add(catButton);
        radioPanel.add(Box.createVerticalStrut(8));
        radioPanel.add(dogButton);
        radioPanel.add(Box.createVerticalStrut(8));
        radioPanel.add(rabbitButton);
        radioPanel.add(Box.createVerticalStrut(8));
        radioPanel.add(pigButton);

        // ---- Right panel: pet drawing ----
        petDisplay = new PetPanel();
        petDisplay.setPreferredSize(new Dimension(300, 300));
        petDisplay.setBorder(BorderFactory.createEtchedBorder());

        add(radioPanel, BorderLayout.WEST);
        add(petDisplay, BorderLayout.CENTER);

        // ---- Listener shared by all radio buttons ----
        ActionListener petListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = ((JRadioButton) e.getSource()).getText();
                petDisplay.setPet(selected);
                JOptionPane.showMessageDialog(
                        RadioButtonDemo.this,
                        "You selected: " + selected,
                        "Pet Selection",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        };

        birdButton.addActionListener(petListener);
        catButton.addActionListener(petListener);
        dogButton.addActionListener(petListener);
        rabbitButton.addActionListener(petListener);
        pigButton.addActionListener(petListener);

        // Default selection, same as the sample screenshot (Pig selected)
        pigButton.setSelected(true);
        petDisplay.setPet("Pig");

        setSize(600, 400);
        setLocationRelativeTo(null);
    }

    /**
     * Small custom panel that draws a simple picture representing
     * the currently selected pet, plus its name.
     */
    private static class PetPanel extends JPanel {
        private String pet = "Pig";

        public void setPet(String pet) {
            this.pet = pet;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int cx = w / 2;
            int cy = h / 2;

            switch (pet) {
                case "Bird":
                    g2.setColor(new Color(135, 206, 250));
                    g2.fillOval(cx - 60, cy - 40, 120, 80);          // body
                    g2.setColor(Color.ORANGE);
                    g2.fillPolygon(new int[]{cx + 60, cx + 90, cx + 60},
                                   new int[]{cy - 10, cy, cy + 10}, 3); // beak
                    g2.setColor(Color.BLACK);
                    g2.fillOval(cx + 20, cy - 25, 8, 8);              // eye
                    break;

                case "Cat":
                    g2.setColor(Color.LIGHT_GRAY);
                    g2.fillOval(cx - 50, cy - 40, 100, 90);           // head
                    g2.fillPolygon(new int[]{cx - 45, cx - 25, cx - 55},
                                   new int[]{cy - 35, cy - 35, cy - 65}, 3); // left ear
                    g2.fillPolygon(new int[]{cx + 45, cx + 25, cx + 55},
                                   new int[]{cy - 35, cy - 35, cy - 65}, 3); // right ear
                    g2.setColor(Color.BLACK);
                    g2.fillOval(cx - 20, cy - 10, 8, 8);
                    g2.fillOval(cx + 12, cy - 10, 8, 8);
                    break;

                case "Dog":
                    g2.setColor(new Color(160, 110, 70));
                    g2.fillOval(cx - 55, cy - 35, 110, 90);           // head
                    g2.fillOval(cx - 65, cy - 20, 25, 55);            // left ear
                    g2.fillOval(cx + 40, cy - 20, 25, 55);            // right ear
                    g2.setColor(Color.BLACK);
                    g2.fillOval(cx - 18, cy - 5, 8, 8);
                    g2.fillOval(cx + 10, cy - 5, 8, 8);
                    g2.fillOval(cx - 6, cy + 20, 12, 10);             // nose
                    break;

                case "Rabbit":
                    g2.setColor(Color.WHITE);
                    g2.fillOval(cx - 40, cy - 20, 80, 70);            // head
                    g2.fillOval(cx - 30, cy - 90, 18, 70);            // left ear
                    g2.fillOval(cx + 12, cy - 90, 18, 70);            // right ear
                    g2.setColor(Color.PINK);
                    g2.fillOval(cx - 26, cy - 84, 10, 55);
                    g2.fillOval(cx + 16, cy - 84, 10, 55);
                    g2.setColor(Color.BLACK);
                    g2.fillOval(cx - 15, cy + 5, 6, 6);
                    g2.fillOval(cx + 9, cy + 5, 6, 6);
                    break;

                case "Pig":
                default:
                    g2.setColor(new Color(255, 192, 203));
                    g2.fillOval(cx - 60, cy - 30, 120, 90);           // body
                    g2.fillOval(cx - 30, cy - 55, 60, 50);            // head
                    g2.setColor(Color.BLACK);
                    g2.fillOval(cx - 15, cy - 35, 6, 6);
                    g2.fillOval(cx + 5, cy - 35, 6, 6);
                    g2.setColor(new Color(255, 160, 180));
                    g2.fillOval(cx - 12, cy - 15, 24, 15);            // snout
                    break;
            }

            g2.setColor(Color.DARK_GRAY);
            g2.setFont(new Font("SansSerif", Font.BOLD, 18));
            FontMetrics fm = g2.getFontMetrics();
            String label = pet;
            g2.drawString(label, cx - fm.stringWidth(label) / 2, h - 20);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RadioButtonDemo().setVisible(true));
    }
}
