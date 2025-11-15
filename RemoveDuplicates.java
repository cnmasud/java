import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicates {

    public static void main(String[] args){

        int[] numbers = {7, 14, 7, 3, 19, 14, 2, 9, 9, 11, 4, 16, 3, 18, 12, 5, 5, 17, 7, 10};
        
        Set<Integer> unique =Arrays.stream(numbers).boxed().collect(Collectors.toSet());
                              

        System.out.println(unique);
        
    }

}
