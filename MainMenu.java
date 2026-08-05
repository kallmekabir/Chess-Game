import java.awt.*;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class MainMenu {
    
    public static void main(String[] args) {

        //Adding image icons
        ImageIcon icon = new ImageIcon("bishop.JPG");

        //Label for displaying text, images etc.
        JLabel label = new JLabel();
        label.setText("Main Menu");
        //label.setIcon(icon);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.TOP);
        label.setFont(new Font("RetroByte",Font.BOLD,20));
        label.setForeground(Color.ORANGE);

        //Frame
        JFrame frame = new JFrame("Chess Simulation");
        frame.setSize(500,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(label);
        frame.setVisible(true);//Important to have this in the end because orde matters
    }

}