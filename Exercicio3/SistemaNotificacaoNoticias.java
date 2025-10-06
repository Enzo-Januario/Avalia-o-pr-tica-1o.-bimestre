package Exercicio3;

public class SistemaNotificacaoNoticias {
    
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE NOTIFICAÇÃO DE NOTÍCIAS ===");
        System.out.println("Demonstração do Padrão Observer\n");
        
        // CRIANDO OS TÓPICOS (SUBJECTS)
        // Cada tópico pode ter múltiplos observers inscritos
        TopicoNoticia politica = new TopicoNoticia("Política");
        TopicoNoticia esportes = new TopicoNoticia("Esportes");
        TopicoNoticia tecnologia = new TopicoNoticia("Tecnologia");
        
        // CRIANDO OS LEITORES (OBSERVERS)
        // Cada leitor pode se inscrever em múltiplos tópicos
        Leitor joao = new Leitor("João");
        Leitor maria = new Leitor("Maria");
        Leitor pedro = new Leitor("Pedro");
        
        System.out.println("\n--- FASE 1: INSCRIÇÕES ---");
        System.out.println("Leitores se inscrevendo em tópicos de interesse...\n");
        
        // João se interessa por Política e Tecnologia
        politica.inscrever(joao);
        tecnologia.inscrever(joao);
        
        // Maria é leitora ávida - se inscreve em todos os tópicos
        politica.inscrever(maria);
        esportes.inscrever(maria);
        tecnologia.inscrever(maria);
        
        // Pedro só se interessa por Esportes
        esportes.inscrever(pedro);
        
        System.out.println("\n--- FASE 2: PUBLICAÇÕES E NOTIFICAÇÕES AUTOMÁTICAS ---");
        System.out.println("Observe como cada leitor recebe apenas as notícias dos tópicos que inscreveu:\n");
        
        // PUBLICANDO NOTÍCIA EM POLÍTICA
        // Automaticamente notifica: João e Maria
        // Pedro NÃO será notificado (não está inscrito)
        politica.publicarNoticia(
            "Nova Lei Aprovada",
            "Congresso aprova reforma importante após meses de debate"
        );
        
        System.out.println();
        
        // PUBLICANDO NOTÍCIA EM ESPORTES
        // Automaticamente notifica: Maria e Pedro
        // João NÃO será notificado (não está inscrito)
        esportes.publicarNoticia(
            "Time Local Campeão",
            "Equipe vence campeonato estadual após 10 anos de espera"
        );
        
        System.out.println();
        
        // PUBLICANDO NOTÍCIA EM TECNOLOGIA
        // Automaticamente notifica: João e Maria
        // Pedro NÃO será notificado (não está inscrito)
        tecnologia.publicarNoticia(
            "Nova Versão do Java Lançada",
            "Java 25 traz recursos inovadores para desenvolvimento"
        );
        
        System.out.println("\n--- FASE 3: DESINSCRIÇÃO DINÂMICA ---");
        System.out.println("Maria decide não receber mais notícias de Esportes:\n");
        
        // Maria se desinscreve de Esportes
        // Demonstra a flexibilidade do padrão
        esportes.desinscrever(maria);
        
        System.out.println();
        
        // NOVA NOTÍCIA EM ESPORTES
        // Agora apenas Pedro será notificado
        // Maria não receberá mais (foi desinscrita)
        esportes.publicarNoticia(
            "Transferência Milionária",
            "Jogador estrela assina contrato recorde com novo clube"
        );
        
        System.out.println("\n--- RESUMO DA DEMONSTRAÇÃO ---");
        System.out.println("✅ Notificações automáticas funcionando");
        System.out.println("✅ Múltiplos leitores gerenciados sem controle manual");
        System.out.println("✅ Inscrições e desinscrições dinâmicas");
        System.out.println("✅ Baixo acoplamento entre tópicos e leitores");
        System.out.println("✅ Sistema escalável e fácil de manter");
        
        System.out.println("\n=== FIM DA DEMONSTRAÇÃO ===");
    }
}
