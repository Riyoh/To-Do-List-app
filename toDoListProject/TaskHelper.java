//lots of imports
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import java.util.Optional;
import java.util.ArrayList;

public class TaskHelper {

    //method to grab the task from the user
    public String getTask() 
    {
        //create a text area for the user to type in their task
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Add a New Task");
        dialog.setHeaderText(null);
        dialog.setContentText("Enter a task:");
    
        //shows the popup on screen and waits for user input (either keystrokes or button clicks) and returns null if nothing is done
        Optional<String> result = dialog.showAndWait();
        return result.orElse(null);
    }

    //method to delete a task from the list
    public int removeTask(ArrayList<String> toDoList) 
    {
        //checks to see if the to do list is empty
        if (toDoList.isEmpty()) 
        {
            //create the alert popup to tell the user list is empty
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Remove Task");
            alert.setHeaderText(null);
            alert.setContentText("You don't have any tasks to remove.");
            alert.showAndWait();
            return -1;
        }

        //build the task list
        StringBuilder taskListDisplay = new StringBuilder();
        for (int i = 0; i < toDoList.size(); i++) 
        {
            taskListDisplay.append((i + 1) + ". " + toDoList.get(i) + "\n");
        }

        //create TextArea to show tasks
        TextArea textArea = new TextArea(taskListDisplay.toString());
        textArea.setEditable(false);
        textArea.setWrapText(true);
        textArea.setPrefWidth(300);
        textArea.setPrefHeight(200);

        //create TextField for user input
        TextField inputField = new TextField();
        inputField.setPromptText("Enter task number to remove");

        //create a VBox layout to hold both
        VBox layout = new VBox(10);
        layout.getChildren().addAll(textArea, inputField);

        //popup instructions for user to remove tasks
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Remove Task");
        alert.setHeaderText("Select a Task to Remove");
        alert.getDialogPane().setContent(layout);

        //give the user the ability to type into the input text field right away
        Platform.runLater(() -> inputField.requestFocus());

        //Wait for user action
        Optional<ButtonType> result = alert.showAndWait();

        //checks for user input, makes sure the user typed in a numeric value
        if (result.isPresent() && result.get() == ButtonType.OK) 
        {
            try 
            {
                int taskNum = Integer.parseInt(inputField.getText().trim());
                if (taskNum < 1 || taskNum > toDoList.size()) 
                {
                    Alert error = new Alert(Alert.AlertType.ERROR);
                    error.setTitle("Error");
                    error.setHeaderText(null);
                    error.setContentText("Invalid task number.");
                    error.showAndWait();
                    return -1;
                }
                return taskNum - 1; //adjusted since indexes start at 0
            } 
            catch (NumberFormatException e) 
            {
                Alert error = new Alert(Alert.AlertType.ERROR);
                error.setTitle("Error");
                error.setHeaderText(null);
                error.setContentText("Please enter a valid number (enter numeric).");
                error.showAndWait();
                return -1;
            }
        }
        return -1; 
    }

    //method to mark tasks as completed
    public String addToCompleted(ArrayList<String> toDoList) 
    {
        //checks to make sure list isn't empty
        if (toDoList.isEmpty()) 
        {
            //pop up to let the user know list is empty
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Complete Task");
            alert.setHeaderText(null);
            alert.setContentText("You have no tasks to mark as complete.");
            alert.showAndWait();
            return null;
        }

        //image to celebrate completing a task (YIPPIE CAT)
        ImageView yippiecat = new ImageView(new Image(getClass().getResourceAsStream("yippee_cat.gif")));
        yippiecat.setFitHeight(50);
        yippiecat.setFitWidth(50);

        //build the task list
        StringBuilder taskListDisplay = new StringBuilder();
        for (int i = 0; i < toDoList.size(); i++) 
        {
            taskListDisplay.append((i + 1) + ". " + toDoList.get(i) + "\n");
        }

        //create TextArea to show tasks
        TextArea textArea = new TextArea(taskListDisplay.toString());
        textArea.setEditable(false);
        textArea.setWrapText(true);
        textArea.setPrefWidth(300);
        textArea.setPrefHeight(200);

        //create TextField for user input
        TextField inputField = new TextField();
        inputField.setPromptText("Enter task number to complete");

        //create a VBox layout to hold the image, task list, and input field
        VBox layout = new VBox(10);
        layout.getChildren().addAll(yippiecat, textArea, inputField);

        //create popup with instructions for user
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Complete Task");
        alert.setHeaderText("Which task would you like to mark complete?");
        alert.getDialogPane().setContent(layout);

        //allow the user to start typing into the text field instantly
        Platform.runLater(() -> inputField.requestFocus());

        //wait for user action
        Optional<ButtonType> result = alert.showAndWait();

        //checks to make sure user submit numeric value as input
        if (result.isPresent() && result.get() == ButtonType.OK) 
        {
            try 
            {
                int taskNum = Integer.parseInt(inputField.getText().trim());
                if (taskNum < 1 || taskNum > toDoList.size()) 
                {
                    Alert error = new Alert(Alert.AlertType.ERROR);
                    error.setTitle("Error");
                    error.setHeaderText(null);
                    error.setContentText("Invalid task number.");
                    error.showAndWait();
                    return null;
                }
                //grab the task first before removing it so we have a task to add to the completed list
                String task = toDoList.get(taskNum - 1);
                toDoList.remove(taskNum - 1);
                return task;
            } 
            catch (NumberFormatException e) 
            {
                Alert error = new Alert(Alert.AlertType.ERROR);
                error.setTitle("Error");
                error.setHeaderText(null);
                error.setContentText("Please enter a valid number (enter numeric).");
                error.showAndWait();
                return null;
            }
        }
        return null;
    }

    //method to show the current tasks at hand
    public void showTasks(ArrayList<String> toDoList) 
    {
        //checks for empty list, shows a popup saying so if it is
        if (toDoList.isEmpty()) 
        {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Task List");
            alert.setHeaderText(null);
            alert.setContentText("You have no tasks.");
            alert.showAndWait();
        } 
        else 
        //create the list visually for the user to see
        {
            StringBuilder list = new StringBuilder();
            for (int i = 0; i < toDoList.size(); i++) 
            {
                list.append(i + 1).append(". ").append(toDoList.get(i)).append("\n");
            }
    
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Task List");
            alert.setHeaderText("Current Tasks:");
            alert.setContentText(list.toString());
            alert.showAndWait();
        }
    }
    
    //method to show the user what tasks they've completed
    public void showCompletedList(ArrayList<String> completedList) 
    {
        //checks if completed task list is empty and lets the user know if it is
        if (completedList.isEmpty()) 
        {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Completed Tasks");
            alert.setHeaderText(null);
            alert.setContentText("You don't have any completed tasks.");
            alert.showAndWait();
        } 
        //create the completed task list visually for the user to see
        else 
        {
            StringBuilder list = new StringBuilder();
            for (int i = 0; i < completedList.size(); i++) 
            {
                list.append(i + 1).append(". ").append(completedList.get(i)).append("\n");
            }

            //create an image for the popup alert
            ImageView yippieHappy = new ImageView(new Image(getClass().getResourceAsStream("yippee-happy.gif")));
            yippieHappy.setFitHeight(75);
            yippieHappy.setFitWidth(75);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Completed Tasks");
            alert.setHeaderText("Your Completed Tasks:");
            alert.setGraphic(yippieHappy);
            alert.setContentText(list.toString());
            alert.showAndWait();
        }
    }
}
