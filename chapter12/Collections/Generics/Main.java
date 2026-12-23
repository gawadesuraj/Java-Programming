package chapter12.Collections.Generics;

// public class Main {
//     public static void main(String[] args) {
         
//         Data obj1 = new Data(10); // Upcasting
//         Data obj2 = new Data("Akash");
//         Data obj3 = new Data(200.00);

//         Integer val1 = (Integer) obj1.getVal(); // Downcasting
//         String val2 = (String) obj2.getVal();
//         Double val3 = (Double) obj3.getVal();
//     }
// }

// class Data {
//     Object val;
//     Data(Object val){
//         this.val = val;
//     }

//     Object getVal(){
//         return val;
//     }
    
// }


public class Main {
    public static void main(String[] args) {
         
        Data<Integer> obj1 = new Data<Integer>(10); 
        Data<String> obj2 = new Data<String>("Akash");
        Data<Double> obj3 = new Data<Double>(200.00);

        Integer val1 = obj1.getVal(); 
        String val2 =  obj2.getVal();
        Double val3 = obj3.getVal();

        Data<Integer> obj4 = new Data<Integer>(10);
        obj4.add(100);

    }


}

class Data<T> {
    T val1;
    
    Data(T val1){
        this.val1 = val1;
    }

    T getVal(){
        return val1;
    }

    public T add(T val1){
        return val1;
    }
    
}
