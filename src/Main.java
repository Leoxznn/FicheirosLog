import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException{
        List<Logs> logs = Collections.synchronizedList(new ArrayList<Logs>());
        LeitorLog leitor = new LeitorLog(logs);

        Thread t1 = new Thread(leitor);
        Thread t2 = new Thread(leitor);
        Thread t3 = new Thread(leitor);

        t1.start();
        t2.start();
        t3.start();

        t1.join();

        for (Logs each : logs) {
            System.out.println(each.texto);
        }
        System.out.println("Linhas lidas: " + String.valueOf(logs.size()));
    }
}
