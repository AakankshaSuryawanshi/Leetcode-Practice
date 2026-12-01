import java.util.ArrayList;

public class baseBall {

    public static void main(String[]args){
       String operations[]={"5","2","C","D","+"};
       int result=calPoints(operations);
       System.out.println(result);
    }


    public static int calPoints(String[]operations){

        ArrayList<Integer> list=new ArrayList<>();

        for(int i=0; i < operations.length; i++){
            String op=operations[i];

            if(op.equals("C")){
                list.remove(list.size()-1);
            }
           else if(op.equals("D")){
            int last=list.get(list.size()-1);
            list.add(last*2);
           }
           else if(op.equals("+")){
            int last=list.get(list.size()-1);
            int secondLast=list.get(list.size()-2);
            list.add(last+secondLast);
           }
           else{
            list.add(Integer.parseInt(op));
           }

        }

        int sum=0;
        for(int i=0; i<list.size(); i++){
            sum=sum+list.get(i);
        }
        return sum;
    }
}
