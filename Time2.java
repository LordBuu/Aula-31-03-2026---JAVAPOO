package Aula7;

public class Time2 {

    private int hora;
    private int minuto;
    private int segundo;

    public void setTime(int h, int m, int s) {
        hora = (h >= 0 && h < 24) ? h : 0;
        minuto = (m >= 0 && m < 60) ? m : 0;
        segundo = (s >= 0 && s < 60) ? s : 0;
    }

    public String toUniversalString() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }

    public String toString() {
        return String.format("%d:%02d:%02d %s",
                ((hora == 0 || hora == 12) ? 12 : hora % 12),
                minuto,
                segundo,
                (hora < 12 ? "AM" : "PM"));
    }

    // quest 4
    public void adicionarTempo(int valor, String tipo) {

        if (tipo.equalsIgnoreCase("hora")) {
            hora += valor;
        } else if (tipo.equalsIgnoreCase("minuto")) {
            minuto += valor;
        } else if (tipo.equalsIgnoreCase("segundo")) {
            segundo += valor;
        }
    }

    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }
}