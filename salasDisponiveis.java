public class salasDisponiveis {
   private static final int[] salas = new int[10]; 
   public static int alocarProximaSalaLivre() {
        for (int i = 0; i < salas.length; i++) {
            if (salas[i] == 0) {
                salas[i] = 1; // Ocupa a sala
                return i + 1; // Retorna o número real da sala (1 a 10)
            }
        }
        return -1; // Nenhuma sala disponível [cite: 110]
    }

    // Libera a sala quando a consulta for concluída
    public static void liberarSala(int numeroSala) {
        if (numeroSala >= 1 && numeroSala <= 10) {
            salas[numeroSala - 1] = 0; // Torna disponível novamente
        }
    }
}