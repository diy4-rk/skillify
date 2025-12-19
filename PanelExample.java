import java.awt.*;

public class PanelExample {
    public static void main(String[] args) {
        Frame frame = new Frame("Panel with GridLayout");

        Panel panel = new Panel();
        panel.setLayout(new GridLayout(2, 2));

        panel.add(new Button("One"));
        panel.add(new Button("Two"));
        panel.add(new Button("Three"));
        panel.add(new Button("Four"));

        frame.add(panel);
       frame.setSize(300, 200);
        frame.setVisible(true);


    }
}