public class MinMax{

    public static void main(String[] args){

        int ages[] = {20, 22, 18, 35, 48, 26, 87, 70};

        
        int min = ages[0];
        int max = ages[0];
        for(int i = 0; i<ages.length; i++){
            if(ages[i]> max){
                max = ages[i];
            }
        }
        for(int i = 0; i<ages.length; i++){
            if(ages[i] < min){
                min = ages[i];
            }
        }
        System.out.println("Max = " + max + " Min = " + min);
    }

}


