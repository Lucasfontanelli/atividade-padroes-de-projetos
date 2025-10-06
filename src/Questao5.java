/**
 * Questão 5
 * Padrão de projeto: Prototype
 * 
 * Justificativa:
 * O Prototype facilita criar cópias de objetos complexos. Em vez de recriar todo
 * documento, é só clonar o modelo base e trocar cor, fonte ou logotipo, economizando
 * tempo e evitando duplicação de código.
 */

import java.util.Objects;

// Interface Prototype
interface Documento extends Cloneable {
    Documento clonar();
    void exibir();
    void personalizar(String cor, String fonte, String logotipo);
}

// Implementação concreta de Documento
class ModeloDocumento implements Documento {
    private String tipo;     // Ex: Currículo, Proposta, Relatório
    private String cor;
    private String fonte;
    private String logotipo;

    public ModeloDocumento(String tipo, String cor, String fonte, String logotipo) {
        this.tipo = tipo;
        this.cor = cor;
        this.fonte = fonte;
        this.logotipo = logotipo;
    }

    // Método para clonar
    @Override
    public Documento clonar() {
        try {
            return (Documento) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Erro ao clonar documento", e);
        }
    }

    // Personalizar documento
    @Override
    public void personalizar(String cor, String fonte, String logotipo) {
        if (cor != null) this.cor = cor;
        if (fonte != null) this.fonte = fonte;
        if (logotipo != null) this.logotipo = logotipo;
    }

    // Exibir documento
    @Override
    public void exibir() {
        System.out.println("=== Documento: " + tipo + " ===");
        System.out.println("Cor: " + cor);
        System.out.println("Fonte: " + fonte);
        System.out.println("Logotipo: " + logotipo);
        System.out.println("--------------------------");
    }
}

// Classe de teste (main)
public class Questao5 {
    public static void main(String[] args) {
        // Criando modelos base
        Documento modeloCurriculo = new ModeloDocumento("Currículo", "Preto", "Arial", "LogoEmpresa");
        Documento modeloProposta = new ModeloDocumento("Proposta Comercial", "Azul", "Times New Roman", "LogoEmpresa");
        Documento modeloRelatorio = new ModeloDocumento("Relatório", "Cinza", "Calibri", "LogoEmpresa");

        // Exibir modelos originais
        System.out.println(">>> Modelos Originais:");
        modeloCurriculo.exibir();
        modeloProposta.exibir();
        modeloRelatorio.exibir();

        // Criar cópias personalizadas a partir dos modelos
        Documento curriculoLucas = modeloCurriculo.clonar();
        curriculoLucas.personalizar("Verde", "Verdana", "LogoLucas");

        Documento propostaMaria = modeloProposta.clonar();
        propostaMaria.personalizar("Rosa", "Helvetica", "LogoMaria");

        Documento relatorioJoao = modeloRelatorio.clonar();
        relatorioJoao.personalizar("Amarelo", "Courier New", "LogoJoao");

        // Exibir documentos personalizados
        System.out.println(">>> Documentos Personalizados:");
        curriculoLucas.exibir();
        propostaMaria.exibir();
        relatorioJoao.exibir();
    }
}
