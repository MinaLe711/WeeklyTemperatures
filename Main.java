
/**
 * class Main check class WeeklyTemperatures.
 *
 * @My Tu Le
 * @26 March 2026
 */
import java.util.Arrays;

public class Main
{
    public static void main(String[] args)
    {
        int[] temps = {0, 12, 45, 75, 105, 86, 175};
        
        WeeklyTemperatures week1 = new WeeklyTemperatures(temps);
        
        //print temps
        System.out.println("Weekly temparatures: \n" + week1);
        
        //check freezing()
        System.out.println("Freezing day(s): \n" + week1.freezing());
        System.out.println();
        
        //check hot()
        System.out.println("Hot days: " + Arrays.toString(week1.hot()));
        System.out.println();
        
        //check bigChange()
        System.out.println("Big change temparature: \n" + week1.bigChange());
        System.out.println();
        
        //check equals()
        WeeklyTemperatures week2 = new WeeklyTemperatures(temps);
        System.out.println("week1 equals week2: " + week1.equals(week2));
    }
}