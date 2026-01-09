//imports
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.util.ArrayList;
import java.util.Optional;

public class toDoListGUI extends Application {

    TaskHelper list = new TaskHelper();
    ArrayList<String> toDoList = new ArrayList<>();
    ArrayList<String> completedList = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) 
    {
        //Create a welcome title
        Label welcomeLabel = new Label("What Ya Need To Do?");
        welcomeLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold");

        //Create buttons
        Button addTaskButton = new Button("Add Task");
        Button removeTaskButton = new Button("Remove Task");
        Button completeTaskButton = new Button("Complete Task");
        Button viewTasksButton = new Button("View Tasks");
        Button viewCompletedTasksButton = new Button("View Completed Tasks");
        Button quitButton = new Button("Quit");

        //Set button ids
        addTaskButton.setId("add-task");
        removeTaskButton.setId("remove-task");
        completeTaskButton.setId("complete-task");
        viewTasksButton.setId("view-tasks");
        viewCompletedTasksButton.setId("view-completed");
        quitButton.setId("quit-button");
        
        //Set actions for each button
        addTaskButton.setOnAction(e -> {
            toDoList.add(list.getTask());
        });

        removeTaskButton.setOnAction(e -> {
            int taskToRemove = list.removeTask(toDoList);
            if (taskToRemove != -1) 
            {
                toDoList.remove(taskToRemove);
            }
        });

        completeTaskButton.setOnAction(e -> {
            String completedTask = list.addToCompleted(toDoList);
            if (completedTask != null) {
                completedList.add(completedTask);
            }
        });

        viewTasksButton.setOnAction(e -> {
            list.showTasks(toDoList);
        });

        viewCompletedTasksButton.setOnAction(e -> {
            list.showCompletedList(completedList);
        });

        quitButton.setOnAction(e -> {
            //little audio snippet for the "are you sure audio"
            Media sound = new Media(getClass().getResource("are_you_sure_audio.wav").toExternalForm());
            MediaPlayer mediaPlayer = new MediaPlayer(sound);
            mediaPlayer.setVolume(5.0);
            mediaPlayer.play();

            //create an image for the popup alert
            ImageView areYouSureImage = new ImageView(new Image(getClass().getResourceAsStream("are_you_sure.png")));
            areYouSureImage.setFitHeight(100);
            areYouSureImage.setFitWidth(100);

            //creating the acutal alert and assigning it an id
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirm Exit");
            alert.setHeaderText(null);  
            alert.setContentText("Are you sure?");
            alert.setGraphic(areYouSureImage);

            //create an id for this popup to customize it (and also link it to the styles.css file)
            alert.getDialogPane().setId("quit-popup");
            alert.getDialogPane().getStylesheets().add(getClass().getResource("styles.css").toExternalForm());


            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                primaryStage.close();
            }
        });


        //Layout
        VBox layout = new VBox(30); // 10px spacing between buttons
        layout.getChildren().addAll(
            welcomeLabel,
            addTaskButton,
            removeTaskButton,
            completeTaskButton,
            viewTasksButton,
            viewCompletedTasksButton,
            quitButton
        );
        layout.setAlignment(javafx.geometry.Pos.CENTER);
        layout.setStyle("-fx-background-color: #6e7491");

        //Scene
        Scene scene = new Scene(layout, 600, 800);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());

        //Stage
        primaryStage.setTitle("To Do List");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    public static void main(String[] args) 
    {
        launch(args);
    }
}
