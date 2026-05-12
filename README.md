# java-project
Project Title

Freelancer Marketer Management System

Purpose of the Project

This project is used to:

Store freelancer and marketer information
Manage their details using a GUI form
Demonstrate Java OOP concepts practically
Learn Java Swing components and event handling
Technologies Used
Java
Java Swing (GUI)
OOP Concepts
ArrayList Collection
OOP Concepts Used
1. Inheritance

Freelancer and Marketer classes inherit from the Person base class.

class Freelancer extends Person
class Marketer extends Person

This means both classes reuse the properties:

name
id

from the parent class.

2. Encapsulation

Private variables are used inside classes.

Example:

private String skill;
private double projectAmount;

This protects data from direct access.

3. Method Overriding (Polymorphism)

Both child classes override the displayInfo() method.

Example:

@Override
public String displayInfo()

This changes the behavior according to object type.

4. Objects & Classes

Objects are created from classes.

Example:

Freelancer freelancer = new Freelancer(name, id, skill, amount);
Classes in the Project
1. Person Class (Base Class)
Purpose:

Stores common data for all persons.

Variables:
protected String name;
protected int id;
Method:
displayInfo()

Returns person details.

2. Freelancer Class
Inherits:

Person

Extra Variables:
private String skill;
private double projectAmount;
Purpose:

Stores freelancer information like:

skill
project payment
Example Output:
Freelancer -> ID: 1 Name: Ali Skill: Java Project Amount: $500
3. Marketer Class
Inherits:

Person

Extra Variables:
private String marketingChannel;
private double marketingBudget;
Purpose:

Stores marketer information like:

marketing platform
budget
Example:
Marketer -> ID: 2 Name: Ahmed Marketing Channel: Facebook Marketing Budget: $300
GUI Components Used
JTextField

Used for input fields.

Example:

nameField = new JTextField();
JButton

Buttons for actions.

Buttons:

Add Freelancer
Add Marketer
Show All
JLabel

Used for text labels.

Example:

new JLabel("Name:")
JFrame

Main application window.

public class JAVA extends JFrame
JOptionPane

Shows popup messages.

Example:

JOptionPane.showMessageDialog()
Data Structure Used
ArrayList

Stores all persons dynamically.

List<Person> persons = new ArrayList<>();

This can store:

Freelancer objects
Marketer objects

because both are child classes of Person.

Working of the Project
Step 1

User enters:

Name
ID
Skill
Amount
Step 2

When user clicks:

Add Freelancer

Program:

Creates Freelancer object
Adds object to ArrayList
Shows success message
Step 3

Fields are cleared automatically.

clearFields();
Current Features

✅ GUI Interface
✅ Add Freelancer
✅ OOP Concepts
✅ Data Storage in ArrayList
✅ Input Validation
✅ Popup Messages

Missing Features / Problems

Your current code has some incomplete parts.

1. Add Marketer Button Not Working

You created the button but did not write its logic.

You need:

if (e.getSource() == addMarketerBtn)
2. Show All Button Not Working

You created:

showBtn

but did not implement its functionality.

You should display all records using:

displayInfo()
3. No Database

Data is temporary.
When program closes, data is lost.

You can improve by using:

MySQL
SQLite
File Handling
GUI Layout

You used:

setLayout(new GridLayout(10, 2));

This creates rows and columns for form design.

Important Java Concepts Learned

This project teaches:

Classes & Objects
Inheritance
Polymorphism
Encapsulation
GUI Programming
Event Handling
ArrayList
Exception Handling
Future Improvements

You can add:

Database storage
Delete button
Update button
Search functionality
JTable for records
Login system
Better design using panels/colors
