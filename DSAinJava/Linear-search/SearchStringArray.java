public class SearchStringArray {
    public static void main(String[] args){
        String name="Kautilya";
        name=name.toLowerCase();
        char target='k';
        boolean result=search(target, name);
        if(result) System.out.println("Target character found in the name!");
        else System.out.println("Target character not found in the name!");
    }

    static boolean search(char target, String name){
        int end=name.length()-1;
        System.out.println(end);
        if(name.length()==0) return false;
        for(int index=0; index<name.length();index++){
            if(target==name.charAt(index)) return true;
        }
        return false;
    }

}
