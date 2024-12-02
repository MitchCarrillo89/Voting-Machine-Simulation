import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;


import java.io.*;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class simulation extends Application {


    private Socket socket;

    private ObjectOutputStream out;
    private ObjectInputStream in;
    private final Map<String, Runnable> clientActions = new HashMap<>();


    private boolean ScreenStatus = false;
    private BorderPane screen = new BorderPane();
    private VBox stuff = new VBox();


    public void ScreenOn(){
        ScreenStatus = true;
    }
    public int constraint;
    public int count = 0;
    public int color = 0;

    public String background = "#cad6e8";
    public String select = "#aebcd6";

    public String blueBack = "#cad6e8";
    public String blueSelect = "#aebcd6";

    public String pinkBack = "#f4ebf7";
    public String pinkSelect = "#c4aad1";

    public String greenBack = "#d9fadc";
    public String greenSelect = "#9EDF9C";
    BorderPane root = new BorderPane();
    BorderPane empty = new BorderPane();
    TextField readerField = new TextField ();





    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {

        connectToServer();
        BorderPane rooty = new BorderPane();
        empty.setMinSize(900,800);
        empty.setMaxSize(900,800);
        empty.setStyle("-fx-border-color: black; -fx-border-width: 5;-fx-background-color: white;");


        root.setCenter(empty);

        screen.setMaxSize(900,800);
        screen.setMinSize(900,800);
        screen.setStyle("-fx-border-color: black; -fx-border-width: 5;");
        root.setStyle(" -fx-background-color: grey;");
        root.setMaxSize(1000,1000);
        root.setMinSize(1000,1000);
        rooty.setCenter(root);

        sendObjectToServer("template_done");
            

        /*========================================
        /TODO: anything else you want to put in the javaFX simulation should go here
         ==========================================*/


        Scene scene = new Scene(rooty, 1200, 1000);

        primaryStage.setTitle("Voting machine demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public void showTemplate(Template template){
        root.setCenter(screen);
        clear();
        if(color==0){
            background = blueBack;
            select = blueSelect;
            color++;
        } else if(color==1){
            background = pinkBack;
            select = pinkSelect;
            color++;
        } else if(color==2){
            background = greenBack;
            select = greenSelect;
            color = 0;
        }
        screen.setCenter(stuff);
        constraint = template.getConstraint();

        stuff.setPrefSize(Double.MAX_VALUE, Double.MAX_VALUE);
        stuff.setPadding(new Insets(25, 25, 10, 25));
        stuff.setStyle("-fx-background-color: "+ background);
        stuff.setAlignment(Pos.CENTER);
        VBox heads = new VBox();
        heads.setStyle("-fx-background-color: "+background);

        heads.setAlignment(Pos.CENTER);
        screen.setTop(heads);

        Label head = new Label(template.getHeader());
        head.setWrapText(true);
        head.setAlignment(Pos.CENTER);
        head.setFont(Font.font("Verdana", 48));
        head.setMinWidth(800);
        head.setMaxWidth(800);
        head.setStyle(" -fx-background-color: " + select);

        Label desc = new Label(template.getDescription());
        desc.setWrapText(true);

        desc.setAlignment(Pos.CENTER);
        desc.setFont(Font.font("Verdana", 18));
        desc.setMinWidth(800);
        desc.setMaxWidth(800);
        desc.setStyle(" -fx-background-color: " + select);



        Label cons = new Label(template.getConsdesc());
        cons.setAlignment(Pos.CENTER);
        cons.setFont(Font.font("Verdana", 18));
        cons.setMinSize(800,50);
        cons.setStyle(" -fx-background-color: " + select);
        heads.getChildren().addAll(head,desc,cons);



        for(int i = 0; i < 5;i++){
            String s =template.getOptions(i).getFirst().toString();
            if(!s.equals("") && !(s == null)) {
                Label option = new Label(s);
                option.setAlignment(Pos.CENTER);
                option.setFont(Font.font("Verdana", 24));
                option.setMinSize(800,100);
                option.setMaxSize(800,100);
                option.setStyle("-fx-background-radius: 20;");
                boolean check = (boolean) template.getOptions(i).getSecond();
                if(check){
                    option.setStyle(" -fx-background-color: " + select +"; -fx-background-radius: 20;");
                }
                int finalI = i;
                option.setOnMouseClicked(event -> {
                    int county = 0;
                    for(int j = 0;j < 5; j++){
                        if((boolean) template.getOptions(j).getSecond() ==true){
                            county++;
                        }
                    }
                    boolean checks = (boolean) template.getOptions(finalI).getSecond();
                    if(checks){
                        template.getOptions(finalI).setSecond(false);
                        option.setStyle(" -fx-background-color: " + background +"; -fx-background-radius: 20;");
                    } else if (county < constraint){
                        template.getOptions(finalI).setSecond(true);
                        option.setStyle(" -fx-background-color: " + select +"; -fx-background-radius: 20;");
                    }
                });
                stuff.getChildren().add(option);
            }
        }


        HBox buttonField = new HBox();
        buttonField.setStyle("-fx-background-color:  "+ background);

        buttonField.setPrefHeight(100);
        buttonField.setAlignment(Pos.CENTER);
        buttonField.setSpacing(70);

        for(int i = 0; i < 3;i++){
            String s =template.getButtons(i).getFirst().toString();
            if(!s.equals("") && !(s == null)) {
                Label button1 = new Label(s);
                button1.setAlignment(Pos.CENTER);
                button1.setMinSize(200, 100);
                button1.setFont(Font.font("Verdana", 36));
                button1.setStyle("-fx-background-radius: 20; -fx-background-color:  "+ select);
                buttonField.getChildren().add(button1);
                int finalI = i;
                button1.setOnMouseClicked(event -> {
                    if(finalI==2){
                        sendObjectToServer(template);
                    }
                    if(finalI==0){
                    }
                });
            } else{
                Region blankSpace = new Region();
                blankSpace.setMinSize(200, 100);
                blankSpace.setMaxSize(200, 100);
                buttonField.getChildren().add(blankSpace);

            }
        }
        screen.setBottom(buttonField);
    }
    private void clear(){
        stuff.getChildren().clear();
        if (screen.getTop() instanceof Pane) {
            ((Pane) screen.getTop()).getChildren().clear();
        }
        if (screen.getBottom() instanceof Pane) {
            ((Pane) screen.getBottom()).getChildren().clear();
        }

    }
    private void connectToServer() {
        try {
            socket = new Socket("localhost", 1234);
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());

            // Start a thread to listen for server messages
            new Thread(this::listenForServerMessages).start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void sendObjectToServer(Object object) {
        try {
            out.writeObject(object);
            out.flush();
            System.out.println("Sent object to server: " + object);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /*=======================================
    /TODO: Use these whenever you want to force a failure (for testing purposes in the demo)
    sendObjectToServer("print_fail");
    sendObjectToServer("read_fail");
    sendObjectToServer("trip_sensor");

     ========================================*/

    private void listenForServerMessages() {
        try {
            Object message;
            while ((message = in.readObject()) != null) {
                if (message instanceof String msg) {
                    switch (msg.split(":")[0].toLowerCase()) {
                        case "reader" -> {
                            String[] parts = msg.split(":");
                            readerField.setText(parts[1]);
                            readerField.setEditable(false);
                        }
                        case "ejected" -> {
                            readerField.setText("");
                            readerField.setEditable(true);
                        }
                        case "printer" -> {
                            /*================================================
                            /TODO: However you want to react to the printers message goes here
                             ================================================*/

                        }
                        default -> System.out.println("Unhandled message: " + msg);
                    }
                } else if (message instanceof Template template) {
                    Platform.runLater(() -> showTemplate(template));
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

}