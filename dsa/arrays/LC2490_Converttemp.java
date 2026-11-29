//https://leetcode.com/problems/convert-the-temperature/?envType=problem-list-v2&envId=math

public class LC2490_Converttemp {
    public double[] convertTemperature(double celsius) {
        double[] arr=new double[2];
        arr[0]=celsius+273.15;
        arr[1]=celsius*1.80+32.00;
        return arr;
    }
}

