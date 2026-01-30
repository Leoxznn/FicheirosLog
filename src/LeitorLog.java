import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class LeitorLog implements Runnable {
    List<Logs> logs;
    public static int counter = 1;
    public LeitorLog (List<Logs> logs) {
        this.logs = logs;
    }

    @Override
    public void run(){
        int index;
        synchronized (LeitorLog.class){
            if (counter > 3) {return;}
            index = counter;
            counter++;
        }
        try (BufferedReader br = new BufferedReader(new FileReader("log" + String.valueOf(index) + ".txt"))){
            String line;
            while ((line = br.readLine()) != null){
                logs.add(new Logs(line));
            }
        }catch (IOException e){
            System.out.println("Buffer parado!!!" + e.getMessage());
        }
    }
}
