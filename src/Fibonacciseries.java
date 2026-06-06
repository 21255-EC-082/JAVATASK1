public class Fibonacciseries {
    public static void main(String[] args) {
        int n = 10, t1 = 0, t2 = 1;//variable declaration
        System.out.print("Fibonacci series:");
        for (int i = 0; i <= n; i++) {//i from 0 to n
            System.out.print(t1 + "");//here t1 plus i value is printed as t1
            int sum = t1 + t2;//next t1 plus t2 is added
            t1 = t2;//t1 is equal to t2
            t2 = sum;//t2 is equal to sum

        }

    }
}
