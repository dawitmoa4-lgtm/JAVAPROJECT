import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentForm extends JFrame {

    CardLayout card = new CardLayout();
    JPanel mainPanel = new JPanel(card);

    // Personal info fields
    JTextField nameField, ageField, emailField;

    // Education info fields
	
    JTextField uniField, courField, yearField;

    public StudentForm() {
        setTitle("Personal Information");
		
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        mainPanel.add(personalPanel(), "personal");
        mainPanel.add(educationPanel(), "education");

        add(mainPanel);
        card.show(mainPanel, "personal");
        setVisible(true);
    }

    // -------- PAGE 1 ----------
    JPanel personalPanel() {
        JPanel p = new JPanel(new GridLayout(4, 2, 5, 5));

        nameField = new JTextField();
        ageField = new JTextField();
        emailField = new JTextField();

        JButton next = new JButton("Next");
        next.addActionListener(e ->{
		setTitle("Education Information");
		card.show(mainPanel, "education");
		});
		

        p.add(new JLabel("Full Name:"));
        p.add(nameField);
        p.add(new JLabel("Age:"));
        p.add(ageField);
        p.add(new JLabel("Email:"));
        p.add(emailField);
        p.add(new JLabel(""));
        p.add(next);

        return p;
    }

    // -------- PAGE 2 ----------
    JPanel educationPanel() {
        JPanel p = new JPanel(new GridLayout(4, 2, 5, 5));

        uniField = new JTextField();
        courField = new JTextField();
	  yearField = new JTextField();
         
        JButton back = new JButton("Back");
        JButton submit = new JButton("Submit");

        back.addActionListener(e -> {
		setTitle("Personal Information"); 
			
		card.show(mainPanel, "personal");
		});
        submit.addActionListener(e -> saveData());

        p.add(new JLabel("School/University:"));
        p.add(uniField);
        p.add(new JLabel("Degree/Course:"));
        p.add(courField);
		p.add(new JLabel("Year Graduated:"));
        p.add(yearField);
        p.add(back);
        p.add(submit);

        return p;
    }

    // -------- SAVE TO DATABASE ----------
    void saveData() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/DAVE", "root", ""
            );

            String q1 = "INSERT INTO personal_info(name, age, email) VALUES (?,?,?)";
            PreparedStatement ps1 = con.prepareStatement(q1);
            ps1.setString(1, nameField.getText());
            ps1.setInt(2, Integer.parseInt(ageField.getText()));
            ps1.setString(3, emailField.getText());
            ps1.executeUpdate();

            String q2 = "INSERT INTO education_info(School/University, Degree/Course, Year Graduated) VALUES (?,?,?)";
            PreparedStatement ps2 = con.prepareStatement(q2);
            ps2.setString(1, uniField.getText());
            ps2.setString(2, courField.getText());
            ps2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data Saved Successfully");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //     MAIN 
    public static void main(String[] args) {
        new StudentForm();
    }
}
