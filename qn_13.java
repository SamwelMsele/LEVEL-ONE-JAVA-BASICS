public class qn_13{
    public static void main(String[] args) {
        System.out.println("(Challenge) Print the sum of the digits of a 4-digit number using only / and %");
        int a = 9981;
        int b = (a/1000);
        int c = (a/100)%10;
        int d = (a/10)%10;
        int e = (a/1)%10;
        System.out.print(b+c+d+e);
    }
}