public class SecondLargesttElement{

    public static void main(String[] args){

        int ages[] = {20, 22, 18, 35, 48, 26, 87, 70};

        
        int largeage = ages[0];
        for(int i = 0; i<ages.length; i++){
            if(ages[i]> largeage){
                largeage = ages[i];
            }
        }

        int secondlowestage = ages[0];
        for(int i = 0; i<ages.length; i++){
            if(ages[i]> secondlowestage && ages[i] !=largeage ){
                secondlowestage = ages[i];
            }   
        }
        System.out.println(secondlowestage);
    }

}


