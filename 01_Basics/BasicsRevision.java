public class BasicsRevision {

    public static void main(String args[]) {
        int a = 5;
        String s = "Samarth";
        char c = 'd';
        double d = 45.5433355;
        float f = 3.14f;
        long l = 6444656646L;
        boolean b = true;
        // this is used to comment
        /* this is used to do
        give multi line
        */
        int a1 = 45;
        long a2 = 5647498579358L;
        float a3 = 3.144f;
        double a4 = 678.8998;
        String a5 = "Sam";
        char a6 = 'S';
        boolean a7 = false;
        //this is used for comment in java;
        /* this is used for
        multiline comment
        */
        System.out.println("Hii");
        System.out.println("He said,\"I am fine\"."); // this is escape sequence.It starts with \

        System.out.println("------------------------------------------------------------");


        Scanner sc = new Scanner(System.in);
        int i3 = sc.nextInt();
        //Before string input use sc.next(); to clear the buffer, created by sc.nextInt();
        sc.next();
        String s4 = sc.nextLine();
        char c4 = sc.next().charAt(0);
        System.out.println(c4);

        System.out.println("------------------------------------------------------------");

        int r4 = 45;
        float r5 = (int)r4;                // this is Type/Implicit Conversion
        System.out.println(r5);

        int r6 = 567;
        float f6 = r6;                      // SMALL ----> BIG
        System.out.println(f6);

        double d5 = 6575.978;             // this is Type Casting/Explicit Conversion
        int e5 = (int)d5;                 // BIG -----> SMALL
        System.out.println(e5);           // May cause data loss

        System.out.println("------------------------------------------------------------");


    }
}
