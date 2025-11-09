import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.jar.JarEntry;

public class WinForm {
    public static void Bai1(){
        JFrame f = new JFrame("Counter"); //creating instance of JFrame
        JButton b = new JButton("click"); //creating instance of JButton
        b.setBounds(80,80,100,40);
        f.add(b); //adding button in JFrame
        AtomicInteger count = new AtomicInteger(0);
        JLabel label = new JLabel("Click count: "+count);
        label.setBounds(200, 80, 200, 40);
        f.add(label);

        f.setSize(300,200);
        f.setLayout(null);
        f.setVisible(true); //making the frame visible
        b.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                label.setText("Click count: "+count.incrementAndGet());
            }
        });
    }

    public static void Bai2(){
        JFrame f = new JFrame("SimpleCalculator");
        JLabel label1 = new JLabel("Num1:");
        label1.setBounds(10,0,100,20);
        JLabel label2 = new JLabel("Num2:");
        label2.setBounds(10,30,100,20);
        JLabel label3 = new JLabel("Result:");
        label3.setBounds(10,60,100,20);
        f.add(label1);
        f.add(label2);
        f.add(label3);
        JTextField txt1 = new JTextField();
        txt1.setBounds(200, 0, 160, 20);
        JTextField txt2 = new JTextField();
        txt2.setBounds(200, 30, 160, 20);
        JTextField txt3 = new JTextField();
        txt3.setBounds(200, 60, 160, 20);
        txt3.setEnabled(false);
        f.add(txt1);
        f.add(txt2);
        f.add(txt3);

        JButton plus = new JButton("+");
        plus.setBounds(50,100,50,50);
        plus.setActionCommand("plus");
        JButton minus = new JButton("-");
        minus.setBounds(110,100,50,50);
        minus.setActionCommand("minus");
        JButton multiply = new JButton("*");
        multiply.setBounds(170,100,50,50);
        multiply.setActionCommand("multiply");
        JButton divide = new JButton("/");
        divide.setBounds(230,100,50,50);
        divide.setActionCommand("divide");
        f.add(plus);
        f.add(minus);
        f.add(multiply);
        f.add(divide);

        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event){
                try{
                    int num1 = Integer.parseInt(txt1.getText());
                    int num2 = Integer.parseInt(txt2.getText());
                    double result = 0;
                    
                    String action = event.getActionCommand();
                    switch (action) {
                        case "plus": result = num1 + num2;
                            break;
                        case "minus": result = num1 - num2;
                            break;
                        case "multiply": result = num1 * num2;
                            break;
                        case "divide": result = num1/num2 * 1.0;
                            break;
                    }
                    txt3.setText(String.valueOf(result));
                } catch(NumberFormatException e){
                    JOptionPane.showMessageDialog(null, "Nhập sai dữ liệu");
                }
            }
        };

        plus.addActionListener(listener);
        minus.addActionListener(listener);
        multiply.addActionListener(listener);
        divide.addActionListener(listener);

        f.setLayout(null);
        f.setSize(400, 200);
        f.setVisible(true);
    }

    public static void Bai3(){
        JFrame f = new JFrame("Change BackgroundColor");
        String[] colors = {"White", "Green", "Blue", "Yellow", "Red"};
        JComboBox combo = new JComboBox(colors);
        combo.setBounds(100, 50, 200, 40);
        
        combo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                String selectedColor = String.valueOf(combo.getSelectedItem()).toUpperCase();

                Color newColor;
                switch (selectedColor) {
                    case "WHITE": newColor = Color.WHITE; break;
                    case "GREEN": newColor = Color.GREEN; break;
                    case "BLUE": newColor = Color.BLUE; break;
                    case "YELLOW": newColor = Color.YELLOW; break;
                    case "RED": newColor = Color.RED; break;
                    default: newColor = Color.GRAY; break;
                }
                f.getContentPane().setBackground(newColor);
            }
        });

        f.add(combo);
        f.setLayout(null);
        f.setSize(400, 200);
        f.setVisible(true);
    }

    public static ImageIcon getScaledImage(String path, int width, int height){
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    public static void Bai4(){
        JFrame f = new JFrame("RadioButtonDemo");
        JRadioButton fish = new JRadioButton("Fish");
        JRadioButton cat = new JRadioButton("Cat");
        JRadioButton dog = new JRadioButton("Dog");
        JRadioButton rabbit = new JRadioButton("Rabbit");
        JRadioButton pig = new JRadioButton("Pig");

        fish.setBounds(10, 20, 100,20);
        cat.setBounds(10, 50, 100,20);
        dog.setBounds(10, 80, 100,20);
        rabbit.setBounds(10, 110, 100,20);
        pig.setBounds(10, 140, 100,20);

        ButtonGroup group = new ButtonGroup();
        group.add(fish);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        f.add(fish);
        f.add(cat);
        f.add(dog);
        f.add(rabbit);
        f.add(pig);
        
        JLabel lb = new JLabel();
        lb.setBounds(200, 30, 200, 200);

        lb.setHorizontalAlignment(SwingConstants.CENTER);  
        lb.setVerticalAlignment(SwingConstants.CENTER); 

        fish.addActionListener(e ->  lb.setIcon(getScaledImage("fish.jpg", 200, 200)));
        cat.addActionListener(e ->  lb.setIcon(getScaledImage("cat.jpg", 200, 200)));
        pig.addActionListener(e ->  lb.setIcon(getScaledImage("pig.jpg", 200, 200)));
        rabbit.addActionListener(e ->  lb.setIcon(getScaledImage("rabbit.jpg", 200, 200)));
        dog.addActionListener(e ->  lb.setIcon(getScaledImage("dog.jpg", 200, 200)));

        f.add(lb);
        f.setSize(500, 300);
        f.setLayout(null);
        f.setVisible(true);
    }

    public static void Bai5(){
        JFrame f = new JFrame("Food Ordering");
        JLabel menu = new JLabel("Menu");
        menu.setBounds(30, 30, 100, 20);

        //checkboxes
        JCheckBox pizza = new JCheckBox("Pizza ($25)");
        pizza.setBounds(50, 50, 200, 20);
        JCheckBox burger = new JCheckBox("Burger ($20)");
        burger.setBounds(50, 90, 200, 20);
        JCheckBox tea = new JCheckBox("Tea ($5)");
        tea.setBounds(50, 130, 200, 20);
        JCheckBox coffee = new JCheckBox("Coffee ($10)");
        coffee.setBounds(50, 170, 200, 20);
        //add those checkboxes into an array
        JCheckBox[] checkboxes = {
            pizza, burger, tea, coffee 
        };

        //button order
        JButton order = new JButton("Order");
        order.setBounds(50, 200, 100, 20);

        order.addActionListener(e->{
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

            int total = 0;
            JLabel row;
            for(JCheckBox checkbox : checkboxes){
                if(checkbox.isSelected()){
                    String item = checkbox.getText();
                    row = new JLabel();
                    switch (item) {
                        case "Pizza ($25)":
                            row.setText("Pizza: $25");
                            total+=25;
                            break;
                        case "Burger ($20)":
                            row.setText("Burger: $20");
                            total+=20;

                            break;
                        case "Tea ($5)":
                            row.setText("Tea: $5");
                            total+=5;
                            break;
                        case "Coffee ($10)":
                            row.setText("Coffee: $10");
                            total+=10;
                            break;
                    }
                    panel.add(row);
                }
            }

            panel.add(new JLabel("-----------------"));
            panel.add(new JLabel("Total: $"+total));

            JOptionPane.showMessageDialog(null, panel);

            
        });

        f.add(menu);
        f.add(pizza);
        f.add(burger);
        f.add(tea);
        f.add(coffee);
        f.add(order);

        f.setSize(300, 300);
        f.setLayout(null);
        f.setVisible(true);
    }

    public static void Bai6(){
        JFrame f = new JFrame();
        JLabel label = new JLabel("PhoneBook");
        label.setBounds(150, 20, 100, 30);

        String column[] = {"Name", "Phone no"};
        DefaultTableModel model = new DefaultTableModel(column, 0); // Chỉ tạo cột, không có dữ liệu ban đầu
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 60, 400, 500);

        JButton add_btn = new JButton("Add Contact");
        add_btn.setBounds(20, 570, 190, 30);
        JButton delete_btn = new JButton("Delete Contact");
        delete_btn.setBounds(220, 570, 190, 30);

        add_btn.addActionListener(e->{
            model.addRow(new Object[]{"", ""});
        });

        delete_btn.addActionListener(e->{
            model.removeRow(table.getSelectedRow());
        });

        f.add(label);
        f.add(scrollPane);
        f.add(add_btn);
        f.add(delete_btn);

        f.setSize(500, 650);
        f.setLayout(null);
        f.setVisible(true);
    }

    public static void Bai7(){
        JFrame f = new JFrame();
       JLabel label = new JLabel("Hello Java!");
       label.setBounds(100, 50, 100, 30);
       JMenuBar menuBar = new JMenuBar();
       JMenu mauchu = new JMenu("Mau chu");
       JMenu maunen = new JMenu("Mau nen");

       JMenuItem mauxanh_txt = new JMenuItem("Xanh");
       JMenuItem mauvang_txt = new JMenuItem("Vang");
       JMenuItem maudo_txt = new JMenuItem("Do");

       JMenuItem mauxanh_bg = new JMenuItem("Xanh");
       JMenuItem mauvang_bg = new JMenuItem("Vang");
       JMenuItem maudo_bg = new JMenuItem("Do");
    
       mauchu.add(mauxanh_txt);
       mauchu.add(mauvang_txt);
       mauchu.add(maudo_txt);

       maunen.add(mauxanh_bg);
       maunen.add(mauvang_bg);
       maunen.add(maudo_bg);

       menuBar.add(mauchu);
       menuBar.add(maunen);

       // mau chu
       mauxanh_txt.addActionListener(e->{
        label.setForeground(Color.BLUE);
       });
       mauvang_txt.addActionListener(e->{
        label.setForeground(Color.YELLOW);
       });
       maudo_txt.addActionListener(e->{
        label.setForeground(Color.RED);
       });

       // mau nen
       mauxanh_bg.addActionListener(e->{
        f.getContentPane().setBackground(Color.BLUE);
       });
       mauvang_bg.addActionListener(e->{
        f.getContentPane().setBackground(Color.YELLOW);
       });
       maudo_bg.addActionListener(e->{
        f.getContentPane().setBackground(Color.RED);
       });

       f.setJMenuBar(menuBar);
       f.add(label);

       f.setSize(300, 300);
       f.setLayout(null);
       f.setVisible(true);
    }

    public static void Bai8(){
        JFrame f = new JFrame("Button example");
        JLabel label = new JLabel("Enter Name: ");
        JTextField txt = new JTextField();
        JButton submit_btn = new JButton("Submit");

        label.setBounds(10, 20, 100, 20);
        txt.setBounds(120, 20, 150, 20);
        submit_btn.setBounds(80, 50, 100, 20);

        submit_btn.addActionListener(e->{
            JOptionPane.showMessageDialog(null, "Hello "+txt.getText()); 
        });

        f.add(label);
        f.add(txt);
        f.add(submit_btn);

        f.setSize(300, 150);
        f.setLayout(null);
        f.setVisible(true);
    }

    public void Bai9(){
        JFrame f = new JFrame("Simple JCheckbox Example");
        JLabel quesLB = new JLabel("Which language do you know");
        JCheckBox javaCB = new JCheckBox("Java");
        JCheckBox cCB = new JCheckBox("C");
        JCheckBox cppCB = new JCheckBox("C++");
        JButton submit_btn = new JButton("OK");
        JLabel resultLB = new JLabel();
        JCheckBox[] checkboxes = {javaCB, cCB, cppCB};
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(quesLB);
        panel.add(javaCB);
        panel.add(cCB);
        panel.add(cppCB);
        panel.add(submit_btn);
        panel.add(resultLB);

        // submit_btn.addActionListener(e->{
        //     $
        // });
        // f.add(panel);
        // f.setSize(300, 200);
        // f.setLocationRelativeTo(null);
        // f.setVisible(true);
    }

    private double tinh(int x, int n){
        double s = 0;
        for(int i = 0; i <= n; i++)
            s+=Math.pow(x, i);
        return s;
    }

    public void Bai10(){
        JFrame f = new JFrame("Tính biểu thức S");
        JLabel nLbl = new JLabel("Nhập n: ");
        JLabel xLbl = new JLabel("Nhập x: ");
        JLabel kquaLbl = new JLabel("Nhập kết quả: ");
        JTextField nTxt = new JTextField();
        JTextField xTxt = new JTextField();
        JTextField kquaTxt = new JTextField();
        JButton tinhBtn = new JButton("Tính");

        nLbl.setBounds(10, 20, 100, 20);
        nTxt.setBounds(120, 20, 150, 20);
        xLbl.setBounds(10, 50, 100, 20);
        xTxt.setBounds(120, 50, 150, 20);
        kquaLbl.setBounds(10, 80, 100, 20);
        kquaTxt.setBounds(120, 80, 150, 20);
        tinhBtn.setBounds(80, 110, 100, 20);

        tinhBtn.addActionListener(e->{
            try{
                int n = Integer.parseInt(nTxt.getText());
                int x = Integer.parseInt(xTxt.getText());
                kquaTxt.setText(String.valueOf(tinh(x, n)));

            }catch(NumberFormatException ex){
                ex.printStackTrace();
            }
        });

        f.add(nLbl);
        f.add(xLbl);
        f.add(kquaLbl);
        f.add(nTxt);
        f.add(xTxt);
        f.add(kquaTxt);
        f.add(tinhBtn);

        f.setSize(300, 200);
        f.setLayout(null);
        f.setVisible(true);
    }

    
    public void main(String[] args){
        // WinForm w = new WinForm();
        // w.Bai10();
        final int a = 10, b = 20;
        // while(a<b)
        //     System.out.println("helo");
        System.out.println("world");
    }
}