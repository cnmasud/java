import java.util.Collections;
import java.util.List;
import java.util.Arrays;

public class ShuffleanArray{

    public static void main(String[] args){

        String[] words = {
            "Apple", "Banana", "Cherry", "Date", "Elderberry",
            "Fig", "Grape", "Honeydew", "Kiwi", "Lemon",
            "Mango", "Nectarine", "Orange", "Papaya", "Quince",
            "Raspberry", "Strawberry", "Tomato", "Ugli", "Watermelon"
        };

        List<String> list = Arrays.asList(words);

        Collections.shuffle(list);

        System.out.println(list);

    }
}