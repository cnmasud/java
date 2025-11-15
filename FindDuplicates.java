public class FindDuplicates {

    public static void main(String[] args){

        int[] numbers = {7, 14, 7, 3, 19, 14, 2, 9, 9, 11, 4, 16, 3, 18, 12, 5, 5, 17, 7, 10};
        
        for(int i = 0; i< numbers.length; i++){
            for(int j = i + 1; j< numbers.length; j++){
                if(numbers[i] == numbers[j]){
                    System.out.println("Duplicate: " + numbers[i]);
                }
            }
        }

    }

}
