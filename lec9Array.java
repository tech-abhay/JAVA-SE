public class lec9Array {
    public static void main(String[] args) {
        // array def in code data type + identifier = new allocate memory in heeap + size of array;
        //(code ex by claude)
        // int[] rollNums = new int[3];
        // rollNums[0]= 101;
        // rollNums[1]= 102;
        // rollNums[2]= 103;
        // System.out.println(rollNums[1]);
        int[]rollNums= new int[3];
        int x= 101;
        for (int i = 0; i < rollNums.length; i++) {
            rollNums[i]= x;
            x++;
        }
        for (int i = 0; i < rollNums.length; i++) {
            System.out.println(rollNums[i]);            
        }
    }
}
