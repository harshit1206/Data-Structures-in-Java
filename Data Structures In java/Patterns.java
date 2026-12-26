public class Patterns {
    static void pattern1(int num){
        for(int i = 0;i<num;i++){
            for(int j = 0;j<num;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern2(int num){
        for(int i = 0;i<num;i++){
            for(int j = 0;j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern3(int num){
        for(int i = 0;i<num;i++){
            for(int j = num;j>i;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern4(int num){
        for(int i = 0;i<=num;i++){
            for(int j = 1;j<i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    static void pattern5(int n){
        for (int i = 1; i < 2 * n; i++) {
            int stars = i <= n ? i : 2 * n - i;

            for (int j = 1; j <= stars; j++)
                System.out.print("*");

            System.out.println();
        }
        }
    static void pattern6(int n){
        for(int i = 1;i<=n;i++){
            for(int j = n;j>i;j--){
                System.out.print(" ");
            }
            for(int k = 0;k<i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern7(int n){
        for(int i = 1;i<=n;i++){
            for(int j = 0;j<i;j++){
                System.out.print(" ");
            }
            for(int k = n;k>i;k--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern28(int n){
        for(int i = 1;i<2*n;i++){

        }
    }
    public static void main(String[] args) {

        pattern7(4);
    }
}
