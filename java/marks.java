class Marks{
    public static void main(String []args){
        int m1=67;
        int m2=54;
        int m3=69;
        int m4=89;
        int m5=77;
        String check=(m1>m2 && m1>m3 && m1>m4 && m1>m5)? "Mark 1 is max":(m2>m3 && m2>m4 &&m2>m5)? "Mark 2 is max":(m3>m4 && m3>m5 )? "Mark 3 is max":(m4>m5)? "Mark 4 is max":"mark 5 is max";
    }
}