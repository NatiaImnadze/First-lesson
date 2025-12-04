package org.example;

public class Main {
    static void main(String[] args) {

        String studentName = "Natia";
        String studentLastName = "Imnadze";

        int studentAge = 25;
        char certificateType = 'A';
        double finalScore = 94.5;

        System.out.println("სტუდენტის სახელი არის " + studentName + " და გვარი არის " + studentLastName);
        System.out.println("ჩემი სტუდენტი არის " + studentAge + " წლის");
        System.out.println("ჩემმა სტუდენტმა კურსი დაასრულა " + certificateType + " შეფასებით");
        System.out.println("სტუდენტმა მიიღო " + finalScore + " ქულა");

        int x = 5;
        int y = 3;
        System.out.println(x + y);

        int a = 6;
        int b = 4;
        int c1 = a - b;
        int c2 = a * b;
        System.out.println(c1);
        System.out.println(c2);


        int d = 9;
        int e = 2;
        int f1 = d / e;
        int f2 = d % e;
        System.out.println(f1);
        System.out.println(f2);


        int g = 7;
        int h = 6;

        g++;
        h--;

        System.out.println(g);
        System.out.println(h);

        int m = 7;
        int n = 3;

        double p = (double) m / n;
        System.out.println(p);

        int k = 5;
        k = k + 3;
        System.out.println(k);

        int j = 6;
        j -= 3;
        System.out.println(j);

        int r = 7;
        int s = 7;

        boolean t = r == s;
        boolean v = r < s;
        boolean w = r >= s;

        System.out.println(t);
        System.out.println(v);
        System.out.println(w);


        String firstName = "Lela";
        String lastName = "Gabelaia";

        System.out.println(firstName + " " + lastName);

        float score = 95.5f;
        System.out.println(score);


    }
}
