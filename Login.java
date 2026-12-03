import java.awt.*;
import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JLabel label1, label2, label3;
    JTextField textField2;

    JPasswordField passwordField2;

    JButton button1,button2,button3;

    Login() {
        setSize(850, 480);
        setTitle("Bank Management System - Login");

        // Set layout first
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ==== Background Image (add first so it's behind everything) ====
        String bgPath = "E:\\Bank Management System\\images\\backbg.png"; 
        ImageIcon bgIcon = new ImageIcon(bgPath);
        Image bgScaled = bgIcon.getImage().getScaledInstance(850, 480, Image.SCALE_SMOOTH);
        JLabel bgLabel = new JLabel(new ImageIcon(bgScaled));
        bgLabel.setBounds(0, 0, 850, 480);
        add(bgLabel);

        // ==== Bank Logo ====
        String imagePath = "E:\\Bank Management System\\images\\bank.png"; 
        ImageIcon i1 = new ImageIcon(imagePath);
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(350, 10, 100, 100);
        bgLabel.add(image);

        // ==== Card Image ====
        String cardPath = "E:\\Bank Management System\\images\\card.png"; 
        ImageIcon cardIcon = new ImageIcon(cardPath);
        Image cardScaled = cardIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel cardLabel = new JLabel(new ImageIcon(cardScaled));
        cardLabel.setBounds(630, 350, 100, 100);
        bgLabel.add(cardLabel);

        // ==== Welcome Text ====
        label1 = new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("Arial", Font.BOLD, 38));
        label1.setBounds(230, 125, 450, 40);
        bgLabel.add(label1);

        // ==== Card Number Label ====
        label2 = new JLabel("Card No:");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("Arial", Font.BOLD, 28));
        label2.setBounds(150, 190, 150, 30);
        bgLabel.add(label2);

        // ==== Card Number Field ====
        textField2 = new JTextField(15);
        textField2.setBounds(325, 190, 230, 30);
        textField2.setFont(new Font("Arial", Font.BOLD, 14));
        bgLabel.add(textField2);

        // ==== PIN Label ====
        label3 = new JLabel("PIN:");
        label3.setForeground(Color.WHITE);
        label3.setFont(new Font("Arial", Font.BOLD, 28));
        label3.setBounds(150, 250, 150, 30);
        bgLabel.add(label3);

        // ==== PIN Field ====
        passwordField2 = new JPasswordField(15);
        passwordField2.setBounds(325, 250, 230, 30);
        passwordField2.setFont(new Font("Arial", Font.BOLD, 14));
        bgLabel.add(passwordField2);

        button1 = new JButton("SIGN IN");
        button1.setFont(new Font("Arial",Font.BOLD,14));
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setBounds(300,300,100,30);
        button1.addActionListener(this);
        bgLabel.add(button1);

        button2 = new JButton("CLEAR");
        button2.setFont(new Font("Arial", Font.BOLD, 14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setBounds(430, 300, 100, 30);
        button2.addActionListener(this);
        bgLabel.add(button2);

        button3 = new JButton("SIGN UP");
        button3.setFont(new Font("Arial", Font.BOLD, 14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setBounds(300, 350, 230, 30);
        button3.addActionListener(this);
        bgLabel.add(button3);



        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            if (e.getSource() == button1){
                DBConnection con = new DBConnection();
                String cardno = textField2.getText();
                String pin = passwordField2.getText();
                String q = "select * from login where card_number ='"+cardno+"' and pin = '"+pin+"'";
                ResultSet resultset = con.statement.executeQuery(q);
                if(resultset.next()){
                    setVisible(false);
                    new main_class(pin);
                }else{
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
                }


            }else if (e.getSource() == button2){
                textField2.setText("");
                passwordField2.setText("");
                
            }else if (e.getSource() == button3){
                new Signup();
                setVisible(false);

              

            }

            

        }catch (Exception E){
            E.printStackTrace();
        }

        
    }

    public static void main(String[] args) {
        new Login();
    }
}
