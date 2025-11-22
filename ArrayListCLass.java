import java.util.ArrayList;
import java.util.Comparator;

class StringLength implements Comparator<String>{

    public int compare(String o1, String o2) {

        return o1.length()-o2.length();
        
    }
    
}
public class ArrayListCLass{
    public static void main(String[] args){
        System.out.println("Hello world");
        ArrayList<String> arrayList=new ArrayList<>();
        arrayList.add("12");
        arrayList.add("212");
        arrayList.add("02332");
        arrayList.sort((a,b)->{
            return a.length()-b.length();
        });
        System.out.println(arrayList);
    }
}