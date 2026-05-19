package com.ecowallet.persistence;

import com.ecowallet.model.*;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaService {

    private static final String ARQUIVO = "transacoes.txt";

    public static void salvar(List<Transacao> lista) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(ARQUIVO))) {

            for (Transacao t : lista) {

                String tipo =
                        t instanceof Receita ? "Receita" : "Despesa";

                writer.write(
                        tipo + ";" +
                        t.getDescricao() + ";" +
                        t.getValor() + ";" +
                        t.getData() + ";" +
                        t.getCategoria()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Transacao> carregar() {

        List<Transacao> lista = new ArrayList<>();

        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) {
            return lista;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(ARQUIVO))) {

            String linha;

            while ((linha = reader.readLine()) != null) {

                String[] dados = linha.split(";");

                String tipo = dados[0];
                String descricao = dados[1];
                double valor = Double.parseDouble(dados[2]);
                LocalDate data = LocalDate.parse(dados[3]);
                Categoria categoria =
                        Categoria.valueOf(dados[4]);

                Transacao transacao;

                if (tipo.equals("Receita")) {

                    transacao = new Receita(
                            descricao,
                            valor,
                            data,
                            categoria
                    );

                } else {

                    transacao = new Despesa(
                            descricao,
                            valor,
                            data,
                            categoria
                    );
                }

                lista.add(transacao);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return lista;
    }
}