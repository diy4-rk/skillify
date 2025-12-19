import java.awt.*;
import java.applet.Applet;

public class ButtonGrid extends Applet {
    public void init() {
        // Sets up a 3 rows by 2 columns grid
        setLayout(new GridLayout(3, 2));

        // Add 6 buttons sequentially (1 to 6)
        add(new Button("1"));
        add(new Button("2"));
        add(new Button("3"));
        add(new Button("4"));
        add(new Button("5"));
        add(new Button("6"));
    }
}