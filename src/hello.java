class hello {
    public static void main(String[]args)
    {
        int num1 = 6;
        byte by = 25;
        short sh = 1000;
        long lo = 200000000000000l;
        float fl = 5.8f ;
        double d = 125.87 ;
        char c = 'k';
        boolean bo = true;

        int num2 = 0b101;
        int num3 = 0x7f;
        //System.out.println(num3);
       // System.out.println(num2);

        float f = 125e10f ;
        //System.out.println(f);


        int a = 257 ;
        byte b = 6;
       // a=b; //conversion implicite
        //b=a; // conversion explicite
        b = (byte) a;
        System.out.println(b);
        //a>byte.MaxValue ->b=a%range(byte)
        //quand la valeur de a excede les valeur du byte donc a reçoit b



    }}

