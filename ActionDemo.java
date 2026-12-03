import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class ActionDemo extends JFrame implements ActionListener {
    private JTextField tf;
    private JButton bt;

    public ActionDemo(String title) {
        super(title);
        tf = new JTextField();
        bt = new JButton("Clique aqui!");
        add(tf, BorderLayout.SOUTH);
        add(bt, BorderLayout.NORTH);
        setSize(240, 240);
        bt.addActionListener(this);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (tf.getText().equals("Ação solicitada!")) {
            tf.setText("");
        } else {
            tf.setText("Ação!");
        }
    }

    public static void main(String[] args) {
        new ActionDemo("Mina primeira janela que trata eventos...");
    }
}