package backend;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppNavigation {

    
    public static void openSatelliteStreamWindow() {
       try{
        FXMLLoader loader = new FXMLLoader(
           AppNavigation.class.getResource("/ui/SatelliteStream.fxml"));
           
      Parent root = loader.load();
Stage stage = new Stage();
Scene scene = new Scene(root);
stage.setScene(scene);
stage.show();

        }catch(Exception e){
        System.out.println(e.getMessage());
    }
}

public static void OpenCalculatorWindow(){
    try{
        FXMLLoader loader = new FXMLLoader(AppNavigation.class.getResource("/ui/MissionPlanner.fxml"));
Parent root = loader.load();
Stage stage = new Stage();
Scene scene = new Scene(root);
stage.setScene(scene);
stage.show();
    }catch(Exception e){
        System.out.println(e.getMessage());
    }
}


}