package DAY4;

public class hello {
    public static void main(String[] args) {
        // loops
        // for loop
        for (int i = 1; i <= 5; i++) {
            System.out.println("value of i is:" + i);
        }

        for (int i = 1; i <= 10; i += 1) {
            System.out.println("Ankit Jha");
        }

        for (int i = 1; i <= 10; i += 2) {
            System.out.println(i);
        }

        // Nested For Loop
        for (int i = 1; i <= 3; i++) { // Outer Loop
            for (int j = 1; j <= 3; j++) { // Inner Loop
                System.out.print("* ");
            }
            System.out.println();
        }

        // for every iteration of i there will be all 3 iteration of j
        // i -> 1 : J -> 1,2,3 //i -> 2 : J -> 1,2,3 //i -> 3 : J -> 1,2,3
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.println("i is " + i + " j is " + j);
            }
        }

        // Break Keyword
        for (int i = 1; i <= 10; i++) {
            if (i == 8) { // after 8th every iteration will kill/break //outside from the loop
                break;
            }
            System.out.println(i);
        }

        // continue keyword
        for (int i = 1; i <= 10; i++) {
            if (i == 8) { // whenever we got continue keyword it's mean that suddenly goes to the updation
                          // nd skip that iteration
                continue;
            }
            System.out.println(i);
        }

        // while loop
        int i = 1;
        while (i <= 5) {
            System.out.println(i);
            i++;
        }

        //Nested while loop
        int k = 1;
        while (k <= 3) {
            int j = 1; // declare it here
            while (j <= 3) {
                System.out.println("i is " + k + " j is " + j);
                j++;
            }
            k++;
        }

        //do-while loop
        int h = 1;
        do{
            System.out.println(h);
            h++;
        }while(h <= 0);
    }
}
