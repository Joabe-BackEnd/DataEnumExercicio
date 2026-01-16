import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Qual o nome do evento?");
        String nomeEvento = scan.nextLine();

        // evento antes de adiar
        LocalDateTime dataDoEvento = LocalDateTime.now();
        DiaDaSemana diaDoEvento = null;
        diaDoEvento = getDiaDaSemana(dataDoEvento, diaDoEvento);

        Evento evento = new Evento(nomeEvento, dataDoEvento, diaDoEvento);

        System.out.println("Informações do evento antes de adiar!!");
        imprimirInfoDoEvento(evento);

        //evento depois de adiar
        dataDoEvento = dataDoEvento.plusDays(5);
        diaDoEvento = getDiaDaSemana(dataDoEvento, diaDoEvento);

        evento = new Evento(nomeEvento, dataDoEvento, diaDoEvento);

        System.out.println("Informações atualizadas do evento!!");
        imprimirInfoDoEvento(evento);

        //evento adiado com fuso de SP
        ZoneId zonaSP = ZoneId.of("America/Sao_Paulo");
        ZonedDateTime fusoSP = ZonedDateTime.now(zonaSP);
        fusoSP = fusoSP.plusDays(5);

        evento = new Evento(nomeEvento,fusoSP,diaDoEvento);

        System.out.println("Informações do evento em SP");
        imprimirInfoDoEvento(evento);

        //evento adiado 10 dias com fuso GMT
        ZoneId zonaGMT = ZoneId.of("GMT");
        ZonedDateTime fusoGMT = ZonedDateTime.now(zonaGMT);
        fusoGMT = fusoGMT.plusDays(10);
        diaDoEvento = getDiaDaSemana(fusoGMT,diaDoEvento);

        evento = new Evento(nomeEvento,fusoGMT,diaDoEvento);

        System.out.println("Informações do evento no fuso GMT");
        imprimirInfoDoEvento(evento);


    }

    public static DiaDaSemana getDiaDaSemana(LocalDateTime dataDoEvento, DiaDaSemana diaDoEvento){
        switch (dataDoEvento.getDayOfWeek()){
            case MONDAY: diaDoEvento = DiaDaSemana.SEGUNDA;
                break;
            case TUESDAY: diaDoEvento = DiaDaSemana.TERCA;
                break;
            case WEDNESDAY: diaDoEvento = DiaDaSemana.QUARTA;
                break;
            case THURSDAY: diaDoEvento = DiaDaSemana.QUINTA;
                break;
            case FRIDAY: diaDoEvento = DiaDaSemana.SEXTA;
                break;
            case SATURDAY: diaDoEvento = DiaDaSemana.SABADO;
                break;
            case SUNDAY: diaDoEvento = DiaDaSemana.DOMINGO;
                break;
        }
        return diaDoEvento;
    }
    public static DiaDaSemana getDiaDaSemana(ZonedDateTime zona, DiaDaSemana diaDoEvento){
        switch (zona.getDayOfWeek()){
            case MONDAY: diaDoEvento = DiaDaSemana.SEGUNDA;
                break;
            case TUESDAY: diaDoEvento = DiaDaSemana.TERCA;
                break;
            case WEDNESDAY: diaDoEvento = DiaDaSemana.QUARTA;
                break;
            case THURSDAY: diaDoEvento = DiaDaSemana.QUINTA;
                break;
            case FRIDAY: diaDoEvento = DiaDaSemana.SEXTA;
                break;
            case SATURDAY: diaDoEvento = DiaDaSemana.SABADO;
                break;
            case SUNDAY: diaDoEvento = DiaDaSemana.DOMINGO;
                break;
        }
        return diaDoEvento;
    }

    public static void imprimirInfoDoEvento(Evento evento){
        System.out.println(evento);
    }

}
