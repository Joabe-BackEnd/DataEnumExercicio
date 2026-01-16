public enum DiaDaSemana {
    SEGUNDA("Segunda-Feira"),
    TERCA("Terça-Feira"),
    QUARTA("Quarta-Feira"),
    QUINTA("Quinta-Feira"),
    SEXTA("Sexta-Feira"),
    SABADO("Sábado"),
    DOMINGO("Domingo");

    private String diaEscrito;

    DiaDaSemana(String diaEscrito){
        this.diaEscrito = diaEscrito;
    }

    public String getDiaEscrito(){
        return this.diaEscrito;
    }
}
