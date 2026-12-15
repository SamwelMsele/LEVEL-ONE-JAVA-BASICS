public class qn_7{
    public static void main(String[] args){
        System.out.println("Read the radius and print the area of the circle using Math.PI, rounded to 2 decimal places with printf.");
        double a = 3.3;
        double b = Math.PI*a*a;
        System.out.print("The area of the circle is: ");
        System.out.printf("%.2f",b);
    }
}