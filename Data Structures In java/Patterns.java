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
    static void pattern5(int num){
        for(int i = 0;i<2 * num - 1 ;i++){
            for(int j =i;j<i;j++){
                System.out.println("* ");
            }
        }
    }
    public static void main(String[] args) {

        pattern5(6);
    }
}
