import java.awt.*; // Import Swing components
import javax.swing.*; // Import design/color/font tools

// Main UI Class
public class BasicCalculator {

    // Main method
    public static void main(String[] args) {

        // Create calculator window
        JFrame win = new JFrame("Basic Calculator");

        // Close app when X button is clicked
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set window size
        win.setSize(400, 600);

        // Prevent resizing
        win.setResizable(false);

        // Center window on screen
        win.setLocationRelativeTo(null);

        // Use null layout for manual positioning
        win.setLayout(null);

        // Change background color
        win.getContentPane().setBackground(new Color(35, 35, 35));

        // Create calculator display screen
        JTextField screen = new JTextField();

        // Set screen position and size
        screen.setBounds(20, 20, 350, 60);

        // Change screen font
        screen.setFont(new Font("Segoe UI", Font.BOLD, 28));

        // Align text to the right
        screen.setHorizontalAlignment(JTextField.RIGHT);

        // Make screen read-only
        screen.setEditable(false);

        // Set screen colors
        screen.setBackground(new Color(50, 50, 50));
        screen.setForeground(Color.WHITE);

        // Add padding to screen
        screen.setBorder(BorderFactory.createEmptyBorder(
                10, 10, 10, 10));

        // Add screen to window
        win.add(screen);

        // Call method to create buttons
        setupButtons(win, screen);

        // Make window visible
        win.setVisible(true);
    }

    // Method for creating calculator buttons
    public static void setupButtons(JFrame win, JTextField screen) {

        // Button width
        int bw = 80;

        // Button height
        int bh = 80;

        // Space between buttons
        int gap = 8;

        // Starting X position
        int startX = 20;

        // Starting Y position
        int startY = 100;

        // Calculator button labels
        String[] keys = {
                "C", "←", "/", "*",
                "7", "8", "9", "-",
                "4", "5", "6", "+",
                "1", "2", "3", "=",
                "0", ".", "", ""
        };

        // Counter for buttons
        int idx = 0;

        // Loop rows
        for (int row = 0; row < 5; row++) {

            // Loop columns
            for (int col = 0; col < 4; col++) {

                // Get button text
                String key = keys[idx++];

                // Skip empty spaces
                if (!key.isEmpty()) {

                    // Compute x position
                    int x = startX + col * (bw + gap);

                    // Compute y position
                    int y = startY + row * (bh + gap);

                    // Create button
                    JButton btn = new JButton(key);

                    // Set position and size
                    btn.setBounds(x, y, bw, bh);

                    // Set font
                    btn.setFont(new Font(
                            "Segoe UI",
                            Font.BOLD,
                            22));

                    // Remove border focus
                    btn.setFocusPainted(false);

                    // Number buttons
                    btn.setBackground(new Color(70, 70, 70));
                    btn.setForeground(Color.WHITE);

                    // Operator button colors
                    if (key.matches("[+\\-*/]")) {
                        btn.setBackground(
                                new Color(255, 179, 71));
                    }

                    // Equal button color
                    if (key.equals("=")) {
                        btn.setBackground(
                                new Color(76, 175, 80));
                    }

                    // Clear button color
                    if (key.equals("C")) {
                        btn.setBackground(
                                new Color(244, 67, 54));
                    }

                    // Backspace button color
                    if (key.equals("←")) {
                        btn.setBackground(
                                new Color(120, 120, 120));
                    }

                    // Add button to window
                    win.add(btn);
                }
            }
        }
    }
}