package br.edu.ifsp.clashcards;

import core.*;
import data.Csv;
import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class HelloApplication extends Application {

    private Stage palcoPrincipal;

    // Listas para guardar as cartas
    private List<Carta> listaCartas = new ArrayList<>();
    private List<Carta> deck1 = new ArrayList<>();
    private List<Carta> deck2 = new ArrayList<>();
    private List<Carta> deck3 = new ArrayList<>();

    // Variável para saber qual deck está selecionado
    private int deckSelecionado = 1;

    // Painéis principais
    private BorderPane telaPrincipal = new BorderPane();
    private TilePane gridDeckVisual;
    private Label lblElixirMedio;
    private Label lblTituloDeck;

    @Override
    public void start(Stage stage) {
        this.palcoPrincipal = stage;

        // 1. Carrega os dados do arquivo CSV
        listaCartas = Csv.lerArquivo();

        // 2. Distribui as cartas nos decks baseado na coluna nova do CSV
        distribuirCartasNosDecks();

        // --- Montagem do Menu Superior ---
        HBox menuSuperior = new HBox();
        menuSuperior.setStyle("-fx-background-color: #4485F4;");

        // Criando os botões
        Button btnCriar = criarBotaoMenu("Criar Carta", "/imagens/criarCartas.png");
        Button btnDecks = criarBotaoMenu("Decks", "/imagens/decks.png");
        Button btnColecao = criarBotaoMenu("Coleção", "/imagens/colecao.png");
        Button btnEventos = criarBotaoMenu("", "/imagens/eventos.png");

        // Ações dos botões
        btnCriar.setOnAction(e -> {
            telaPrincipal.setCenter(criarTelaFormulario(null));
            atualizarEstiloBotoesMenu(btnCriar, btnDecks, btnColecao, btnEventos);
        });

        btnDecks.setOnAction(e -> {
            telaPrincipal.setCenter(criarTelaDecks());
            atualizarEstiloBotoesMenu(btnDecks, btnCriar, btnColecao, btnEventos);
        });

        btnColecao.setOnAction(e -> {
            telaPrincipal.setCenter(criarTelaColecao());
            atualizarEstiloBotoesMenu(btnColecao, btnCriar, btnDecks, btnEventos);
        });

        btnEventos.setOnAction(e -> {
            telaPrincipal.setCenter(criarTelaEventos());
            atualizarEstiloBotoesMenu(btnEventos, btnCriar, btnColecao, btnDecks);
        });

        menuSuperior.getChildren().addAll(btnCriar, btnDecks, btnColecao, btnEventos);
        telaPrincipal.setTop(menuSuperior);

        // Carrega a tela inicial
        configurarTelaInicial();

        // Configurações da Janela
        Scene cena = new Scene(telaPrincipal);
        stage.setTitle("ClashCards - Trabalho");
        stage.setScene(cena);
        stage.setFullScreen(true);
        stage.show();
    }

    //SALVAR/CARREGAR DECKS

    private void distribuirCartasNosDecks() {
        deck1.clear(); deck2.clear(); deck3.clear();
        for (Carta c : listaCartas) {
            String info = c.getDecksInfo();
            if (info == null) continue;
            if (info.contains("1")) deck1.add(c);
            if (info.contains("2")) deck2.add(c);
            if (info.contains("3")) deck3.add(c);
        }
    }

    private void prepararSalvar() {
        for (Carta c : listaCartas) {
            String info = "";
            if (deck1.contains(c)) info += "1-";
            if (deck2.contains(c)) info += "2-";
            if (deck3.contains(c)) info += "3-";
            c.setDecksInfo(info);
        }
        Csv.salvarArquivo(listaCartas);
    }

    // MÉTODOS VISUAIS AUXILIARES

    private Button criarBotaoMenu(String texto, String caminhoIcone) {
        Button btn = new Button(texto);
        btn.setPrefSize(480, 100);
        try {
            Image img = new Image(getClass().getResourceAsStream(caminhoIcone));
            ImageView view = new ImageView(img);
            view.setFitHeight(80); view.setFitWidth(80); view.setPreserveRatio(true);
            btn.setGraphic(view);
        } catch (Exception e) {
            System.out.println("Erro imagem: " + caminhoIcone);
        }
        btn.setStyle("-fx-background-color: #026E7B; -fx-border-color: white; -fx-border-width: 2; -fx-border-radius: 5; -fx-text-fill: white; -fx-font-size: 30px; -fx-font-weight: bold;");
        return btn;
    }

    private void atualizarEstiloBotoesMenu(Button selecionado, Button... outros) {
        selecionado.setStyle("-fx-background-color: #026E7B; -fx-border-color: #F9CF01; -fx-border-width: 2; -fx-text-fill: white; -fx-font-size: 30px; -fx-font-weight: bold;");
        for (Button b : outros) {
            b.setStyle("-fx-background-color: #026E7B; -fx-border-color: white; -fx-border-width: 2; -fx-text-fill: white; -fx-font-size: 30px; -fx-font-weight: bold;");
        }
    }

    private void configurarTelaInicial() {

        AnchorPane painelInicial = new AnchorPane();
        painelInicial.setStyle("-fx-background-color: #4485F4;");
        Label lblBemVindo = new Label("Bem-Vindo ao ClashCards!");
        lblBemVindo.setStyle("-fx-font-size: 83px; -fx-text-fill: #F9CF01; -fx-font-weight: bold;");
        ImageView imgRei = new ImageView(new Image(getClass().getResourceAsStream("/imagens/rei.png")));
        Label lblNome = new Label("Feito por: Nicolas Busa e José Pedro");
        lblNome.setStyle("-fx-font-size: 30px; -fx-text-fill: #F9CF01; -fx-font-weight: bold;");
        AnchorPane.setTopAnchor(lblNome, 700.0);
        AnchorPane.setRightAnchor(lblNome, 60.0);
        AnchorPane.setTopAnchor(lblBemVindo, 60.0); AnchorPane.setRightAnchor(lblBemVindo, 20.0);
        AnchorPane.setLeftAnchor(imgRei, -100.0);
        painelInicial.getChildren().addAll(lblBemVindo, imgRei, lblNome);
        telaPrincipal.setCenter(painelInicial);
    }


    //DECKS

    private Pane criarTelaDecks() {
        VBox layoutVertical = new VBox(15);
        layoutVertical.setStyle("-fx-background-color: #4485F4; -fx-padding: 20px;");
        layoutVertical.setAlignment(Pos.TOP_CENTER);

        lblTituloDeck = new Label("Editando Deck " + deckSelecionado);
        lblTituloDeck.setStyle("-fx-font-size: 40px; -fx-text-fill: #F9CF01; -fx-font-weight: bold; -fx-effect: dropshadow(three-pass-box, black, 2, 0, 0, 0);");

        HBox containerBotoes = new HBox(20);
        containerBotoes.setAlignment(Pos.CENTER);
        Button btnD1 = criarBotaoDeck("1", 1);
        Button btnD2 = criarBotaoDeck("2", 2);
        Button btnD3 = criarBotaoDeck("3", 3);

        atualizarCorBotoesDeck(btnD1, btnD2, btnD3);
        containerBotoes.getChildren().addAll(btnD1, btnD2, btnD3);

        gridDeckVisual = new TilePane();
        gridDeckVisual.setHgap(15); gridDeckVisual.setVgap(15);
        gridDeckVisual.setPrefColumns(4);
        gridDeckVisual.setMaxWidth(650); gridDeckVisual.setPrefHeight(450);
        gridDeckVisual.setAlignment(Pos.CENTER);

        HBox infoElixir = new HBox(10); infoElixir.setAlignment(Pos.CENTER);
        Label lblCusto = new Label("Custo Médio de Elixir:"); lblCusto.setStyle("-fx-text-fill: white; -fx-font-size: 30px; -fx-font-weight: bold;");
        lblElixirMedio = new Label("0.0"); lblElixirMedio.setStyle("-fx-text-fill: #FF00FF; -fx-font-size: 40px; -fx-font-weight: bold;");
        infoElixir.getChildren().addAll(lblCusto, lblElixirMedio);

        atualizarGridDeck();
        layoutVertical.getChildren().addAll(lblTituloDeck, containerBotoes, gridDeckVisual, infoElixir);
        return new StackPane(layoutVertical);
    }

    private Button criarBotaoDeck(String texto, int numero) {
        Button btn = new Button(texto);
        btn.setPrefSize(80, 80);
        btn.setOnAction(e -> {
            deckSelecionado = numero;
            lblTituloDeck.setText("Editando Deck " + deckSelecionado);
            HBox pai = (HBox) btn.getParent();
            Button b1 = (Button) pai.getChildren().get(0);
            Button b2 = (Button) pai.getChildren().get(1);
            Button b3 = (Button) pai.getChildren().get(2);
            atualizarCorBotoesDeck(b1, b2, b3);
            atualizarGridDeck();
        });
        return btn;
    }

    private void atualizarCorBotoesDeck(Button b1, Button b2, Button b3) {
        String styleNormal = "-fx-background-color: #026E7B; -fx-text-fill: white; -fx-border-width: 2; -fx-border-color: white; -fx-background-radius: 10; -fx-font-size: 30px; -fx-font-weight: bold;";
        String styleSelecionado = "-fx-background-color: #F9CF01; -fx-text-fill: #026E7B; -fx-border-width: 4; -fx-border-color: #026E7B; -fx-background-radius: 10; -fx-font-size: 30px; -fx-font-weight: bold;";
        if(deckSelecionado == 1) b1.setStyle(styleSelecionado); else b1.setStyle(styleNormal);
        if(deckSelecionado == 2) b2.setStyle(styleSelecionado); else b2.setStyle(styleNormal);
        if(deckSelecionado == 3) b3.setStyle(styleSelecionado); else b3.setStyle(styleNormal);
    }

    private void atualizarGridDeck() {
        gridDeckVisual.getChildren().clear();
        List<Carta> deckAtual = getDeckAtual();
        double somaElixir = 0;

        for (int i = 0; i < 8; i++) {
            if (i < deckAtual.size()) {
                Carta c = deckAtual.get(i);
                somaElixir += c.getElixir();
                gridDeckVisual.getChildren().add(criarVisualCarta(c, false, false, true));
            } else {
                StackPane vazio = new StackPane();
                vazio.setPrefSize(140, 190);
                vazio.setStyle("-fx-border-color: #026E7B; -fx-border-width: 3; -fx-background-color: rgba(0,0,0,0.2); -fx-background-radius: 10;");
                Label l = new Label("Vazio"); l.setStyle("-fx-text-fill: rgba(255,255,255,0.3); -fx-font-size: 20px; -fx-font-weight: bold;");
                vazio.getChildren().add(l);
                gridDeckVisual.getChildren().add(vazio);
            }
        }
        if (deckAtual.isEmpty()) {
            lblElixirMedio.setText("0.0");
        } else {
            double media = somaElixir / deckAtual.size();
            lblElixirMedio.setText(new DecimalFormat("#.1").format(media));
        }
    }

    private List<Carta> getDeckAtual() {
        if (deckSelecionado == 2) return deck2;
        if (deckSelecionado == 3) return deck3;
        return deck1;
    }

    private void gerenciarDeck(Carta c, boolean adicionar) {
        List<Carta> deck = getDeckAtual();
        if (adicionar) {
            if (deck.contains(c)) {
                mostrarAviso("Já está no Deck " + deckSelecionado + "!");
            } else if (deck.size() >= 8) {
                mostrarAviso("Deck Cheio!");
            } else {
                deck.add(c);
                mostrarAviso("Adicionado no Deck" + deckSelecionado + "!");
                prepararSalvar();
            }
        } else {
            deck.remove(c);
            atualizarGridDeck();
            mostrarAviso("Removido!");
            prepararSalvar();
        }
    }

    private void mostrarAviso(String msg) {
        if (telaPrincipal.getCenter() instanceof StackPane) {
            StackPane root = (StackPane) telaPrincipal.getCenter();
            Label lbl = new Label(msg);
            lbl.setStyle("-fx-background-color: rgba(0,0,0,0.85); -fx-text-fill: white; -fx-font-size: 30px; -fx-font-weight: bold; -fx-padding: 20px; -fx-background-radius: 20;");
            root.getChildren().add(lbl);
            FadeTransition ft = new FadeTransition(Duration.millis(2000), lbl);
            ft.setFromValue(1.0); ft.setToValue(0.0); ft.setDelay(Duration.millis(500));
            ft.setOnFinished(e -> root.getChildren().remove(lbl));
            ft.play();
        }
    }


    //VISUAL DA CARTA (COM IMAGEPATTERN)

    private StackPane criarVisualCarta(Carta c, boolean isGrande, boolean comOverlay, boolean removeClick) {
        double w;
        if (isGrande == true) {
            w = 220;
        } else {
            w = 140;
        }
        double h;
        if (isGrande == true) {
            h = 300;
        } else {
            h = 190;
        }

        StackPane painelEmpilhado = new StackPane();
        painelEmpilhado.setPrefSize(w, h);

        // 1. Imagem da carta
        Paint preenchimento;
        try {
            if (c.getImagem() != null && !c.getImagem().isEmpty()) {
                Image img = new Image(c.getImagem());

                // Preenche o fundo completamente.
                preenchimento = new ImagePattern(img, 0, 0, 1, 1, true);
            } else {
                preenchimento = Color.WHITE;
            }
        } catch (Exception e) {
            preenchimento = Color.WHITE;
        }

        // Formato carta lendaria
        if (c.getRaridade() == Raridade.LENDARIA) {
            // Borda Hexagonal
            Polygon borda = new Polygon(w/2,0, w,h*0.15, w,h*0.85, w/2,h, 0,h*0.85, 0,h*0.15);
            Stop[] stops = { new Stop(0, Color.RED),
                             new Stop(0.5, Color.GREEN),
                             new Stop(1, Color.VIOLET) };

            borda.setFill(new LinearGradient(0,0,1,1,true,CycleMethod.NO_CYCLE, stops));
            borda.setEffect(new javafx.scene.effect.DropShadow(10, Color.BLACK));

            // Fundo Hexagonal (Com a imagem)
            double m;
            if (isGrande == true) {
                m = 6;
            } else {
                m = 4;
            }
            Polygon fundo = new Polygon((w-m*2)/2,0, w-m*2,(h-m*2)*0.15, w-m*2,(h-m*2)*0.85, (w-m*2)/2,h-m*2, 0,(h-m*2)*0.85, 0,(h-m*2)*0.15);
            fundo.setFill(preenchimento);
            painelEmpilhado.getChildren().addAll(borda, fundo);
        } else {
            // Retângulo para cartas normais
            Rectangle fundo = new Rectangle(w, h);
            fundo.setArcWidth(30);
            fundo.setArcHeight(30);

            Color cor = Color.BLACK;
            switch(c.getRaridade()) {
                case COMUM: cor = Color.web("#1E90FF"); break;
                case RARA: cor = Color.ORANGE; break;
                case EPICA: cor = Color.web("#9400D3"); break;
            }
            fundo.setStroke(cor);
            fundo.setStrokeWidth(4);
            fundo.setFill(preenchimento);
            fundo.setEffect(new javafx.scene.effect.DropShadow(5, Color.BLACK));
            painelEmpilhado.getChildren().add(fundo);
        }

        // Textos por cima

        VBox textos = new VBox();
        textos.setAlignment(Pos.TOP_CENTER);
        textos.setPrefSize(w, h);

        double preenchimentoTexto;
        if (isGrande == true) {
            preenchimentoTexto = 15;
        } else {
            preenchimentoTexto = 40;
        }

        textos.setStyle("-fx-padding: " + preenchimentoTexto + "px;");

        Label lblNome = new Label(c.getNome());
        lblNome.setStyle("-fx-font-weight: bold; -fx-text-fill: white; -fx-font-size: " + (w/12) + "px; -fx-effect: dropshadow(one-pass-box, black, 8, 1.0, 0, 0);");

        //empurrador = preenche espaço do nome da carta até o nível
        Region empurrador = new Region();
        VBox.setVgrow(empurrador, Priority.ALWAYS);

        Label lblElixir = new Label("Elixir: " + c.getElixir());
        lblElixir.setStyle("-fx-text-fill: #FF00FF; -fx-font-weight: bold; -fx-font-size: " + (w/14) + "px; -fx-effect: dropshadow(one-pass-box, black, 8, 1.0, 0, 0);");

        textos.getChildren().addAll(lblNome, empurrador, lblElixir);
        painelEmpilhado.getChildren().add(textos);

        // Overlay Menu
        if (comOverlay) {
            VBox menu = criarMenuOpcoes(c, w, h);
            if (c.getRaridade() == Raridade.LENDARIA) {
                menu.setClip(new Polygon(w/2,0, w,h*0.15, w,h*0.85, w/2,h, 0,h*0.85, 0,h*0.15));
            } else {
                Rectangle rec = new Rectangle(w, h);
                rec.setArcWidth(30);
                rec.setArcHeight(30);
                menu.setClip(rec);
            }
            menu.setStyle("-fx-background-color: rgba(0,0,0,0.85);");
            menu.setVisible(false);
            painelEmpilhado.getChildren().add(menu);

            painelEmpilhado.setOnMouseEntered(e -> menu.setVisible(true));
            painelEmpilhado.setOnMouseExited(e -> menu.setVisible(false));
        }

        if (removeClick) {
            painelEmpilhado.setOnMouseClicked(e -> gerenciarDeck(c, false));
            painelEmpilhado.setOnMouseEntered(e -> painelEmpilhado.setOpacity(0.8));
            painelEmpilhado.setOnMouseExited(e -> painelEmpilhado.setOpacity(1.0));
        }
        return painelEmpilhado;
    }

    private VBox criarMenuOpcoes(Carta c, double w, double h) {
        VBox menu = new VBox(10);
        menu.setAlignment(Pos.CENTER);
        menu.setPrefSize(w, h);

        Button btnUsar = new Button("USAR");
        btnUsar.setStyle("-fx-background-color: #32CD32; -fx-text-fill: white; -fx-font-weight: bold;");
        btnUsar.setPrefWidth(120);
        btnUsar.setOnAction(e -> gerenciarDeck(c, true));

        Button btnDetalhes = new Button("Detalhes");
        btnDetalhes.setPrefWidth(120);
        btnDetalhes.setOnAction(e -> telaPrincipal.setCenter(criarTelaDetalhes(c)));

        Button btnEditar = new Button("Editar");
        btnEditar.setStyle("-fx-background-color: #F9CF01; -fx-text-fill: #026E7B; -fx-font-weight: bold;");
        btnEditar.setPrefWidth(120);
        btnEditar.setOnAction(e -> telaPrincipal.setCenter(criarTelaFormulario(c)));

        Button btnExcluir = new Button("Excluir");
        btnExcluir.setStyle("-fx-background-color: #FF4444; -fx-text-fill: white; -fx-font-weight: bold;");
        btnExcluir.setPrefWidth(120);
        btnExcluir.setOnAction(e -> {
            listaCartas.remove(c); deck1.remove(c); deck2.remove(c); deck3.remove(c);
            prepararSalvar();
            telaPrincipal.setCenter(criarTelaColecao());
        });

        menu.getChildren().addAll(btnUsar, btnDetalhes, btnEditar, btnExcluir);
        return menu;
    }


    // TELA CRIAR/EDITAR
    private Pane criarTelaFormulario(Carta cartaParaEditar) {
        boolean isModoEdicao = (cartaParaEditar != null);
        AnchorPane form = new AnchorPane();
        form.setStyle("-fx-background-color: #4485F4;");

        StackPane preview = new StackPane();
        preview.setPrefSize(300, 400);
        AnchorPane.setLeftAnchor(preview, 120.0);
        AnchorPane.setTopAnchor(preview, 100.0);

        ImageView rossi = new ImageView(new Image(getClass().getResourceAsStream("/imagens/rossi.png")));
        rossi.setPreserveRatio(true); rossi.setFitWidth(500);
        AnchorPane.setTopAnchor(rossi, 150.0); AnchorPane.setRightAnchor(rossi, -150.0);

        TextField txtNome = new TextField(isModoEdicao ? cartaParaEditar.getNome() : "");
        txtNome.setPrefWidth(300);
        TextField txtImg = new TextField(isModoEdicao ? cartaParaEditar.getImagem() : "");
        txtImg.setEditable(false); txtImg.setPromptText("..."); txtImg.setPrefWidth(240);
        Button btnImg = new Button("📂");
        btnImg.setStyle("-fx-background-color: #F9CF01; -fx-text-fill: #026E7B; -fx-font-weight: bold;");
        btnImg.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Imagens", "*.png", "*.jpg", "*.jpeg"));
            File f = fc.showOpenDialog(palcoPrincipal);
            if(f != null) txtImg.setText(f.toURI().toString());
        });

        //SLIDERS
        Slider slVida = criarSlider(1, 3000, isModoEdicao ? cartaParaEditar.getPontosDeVida() : 100);
        Slider slDano = criarSlider(1, 1000, isModoEdicao ? cartaParaEditar.getDano() : 100);
        Slider slDPS = criarSlider(1, 1000, isModoEdicao ? cartaParaEditar.getDanoPs() : 100);
        Slider slVelImpacto = criarSlider(1, 5, isModoEdicao ? cartaParaEditar.getVelocidadeDoImpacto() : 1);

        // Slider de Velocidade Movimento
        double velInicial = 2; // Media
        if (isModoEdicao) {
            String v = cartaParaEditar.getVelocidade().name();
            if (v.contains("BAIXA") || v.contains("LENTA")) velInicial = 1;
            else if (v.contains("MEDIA")) velInicial = 2;
            else if (v.contains("ALTA") || v.contains("RAPIDA")) velInicial = 3;
            else if (v.contains("MUITO"))velInicial = 4;
        }
        Slider slMovimento = criarSlider(1, 4, velInicial);

        // Coluna Esquerda (Inputs + Sliders)
        VBox colPrincipal = new VBox(8);
        colPrincipal.getChildren().addAll(
                criarLabelSimples("Nome:"), txtNome,
                criarLabelSimples("Imagem:"), new HBox(5, txtImg, btnImg),
                new Label(" "),
                criarLabelSimples("Vida"), criarBoxSlider(slVida),
                criarLabelSimples("Dano"), criarBoxSlider(slDano),
                criarLabelSimples("Dano/s"), criarBoxSlider(slDPS),
                criarLabelSimples("Vel. Impacto"), criarBoxSlider(slVelImpacto),
                criarLabelSimples("Velocidade"), criarBoxSlider(slMovimento)
        );
        AnchorPane.setRightAnchor(colPrincipal, 600.0);
        AnchorPane.setTopAnchor(colPrincipal, 50.0);

        // Coluna Direita (Seletores)
        ChoiceBox<String> cbRar = new ChoiceBox<>(); cbRar.getItems().addAll("Comum", "Rara", "Épica", "Lendária");
        ChoiceBox<String> cbTip = new ChoiceBox<>(); cbTip.getItems().addAll("Tropa", "Feitiço", "Construção");
        ChoiceBox<String> cbAlv = new ChoiceBox<>(); cbAlv.getItems().addAll("Terrestre", "Aéreo/Terrestre");
        ChoiceBox<String> cbAlc = new ChoiceBox<>(); cbAlc.getItems().addAll("Curto", "Médio", "Longo");
        ChoiceBox<Integer> cbEli = new ChoiceBox<>(); for(int i=1;i<=10;i++) cbEli.getItems().add(i);
        ChoiceBox<Integer> cbNiv = new ChoiceBox<>(); for(int i=1;i<=15;i++) cbNiv.getItems().add(i);

        if(isModoEdicao) {
            cbRar.setValue(formatarEnum(cartaParaEditar.getRaridade()));
            cbTip.setValue(formatarEnum(cartaParaEditar.getTipo()));
            cbAlv.setValue(cartaParaEditar.getAlvos() == Alvos.AEREO_TERRESTRE ? "Aéreo/Terrestre" : "Terrestre");
            cbAlc.setValue(formatarEnum(cartaParaEditar.getAlcance()));
            cbEli.setValue(cartaParaEditar.getElixir());
            cbNiv.setValue(cartaParaEditar.getNivel());
        } else {
            cbRar.setValue("Comum");
            cbTip.setValue("Tropa");
            cbAlv.setValue("Terrestre");
            cbAlc.setValue("Curto");
            cbEli.setValue(1);
            cbNiv.setValue(1);
        }

        VBox colSel = new VBox(5);
        colSel.getChildren().addAll(
                criarLabelSimples("Raridade"), cbRar, criarLabelSimples("Tipo"), cbTip,
                criarLabelSimples("Alvos"), cbAlv, criarLabelSimples("Alcance"), cbAlc,
                criarLabelSimples("Elixir"), cbEli, criarLabelSimples("Nível"), cbNiv
        );
        AnchorPane.setRightAnchor(colSel, 350.0);
        AnchorPane.setTopAnchor(colSel, 50.0);

        // Previeww
        Runnable updatePreview = () -> {
            try {
                Tipo t = Tipo.valueOf(cbTip.getValue().toUpperCase().replace("Ç","C").replace("Ã","A"));
                Raridade r = Raridade.valueOf(cbRar.getValue().toUpperCase().replace("É","E").replace("Á", "A"));

                // Converte slider 1-4 para Enum Velocidade
                int vVal = (int)slMovimento.getValue();
                Velocidade vEnum = Velocidade.MEDIA;
                if(vVal == 1) vEnum = Velocidade.BAIXA; // Ajuste conforme seu Enum
                if(vVal == 3) vEnum = Velocidade.ALTA;
                if(vVal == 4) vEnum = Velocidade.MUITO_ALTA;

                Carta temp = new Carta(txtNome.getText().isEmpty()?"Nova Carta":txtNome.getText(), cbNiv.getValue(), cbEli.getValue(), t, r, txtImg.getText(), (int)slDano.getValue(), (int)slDPS.getValue(), (int)slVida.getValue(), Alvos.TERRESTRE, vEnum, (int)slVelImpacto.getValue(), Alcance.CURTO);
                preview.getChildren().setAll(criarVisualCarta(temp, true, false, false));
            } catch(Exception e) {}
        };

        txtNome.textProperty().addListener(o->updatePreview.run());
        txtImg.textProperty().addListener(o->updatePreview.run());
        cbRar.valueProperty().addListener(o->updatePreview.run());
        cbTip.valueProperty().addListener(o->updatePreview.run());
        cbEli.valueProperty().addListener(o->updatePreview.run());
        slVida.valueProperty().addListener(o->updatePreview.run());
        slMovimento.valueProperty().addListener(o->updatePreview.run());
        updatePreview.run();

        Button btnSalvar = new Button(isModoEdicao ? "Salvar Alterações" : "Criar Carta");
        btnSalvar.setPrefSize(480, 80);
        btnSalvar.setStyle("-fx-background-color: #F9CF01; -fx-text-fill: #026E7B; -fx-font-weight: bold; -fx-font-size: 35px;");
        AnchorPane.setRightAnchor(btnSalvar, 10.0);
        AnchorPane.setBottomAnchor(btnSalvar, 20.0);

        Label lblMsg = new Label("");
        lblMsg.setStyle("-fx-font-size: 20px; font-weight: bold;");
        AnchorPane.setRightAnchor(lblMsg, 10.0);
        AnchorPane.setBottomAnchor(lblMsg, 110.0);

        btnSalvar.setOnAction(e -> {
            if (txtNome.getText().isEmpty()) {
                lblMsg.setText("Preencha o nome!");
                lblMsg.setStyle("-fx-text-fill: red; -fx-font-size: 24px; -fx-font-weight: bold;");
                return;
            }

            boolean existe = false;
            for (Carta c : listaCartas) {
                if (c.getNome().equalsIgnoreCase(txtNome.getText()) && !c.equals(cartaParaEditar)) {
                    existe = true;
                    break;
                }
            }

            if (existe) {
                lblMsg.setText("Nome já usado!");
                lblMsg.setStyle("-fx-text-fill: red; -fx-font-size: 24px; -fx-font-weight: bold;");
                return;
            }

            try {
                Tipo t = Tipo.valueOf(cbTip.getValue().toUpperCase().replace("Ç","C").replace("Ã","A"));
                Raridade r = Raridade.valueOf(cbRar.getValue().toUpperCase().replace("É","E").replace("Á", "A"));
                Alvos a = Alvos.valueOf(cbAlv.getValue().toUpperCase().replace("/","_").replace("É","E"));
                Alcance alc = Alcance.valueOf(cbAlc.getValue().toUpperCase().replace("É","E").replace("MÉDIO","MEDIO"));

                // Converte slider para Enum
                int vVal = (int)slMovimento.getValue();
                Velocidade vEnum = Velocidade.MEDIA;
                if(vVal == 1) vEnum = Velocidade.BAIXA;
                if(vVal == 3) vEnum = Velocidade.ALTA;
                if(vVal == 4) vEnum = Velocidade.MUITO_ALTA;

                Carta nova = new Carta(txtNome.getText(), cbNiv.getValue(), cbEli.getValue(), t, r, txtImg.getText(), (int)slDano.getValue(), (int)slDPS.getValue(), (int)slVida.getValue(), a, vEnum, (int)slVelImpacto.getValue(), alc);

                if (isModoEdicao) {
                    int index = listaCartas.indexOf(cartaParaEditar);
                    nova.setDecksInfo(cartaParaEditar.getDecksInfo());
                    listaCartas.set(index, nova);

                    if(deck1.contains(cartaParaEditar)) deck1.set(deck1.indexOf(cartaParaEditar), nova);
                    if(deck2.contains(cartaParaEditar)) deck2.set(deck2.indexOf(cartaParaEditar), nova);
                    if(deck3.contains(cartaParaEditar)) deck3.set(deck3.indexOf(cartaParaEditar), nova);
                    lblMsg.setText("Editado!");

                } else {
                    listaCartas.add(nova);
                    lblMsg.setText("Criado!");

                    txtNome.clear(); txtImg.clear();
                }
                lblMsg.setStyle("-fx-text-fill: #32CD32; -fx-font-size: 24px; -fx-font-weight: bold;");
                prepararSalvar();
                updatePreview.run();
            } catch(Exception ex) { ex.printStackTrace(); }
        });

        form.getChildren().addAll(rossi, preview, colPrincipal, colSel, btnSalvar, lblMsg);
        return new StackPane(form);
    }


    //OUTRAS TELAS

    private Pane criarTelaColecao() {
        TilePane tp = new TilePane();
        tp.setHgap(25); tp.setVgap(25);
        tp.setPrefColumns(4);
        tp.setStyle("-fx-background-color: #4485F4; -fx-padding: 30px;");
        tp.setAlignment(Pos.CENTER);
        for (Carta c : listaCartas) tp.getChildren().add(criarVisualCarta(c, true, true, false));
        ScrollPane sp = new ScrollPane(tp);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background: #4485F4;");
        return new StackPane(sp);
    }

    private Pane criarTelaDetalhes(Carta c) {
        AnchorPane det = new AnchorPane();
        det.setStyle("-fx-background-color: #4485F4;");
        Label tit = new Label("Detalhes: " + c.getNome());
        tit.setStyle("-fx-font-size: 50px; -fx-text-fill: #F9CF01; -fx-font-weight: bold;");
        AnchorPane.setTopAnchor(tit, 20.0);
        AnchorPane.setLeftAnchor(tit, 40.0);

        VBox info = new VBox(10);
        info.setStyle("-fx-padding: 20px;");
        info.getChildren().addAll(
                linhaDet("Nível:", c.getNivel()), linhaDet("Raridade:", c.getRaridade()),
                linhaDet("Tipo:", c.getTipo()), linhaDet("Elixir:", c.getElixir()),
                linhaDet("Vida:", c.getPontosDeVida()), linhaDet("Dano:", c.getDano()),
                linhaDet("Dano/s:", c.getDanoPs()),
                linhaDet("Velocidade:", c.getVelocidade()),
                linhaDet("Vel. Impacto:", c.getVelocidadeDoImpacto()),
                linhaDet("Alcance:", c.getAlcance()), linhaDet("Alvos:", c.getAlvos())
        );
        AnchorPane.setLeftAnchor(info, 50.0);
        AnchorPane.setTopAnchor(info, 120.0);

        ImageView img = new ImageView();
        try {

            if(c.getImagem()!=null) img.setImage(new Image(c.getImagem()));

        } catch(Exception e){}
        img.setFitHeight(450);
        img.setFitWidth(350);
        img.setPreserveRatio(true);
        AnchorPane.setRightAnchor(img, 200.0);
        AnchorPane.setTopAnchor(img, 120.0);

        Button volt = new Button("Voltar");
        volt.setPrefSize(200, 60);
        volt.setStyle("-fx-background-color: #026E7B; -fx-text-fill: white; -fx-font-size: 30px; -fx-font-weight: bold;");
        volt.setOnAction(e -> telaPrincipal.setCenter(criarTelaColecao()));
        AnchorPane.setBottomAnchor(volt, 40.0);
        AnchorPane.setRightAnchor(volt, 40.0);

        det.getChildren().addAll(tit, img, info, volt);
        return new StackPane(det);
    }

    private Pane criarTelaEventos() {
        AnchorPane ev = new AnchorPane();
        ev.setStyle("-fx-background-color: #4485F4;");
        ImageView img = new ImageView(new Image(getClass().getResourceAsStream("/imagens/construcao.png")));
        img.setPreserveRatio(true); img.setFitWidth(900);
        Label lbl = new Label("Em Desenvolvimento");
        lbl.setStyle("-fx-font-size: 70px; -fx-text-fill: #F9CF01; -fx-font-weight: bold;");
        AnchorPane.setLeftAnchor(img, -50.0);
        AnchorPane.setTopAnchor(img, 10.0);
        AnchorPane.setRightAnchor(lbl, 50.0);
        AnchorPane.setTopAnchor(lbl, 200.0);
        ev.getChildren().addAll(img, lbl);
        return new StackPane(ev);
    }

    //Helpers Simples
    private Label criarLabelSimples(String t) {
        Label l = new Label(t);
        l.setStyle("-fx-font-size: 24px; -fx-text-fill: #F9CF01; -fx-font-weight: bold;"); return l;
    }
    private HBox linhaDet(String k, Object v) {
        Label l1 = new Label(k+" ");
        l1.setStyle("-fx-font-size: 28px; -fx-text-fill: #F9CF01; -fx-font-weight: bold;");
        Label l2 = new Label(String.valueOf(v));
        l2.setStyle("-fx-font-size: 28px; -fx-text-fill: white;");
        return new HBox(l1, l2);
    }
    private Slider criarSlider(double min, double max, double val) {
        Slider s = new Slider(min, max, val);
        s.setPrefWidth(300);
        // Configura para pular de 1 em 1
        s.setBlockIncrement(1);
        s.setMajorTickUnit(1);
        s.setMinorTickCount(0);
        s.setSnapToTicks(true);
        return s;
    }
    private HBox criarBoxSlider(Slider s) {
        Label v = new Label(); v.setStyle("-fx-font-size: 20px; -fx-text-fill: #F9CF01;");
        v.textProperty().bind(s.valueProperty().asString("%.0f"));
        return new HBox(5, s, v);
    }
    private String formatarEnum(Enum<?> e) {
        String s = e.name().toLowerCase(); s = s.substring(0,1).toUpperCase()+s.substring(1);
        switch(s) { case "Construcao":return "Construção"; case "Feitico":return "Feitiço"; case "Lendaria":return "Lendária"; case "Epica":return "Épica"; case "Medio":return "Médio"; default:return s; }
    }

    public static void main(String[] args) { launch(); }
}