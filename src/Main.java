class LeitorInconsistenteException extends Exception {
    public LeitorInconsistenteException(String mensagem) {
        super(mensagem);
    }
}

class FalhaAtuadorException extends Exception {
    public FalhaAtuadorException(String mensagem) {
        super(mensagem);
    }
}

public class Main {

    public static void controlarTemperatura(double temperatura, boolean ventiladorFunciona)
            throws LeitorInconsistenteException, FalhaAtuadorException {

        try {

            if (temperatura > 100 || temperatura < -50) {
                throw new LeitorInconsistenteException(
                        "Erro: A leitura do sensor é inconsistente");
            }

            System.out.println("Temperatura atual: " + temperatura + "°C");

            if (temperatura > 50) {

                System.out.println("ventilador esta sendo ligado");

                if (!ventiladorFunciona) {
                    throw new FalhaAtuadorException(
                            "Ventilador falhou.");
                }

                System.out.println("Ventilador ligado!");
            }

            else if (temperatura < 10) {

                System.out.println("Aquecedor esta sendo ligado");
                System.out.println("Aquecedor foi ligado");
            }

            else {
                System.out.println("A temperatura é ideal.");
            }

        } catch (LeitorInconsistenteException | FalhaAtuadorException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println("O log foi atualizado");
        }
    }

    public static void main(String[] args) {

        double temperatura = 55;
        boolean ventiladorFuncionando = false;

        try {

            controlarTemperatura(temperatura, ventiladorFuncionando);

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}