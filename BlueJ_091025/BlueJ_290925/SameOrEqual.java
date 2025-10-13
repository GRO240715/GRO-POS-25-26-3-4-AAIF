public class SameOrEqual{
    public boolean equals (Object other) {
        return true;
    }
    public static void demoEq(){
        SameOrEqual a = new SameOrEqual();
        SameOrEqual b = a;
        System.out.println(a==b);
        System.out.println(a.equals(b));
        
    }
}