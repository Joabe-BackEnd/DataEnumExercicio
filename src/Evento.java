import java.time.LocalDateTime;
import java.time.ZonedDateTime;

public class Evento {
    private String nome;
    private LocalDateTime dataHora;
    private ZonedDateTime dataHoraFuso;
    private DiaDaSemana diaDaSemana;

    public Evento(String nome, LocalDateTime dataHora, DiaDaSemana diaDaSemana) {
        this.nome = nome;
        this.dataHora = dataHora;
        this.dataHoraFuso = null;
        this.diaDaSemana = diaDaSemana;
    }

    public Evento(String nome, ZonedDateTime dataHoraFuso, DiaDaSemana diaDaSemana) {
        this.nome = nome;
        this.dataHora = null;
        this.dataHoraFuso = dataHoraFuso;
        this.diaDaSemana = diaDaSemana;
    }

    public void exibirEvento(){

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public DiaDaSemana getDiaDaSemana() {
        return diaDaSemana;
    }

    public void setDiaDaSemana(DiaDaSemana diaDaSemana) {
        this.diaDaSemana = diaDaSemana;
    }

    @Override
    public String toString() {
        String dataFormatada = null;
        String horaFormatada = null;

        dataFormatada = formatarData(dataFormatada);
        horaFormatada = formatarHora(horaFormatada);


        StringBuilder s = new StringBuilder();
        s.append("Nome do evento: " +nome+"\n");
        s.append("Data: " +dataFormatada+ "\n");
        s.append("Hora: " +horaFormatada+ "\n");
        s.append("Dia da Semana: " +diaDaSemana.getDiaEscrito()+"\n");

        return s.toString();
    }

    private boolean naoEstaNulo(){
        return this.dataHora != null;
    }

    private String formatarData(String dataFormatada){
        if (naoEstaNulo()){
            if (dataHora.getMonth().getValue() > 9){
                dataFormatada = ""+dataHora.getDayOfMonth() +"/"+ dataHora.getMonth().getValue() +"/"+ dataHora.getYear();
            }else {
                dataFormatada = ""+dataHora.getDayOfMonth() +"/0"+ dataHora.getMonth().getValue() +"/"+ dataHora.getYear();
            }
        }else {
            if (dataHoraFuso.getMonth().getValue() > 9){
                dataFormatada = ""+dataHoraFuso.getDayOfMonth() +"/"+ dataHoraFuso.getMonth().getValue() +"/"+ dataHoraFuso.getYear();
            }else {
                dataFormatada = ""+dataHoraFuso.getDayOfMonth() +"/0"+ dataHoraFuso.getMonth().getValue() +"/"+ dataHoraFuso.getYear();
            }
        }
        return dataFormatada;
    }

    private String formatarHora(String horaFormatada){
        if (naoEstaNulo()){
            if (dataHora.getMinute() > 9){
                horaFormatada = ""+dataHora.getHour()+":"+dataHora.getMinute();
            }else {
                horaFormatada = ""+dataHora.getHour()+":0"+dataHora.getMinute();
            }
        }else {
            if (dataHoraFuso.getMinute() > 9){
                horaFormatada = ""+dataHoraFuso.getHour()+":"+dataHoraFuso.getMinute();
            }else {
                horaFormatada = ""+dataHoraFuso.getHour()+":0"+dataHoraFuso.getMinute();
            }
        }
        return horaFormatada;
    }
}
