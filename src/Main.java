public class Main {
    public static void main(String[] args) {
        System.out.println("=== COMPOSITE PATTERN - SISTEMA DE ARQUIVOS ===\n");

        // Criando a estrutura de diretórios
        Directory root = new Directory("Documentos");

        // Adicionando arquivos diretamente na raiz
        root.add(new File("readme.txt", 10));
        root.add(new File("config.ini", 5));

        // Criando subpasta "Projetos"
        Directory projetos = new Directory("Projetos");
        projetos.add(new File("projeto1.java", 50));
        projetos.add(new File("projeto2.java", 75));
        projetos.add(new File("projeto3.java", 40));

        // Criando subpasta dentro de "Projetos"
        Directory arquivos = new Directory("Arquivos");
        arquivos.add(new File("dados.csv", 200));
        arquivos.add(new File("log.txt", 30));
        projetos.add(arquivos);

        // Adicionando "Projetos" em "Documentos"
        root.add(projetos);

        // Criando subpasta "Imagens"
        Directory imagens = new Directory("Imagens");
        imagens.add(new File("foto1.jpg", 2048));
        imagens.add(new File("foto2.png", 3072));

        // Criando subpasta dentro de "Imagens"
        Directory backup = new Directory("Backup");
        backup.add(new File("backup_foto1.jpg", 2048));
        backup.add(new File("backup_foto2.jpg", 1024));
        imagens.add(backup);

        // Adicionando "Imagens" em "Documentos"
        root.add(imagens);

        // Exibindo a estrutura completa
        System.out.println("ESTRUTURA COMPLETA:");
        root.display();

        // Exibindo tamanho total
        System.out.println("\n=== ANÁLISE DE TAMANHOS ===");
        System.out.println("Tamanho total de Documentos: " + root.getSize() + " KB");
        System.out.println("Tamanho de Projetos: " + projetos.getSize() + " KB");
        System.out.println("Tamanho de Imagens: " + imagens.getSize() + " KB");
        System.out.println("Tamanho de Arquivos (subpasta): " + arquivos.getSize() + " KB");
        System.out.println("Tamanho de Backup (subpasta): " + backup.getSize() + " KB");

        // Demonstrando uniformidade: tanto File quanto Directory implementam a mesma interface
        System.out.println("\n=== TRATAMENTO UNIFORME ===");
        System.out.println("Demonstrando como objetos diferentes são tratados uniformemente:");

        FileSystemComponent arquivo = new File("documento.pdf", 150);
        FileSystemComponent pasta = new Directory("Temporário");
        pasta = (Directory) pasta;
        ((Directory) pasta).add(new File("temp1.tmp", 50));
        ((Directory) pasta).add(new File("temp2.tmp", 75));

        System.out.println("\nArquivo isolado:");
        arquivo.display();
        System.out.println("Tamanho: " + arquivo.getSize() + " KB");

        System.out.println("\nPasta com conteúdo:");
        pasta.display();
        System.out.println("Tamanho: " + pasta.getSize() + " KB");
    }
}

