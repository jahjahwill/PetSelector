import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PetSelector extends JFrame implements ActionListener {

    private JRadioButton bird, cat, dog, rabbit, pig;
    private ButtonGroup group;

    public PetSelector() {
        setTitle("Pet Selector");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Create radio buttons
        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        // Group them so only one can be selected
        group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        // Add action listeners
        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        // Add to frame
        add(bird);
        add(cat);
        add(dog);
        add(rabbit);
        add(pig);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String selectedPet = "";

        if (bird.isSelected()) selectedPet = "Bird";
        else if (cat.isSelected()) selectedPet = "Cat";
        else if (dog.isSelected()) selectedPet = "Dog";
        else if (rabbit.isSelected()) selectedPet = "Rabbit";
        else if (pig.isSelected()) selectedPet = "Pig";

        JOptionPane.showMessageDialog(this, 
                "You selected: " + selectedPet);
    }

    public static void main(String[] args) {
        new PetSelector();
    }
}