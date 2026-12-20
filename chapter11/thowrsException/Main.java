package chapter11.thowrsException;

public class Main {
    public static void main(String[] args) {
            ExcpHandling obj = new ExcpHandling();
            try{
                obj.show();
            }
            catch(Exception e){
                e.printStackTrace();
            }
    }
}

class ExcpHandling {
    public void show() throws ClassNotFoundException
    {
        System.out.println("calcuation error found");
    }
}
