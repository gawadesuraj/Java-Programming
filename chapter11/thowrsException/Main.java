package chapter11.thowrsException;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.Buffer;

public class Main {
    public static void main(String[] args) {
            ExcpHandling obj = new ExcpHandling();
            try{
                //buffer reading
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                int num = Integer.parseInt(br.readLine());

                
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


// Import java.io.IOException;

// public class DuckingDemo {
//     static void readConfig() throws IOException {
//         throw new IOException("Config file missing");
//     }

//     static void startApp() throws IOException {
//         // Ducks the IOException up to main
//         readConfig();
//     }

//     public static void main(String[] args) {
//         try {
//             startApp();
//         } catch (IOException e) {
//             System.out.println("Handled in main: " + e.getMessage());
//         }
//     }
// }
