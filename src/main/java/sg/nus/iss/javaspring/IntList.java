package sg.nus.iss.javaspring;

import java.util.ArrayList;
import java.util.List;

public class IntList {
    private ArrayList<Integer> list=new ArrayList<>();

    public IntList(int[]list) {
        for (Integer i : list) {
            this.list.add(i);
        }
    }
    public void print(){
        for (Integer i : list) {
            System.out.print(i+" ");
        }
        System.out.println();
    }
    public float getMean(){
        float sum=0;
     for (Integer i : list) {
         sum+=i;
     }
     return sum/list.size();
    }
//1 2 3 4 5
//0,1,2,3,4
    public int removeFront(int n){
        for(int i=0;i<n;i++) {
            list.remove(0);
        }
        for(int i=0;i<n;i++){
            int[]arr= new int[]{list.get(i)};
        }
        return n ;
    }
//0,1,2,3,4,5
//n=2
//list.size=6
    public int removeBack(int n){
            for (int i = 0 ; i <n; i++) {
                list.remove(list.size() - 1);
            }
            return n;

    }
}

