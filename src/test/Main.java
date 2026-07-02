package test;


import java.util.*;
import java.util.function.*;

public class Main {
     void main() {
       List<Prouduct> prouducts = new ArrayList<>();
       prouducts.add(new Prouduct("A",2));
       prouducts.add(new Prouduct("B",3));
       prouducts.add(new Prouduct("A",4));

       List<Prouduct>updatedProudct = new ArrayList<>();
        BinaryOperator<Prouduct> operator = (a,b)->{
            if(a.name.equalsIgnoreCase(b.name)){
                int updatedQuantity = a.quantity+b.quantity;
                a.quantity  = updatedQuantity;
            }
            return a;
        };
        int n = prouducts.size();
        for(int i=0;i<n-1;i++){
            for (int j = i+1;j<n;j++){
                updatedProudct.add(operator.apply(prouducts.get(i),prouducts.get(j)));
            }
        }

        for (Prouduct p : updatedProudct){
            System.out.println(p);
        }
     }


}

class Prouduct{
    String name;
    int quantity;

    Prouduct(String name , int quantity){
        this.name = name;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Prouduct{" +
                "name='" + name + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}






