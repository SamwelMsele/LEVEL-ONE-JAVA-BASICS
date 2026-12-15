public class qn_10{
    public static void main(String[] args) {
        System.out.println("Show the difference between 7/2, 7.0/2 and (double)7/2, and explain why the results differ");
        int a = 7/2;
        double b = (7.0)/2;
        double c= 7/2;
        System.out.println("a is: "+a+", b is: "+b+", c is: "+c);
        System.out.print("All three differ because 'a' is an integer not handling decimal points, 'b' is already defined to have an integer on its decimal place and 'c' is a double meaning has decimal place but no any integer is on decimal place maybe if it could be described");
    }
}