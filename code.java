
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Main extends JFrame {
    JTextField nameField, mobileField, addressField;
    JRadioButton maleBtn, femaleBtn;
    JComboBox<String> day, month, year;
    JCheckBox terms;

    Connection conn;

    public Main() {
        setTitle("Registration Form");
        setSize(400,400);
        setLayout(new GridLayout(10,2));

        nameField = new JTextField();
        mobileField = new JTextField();
        addressField = new JTextField();

        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(maleBtn);
        bg.add(femaleBtn);

        day = new JComboBox<>();
        for(int i=1;i<=31;i++) day.addItem(""+i);
        month = new JComboBox<>(new String[]{"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"});
        year = new JComboBox<>();
        for(int i=1980;i<=2025;i++) year.addItem(""+i);

        terms = new JCheckBox("Accept Terms and Conditions");

        JButton submit = new JButton("Submit");
        JButton reset = new JButton("Reset");

        add(new JLabel("Name"));
        add(nameField);
        add(new JLabel("Mobile"));
        add(mobileField);
        add(new JLabel("Gender"));
        JPanel g = new JPanel();
        g.add(maleBtn); g.add(femaleBtn);
        add(g);
        add(new JLabel("DOB"));
        JPanel d = new JPanel();
        d.add(day); d.add(month); d.add(year);
        add(d);
        add(new JLabel("Address"));
        add(addressField);
        add(terms);
        add(new JLabel(""));
        add(submit);
        add(reset);

        try {
            conn = DriverManager.getConnection("jdbc:sqlite:reg.db");
            Statement st = conn.createStatement();
            st.execute("CREATE TABLE IF NOT EXISTS users(name TEXT,mobile TEXT,gender TEXT,dob TEXT,address TEXT)");
        } catch(Exception e){ e.printStackTrace(); }

        submit.addActionListener(e -> saveData());
        reset.addActionListener(e -> resetForm());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void saveData() {
        if(!terms.isSelected()){ JOptionPane.showMessageDialog(this,"Please accept terms"); return; }
        try {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO users VALUES(?,?,?,?,?)");
            ps.setString(1, nameField.getText());
            ps.setString(2, mobileField.getText());
            ps.setString(3, maleBtn.isSelected()? "Male":"Female");
            ps.setString(4, day.getSelectedItem()+"-"+month.getSelectedItem()+"-"+year.getSelectedItem());
            ps.setString(5, addressField.getText());
            ps.execute();
            JOptionPane.showMessageDialog(this,"Saved!");
        } catch(Exception ex){ ex.printStackTrace(); }
    }

    void resetForm() {
        nameField.setText("");
        mobileField.setText("");
        addressField.setText("");
        maleBtn.setSelected(false);
        femaleBtn.setSelected(false);
        day.setSelectedIndex(0);
        month.setSelectedIndex(0);
        year.setSelectedIndex(0);
        terms.setSelected(false);
    }

    public static void main(String[] args){ new Main(); }
}
