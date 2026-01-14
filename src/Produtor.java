import java.io.*;

class Produtor implements Runnable {
    String ficheiro;
    Buffer buffer;

    Produtor(String f, Buffer b) {
        ficheiro = f; buffer = b;
    }

    public void run() {
        try (BufferedReader br = new BufferedReader(new FileReader(ficheiro))) {
            String l; int n = 0;
            while ((l = br.readLine()) != null && !buffer.encontrado)
                buffer.put(new Item(l, ficheiro, ++n));
        } catch (Exception e) {}
    }
}
