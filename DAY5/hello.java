package DAY5;

public class hello {
    public static void main(String[] args){
        //pattern printing

        //example 1 : solid square pattern
        int n = 4;

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        //example 2 : solid traingel
        int n = 5;

        for(int row = 1; row <= n; row++){
            for(int col = 1; col <= row; col++){
                System.out.print("* ");
            }
            System.out.println();
        }


        //example 3 : solid rhombus pattern
        int n = 5;

        for(int row = 1; row <= n; row++){
            //space
            for(int col = 1; col <= n-row; col++){
                System.out.print(" ");
            }
            //stars
            for(int col = 1; col <= n; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
        
        //example 4 : inverted right-angle traingle

        int n = 5;

        for(int row = 1; row <= n; row++){
            for(int col = 1; col <= n-row+1; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
