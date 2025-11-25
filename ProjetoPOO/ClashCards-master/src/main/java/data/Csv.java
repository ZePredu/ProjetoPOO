package data;

import core.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Csv {

    private static final String CAMINHO_ARQUIVO = "cartas.csv";

    public static void salvarArquivo(List<Carta> listaCartas) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO_ARQUIVO))) {
            bw.write("Nome,Nivel,Elixir,Tipo,Raridade,Imagem,Dano,DanoPs,PontosDeVida,Alvos,Velocidade,VelocidadeImpacto,Alcance,Decks");
            bw.newLine();

            for (Carta carta : listaCartas) {
                String linha = String.format("%s,%d,%d,%s,%s,%s,%d,%d,%d,%s,%s,%d,%s,%s",
                        carta.getNome(),
                        carta.getNivel(),
                        carta.getElixir(),
                        carta.getTipo(),
                        carta.getRaridade(),
                        carta.getImagem(),
                        carta.getDano(),
                        carta.getDanoPs(),
                        carta.getPontosDeVida(),
                        carta.getAlvos(),
                        carta.getVelocidade(),
                        carta.getVelocidadeDoImpacto(),
                        carta.getAlcance(),
                        carta.getDecksInfo() // <--- AQUI
                );
                bw.write(linha);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao gravar arquivo: " + e.getMessage());
        }
    }

    public static List<Carta> lerArquivo() {
        List<Carta> lista = new ArrayList<>();
        File arquivo = new File(CAMINHO_ARQUIVO);

        if (!arquivo.exists()) return lista;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha = br.readLine();
            linha = br.readLine();

            while (linha != null) {
                if(linha.trim().isEmpty()) {
                    linha = br.readLine();
                    continue;
                }

                String[] dados = linha.split(",");

                String nome = dados[0];
                int nivel = Integer.parseInt(dados[1].trim());
                int elixir = Integer.parseInt(dados[2].trim());
                Tipo tipo = Tipo.valueOf(dados[3].trim().toUpperCase());
                Raridade raridade = Raridade.valueOf(dados[4].trim().toUpperCase());
                String imagem = dados[5].trim();
                int dano = Integer.parseInt(dados[6].trim());
                int danoPs = Integer.parseInt(dados[7].trim());
                int pontosDeVida = Integer.parseInt(dados[8].trim());
                Alvos alvos = Alvos.valueOf(dados[9].trim().toUpperCase());
                Velocidade velocidade = Velocidade.valueOf(dados[10].trim().toUpperCase());
                int velocidadeDoImpacto = Integer.parseInt(dados[11].trim());
                Alcance alcance = Alcance.valueOf(dados[12].trim().toUpperCase());

                Carta carta = new Carta(nome, nivel, elixir, tipo, raridade, imagem, dano,
                        danoPs, pontosDeVida, alvos, velocidade, velocidadeDoImpacto, alcance);

                if (dados.length > 13) {
                    carta.setDecksInfo(dados[13].trim());
                }

                lista.add(carta);
                linha = br.readLine();
            }
        } catch (Exception e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
        return lista;
    }
}