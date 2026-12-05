package br.edu.ifto.montagem.antes;

import br.edu.ifto.montagem.modelo.Armazenamento;
import br.edu.ifto.montagem.modelo.Memoria;
import br.edu.ifto.montagem.modelo.PlacaDeVideo;
import br.edu.ifto.montagem.modelo.Processador;
import br.edu.ifto.montagem.modelo.SistemaOperacional;
import br.edu.ifto.montagem.modelo.TipoMemoria;

/**
 * ANTI-EXEMPLO (não usar!) - criação de peças sem Abstract Factory e sem Flyweight.
 *
 * <ul>
 *   <li>Um {@code switch} por categoria: para criar "Workstation" seria preciso
 *       ALTERAR este método (viola o princípio Aberto/Fechado).</li>
 *   <li>Cada chamada faz {@code new} de todas as peças, mesmo que sejam
 *       idênticas às de outra máquina (sem Flyweight).</li>
 * </ul>
 */
public class LojaSemPadroes {

    public static int objetosCriados = 0;

    public static ComputadorSemPadroes montar(String categoria, String nome) {
        switch (categoria) {
            case "gamer": {
                Processador cpu = new Processador("AMD", "Ryzen 7 7800X3D", 2399.00, 8, 4.2, TipoMemoria.DDR5);
                Memoria mem = new Memoria("Kingston", "Fury Beast 16GB DDR5", 449.90, 16, TipoMemoria.DDR5, 6000);
                Armazenamento ssd = new Armazenamento("Samsung", "990 Pro 1TB", 699.90, 1000, "SSD NVMe Gen4");
                PlacaDeVideo gpu = new PlacaDeVideo("NVIDIA", "GeForce RTX 4070 Super", 4299.00, 12, false);
                SistemaOperacional so = new SistemaOperacional("Microsoft", "Windows 11", 899.00, "Home");
                objetosCriados += 5;
                return new ComputadorSemPadroes(nome, cpu, mem, mem, null, null, ssd, null, gpu, so);
            }
            case "escritorio": {
                Processador cpu = new Processador("Intel", "Core i3-13100", 749.90, 4, 3.4, TipoMemoria.DDR4);
                Memoria mem = new Memoria("Crucial", "Basics 8GB DDR4", 159.90, 8, TipoMemoria.DDR4, 3200);
                Armazenamento ssd = new Armazenamento("Kingston", "A400 480GB", 219.90, 480, "SSD SATA");
                PlacaDeVideo gpu = new PlacaDeVideo("Intel", "UHD Graphics 730", 0.00, 0, true);
                SistemaOperacional so = new SistemaOperacional("Microsoft", "Windows 11", 1299.00, "Pro");
                objetosCriados += 5;
                return new ComputadorSemPadroes(nome, cpu, mem, mem, null, null, ssd, null, gpu, so);
            }
            // case "servidor": ...  case "workstation": ...  -> cada nova categoria altera esta classe
            default:
                throw new IllegalArgumentException("Categoria desconhecida: " + categoria);
        }
    }
}
