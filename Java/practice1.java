import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.*;
import java.awt.event.*;

public class practice1 {
    public static void main(String[] args){
        JTextField inputTxt = new JTextField();
        JTextField resultTxt = new JTextField();

        JButton calBtn = new JButton("Tính");
        calBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                float result = S(Integer.parseInt(inputTxt.getText()));
                resultTxt.setText(String.valueOf(result));
            }
        });
    }
}
