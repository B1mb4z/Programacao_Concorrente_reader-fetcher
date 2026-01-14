import java.util.*;

class Buffer {

    Queue<Item> fila = new LinkedList<>();
    Boolean encontrado = false;

    synchronized void put(Item i) throws InterruptedException{
        while (fila.size() == 20 && !encontrado) wait();
        if (encontrado) return;
        fila.add(i);
        notifyAll();        
    }

    synchronized Item get() throws InterruptedException{
        while (fila.isEmpty() && !encontrado) wait();
        return fila.poll();
    }

    synchronized void stop(){
        encontrado = true;
        notifyAll();
    }
    
}
