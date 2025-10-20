package br.senai.sp.jandira.mediafinal.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


// extends Application para usar a classe
public class TelaMediaFinal extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        stage.setWidth(500); // define a largura da tela
       // stage.setHeight(550); // define a altura da tela
        stage.setResizable(false); // define se a tela é de tamanho ajustavel
        stage.setTitle("Média Final"); // define o titulo

        BorderPane root = new BorderPane(); //criar o painel principal (root)

        // criar label com o titulo da tela
        Label titulo = new Label();
        titulo.setText("Escola SENAI \"Prof. Vicente Amato\"");

        HBox painelSuperior = new HBox(); //criar o HBox
        painelSuperior.getChildren().addAll(titulo);  //adiciona o label titulo no hbox
        painelSuperior.setStyle("-fx-background-color:blue");
        titulo.setStyle("-fx-font-size:22; -fx-text-fill:white");
        titulo.setPadding(new Insets(10, 0, 10, 10));

        //criar formulario com VBOX
        VBox painelFormulario = new VBox();
        Label lblNomeAluno = new Label("Nome do Aluno:");
        Label lblNota1 = new Label("Nota 1:");
        Label lblNota2 = new Label("Nota 2:");
        Label lblNota3 = new Label("Nota 3:");
        Label lblNota4 = new Label("Nota 4:");

        TextField tfNomeAluno = new TextField();
        TextField tfNota1 = new TextField();
        TextField tfNota2 = new TextField();
        TextField tfNota3 = new TextField();
        TextField tfNota4 = new TextField();

        painelFormulario.getChildren().addAll(
                lblNomeAluno, tfNomeAluno,
                lblNota1, tfNota1,
                lblNota2, tfNota2,
                lblNota3, tfNota3,
                lblNota4, tfNota4
        );

        painelFormulario.setStyle("-fx-background-color:grey");
        painelFormulario.setPadding(new Insets(20, 20, 30, 20));
        painelFormulario.setSpacing(5);

        // criar botões na lateral direita
        VBox painelBotoes = new VBox();
        Button btCalcularMedia = new Button("Calcular");
        Button btLimpar = new Button("Limpar");
        Button btSair = new Button("Sair");

        painelBotoes.getChildren().addAll(
                btCalcularMedia, btLimpar, btSair
        );

        painelBotoes.setStyle("-fx-background-color:grey");
        painelBotoes.setPadding(new Insets(10,10,10,0));
        painelBotoes.setSpacing(20);
        painelBotoes.setAlignment(Pos.CENTER);
        btLimpar.setPrefWidth(100);
        btCalcularMedia.setPrefWidth(100);
        btSair.setPrefWidth(100);
        btSair.setPrefHeight(60);
        btLimpar.setPrefHeight(60);
        btCalcularMedia.setPrefHeight(80);


        // criar box final
        VBox painelResultado = new VBox();
        Label lblResultados = new Label("Resultados:");
        Label lblNomeResultado = new Label("Nome do aluno: ");
        Label lblMediaFinal = new Label("Média final:");
        Label lblSituacao = new Label("Situação:");

        painelResultado.getChildren().addAll(
                lblResultados,
                lblNomeResultado,
                lblMediaFinal,
                lblSituacao
        );
        painelResultado.setStyle("-fx-background-color:blue");
        painelResultado.setPadding(new Insets(5, 0, 10, 5));
        lblMediaFinal.setStyle("-fx-font-size:20;  -fx-text-fill:white");
        lblResultados.setStyle("-fx-font-size:20;  -fx-text-fill:white");
        lblNomeResultado.setStyle("-fx-font-size:20;  -fx-text-fill:white");
        lblSituacao.setStyle("-fx-font-size:20;  -fx-text-fill:white");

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
    }

}
