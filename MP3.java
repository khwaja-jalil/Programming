/**
 * Write a description of class MP3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MP3 extends Gadget
{
    private int memory;
    public MP3(String model1, double price1, int weight1, String size1, int memory1)
    {
        super(model1, price1, weight1, size1);
        memory = memory1;
    }
    public void download_music(int size)
    {
        if (memory >= size)
        {
            memory = memory - size;
            System.out.println("Downloaded music");
        }
        else
        {
            System.out.println("There is not enough memory space to download");
        }
    }

    public void delete_music(int size)
    {
        memory = memory + size;
        System.out.println("The music is deleted");
    }
    public int displayMemory()
    {
        return memory;
    }
    public void display ()
    {
        super.display();
        System.out.println("Memory is" +memory);
    }
}