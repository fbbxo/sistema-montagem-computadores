package br.edu.ifto.montagem.app;

/** Utilitários simples de impressão no terminal. */
final class Console {

    private Console() {
    }

    static void titulo(String texto) {
        String linha = "=".repeat(76);
        System.out.println();
        System.out.println(linha);
        System.out.println("  " + texto);
        System.out.println(linha);
    }

    static void subtitulo(String texto) {
        System.out.println();
        System.out.println(">>> " + texto);
    }

    static void info(String texto) {
        System.out.println("    " + texto);
    }
}
