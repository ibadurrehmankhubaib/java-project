import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

// ==========================
//  Base class
// ===========================
class Person {
    protected String name;
    protected int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String displayInfo() {
        return "ID: " + id + " Name: " + name;
    }
}
// ==========================
// FREELANCER CLASS
// ==========================
class Freelancer extends Person {

    private String skill;
    private double projectAmount;

    public Freelancer(String name, int id, String skill, double projectAmount) {
        super(name, id);
        this.skill = skill;
        this.projectAmount = projectAmount;
    }

    public String displayInfo() {
        return "Freelancer -> " +
                super.displayInfo() +
                " Skill: " + skill +
                " Project Amount: $" + projectAmount;
    }
}
// ==========================
// MARKETER CLASS
// ==========================
class Marketer extends Person {

    private String marketingChannel;
    private double marketingBudget;

    public Marketer(String name, int id, String marketingChannel, double marketingBudget) {
        super(name, id);
        this.marketingChannel = marketingChannel;
        this.marketingBudget = marketingBudget;
    }
    @Override
    public String displayInfo() {
        return "Marketer -> " +
                super.displayInfo() +
                " Marketing Channel: " + marketingChannel +
                " Marketing Budget: $" + marketingBudget;   
    }
}
// ==========================
// MAIN GUI CLASS
// ==========================
public class JAVA extends JFrame implements ActionListener {
    
    // ArrayList to store Persons
    List<Person> persons = new ArrayList<>();

    // GUI Components
    JTextField nameField, idField, skillField, projectAmountField, channelField, budgetField;
    JButton addFreelancerBtn, addMarketerBtn, showBtn;

    // Constructor
    public JAVA() {
        setTitle("Freelancer Marketer Management System");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(10, 2));

        // Initialize components
        nameField = new JTextField();
        idField = new JTextField();
        skillField = new JTextField();
        projectAmountField = new JTextField();
        channelField = new JTextField();
        budgetField = new JTextField();

        addFreelancerBtn = new JButton("Add Freelancer");
        addMarketerBtn = new JButton("Add Marketer");
        showBtn = new JButton("Show All");

        // Add components to frame
        add(new JLabel("Name:"));
        add(nameField);
        add(new JLabel("ID:"));
        add(idField);
        add(new JLabel("Skill (for Freelancer):"));
        add(skillField);
        add(new JLabel("Project Amount (for Freelancer):"));
        add(projectAmountField);
        add(new JLabel("Marketing Channel (for Marketer):"));
        add(channelField);
        add(new JLabel("Marketing Budget (for Marketer):"));
        add(budgetField);
        
        add(addFreelancerBtn);
        add(addMarketerBtn);
        add(showBtn);

        // Add action listeners
        addFreelancerBtn.addActionListener(this);
        addMarketerBtn.addActionListener(this);
        showBtn.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
           try {

            // Add Freelancer
            if (e.getSource() == addFreelancerBtn) {

                String name = nameField.getText();
                int id = Integer.parseInt(idField.getText());
                String skill = skillField.getText();
                double amount = Double.parseDouble(projectAmountField.getText());

                Freelancer freelancer =
                        new Freelancer(name, id, skill, amount);

                persons.add(freelancer);

                JOptionPane.showMessageDialog(this,
                        "Freelancer Added Successfully!");

                clearFields();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }
        }
    private void clearFields() {
        nameField.setText("");
        idField.setText("");
        skillField.setText("");
        projectAmountField.setText("");
        channelField.setText("");
        budgetField.setText("");
    }
}