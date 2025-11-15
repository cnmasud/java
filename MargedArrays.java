public class MargedArrays{

    public static void main(String[] args){

        int[] a = {10, 20, 30, 40, 50};
        int[] b = {60,70,80,90,100};

        int[] marged = new int[a.length +  b.length];
        
        int idx = 0;
        for(int n :  a) marged[idx++] = n;
        for(int n :  b) marged[idx++] = n;

        for(int n : marged){
            System.out.print(n + " ");
        }
    }

}


