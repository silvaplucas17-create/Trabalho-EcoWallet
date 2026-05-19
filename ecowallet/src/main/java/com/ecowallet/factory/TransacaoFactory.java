package com.ecowallet.factory;

import com.ecowallet.model.Categoria;
import com.ecowallet.model.Despesa;
import com.ecowallet.model.Receita;
import com.ecowallet.model.Transacao;

import java.time.LocalDate;

public class TransacaoFactory {

    public static Transacao criar(
            String descricao,
            double valor,
            LocalDate data,
            Categoria categoria
    ) {

        if (valor >= 0) {

            return new Receita(
                    descricao,
                    valor,
                    data,
                    categoria
            );

        } else {

            return new Despesa(
                    descricao,
                    valor,
                    data,
                    categoria
            );
        }
    }
}