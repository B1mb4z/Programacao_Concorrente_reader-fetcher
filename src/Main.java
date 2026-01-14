public class Main {
    public static void main(String[] args) throws Exception {

        String nome = "João Silva";
        String[] ficheiros = {
            "f1.txt","f2.txt","f3.txt",
            "f4.txt","f5.txt","f6.txt",
            "f7.txt","f8.txt","f9.txt"
        };

        Buffer buffer = new Buffer();

        for (String f : ficheiros)
            new Thread(new Produtor(f, buffer)).start();

        for (int i = 0; i < 3; i++)
            new Thread(new Consumidor(buffer, nome)).start();

        Thread.sleep(2000);

        if (!buffer.encontrado)
            System.out.println("Nome não encontrado em nenhum dos ficheiros.");
    }
}
