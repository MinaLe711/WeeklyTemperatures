/**
 *class WeeklyTemperatures  that encapsulates the concept of daily temperatures for a week.
 *
 * @My Tu Le
 * @26 March 2026
 */
public class WeeklyTemperatures
{
    //Should have one instance variable, an int []
    // instance variables 
    private int[] temps;
        
    //One constructor that accepts an array of seven temperatures as a parameter
    public WeeklyTemperatures(int[] t)
    {
        this.temps = new int[t.length];
        for (int i = 0; i < t.length; i++)
        {
            this.temps[i] = t[i];
        }
    }
    //Accessor, toString, and equals methods
    //accessor
    public int[] getWeeklyTemperatures()
    {
        int[] copy = new int[temps.length];
        for (int i = 0; i < temps.length; i++)
        {
            copy[i] = temps[i];
        }
        return copy;
    }
    
    //toString
    public String toString()
    {
        String result = "";
        for (int i = 0; i < temps.length; i++)
        {
            result += "Day " + (i + 1) + ": " + temps[i] + "\n";
        }
        return result;
    }
    
    //equals
    public boolean equals(WeeklyTemperatures otherWeeklyTemperatures)
    {
        for (int i = 0; i < temps.length; i++)
        {
            if (temps[i] != otherWeeklyTemperatures.temps[i])
                return false;
        }
        return true;
    }
    
    //A method called freezing() that returns how many temperatures were below freezing -> < 32
    public int freezing()
    {
        int count1 = 0;
        
        for (int i=0; i<temps.length; i++)
        {
            if (temps[i] < 32)
                count1++;
        }
        return count1;
    }
    
    //A method called hot() that returns an array of temperatures above 100 degrees
    /**Had asked chatGPT but I'm still print address memory*/
    public int[] hot()
    {        
        int count2 = 0;
    
        // đếm số phần tử > 100
        for (int i = 0; i < temps.length; i++)
        {
            if (temps[i] > 100)
                count2++;
        }
    
        int[] hotTemps = new int[count2]; //address
        int count = 0;
    
        // gán giá trị vào mảng mới
        for (int i = 0; i < temps.length; i++)
        {
            if (temps[i] > 100)
            {
                hotTemps[count] = temps[i]; 
                count++;
            }
        }
    
        return hotTemps;
    }
    
    //A method called bigChange() that returns the largest change in temperature between any two consecutive days
    public int  bigChange()
    {
        int max = 0;
        
        for (int i=1; i<temps.length; i++)
        {
            int dif = temps[i] - temps[i-1];
            
            if (dif < 0)
                dif = -dif;
            
            if (dif > max)
                max = dif;
        }
        
        return max;
    }
}