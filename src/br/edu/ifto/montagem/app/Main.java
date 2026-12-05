package br.edu.ifto.montagem.app;

import java.util.Scanner;

/**
 * Ponto de entrada do Sistema de Montagem e Configuração de Computadores.
 *
 * <p>Sem argumentos: abre um menu interativo.<br>
 * Com o argumento {@code --todos}: executa todas as demonstrações em sequência.</p>
 */
public class Main {

    public static void main(String[] args) {
        Demonstracoes demo = new Demonstracoes();

        if (args.length > 0 && args[0].equals("--todos")) {
            executarTodas(demo);
            return;
        }

        Scanner entrada = new Scanner(System.in);
        while (true) {
            exibirMenu();
            String opcao = entrada.hasNextLine() ? entrada.nextLine().trim() : "0";
            switch (opcao) {
                case "1": demo.builder(); break;
                case "2": demo.abstractFactory(); break;
                case "3": demo.prototype(); break;
                case "4": demo.flyweight(); break;
                case "5": demo.iterator(); break;
                case "6": demo.workstation(); break;
                case "7": demo.semPadroes(); break;
                case "9": executarTodas(demo); break;
                case "0":
                    System.out.println("Até logo!");
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("============ SISTEMA DE MONTAGEM DE COMPUTADORES ============");
        System.out.println(" 1 - Builder: montagem passo a passo");
        System.out.println(" 2 - Abstract Factory: famílias Gamer / Escritório / Servidor");
        System.out.println(" 3 - Prototype: clonar configuração e alterar peças");
        System.out.println(" 4 - Flyweight: laboratório com 200 PCs compartilhando peças");
        System.out.println(" 5 - Iterator: percorrer componentes");
        System.out.println(" 6 - Desafio: nova família Workstation");
        System.out.println(" 7 - Como seria SEM os padrões (comparação)");
        System.out.println(" 9 - Executar todas as demonstrações");
        System.out.println(" 0 - Sair");
        System.out.print("Escolha: ");
    }

    private static void executarTodas(Demonstracoes demo) {
        demo.builder();
        demo.abstractFactory();
        demo.prototype();
        demo.flyweight();
        demo.iterator();
        demo.workstation();
        demo.semPadroes();
    }
}
