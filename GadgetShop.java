/**
 * Write a description of class GadgetShop here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// This brings libraries to the program like layout.  
import java.awt.*;

// This brings libraries to the program like actionEvent and actionListener.
import java.awt.event.*;

// This brings libraries to the program like JFrame, JPanel, JButton, JTextField, JLabel, JOptionPane.
import javax.swing.*;

// This will import the Java utility library files. This is used for ArrayList in this program.
import java.util.*;

// GadgetShop implements ActionListener, so it can respond to button clicks.
public class GadgetShop implements ActionListener 
{
// Main program starts here. 
public static void main(String[] args)
    {
        // Constructor used to build GUIs.
        new GadgetShop();
    }

// Button controller 
public void actionPerformed(ActionEvent e)
{
  // e.getSource tells which button is pressed. When buttonClear is pressed, clearTextBox() method is called.
  if (e.getSource() == buttonClear) 
        {
             // This is a clearTextBox method calling. 
            clearTextBox(); 
        }
  // When buttonAddMobile is pressed, addMobile() method is called.
        else if (e.getSource() == buttonAddMobile)
        {
            // This is an addMobile method calling. 
            addMobile();
        }
  // When buttonAddMP3 is pressed, addMP3() method is called.
        else if (e.getSource() == buttonAddMP3)
        {
            // This is an addMP3 method calling. 
            addMP3();
        }
  // When buttonDisplayAll is pressed, displayAll() is called.
        else if (e.getSource() == buttonDisplayAll)
        {
            // This is a displayAll method calling.
            displayAll();
        }
  // When buttonMakeACall is pressed, makeCall() is called. 
        else if (e.getSource() == buttonMakeACall)
        {
            // This is a makeCall method calling.
            makeCall();
        }
  // WhenButtonDownloadMusic is pressed, downloadMusic() is called.
        else if (e.getSource() == buttonDownloadMusic)
        {
            // This is a downloadMusic method calling.
            downloadMusic();
        }  
}

// This is a list that stores all gadgets added in the shop. it stores in Mobile and MP3 objects. Both are subclasses of Gadget. 
    private ArrayList<Gadget> gadgets;    
// These are all the textboxes that holds user input in the GUI.
    private JTextField modelField;
    private JTextField priceField;
    private JTextField weightField;
    private JTextField sizeField;
    private JTextField creditField;
    private JTextField memoryField;
    private JTextField phoneField;
    private JTextField durationField;
    private JTextField downloadField;
    private JTextField displayField;

// These are all the buttons that triggers a feature. 
    private JButton buttonAddMobile;
    private JButton buttonAddMP3;
    private JButton buttonClear;
    private JButton buttonDisplayAll;
    private JButton buttonMakeACall;
    private JButton buttonDownloadMusic;

// This is a constructor called GadgetShop.
    public GadgetShop()
    {
    // This is an empty list. 
    gadgets = new ArrayList<Gadget>();
    // This gives the title for the gadget as 'Gadget Shopping'.
    JFrame frame = new JFrame("Gadget Shopping");
    // This is a close button that will exit the program. 
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    // This will set the size as 700 x 550. 
    frame.setSize(700, 550);
    // Part of Java swing package, which holds a group of components so it can be displayed in the frame.
    JPanel p = new JPanel();
    // GridLayout with 2 columns. 
    p.setLayout(new GridLayout(0,2));
    
    // Empty textboxes ready for input. 
    modelField = new JTextField();
    priceField = new JTextField();
    weightField = new JTextField();
    sizeField = new JTextField();
    creditField = new JTextField();
    memoryField = new JTextField();
    phoneField = new JTextField();
    durationField = new JTextField();
    downloadField = new JTextField();
    displayField = new JTextField();
    
    // label in column 1.
    p.add(new JLabel("Model"));
    // textbox in column 2.
    p.add(modelField);
    // label in column 1.
    p.add(new JLabel("Price"));
    // textbox in column 2.
    p.add(priceField);
    // label in column 1.
    p.add(new JLabel("Weight"));
    // textbox in column 2.
    p.add(weightField);
    // label in column 1.
    p.add(new JLabel("Size"));
    // textbox in column 2.
    p.add(sizeField);
    // label in column 1.
    p.add(new JLabel("Credit"));
    // textbox in column 2. 
    p.add(creditField);
    // label in column 1.
    p.add(new JLabel("Memory"));
    // textbox in column 2.
    p.add(memoryField);
    // label in column 1.
    p.add(new JLabel("Phone No"));
    // textbox in column 2.
    p.add(phoneField);
    // label in column 1.
    p.add(new JLabel("Duration"));
    // textbox in column 2.
    p.add(durationField);
    // label in column 1.
    p.add(new JLabel("Download"));
    // textbox in column 2.
    p.add(downloadField);
    // label in column 1.
    p.add(new JLabel("Display"));
    // textbox in column 2.
    p.add(displayField);
    
    // button for 'Add Mobile'. 
    buttonAddMobile = new JButton("Add Mobile");
    // button for 'Add MP3'. 
    buttonAddMP3 = new JButton("Add MP3");
    // button for 'Clear'. 
    buttonClear = new JButton("Clear");
    // button for 'Display all'. 
    buttonDisplayAll = new JButton("Display all");
    // button for 'Make A Call'. 
    buttonMakeACall = new JButton("Make A Call");
    // button for 'Download Music'. 
    buttonDownloadMusic = new JButton("Download Music");
    
    // buttonAddMobile links to actionPerformed.
    buttonAddMobile.addActionListener(this);
    // buttonaddMP3 links to actionPerformed.
    buttonAddMP3.addActionListener(this);
    // buttonClear links to actionPerformed.
    buttonClear.addActionListener(this);
    // buttonDisplayAll links to actionPerformed.
    buttonDisplayAll.addActionListener(this);
    // buttonMakeACall links to actionPerformed.
    buttonMakeACall.addActionListener(this);
    // buttonDownloadMusic links to actionPerformed.
    buttonDownloadMusic.addActionListener(this);
    
    // The buttons are added to the panel and the window is shown.
    p.add(buttonAddMobile);
    p.add(buttonAddMP3);
    p.add(buttonClear);
    p.add(buttonDisplayAll);
    p.add(buttonMakeACall);
    p.add(buttonDownloadMusic);
    
    // Add to the frame.
    frame.add(p);
    // This makes it visible in the GUI.
    frame.setVisible(true);
    }
    
    // This method takes user input from text field. 
    private String getModel()
    {
        // No conversion.
        return modelField.getText();
        }
    // This method takes user input from text field.
    private double getPrice()
    {
        // Converts the text into a double.
        return Double.parseDouble(priceField.getText());
    }
    // This method takes user input from text field.
    private int getWeight()
    {
        // Converts the text into an integer.
        return Integer.parseInt(weightField.getText());
        }
    // This method take user input from text field.
    private String getSize()
    {
        // No conversion.
        return sizeField.getText();
        }
        // This method take user input from text field.
        private int getCredit()
        {
            // Converts the text into an integer.
            return Integer.parseInt(creditField.getText());
        }
        // This method take user input from text field.
        private int getMemory()
        {
            // Converts the text into an integer.
            return Integer.parseInt(memoryField.getText());
        }
        // This method take user input from text field.
        private String getPhone()
        {
            // No conversion.
            return phoneField.getText();
        }
        // This method take user input from text field.
        private int getDuration()
        {
            // Converts the text into an integer.
            return Integer.parseInt(durationField.getText());
        }
        // This method take user input from text field. 
        private int getDownload()
        {
            // Converts the text into an integer.
            return Integer.parseInt(downloadField.getText());
        }
        // getDisplay method. 
        private int getDisplay()
        {
            // Creates a variable index with invalid value of -1. 
            int index = -1;
            // This reads the value from the display text field in the GUI.
            String text = displayField.getText();
            // Converts the text into a number.
            try
        {
        // This converts the text into a number.
        index = Integer.parseInt(text);
            // This checks if the number is outside the list range. 
            if (index < 0 || index >= gadgets.size())
            {
                // If the number is invalid, a pop-up message appears.
                JOptionPane.showMessageDialog(null, "Display number is out of range");
                // Resets the index to -1 again.
                index = -1;
            }
        }
        // This is a catch block exeucted when the user enters something that cannot be converted into a number.
        catch (NumberFormatException e)
        {
             // A pop-up message appears with the display number has to be an integer.
            JOptionPane.showMessageDialog(null, "Display number has to be an integer");
            // Resets the index to -1 again, and indicates an error.
            index = -1;
        }
            // Returns an index.
            return index;
        }
        // This method clears all text boxes.
        private void clearTextBox()
        {
           // All textboxes are cleared.
           modelField.setText("");
           priceField.setText("");
           weightField.setText("");
           sizeField.setText("");
           creditField.setText("");
           memoryField.setText("");
           phoneField.setText("");
           durationField.setText("");
           downloadField.setText("");
           displayField.setText("");
        }
        // This is the function addMobile.
        private void addMobile()
        {
            // Assigning the getModel() method to the variable model1, model reads the text in the model textfield.
            String model1 = getModel();
            // Assigning the getSize() method to the variable size1, size reads the text in the size textfield.
            String size1 = getSize();
            // Checks whether the model field is empty.
            if (model1 == "")
            {
                 // This is a dialog box that displays "The model is needed".
                JOptionPane.showMessageDialog(null, "The model is needed");
                // This stops the method, no mobile object will be created. 
                return;
            }
            // Checks if the size field is empty.
            if (size1 == "")
            {
                // This is a dialog box that displays "The size is needed".
                JOptionPane.showMessageDialog(null, "The size is needed");
                // This stops the method if the size is missing. 
                return;
            }
            // Reads the input for priceField and converts it from text into a double.
            double price1 = Double.parseDouble(priceField.getText());
            // Reads the input for weightField and converts it from text into an integer. 
            int weight1 = Integer.parseInt(weightField.getText());
            // Reads the input for creditField and converts it from text into an integer. 
            int credit1 = Integer.parseInt(creditField.getText());
            // This creates the object Mobile and sends the value to Mobile constructor. 
            Mobile m = new Mobile(model1, price1, weight1, size1, credit1);
            // Adds the new mobile object into the ArrayList called gadgets.
            gadgets.add(m);
            // This is the dialog box that displays "The mobile is added".
            JOptionPane.showMessageDialog(null, "The mobile is added");
        }
        // This is the function addMP3().
        public void addMP3()
        {
            // Assigning the getModel() method to the variable model1, model reads the text in the model textfield.
            String model1 = getModel();
            // Assigning the getSize() method to the variable size1, size reads the text in the size textfield.
            String size1 = getSize();
            // Checks whether the model field is empty.
            if (model1 == "")
            {
                // This is a dialog box that displays "The model is needed".
                JOptionPane.showMessageDialog(null, "The model is needed");
                // This stops the method, no mobile object will be created. 
                return;
            }
            // Checks if the size field is empty. 
            if (size1 == "")
            {
                // This is a dialog box that displays "The size is needed".
                JOptionPane.showMessageDialog(null, "The size is needed");
                // This stops the method if the size is missing, so no MP3 is created. 
                return;
            }
            // Reads the input for priceField and converts it from text into a double.
            double price1 = Double.parseDouble(priceField.getText());
            // Reads the input for weightField and converts it from text into an integer. 
            int weight1 = Integer.parseInt(weightField.getText());
            // Reads the input for memoryField and converts it from text into an integer.
            int memory1 = Integer.parseInt(memoryField.getText());
            // This creates the object MP3 and sends the value to MP3 constructor. 
            MP3 ob1 = new MP3(model1, price1, weight1, size1, memory1);
            // Adds the new MP3 object into the ArrayList called gadgets.
            gadgets.add(ob1);
            // This is the dialog box that displays "MP3 is added". 
            JOptionPane.showMessageDialog(null, "MP3 is added");
        }
        // This is the displayAll method.
        private void displayAll()
        {
            // This will keep looping while i is less than the number of items in gadgets.
            for (int i = 0; i < gadgets.size(); i++)
            {
                // It shows the current index i.
                System.out.println("Display number is" +i);
                // Get the gadget at position i and call the gadgets display() method.
                gadgets.get(i).display();
            }
        }
         // This is the private method for makeCall(). 
         private void makeCall()
    {
        // The getDisplay method stores the returned value in index.
        int index = getDisplay();
        // Gets the gadget at that index from the list.
        Gadget g = gadgets.get(index);
        // This checks if this is not a Mobile. 
        if (!(g instanceof Mobile))
        {
            // This is a dialog box with a message "That gadget is not a Mobile". 
            JOptionPane.showMessageDialog(null, "That gadget is not a Mobile");
            // Stops the method.
            return;
        }
        // Reads the phone number from the text field.
        String number = getPhone();
        // Reads the duration from the text field.
        int duration = getDuration();
        // Checks if the user left phone field empty.
        if (number.equals(""))
        {
            // This is a dialog box with a message "Phone number is required".
            JOptionPane.showMessageDialog(null, "Phone number is required");
            // Stops the method.
            return;
        }
        // Checks if the duration is invalid.
        if (duration <= 0)
        {
            // This is a dialog box with a message "Duration must be a positive number".
            JOptionPane.showMessageDialog(null, "Duration must be a positive number");
            // Stops the method.
            return;
        }
        // Creates an object Mobile and converts g into a Mobile object. 
        Mobile mobile = (Mobile) g;
        // Using mobile function to call.
        mobile.call(number, duration);
    }
    // This is the private method for downloadMusic(). 
    private void downloadMusic()
    {
        // Reads the number from the display text box.
        int index = getDisplay();
        // Gets the gadget at that index from the ArrayList. 
        Gadget g = gadgets.get(index);
        // Check if the object is MP3.
        if (!(g instanceof MP3))
        {
            // This is a dialog box with a message "That gadget is not an MP3".
            JOptionPane.showMessageDialog(null, "That gadget is not an MP3");
            // Stops the method.
            return;
        }
        // Reads the download text box and converts it into an integer.
        int size = getDownload(); 
        // Checks if the size is negative.
        if (size < 0)
        {
            // This is a dialog box with a message "Download has to be positive".
            JOptionPane.showMessageDialog(null, "Download has to be positive");
            // Stops the method.
            return;
        }
        // Converts g into type MP3 object.
        MP3 mp3 = (MP3) g;
        // Call the method in MP3 class.
        mp3.download_music(size);
    }
}