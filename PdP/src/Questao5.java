/*
Utilizado o padrão Prototype, pois permite criar cópias de documentos
existentes e personalizar para clientes específicos sem precisar recriar toda a estrutura
*/

interface Documento extends Cloneable {
    Documento clonar();
    void setCliente(String cliente);
    void mostrar();
}

class Curriculo implements Documento {
    private String cliente;
    private String cor;
    private String fonte;
    private String logotipo = "Logo Padrão";

    @Override
    public Documento clonar() {
        try {
            return (Documento) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone não suportado", e);
        }
    }

    @Override
    public void setCliente(String cliente) {
        this.cliente = cliente;
        switch (cliente) {
            case "Cliente 1":
                cor = "Preto";
                fonte = "Arial";
                break;
            case "Cliente 2":
                cor = "Cinza";
                fonte = "Verdana";
                break;
            default:
                cor = "Preto";
                fonte = "Arial";
        }
    }

    @Override
    public void mostrar() {
        System.out.println("Currículo de " + cliente + " [Cor: " + cor + ", Fonte: " + fonte + ", Logo: " + logotipo + "]");
    }
}

class Proposta implements Documento {
    private String cliente;
    private String cor;
    private String fonte;
    private String logotipo = "Logo Padrão";

    @Override
    public Documento clonar() {
        try {
            return (Documento) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone não suportado", e);
        }
    }

    @Override
    public void setCliente(String cliente) {
        this.cliente = cliente;
        switch (cliente) {
            case "Empresa 001":
                cor = "Azul";
                fonte = "Times New Roman";
                break;
            case "Empresa 002":
                cor = "Verde";
                fonte = "Calibri";
                break;
            default:
                cor = "Azul";
                fonte = "Times New Roman";
        }
    }

    @Override
    public void mostrar() {
        System.out.println("Proposta de " + cliente + " [Cor: " + cor + ", Fonte: " + fonte + ", Logo: " + logotipo + "]");
    }
}

public class Questao5 {
    public static void executar() {
        Documento curriculoModelo = new Curriculo();
        Documento propostaModelo = new Proposta();

        Documento curriculoCliente1 = curriculoModelo.clonar();
        curriculoCliente1.setCliente("Cliente 1");
        Documento curriculoCliente2 = curriculoModelo.clonar();
        curriculoCliente2.setCliente("Cliente 2");

        Documento propostaCliente1 = propostaModelo.clonar();
        propostaCliente1.setCliente("Empresa 002");
        Documento propostaCliente2 = propostaModelo.clonar();
        propostaCliente2.setCliente("Empresa 001");

        curriculoCliente1.mostrar();
        curriculoCliente2.mostrar();
        propostaCliente1.mostrar();
        propostaCliente2.mostrar();
    }
}
