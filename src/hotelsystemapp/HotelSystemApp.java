/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */

package hotelsystemapp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.text.*;
import javafx.event.*;
import javafx.geometry.*;

public class HotelSystemApp extends Application {
    
    private Pane mainpane, adminpane, userpane, clientPane, managerPane, checkuserpane;
    private Scene mainscene, adminscene, userscene, clintscene, managerScene, checkuserscene;
    private String userdata[][] = new String[100][2];
    private int totaluser =0;
    private boolean saveisbooked[][] = new boolean[100][3];
    private boolean roomisboked[] = new boolean[3];
    private String roomnumbers[] = {"101", "102", "103"};
    
    public void start(Stage primaryStage) {
        
        mainpane = new Pane();
        mainpane.setStyle("-fx-background-color:#003949;");
        mainscene = new Scene(mainpane,450,280);
        
        Label mainLabel = new Label("Welcome to Al-Jouf Hotel");
        mainLabel.setLayoutX(110);
        mainLabel.setLayoutY(75);
        mainLabel.setTextFill(Color.ALICEBLUE);
        mainLabel.setFont(Font.font("Serif", FontWeight.BOLD, 20));
        
        HBox buttonbox = new HBox(35);
        Button adminbutton = new Button("Manager");
        Button userbutton = new Button("Uesrs");
        
        buttonbox.getChildren().addAll(adminbutton, userbutton);
        buttonbox.setLayoutX(129);
        buttonbox.setLayoutY(140);
        mainpane.getChildren().addAll(mainLabel, buttonbox);
        
       
        
        userpane = new Pane();
        userpane.setStyle("-fx-background-color:#003949;");
        userscene = new Scene(userpane,450,280);
        
        ///////// اوامر اليوزر
        userbutton.setOnAction(new EventHandler<ActionEvent>(){
            public void handle(ActionEvent e){
                primaryStage.setScene(userscene);
                
                VBox vbox = new VBox(15);
                vbox.setLayoutX(50);
                vbox.setLayoutY(90);
                
                Label toplabel = new Label("Enter the information to continue");
                toplabel.setFont(Font.font("Serif",18));
                toplabel.setTextFill(Color.WHITE);
                toplabel.setTextAlignment(TextAlignment.CENTER);
                toplabel.setLayoutX(110);
                toplabel.setLayoutY(30);
                
                HBox row1 = new HBox(15);
                row1.setAlignment(Pos.CENTER);
                Label namelabel = new Label("Enter Username : ");
                namelabel.setFont(Font.font("SansSerif",16));
                namelabel.setTextFill(Color.WHITE);
                TextField text1 = new TextField();
                row1.getChildren().addAll(namelabel, text1);
                
                HBox row2 = new HBox(15);
                row2.setAlignment(Pos.CENTER_RIGHT);
                Label IDlabel = new Label("Enter your ID : ");
                IDlabel.setFont(Font.font("SansSerif",16));
                IDlabel.setTextFill(Color.WHITE);
                TextField text2 = new TextField();
                row2.getChildren().addAll(IDlabel, text2);
                
                Label mglabel = new Label("5 numbers only");
                mglabel.setFont(Font.font("SansSerif",12));
                mglabel.setTextFill(Color.RED);
                mglabel.setLayoutX(77);
                mglabel.setLayoutY(167);
                mglabel.setUnderline(true);
                vbox.getChildren().addAll(row1, row2);
                
                Button back = new Button("Back");
                back.setLayoutX(110);
                back.setLayoutY(200);
                back.setOnAction(new EventHandler<ActionEvent>(){
                    public void handle(ActionEvent e){
                        primaryStage.setScene(mainscene);
                    }
                });
                Button login = new Button("Login");
                login.setLayoutX(280);
                login.setLayoutY(200);
                userpane.getChildren().addAll(vbox, toplabel, mglabel, login, back);
                
                login.setOnAction(new EventHandler<ActionEvent>(){
                    public void handle(ActionEvent e){
                        String username = text1.getText();
                        String ID = text2.getText();
                        
                        boolean validname = username.matches("[a-zA-Z]+");
                        boolean validid = ID.matches("\\d{5}");
                        
                        if (!validname){
                            Alert error = new Alert(Alert.AlertType.ERROR);
                            error.setTitle("Error!");
                            error.setHeaderText(null);
                            error.setContentText("   Please enter a valid name\n\n              Letters only");
                            error.showAndWait();
                        } else if (!validid){
                            Alert error = new Alert(Alert.AlertType.ERROR);
                            error.setTitle("Error!");
                            error.setHeaderText(null);
                            error.setContentText("   Please enter a valid ID");
                            error.showAndWait();
                        } else {
                            int numberofuser =0;
                            boolean found = false;
                            for (int i =0; i<totaluser; i++){
                                if (userdata[i][0].equals(username) && userdata[i][1].equals(ID)){
                                    numberofuser =i;
                                    found = true;
                                    break;
                                }
                            }
                            if(!found){
                                numberofuser = totaluser;
                                userdata[totaluser][0] = username;
                                userdata[totaluser][1] = ID;
                                saveisbooked[totaluser] = new boolean[]{false, false, false};
                                totaluser++;
                            }
                            final  int curuserfinal = numberofuser;
                            
                            clientPane = new Pane();
                            clientPane.setStyle("-fx-background-color:#003949;");
                            
                            String roomnumbers[] = {"101", "102", "103"};
                            String price[] = {"250 SAR", "350 SAR", "500 SAR"};
                            String bed[] = {"2 beds", "3 beds", "5 beds"};
                            String bath [] = {"1 bathroom ", "2 bathrooms", "3 bathrooms"};
                            String view [] = {"Overlooking the street", "Overlooking the garden", "Overlooking the sea"};
                            
                            HBox roombox = new HBox(25);
                            roombox.setAlignment(Pos.TOP_CENTER);
                            roombox.setLayoutX(20);
                            roombox.setLayoutY(45);
                            roombox.setStyle("-fx-background-color:#white;");
                            
                            for (int i =0; i<3; i++){
                                VBox roomcard = new VBox(5);
                                roomcard.setStyle("-fx-background-color:CADETBLUE; -fx-background-radius:10;");
                                roomcard.setPrefSize(160, 180);
                                roomcard.setAlignment(Pos.CENTER);
                                
                                Label stat = new Label(roomisboked[i] ? "Reserved" : "Available for booking");
                                stat.setTextFill(roomisboked[i] ? Color.RED : Color.GREEN);
                                
                                Label numberlabel = new Label("Room number : " + roomnumbers[i]);
                                Label pricelabel = new Label("Price : " + price[i]);
                                VBox.setMargin(numberlabel ,new Insets(30,0,0,0));
                                
                                final int indexroom = i;
                                
                                Button infbutton = new Button("Room details here");
                                infbutton.setVisible(!roomisboked[i]);
                                VBox.setMargin(infbutton, new Insets(15,0,0,0));
                                          
                                infbutton.setOnAction(new EventHandler<ActionEvent>(){
                                    public void handle(ActionEvent e){
                                        Pane detailspane = new Pane();
                                        detailspane.setStyle("-fx-background-color:#003949;");
                                        
                                        Scene detailsscene = new Scene(detailspane, 400,250);
                                        primaryStage.setScene(detailsscene);
                                        
                                        Label titleroom = new Label("--- Room " + roomnumbers[indexroom] + " details ---");
                                        titleroom.setTextFill(Color.WHITE);
                                        titleroom.layoutXProperty().bind(detailspane.widthProperty().subtract(titleroom.widthProperty()).divide(2));
                                        titleroom.setLayoutY(15);
                                        
                                        VBox informationroompane = new VBox(10);
                                        informationroompane.setAlignment(Pos.CENTER);
                                        informationroompane.layoutXProperty().bind(detailspane.widthProperty().subtract(informationroompane.widthProperty()).divide(2));
                                        informationroompane.layoutYProperty().bind(detailspane.heightProperty().subtract(informationroompane.heightProperty()).divide(2));
                                        
                                        Label l1 = new Label("Price : " + price[indexroom]);
                                        l1.setTextFill(Color.WHITE);
                                        
                                        Label l2 = new Label("View : " + view[indexroom]);
                                        l2.setTextFill(Color.WHITE);
                                        
                                        Label l3 = new Label("It's has : " + bed[indexroom]);
                                        l3.setTextFill(Color.WHITE);
                                        
                                        Label l4 = new Label("It's has : " + bath[indexroom]);
                                        l4.setTextFill(Color.WHITE);
                                        
                                        final Button bookbutton = new Button("Booking room");
                                        bookbutton.setLayoutX(150);
                                        bookbutton.setLayoutY(200);
                                        
                                        Button backroom = new Button("Back");
                                        backroom.setLayoutX(35);
                                        backroom.setLayoutY(200);
                                        backroom.setOnAction(new EventHandler<ActionEvent>(){
                                            public void handle(ActionEvent e){
                                                primaryStage.setScene(clintscene);
                                            }
                                        });
                                        if (saveisbooked[curuserfinal][indexroom]){
                                            bookbutton.setVisible(false);
                                        }
                                        bookbutton.setOnAction(new EventHandler<ActionEvent>(){
                                            public void handle(ActionEvent e){
                                                roomisboked[indexroom] = true;
                                                saveisbooked[curuserfinal][indexroom] = true;
                                                stat.setText("Reserved");
                                                stat.setTextFill(Color.RED);
                                                infbutton.setVisible(false);
                                                primaryStage.setScene(clintscene);
                                            }
                                        });
                                        
                                        informationroompane.getChildren().addAll(l1, l2, l3, l4);
                                        detailspane.getChildren().addAll(titleroom, informationroompane, bookbutton, backroom);
                                    }
                                });
                                roomcard.getChildren().addAll(stat, numberlabel, pricelabel, infbutton);
                                roombox.getChildren().add(roomcard);
                            }
                            back.setLayoutX(35);
                            back.setLayoutY(235);
                            back.setOnAction(new EventHandler<ActionEvent>(){
                                public void handle(ActionEvent e){
                                    primaryStage.setScene(mainscene);
                                }
                            });
                            
                            Button profilebutton = new Button("Profile");
                            profilebutton.setLayoutX(30);
                            profilebutton.setLayoutY(5);
                            
                            profilebutton.setOnAction(new EventHandler<ActionEvent>(){
                                public void handle(ActionEvent e){
                                    String youbooked = "";
                                    Label youroom;
                                
                                    Pane profilepane = new Pane();
                                    profilepane.setStyle("-fx-background-color:#003949;");
                                    Scene profilescene = new Scene(profilepane, 450, 250);
                                    primaryStage.setScene(profilescene);
                                    
                                    Label profilelabel = new Label("You'r Profile ");
                                    profilelabel.setTextFill(Color.WHITE);
                                    profilelabel.setLayoutX(50);
                                    profilelabel.setLayoutY(15);
                                    
                                    Label name = new Label("You'r Name : " + username);
                                    name.setTextFill(Color.WHITE);
                                    name.setLayoutX(50);
                                    name.setLayoutY(70);
                                    
                                    Label id = new Label("You'r ID : " + ID);
                                    id.setTextFill(Color.WHITE);
                                    id.setLayoutX(50);
                                    id.setLayoutY(110);
                                    
                                    for (int i =0; i <3; i++){
                                        if (saveisbooked[curuserfinal][i]){
                                            youbooked += roomnumbers[i] + " ";
                                        }
                                    }
                                    if (youbooked.isEmpty()){
                                        youroom = new Label("You have no reservation");
                                    } else {
                                        youroom = new Label("You reserved room is : " + youbooked);
                                    }
                                    youroom.setTextFill(Color.WHITE);
                                    youroom.setLayoutX(50);
                                    youroom.setLayoutY(150);
                                    
                                    Button backprofile = new Button("Back");
                                    backprofile.setLayoutX(50);
                                    backprofile.setLayoutY(200);
                                    backprofile.setOnAction(new EventHandler<ActionEvent>(){
                                            public void handle(ActionEvent e){
                                                primaryStage.setScene(clintscene);
                                            }
                                        });
                                    ComboBox<String> bookedroomcombo = new ComboBox<>();
                                    for (int i=0; i <3; i++){
                                        if(saveisbooked[curuserfinal][i]){
                                            bookedroomcombo.getItems().add(roomnumbers[i]);
                                        }
                                    }
                                    bookedroomcombo.setLayoutX(250);
                                    bookedroomcombo.setLayoutY(20);
                                    
                                    Button canclebooked = new Button("Cancle Booking");
                                    canclebooked.setLayoutX(315);
                                    canclebooked.setLayoutY(20);
                                    canclebooked.setOnAction(new EventHandler<ActionEvent>(){
                                        public void handle(ActionEvent e){
                                            String select = bookedroomcombo.getValue();
                                            if (select != null){
                                                for (int i =0; i <3; i++){
                                                    if (roomnumbers[i].equals(select)){
                                                        saveisbooked[curuserfinal][i] = false;
                                                        bookedroomcombo.getItems().remove(select);
                                                        bookedroomcombo.setValue(null);
                                                        roomisboked[i] = false;
                                                        primaryStage.setScene(userscene);
                                                        login.fire();
                                                    }
                                                }
                                                if (bookedroomcombo.getItems().isEmpty()){
                                                    bookedroomcombo.setVisible(false);
                                                    canclebooked.setVisible(false);
                                                }
                                            }
                                        }
                                    });
                                    profilepane.getChildren().addAll(profilelabel, name, id, youroom, backprofile, bookedroomcombo ,canclebooked);
                                }
                            });
                            clientPane.getChildren().addAll(roombox, back, profilebutton);
                            clintscene = new Scene(clientPane,565,280);
                            primaryStage.setScene(clintscene);
                        }
                    }
                });
            }
        });
       
        adminpane = new Pane();
        adminpane.setStyle("-fx-background-color:#003949;");
        adminscene = new Scene(adminpane,450,280);
        
        /////// اوامر زر المدير من هنا
        adminbutton.setOnAction(new EventHandler<ActionEvent>(){
        
            public void handle(ActionEvent e){
                primaryStage.setScene(adminscene);
                
                VBox vbox = new VBox(15);
                vbox.setLayoutX(50);
                vbox.setLayoutY(90);
                
                Label toplabel = new Label("Hello Manager !\n please enter your informations.");
                toplabel.setFont(Font.font("Serif",18));
                toplabel.setTextFill(Color.WHITE);
                toplabel.setTextAlignment(TextAlignment.CENTER);
                toplabel.setLayoutX(115);
                toplabel.setLayoutY(20);
                
                HBox row1 = new HBox(15);
                row1.setAlignment(Pos.CENTER);
                Label namelabel = new Label("Enter Username : ");
                namelabel.setFont(Font.font("SansSerif",16));
                namelabel.setTextFill(Color.WHITE);
                TextField text1 = new TextField();
                row1.getChildren().addAll(namelabel, text1);
                
                HBox row2 = new HBox(15);
                row2.setAlignment(Pos.CENTER);
                Label passlabel = new Label("Enter Password : ");
                passlabel.setFont(Font.font("SansSerif",16));
                passlabel.setTextFill(Color.WHITE);
                PasswordField text2 = new PasswordField();
                row2.getChildren().addAll(passlabel, text2);
                
                vbox.getChildren().addAll(row1, row2);
                
                Button back = new Button("Back");
                back.setLayoutX(110);
                back.setLayoutY(200);
                back.setOnAction(new EventHandler<ActionEvent>(){
                    public void handle(ActionEvent e){
                        primaryStage.setScene(mainscene);
                    }
                });
                
                Button login = new Button("Login");
                login.setLayoutX(270);
                login.setLayoutY(200);
                adminpane.getChildren().addAll(vbox, toplabel,login, back); 
                
                login.setOnAction(new EventHandler<ActionEvent>(){
                    public void handle(ActionEvent e){
                        String username = text1.getText();
                        String password = text2.getText();
                    
                        if (username.equals("admin") && password.equals("1234")){
                            managerPane = new Pane();
                            managerPane.setStyle("-fx-background-color:#003949;");
                            managerScene = new Scene(managerPane, 450, 280);
                            primaryStage.setScene(managerScene);
                            
                            Label wlcome = new Label("Welcome Boss !");
                            wlcome.setTextFill(Color.WHITE);
                            wlcome.setFont(Font.font("Serif", FontWeight.BOLD, 22));
                            wlcome.setLayoutX(150);
                            wlcome.setLayoutY(30);
                            
                            Button veiwbookuser = new Button("Veiw resrevations");
                            veiwbookuser.setLayoutX(165);
                            veiwbookuser.setLayoutY(120);
                            
                            Button closeApp = new Button("Close Application");
                            closeApp.setLayoutX(165);
                            closeApp.setLayoutY(170);
                            
                            closeApp.setOnAction(new EventHandler<ActionEvent>(){
                                public void handle(ActionEvent e){
                                    System.exit(0);
                                }
                            });
                            
                            Button backmanager = new Button("Back");
                            backmanager.setLayoutX(205);
                            backmanager.setLayoutY(230);
                            
                            backmanager.setOnAction(new EventHandler<ActionEvent>(){
                                public void handle(ActionEvent e){
                                    primaryStage.setScene(mainscene);
                                }
                            });
                            
                            managerPane.getChildren().addAll(wlcome, veiwbookuser, closeApp, backmanager);
                            
                            veiwbookuser.setOnAction(new EventHandler<ActionEvent>(){
                                public void handle(ActionEvent e){
                                    checkuserpane = new Pane();
                                    checkuserpane.setStyle("-fx-background-color:#003949;");
                                    checkuserscene = new Scene(checkuserpane, 630, 250); 
                                    primaryStage.setScene(checkuserscene);
                                    
                                    HBox box = new HBox(20);
                                    box.setLayoutX(20);
                                    box.setLayoutY(60);
                                    
                                    for (int i=0; i<3; i++){
                                        VBox carduser = new VBox(7);
                                        carduser.setStyle("-fx-background-color:CADETBLUE; -fx-background-radius:10;");
                                        carduser.setPrefSize(185, 120);
                                        carduser.setAlignment(Pos.CENTER);
                                        
                                        Label room = new Label("Room : " + roomnumbers[i]);
                                        Label Bookedname = null;
                                        
                                        boolean foundname = false;
                                        int bookeduser =0;
                                        
                                        for (int u =0; u<totaluser; u++){
                                            if (saveisbooked[u][i]){
                                                Bookedname = new Label("Name : " + userdata[u][0]);
                                                foundname = true;
                                                bookeduser = u;
                                                break;
                                            }
                                        }
                                        if (!foundname){
                                            Bookedname = new Label("No reservation available");
                                        }
                                        Button Cancleuser = new Button("Cancle customer "
                                                + "\n     booking");
                                        
                                        if (!foundname){
                                            Cancleuser.setVisible(false);
                                        }
                                        final int indexRoom =i;
                                        final int bookeduserfinal = bookeduser;
                                        
                                        Cancleuser.setOnAction(new EventHandler<ActionEvent>(){
                                            public void handle(ActionEvent e){
                                                saveisbooked[bookeduserfinal][indexRoom] =false;
                                                roomisboked[indexRoom] = false;
                                                primaryStage.setScene(managerScene);
                                                veiwbookuser.fire();
                                            }
                                        });
                                        carduser.getChildren().addAll(room, Bookedname, Cancleuser);
                                        box.getChildren().add(carduser);
                                    }
                                    Button back = new Button("Back");
                                    back.setLayoutX(20);
                                    back.setLayoutY(200);
                                    back.setOnAction(new EventHandler<ActionEvent>(){
                                        public void handle(ActionEvent e){
                                            primaryStage.setScene(managerScene);
                                        }
                                    });
                                    checkuserpane.getChildren().addAll(box, back);
                                    
                                }
                            });
                        } else {
                            Alert error = new Alert(Alert.AlertType.ERROR);
                            error.setTitle("Error!");
                            error.setHeaderText(null);
                            error.setContentText("   Incorrect username or password\n\n              please try again");
                            error.showAndWait();
                        }
                    }
                });      
            }
        });
        primaryStage.setScene(mainscene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}