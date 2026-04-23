import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();

        while (true){
            for(int i = 0 ; i < 10000 ; i++){
                list.add("Memory leak test: " + i);
            } // end for loop
            try{
                Thread.sleep(100);

            }
            catch (InterruptedException e){
                e.printStackTrace();
            } // end try-catch


        } // end while loop
    } // end main method
} // end Main class