/**
 * Write a description of class Gadget here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Gadget
{
    private String model; 
    private double price;
    private int weight;
    private String size;
    public Gadget(String model1, double price1, int weight1, String size1)
    {
        model = model1;
        price = price1;
        weight = weight1;
        size = size1;
    }
    public String displayModel()
    {
        return model;
    }
    public double displayPrice()
    {
        return price;
    }
    public int displayWeight()
    {
        return weight;
    }
    public String displaySize()
    {
        return size;
    }
    public void display()
    {
        System.out.println("Model is = " +model);
        System.out.println("Price is = " +price);
        System.out.println("Weight is = " +weight);
        System.out.println("Size is = " +size);
    }
}