import java.util.ArrayList;
import java.util.Scanner;

public class MultiDArraylist {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        ArrayList<ArrayList<Integer>> list = new ArrayList<>(); // multidarraylist declaration and object creation with null values at all indices

        for(int i=0;i<3;i++){
            list.add(new ArrayList<>()); // initialising an arraylist object at all the indices and replace the pre existing null values
            /*
                i.e. earlier it looked like: []
                now, it looks like: [[], [], []]
            */
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                list.get(i).add(input.nextInt()); // retrieve the index of outer arraylist and add input element in the arrayList at that particular index!
            }
        }
        System.out.print(list); //print the list
        input.close();
    }
}
