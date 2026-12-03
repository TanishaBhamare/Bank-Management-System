import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class Signup2 extends JFrame implements ActionListener {

    JComboBox comboBox, comboBox2, comboBox3, comboBox4, comboBox5;
    JTextField textPan, textAadhar;
    JRadioButton e1, e2, s1, s2;
    JButton next;
    String formno;

    Signup2(String formno) {
        this.formno = formno;
        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");

        JLabel l1 = new JLabel("Page 2: Additional Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(290, 80, 600, 40);
        add(l1);

        JLabel l2 = new JLabel("Religion:");
        l2.setFont(new Font("Raleway", Font.BOLD, 20));
        l2.setBounds(100, 140, 100, 30);
        add(l2);

        String religion[] = {"Hindu", "Muslim", "Christian", "Sikh", "Other"};
        comboBox = new JComboBox(religion);
        comboBox.setBackground(new Color(252, 208, 76));
        comboBox.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox.setBounds(300, 140, 400, 30);
        add(comboBox);

        JLabel l3 = new JLabel("Category:");
        l3.setFont(new Font("Raleway", Font.BOLD, 20));
        l3.setBounds(100, 190, 200, 30);
        add(l3);

        String category[] = {"General", "OBC", "SC", "ST", "Other"};
        comboBox2 = new JComboBox(category);
        comboBox2.setBackground(new Color(252, 208, 76));
        comboBox2.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox2.setBounds(300, 190, 400, 30);
        add(comboBox2);

        JLabel l4 = new JLabel("Income:");
        l4.setFont(new Font("Raleway", Font.BOLD, 20));
        l4.setBounds(100, 240, 200, 30);
        add(l4);

        String income[] = {"Null", "<1,50,000", "<2,50,000", "<5,00,000", "Upto 10,00,000", "Above 10,00,000"};
        comboBox3 = new JComboBox(income);
        comboBox3.setBackground(new Color(252, 208, 76));
        comboBox3.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox3.setBounds(300, 240, 400, 30);
        add(comboBox3);

        JLabel l5 = new JLabel("Educational:");
        l5.setFont(new Font("Raleway", Font.BOLD, 20));
        l5.setBounds(100, 290, 200, 30);
        add(l5);

        String education[] = {"Non-Graduate", "Graduate", "Post-Graduate", "Doctorate", "Others"};
        comboBox4 = new JComboBox(education);
        comboBox4.setBackground(new Color(252, 208, 76));
        comboBox4.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox4.setBounds(300, 290, 400, 30);
        add(comboBox4);

        JLabel l6 = new JLabel("Occupation:");
        l6.setFont(new Font("Raleway", Font.BOLD, 20));
        l6.setBounds(100, 340, 200, 30);
        add(l6);

        String occupation[] = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Others"};
        comboBox5 = new JComboBox(occupation);
        comboBox5.setBackground(new Color(252, 208, 76));
        comboBox5.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox5.setBounds(300, 340, 400, 30);
        add(comboBox5);

        JLabel l7 = new JLabel("PAN Number:");
        l7.setFont(new Font("Raleway", Font.BOLD, 20));
        l7.setBounds(100, 390, 200, 30);
        add(l7);

        textPan = new JTextField();
        textPan.setFont(new Font("Raleway", Font.BOLD, 14));
        textPan.setBounds(300, 390, 400, 30);
        add(textPan);

        JLabel l8 = new JLabel("Aadhar Number:");
        l8.setFont(new Font("Raleway", Font.BOLD, 20));
        l8.setBounds(100, 440, 200, 30);
        add(l8);

        textAadhar = new JTextField();
        textAadhar.setFont(new Font("Raleway", Font.BOLD, 14));
        textAadhar.setBounds(300, 440, 400, 30);
        add(textAadhar);

        JLabel l9 = new JLabel("Senior Citizen:");
        l9.setFont(new Font("Raleway", Font.BOLD, 20));
        l9.setBounds(100, 490, 200, 30);
        add(l9);

        s1 = new JRadioButton("Yes");
        s1.setFont(new Font("Raleway", Font.BOLD, 14));
        s1.setBackground(new Color(252, 208, 76));
        s1.setBounds(300, 490, 100, 30);
        add(s1);

        s2 = new JRadioButton("No");
        s2.setFont(new Font("Raleway", Font.BOLD, 14));
        s2.setBackground(new Color(252, 208, 76));
        s2.setBounds(450, 490, 100, 30);
        add(s2);

        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(s1);
        seniorGroup.add(s2);

        JLabel l10 = new JLabel("Existing Account:");
        l10.setFont(new Font("Raleway", Font.BOLD, 20));
        l10.setBounds(100, 540, 200, 30);
        add(l10);

        e1 = new JRadioButton("Yes");
        e1.setFont(new Font("Raleway", Font.BOLD, 14));
        e1.setBackground(new Color(252, 208, 76));
        e1.setBounds(300, 540, 100, 30);
        add(e1);

        e2 = new JRadioButton("No");
        e2.setFont(new Font("Raleway", Font.BOLD, 14));
        e2.setBackground(new Color(252, 208, 76));
        e2.setBounds(450, 540, 100, 30);
        add(e2);

        ButtonGroup existGroup = new ButtonGroup();
        existGroup.add(e1);
        existGroup.add(e2);

        next = new JButton("Next");
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(620, 640, 80, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(new Color(222, 255, 228));
        setSize(850, 750);
        setLocation(360, 40);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String religion = (String) comboBox.getSelectedItem();
        String category = (String) comboBox2.getSelectedItem();
        String income = (String) comboBox3.getSelectedItem();
        String education = (String) comboBox4.getSelectedItem();
        String occupation = (String) comboBox5.getSelectedItem();

        String pan = textPan.getText();
        String aadhar = textAadhar.getText();

        String seniorCitizen = null;
        if(s1.isSelected()) seniorCitizen = "Yes";
        else if(s2.isSelected()) seniorCitizen = "No";

        String existingAccount = null;
        if(e1.isSelected()) existingAccount = "Yes";
        else if(e2.isSelected()) existingAccount = "No";

        try {
            DBConnection con = new DBConnection();
            String q = "insert into signuptwo values('"+formno+"','"+religion+"','"+category+"','"+income+"','"+education+"','"+occupation+"','"+pan+"','"+aadhar+"','"+seniorCitizen+"','"+existingAccount+"')";
            con.statement.executeUpdate(q);

            new Signup3(formno);
            setVisible(false);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup2("");
    }
}
