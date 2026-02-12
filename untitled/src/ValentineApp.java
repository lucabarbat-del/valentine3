
import javax.swing.*;
import java.awt.*;

public class ValentineApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ValentineApp().createMainWindow());
    }

    private void createMainWindow() {

        JFrame frame = new JFrame("Valentine 💘");
        frame.setSize(900, 900);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        ImageIcon backgroundIcon = new ImageIcon("src/slytherin jpg.png");
        JLabel background = new JLabel(backgroundIcon);
        background.setLayout(null); // IMPORTANT - fără layout

        // TEXT
        JLabel label = new JLabel("Do you wanna be my Valentine? ");
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setForeground(Color.BLACK);
        label.setBounds(275, 50,400, 40);
        background.add(label);

        // ====== BUTOANE REDIMENSIONATE ======

        ImageIcon yesIcon = new ImageIcon("src/yes.png");
        ImageIcon noIcon = new ImageIcon("src/no.png");

        Image yesImg = yesIcon.getImage().getScaledInstance(
                yesIcon.getIconWidth() / 2,
                yesIcon.getIconHeight() / 2,
                Image.SCALE_SMOOTH
        );

        Image noImg = noIcon.getImage().getScaledInstance(
                noIcon.getIconWidth() / 2,
                noIcon.getIconHeight() / 2,
                Image.SCALE_SMOOTH
        );

        JButton yesButton = new JButton(new ImageIcon(yesImg));
        JButton noButton = new JButton(new ImageIcon(noImg));

        yesButton.setBorderPainted(false);
        yesButton.setContentAreaFilled(false);
        yesButton.setFocusPainted(false);

        noButton.setBorderPainted(false);
        noButton.setContentAreaFilled(false);
        noButton.setFocusPainted(false);

        yesButton.setBounds(325, 150,
                yesImg.getWidth(null),
                yesImg.getHeight(null));

        noButton.setBounds(365, 300,
                noImg.getWidth(null),
                noImg.getHeight(null));

        background.add(yesButton);
        background.add(noButton);

        // ====== ACTIUNI ======

        // YES - deschide fereastra 2 si inchide prima
        yesButton.addActionListener(e -> {
            openSecondWindow();
            frame.dispose(); // inchide prima fereastra
        });

        // NO - fuge random
        noButton.addActionListener(e -> {
            int maxX = background.getWidth() - noButton.getWidth();
            int maxY = background.getHeight() - noButton.getHeight();

            int newX = (int) (Math.random() * maxX);
            int newY = (int) (Math.random() * maxY);

            noButton.setLocation(newX, newY);
        });

        frame.setContentPane(background);
        frame.setVisible(true);
    }



    private void openSecondWindow() {

        JFrame newFrame = new JFrame("Yaaay 💖");
        newFrame.setSize(900, 900);
        newFrame.setLocationRelativeTo(null);

        ImageIcon backgroundIcon = new ImageIcon("src/slytherin jpg.png");
        JLabel background = new JLabel(backgroundIcon);
        background.setLayout(new BorderLayout());

        ImageIcon gifIcon = new ImageIcon("src/cute-cat.gif");
        JLabel gifLabel = new JLabel(gifIcon);
        gifLabel.setHorizontalAlignment(SwingConstants.CENTER);

        background.add(gifLabel, BorderLayout.CENTER);

        newFrame.setContentPane(background);
        newFrame.setVisible(true);
    }
}
