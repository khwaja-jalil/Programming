/**
 * Write a description of class Mobile here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Mobile extends Gadget
{
    private int credit_amount;

    // * Constructor */
    public Mobile(String model1, double price1, int weight1, String size1, int credit_amount1)
    {
        super(model1, price1, weight1, size1);
        credit_amount = credit_amount1;  
    }
    public void credit_add(int amount1)
    {
        if (amount1 > 0)
        {
            credit_amount = credit_amount + amount1;
        }
        else
        {
            System.out.println("Invalid amount, please enter a positive amount");
        }
    }
    public void call (String number, int duration)
    {
        if (credit_amount >= duration)
        {
            System.out.println("Number dialled is " + number);
            System.out.println("Duration of call is " + duration);
            credit_amount = credit_amount - duration;
        }
        else
        {
            System.out.println("Balance is insufficient");
        }
             
    }
    public int displayCredit()
    {
        return credit_amount;
    }
    public void display()
    {
        super.display();
        System.out.println("Credit is" +credit_amount);
    }
}    