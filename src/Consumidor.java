class Consumidor implements Runnable {
    Buffer buffer;
    String alvo;

    Consumidor(Buffer b, String a) {
        buffer = b; alvo = a;
    }

    public void run() {
        try {
            while (!buffer.encontrado) {
                Item i = buffer.get();
                if (i != null && i.nome.equalsIgnoreCase(alvo)) {
                    System.out.println("Nome encontrado no ficheiro: " +
                            i.ficheiro + ", na linha: " + i.line);
                    buffer.stop();
                }
            }
        } catch (Exception e) {}
    }
}
