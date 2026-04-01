package Aula7;

public class App {

    public static void main(String[] args) {

        Time2 t1 = new Time2();
        Time2 t2 = new Time2();

        t1.setTime(10, 30, 0);
        t2.setTime(14, 45, 0);

        System.out.println("Horario 1: " + t1.toUniversalString());
        System.out.println("Horario 2: " + t2.toUniversalString());

        int diffHora = t2.getHora() - t1.getHora();
        int diffMin = t2.getMinuto() - t1.getMinuto();

        System.out.println("Diferença: " + diffHora + " horas e " + diffMin + " minutos");

        // teste do método adicionar
        t1.adicionarTempo(2, "hora");
        System.out.println("Novo horario t1: " + t1.toUniversalString());
    }
}