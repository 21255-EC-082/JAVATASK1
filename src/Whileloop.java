public class Whileloop {
    public static void main(String[] args){
        int n=123,c=0;
        while(n!=0){//when n is not equal to 0
            n/=10;//n should be divided by 10
            c++;//c will count how many times division is happened
        }
        System.out.println("TotalDigits:" + c);
    }
}
