package avaliacao.lampada;

/*
 * Classe principal do programa.
 * Essa classe é responsável por criar os objetos
 * e testar os métodos da classe Lampada.
 */
public class Main
{
    public static void main(String[] args)
    {
        /*
         * Criação da lâmpada.
         * O valor true indica que ela inicia acesa.
         */
        Lampada minhaLampada = new Lampada(true);

        /*
         * Exibe o estado atual da lâmpada.
         */
        minhaLampada.exibirEstado();

        /*
         * Troca o estado da lâmpada
         * utilizando o método interruptor.
         */
        minhaLampada.interruptor();

        /*
         * Exibe a potência da lâmpada.
         */
        minhaLampada.exibirWatts();
    }
}