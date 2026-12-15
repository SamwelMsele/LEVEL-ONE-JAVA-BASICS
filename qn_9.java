public class qn_9{
    public static void main(String[] args) {
        System.out.println("Convert a number of seconds (e.g.3725) into hours, minutes and seconds (1h 2m 5s)");
        int a = 3725;
        int b = 3600;
        int c = 60;
        int e = a/b;
        int f = (a%b)/c;
        int g = a%c;
        System.out.print("="+e+"h "+f+"mins "+g+"secs");
    }
}