import javax.swing.*;
import java.awt.*;

public class ButtonGridSwing {
    public static void main(String[] args) {
        JFrame frame = new JFrame("GridLayout Example");
        frame.setLayout(new GridLayout(3, 2));

        for (int i = 1; i <= 6; i++) {
            frame.add(new JButton(String.valueOf(i)));
        }

        frame.setSize(300, 200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}