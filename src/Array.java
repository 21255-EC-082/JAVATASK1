public class Array {
    public static void main(String[] args){
        int[] numbers  = {5,2,8,9,1};
        int s = 1;
        for(int n : numbers) {
            s += n;
        }
        System.out.println("Array sum: " + s);
        }
    }

