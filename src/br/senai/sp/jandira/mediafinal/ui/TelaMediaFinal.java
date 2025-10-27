package br.senai.sp.jandira.mediafinal.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.Optional;


// extends Application para usar a classe
public class TelaMediaFinal extends Application {

    VBox painelResultado;
    TextField tfNomeAluno;
    TextField tfNota1;
    TextField tfNota2;
    TextField tfNota3;
    TextField tfNota4;

    @Override
    public void start(Stage stage) throws Exception {

        // stage.setWidth(500); // define a largura da tela
        stage.setHeight(500); // define a altura da tela
        stage.setResizable(false); // define se a tela é de tamanho ajustavel
        stage.setTitle("Média Final"); // define o titulo

        BorderPane root = new BorderPane(); //criar o painel principal (root)
        root.setStyle("-fx-background-color: #525252");

        // criar label com o titulo da tela
        Label titulo = new Label();
        titulo.setText("Escola SENAI \"Prof. Vicente Amato\"");

        HBox painelSuperior = new HBox(); //criar o HBox
        painelSuperior.getChildren().addAll(titulo);  //adiciona o label titulo no hbox
        painelSuperior.setStyle("-fx-background-color:rgb(45,93,105)");
        titulo.setStyle("-fx-font-size:22; -fx-text-fill:#ffffff");
        titulo.setPadding(new Insets(10, 10, 10, 10));

        //criar formulario com VBOX
        VBox painelFormulario = new VBox();
        Label lblNomeAluno = new Label("Nome do Aluno:");
        Label lblNota1 = new Label("Nota 1:");
        Label lblNota2 = new Label("Nota 2:");
        Label lblNota3 = new Label("Nota 3:");
        Label lblNota4 = new Label("Nota 4:");

        tfNomeAluno = new TextField();
        tfNota1 = new TextField();
        tfNota2 = new TextField();
        tfNota3 = new TextField();
        tfNota4 = new TextField();

        painelFormulario.getChildren().addAll(
                lblNomeAluno, tfNomeAluno,
                lblNota1, tfNota1,
                lblNota2, tfNota2,
                lblNota3, tfNota3,
                lblNota4, tfNota4
        );

        painelFormulario.setStyle("-fx-background-color:rgb(82,82,82); ");
        painelFormulario.setPadding(new Insets(20, 20, 0, 10));
        painelFormulario.setSpacing(5);
        lblNomeAluno.setStyle("-fx-text-fill:#ffffff; fx-font-size:15");
        lblNota1.setStyle("-fx-text-fill:#ffffff; fx-font-size:15");
        lblNota2.setStyle("-fx-text-fill:#ffffff; fx-font-size:15");
        lblNota3.setStyle("-fx-text-fill:#ffffff ; fx-font-size:15");
        lblNota4.setStyle("-fx-text-fill:#ffffff ; fx-font-size:15");


        // criar botões na lateral direita
        VBox painelBotoes = new VBox();
        Button btCalcularMedia = new Button("Calcular");
        Button btLimpar = new Button("Limpar");
        Button btSair = new Button("Sair");

        painelBotoes.getChildren().addAll(
                btCalcularMedia, btLimpar, btSair
        );

        painelBotoes.setStyle("-fx-background-color:#525252; -fx-alignment: CENTER;");
        painelBotoes.setPadding(new Insets(15,10,0,0));
        painelBotoes.setSpacing(20);
        painelBotoes.setAlignment(Pos.CENTER);
        btLimpar.setPrefWidth(100);
        btCalcularMedia.setPrefWidth(100);
        btSair.setPrefWidth(100);
        btSair.setPrefHeight(60);
        btLimpar.setPrefHeight(60);
        btCalcularMedia.setPrefHeight(80);


        // criar box final
        painelResultado = new VBox();
        Label lblResultados = new Label("Resultados");
        Label lblNomeResultado = new Label("Nome do aluno: ");
        Label lblMediaFinal = new Label("Média final:");
        Label lblSituacao = new Label("Situação:");

        painelResultado.getChildren().addAll(
                lblResultados,
                lblNomeResultado,
                lblMediaFinal,
                lblSituacao
        );
        painelResultado.setStyle("-fx-background-color:#2d5d69");
        painelResultado.setPadding(new Insets(5, 0, 10, 5));
        lblMediaFinal.setStyle("-fx-font-size:15;  -fx-text-fill:#ffffff;");
        lblResultados.setStyle("-fx-font-size:20;  -fx-text-fill:#ffffff");
        lblNomeResultado.setStyle("-fx-font-size:15;  -fx-text-fill:#ffffff");
        lblSituacao.setStyle("-fx-font-size:15;  -fx-text-fill:#ffffff");

        //cria o objeto scene
        Scene scene = new Scene(root);

        //coloca o painelSuperior no topo do root
        root.setTop(painelSuperior);
        root.setCenter(painelFormulario);
        root.setRight(painelBotoes);
        root.setBottom(painelResultado);

        //colocar a scene no stage
        stage.setScene(scene);

        stage.show();

        // ******* INTERCEPTAR CLIQUES NOS BOTÕES *******
        btCalcularMedia.setOnAction(e -> {
            if (validarEntrada()){
                String nomeAluno = tfNomeAluno.getText();
                String nota1 = tfNota1.getText();
                String nota2 = tfNota2.getText();
                String nota3 = tfNota3.getText();
                String nota4 = tfNota4.getText();
                lblNomeResultado.setText("Nome do aluno: " + nomeAluno);

                double media = calcularMedia(nota1, nota2, nota3, nota4);
                String mediaFormatada = String.format("%.2f", media);
                lblMediaFinal.setText("Média final: " + mediaFormatada);

                String situacao = definirSituacao(media);
                lblSituacao.setText("Situação: " + situacao);
            }

        });

        btLimpar.setOnAction(e -> {
            tfNomeAluno.setText("");
            tfNota1.setText("");
            tfNota2.setText("");
            tfNota3.setText("");
            tfNota4.setText("");
            lblMediaFinal.setText("Média final: ");
            lblNomeResultado.setText("Nome do aluno: ");
            lblSituacao.setText("Situação: ");

            painelResultado.setStyle("-fx-background-color:#2d5d69");

            tfNomeAluno.requestFocus();
        });

        btSair.setOnAction(e -> {
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION,"Sair do programa?", ButtonType.YES, ButtonType.NO);
            Optional<ButtonType> resposta = alerta.showAndWait();

            if (resposta.get() == ButtonType.YES) {
                System.exit(0);
            }

        });

    }



    private double calcularMedia(String n1, String n2, String n3, String n4) {
        double nota1 = Double.parseDouble(n1);
        double nota2 = Double.parseDouble(n2);
        double nota3 = Double.parseDouble(n3);
        double nota4 = Double.parseDouble(n4);
        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        return media;
    }

    private String definirSituacao(double media) {
        String situacao;
        if (media < 4) {
            situacao = "REPROVADO!";
            painelResultado.setStyle("-fx-background-color:#be0404;");
        } else if (media >= 6) {
            situacao = "APROVADO!";
            painelResultado.setStyle("-fx-background-color:#1f980d;");
        }else{
            situacao = "RECUPERAÇÃO!";
            painelResultado.setStyle("-fx-background-color: #d78100;");
        }
        return situacao;
    }

    private boolean validarEntrada() {
        if (tfNomeAluno.getText().isEmpty()) {
            mostrarAlerta(Alert.AlertType.ERROR, "Preencha o nome do aluno!");
            tfNomeAluno.requestFocus();
            return false;
        }else if(tfNota1.getText().isEmpty()) {
            mostrarAlerta(Alert.AlertType.ERROR, "Preencha a primeira nota do aluno!");
            tfNota1.requestFocus();
            return false;
        }else if(tfNota2.getText().isEmpty()) {
            mostrarAlerta(Alert.AlertType.ERROR, "Preencha a segunda nota do aluno!");
            tfNota2.requestFocus();
            return false;
        }else if(tfNota3.getText().isEmpty()) {
            mostrarAlerta(Alert.AlertType.ERROR, "Preencha a terceira nota do aluno!");
            tfNota3.requestFocus();
            return false;
        }else if(tfNota4.getText().isEmpty()) {
            mostrarAlerta(Alert.AlertType.ERROR, "Preencha a quarta nota do aluno!");
            tfNota4.requestFocus();
            return false;
        }
        return true;
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensagem) {
        Alert alerta = new Alert(tipo, mensagem);
        alerta.showAndWait();
    }

}