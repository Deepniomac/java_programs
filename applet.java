import java.awt.*;
import java.awt.event.*;
import javax.swing.JFrame;
import javax.swing.JPanel;

class applet extends JPanel implements ItemListener {
    Choice f, c;

    public applet() {
        f = new Choice();
        f.add("Serif"); f.add("Monospaced");

        c = new Choice();
        c.add("White"); c.add("Yellow");

        add(f); add(c);

        f.addItemListener(this);
        c.addItemListener(this);
    }

    public void itemStateChanged(ItemEvent e) {
        if (c.getSelectedItem().equals("Yellow"))
            setBackground(Color.yellow);
        else
            setBackground(Color.white);

        repaint();
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.setFont(new Font((String)f.getSelectedItem(), Font.BOLD, 20));
        g.drawString("Hello", 50, 80);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple Applet");
        frame.add(new applet());
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}