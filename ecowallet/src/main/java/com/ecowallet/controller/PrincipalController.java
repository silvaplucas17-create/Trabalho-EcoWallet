package com.ecowallet.controller;

import com.ecowallet.factory.TransacaoFactory;
import com.ecowallet.model.Categoria;
import com.ecowallet.model.GerenciadorFinancas;
import com.ecowallet.model.Transacao;
import com.ecowallet.persistence.PersistenciaService;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class PrincipalController implements Initializable {

    @FXML
    private TextField txtDescricao;

    @FXML
    private TextField txtValor;

    @FXML
    private DatePicker datePicker;

    @FXML
    private ComboBox<Categoria> comboCategoria;

    @FXML
    private TableView<Transacao> tabela;

    @FXML
    private TableColumn<Transacao, String> colDescricao;

    @FXML
    private TableColumn<Transacao, Double> colValor;

    @FXML
    private TableColumn<Transacao, LocalDate> colData;

    @FXML
    private Label lblSaldo;

    private GerenciadorFinancas gerenciador;

    private ObservableList<Transacao> lista;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        gerenciador = new GerenciadorFinancas();

        lista = FXCollections.observableArrayList();

        comboCategoria.setItems(
                FXCollections.observableArrayList(
                        Categoria.values()
                )
        );

        colDescricao.setCellValueFactory(
                dados -> new SimpleStringProperty(
                        dados.getValue().getDescricao()
                )
        );

        colValor.setCellValueFactory(
                dados -> new SimpleObjectProperty<>(
                        dados.getValue().getValor()
                )
        );

        colData.setCellValueFactory(
                dados -> new SimpleObjectProperty<>(
                        dados.getValue().getData()
                )
        );

        tabela.setItems(lista);

        atualizarSaldo();
    }

    @FXML
    public void adicionarTransacao() {

        try {

            String descricao =
                    txtDescricao.getText();

            double valor =
                    Double.parseDouble(
                            txtValor.getText()
                    );

            LocalDate data =
                    datePicker.getValue();

            Categoria categoria =
                    comboCategoria.getValue();

            Transacao transacao =
                    TransacaoFactory.criar(
                            descricao,
                            valor,
                            data,
                            categoria
                    );

            gerenciador.adicionarTransacao(
                    transacao
            );

            lista.clear();

            lista.addAll(
                    gerenciador.getTransacoes()
            );

            PersistenciaService.salvar(
                    gerenciador.getTransacoes()
            );

            atualizarSaldo();

            limparCampos();

        } catch (NumberFormatException e) {

            System.out.println(
                    "Valor inválido!"
            );
        }
    }

    @FXML
    public void removerTransacao() {

        Transacao selecionada =
                tabela.getSelectionModel()
                        .getSelectedItem();

        if (selecionada != null) {

            gerenciador.removerTransacao(
                    selecionada
            );

            lista.clear();

            lista.addAll(
                    gerenciador.getTransacoes()
            );

            PersistenciaService.salvar(
                    gerenciador.getTransacoes()
            );

            atualizarSaldo();
        }
    }

    private void atualizarSaldo() {

        double saldo =
                gerenciador.calcularSaldo();

        lblSaldo.setText(
                "Saldo: R$ " + saldo
        );
    }

    private void limparCampos() {

        txtDescricao.clear();

        txtValor.clear();

        datePicker.setValue(null);

        comboCategoria.setValue(null);
    }
}