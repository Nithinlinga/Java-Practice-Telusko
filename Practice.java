
public class Practice {
    public static void main(String[] args) {
        

        // String str="nithi1n@gmail.m";
        // // String[] charArra=str.trim().split("\\s+"); 
        // // for(String i:charArra){
        // //     System.out.println(i);
        // // }
        // System.out.println(str.matches("[\\w_.0-9]+@[\\w]+\\.[\\w]{2,}"));\

        StringBuilder str=new StringBuilder("Nithin");
        str.insert(0, "null");
        System.out.println(str);

    }
}
