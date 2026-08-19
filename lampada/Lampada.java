package avaliacao.lampada;

/*
 * Classe Lampada.
 * Essa classe representa uma lâmpada que pode
 * estar acesa ou apagada e possuir uma potência em watts.
 */
public class Lampada
{
    /*
     * Variáveis responsáveis por armazenar
     * o estado da lâmpada e sua potência.
     */
    private boolean estado;
    private int watts;

    /*
     * Primeiro construtor da classe.
     * Ele obriga que um estado inicial seja informado
     * no momento da criação do objeto.
     */
    public Lampada(boolean extEstado)
    {
        this.estado = extEstado;

        /*
         * Quando apenas o estado é informado,
         * a potência padrão será 60 watts.
         */
        this.watts = 60;
    }

    /*
     * Segundo construtor da classe.
     * Ele recebe a potência da lâmpada
     * e define o estado inicial como apagado.
     */
    public Lampada(int extWatts)
    {
        this.estado = false;

        this.watts = extWatts;
    }

    /*
     * Terceiro construtor da classe.
     * Ele não recebe argumentos e define
     * a lâmpada apagada com 60 watts por padrão.
     */
    public Lampada()
    {
        this.estado = false;

        this.watts = 60;
    }

    /*
     * Método responsável por exibir
     * o estado atual da lâmpada.
     */
    public void exibirEstado()
    {
        if (this.estado)
        {
            System.out.println("A lâmpada está acesa!");
            return;
        }

        System.out.println("A lâmpada está apagada!");
    }

    /*
     * Método interruptor.
     * Ele alterna entre ligado e desligado.
     */
    public void interruptor()
    {
        /*
         * O operador ! inverte o valor booleano.
         * Se estiver true vira false e vice-versa.
         */
        this.estado = !this.estado;

        exibirEstado();
    }

    /*
     * Método utilizado para exibir
     * a potência da lâmpada.
     */
    public void exibirWatts()
    {
        System.out.printf(
            "Potência da lâmpada: %d watts\n",
            this.watts
        );
    }
}