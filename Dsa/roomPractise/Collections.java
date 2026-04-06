import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Mycomparator implements Comparable<Integer>{
    @Override
    public int compare(Integer a , Integer b){
        return a-b;
    }
}

class Collections {

    
    public static void main(String[] args){


        ArrayList<Integer> List1=new ArrayList();
        List1.add(10);
        List1.add(10);
        List1.add(10);
        List1.add(10);
        System.out.println(List1);
        System.out.println(List1.size());
        List1.add(20);
        System.out.println(List1.size());
        System.out.println(List1.get(2));
        List1.add(4, 15);
        System.out.println(List1);
        List1.set(5, 15);
        System.out.println(List1);
        System.out.println(List1.getClass().getName());

        List list1 = Arrays.asList("akshay");
        System.out.println(list1.getClass().getName());

        List list2=List.of(1,2);
        System.out.println(list2);
        //list2.add(3);
        System.out.println(list2);

        List list4 = new ArrayList(list2);
        System.out.println(list4);
        list4.add(3);

        
    




        


    }
}