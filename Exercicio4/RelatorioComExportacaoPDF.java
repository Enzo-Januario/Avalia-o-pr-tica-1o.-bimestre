package Exercicio4;

public class RelatorioComExportacaoPDF extends RelatorioDecorator {
    private String caminhoArquivo;
    
    /**
     * Construtor que define onde o PDF seria salvo
     * @param relatorio Relatório a ser decorado
     * @param caminhoArquivo Caminho do arquivo PDF
     */
    public RelatorioComExportacaoPDF(Relatorio relatorio, String caminhoArquivo) {
        super(relatorio);
        this.caminhoArquivo = caminhoArquivo;
    }
    
    @Override
    public String gerar() {
        String relatorioBase = relatorioDecorado.gerar();
        
        // Simula a exportação para PDF
        exportarParaPDF(relatorioBase);
        
        // Adiciona informação sobre a exportação
        String infoPDF = gerarInformacaoExportacao();
        
        return relatorioBase.replace(
            "========================================\n",
            infoPDF + "========================================\n"
        );
    }
    
    /**
     * Simula a exportação do relatório para PDF
     * @param conteudo Conteúdo a ser exportado
     */
    private void exportarParaPDF(String conteudo) {
        // Em um sistema real, aqui seria usado iText, Apache PDFBox, etc.
        System.out.println("[SIMULAÇÃO] Exportando relatório para PDF...");
        System.out.println("[SIMULAÇÃO] Arquivo salvo em: " + caminhoArquivo);
    }
    
    /**
     * Gera informações sobre a exportação PDF
     * @return String com informações da exportação
     */
    private String gerarInformacaoExportacao() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- EXPORTAÇÃO PDF ---\n");
        sb.append("Arquivo PDF gerado: ").append(caminhoArquivo).append("\n");
        sb.append("Status: Exportação concluída com sucesso\n");
        sb.append("Data: ").append(java.time.LocalDateTime.now()).append("\n");
        sb.append("\n");
        
        return sb.toString();
    }
}
