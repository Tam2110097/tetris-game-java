//lưu điểm thông qua file txt
package tetris_game;
//
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScoreManager {
    private static final String FILE_PATH = "data/scores.txt";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    
    // Phương thức để đọc điểm số cao nhất từ file
    public static int loadHighestScore() {
        int highestScore = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line = reader.readLine();
            if (line != null && !line.isEmpty()) {
                highestScore = Integer.parseInt(line);
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        return highestScore;
    }
    
    public static void updateHighestScore(int newScore) {
        int currentHighestScore = loadHighestScore();
        if (newScore > currentHighestScore) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
                writer.write(Integer.toString(newScore));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}



//lưu điểm qua kết nối jdbc
//package tetris_game;
//
//import java.io.BufferedReader;
//import java.io.BufferedWriter;
//import java.io.FileReader;
//import java.io.FileWriter;
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;



//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.ResultSet;
//import java.sql.Statement;
//
//public class ScoreManager {
//    private static final String FILE_PATH = "data/scores.txt";
//    
//    private static final String DB_URL = "jdbc:sqlserver://localhost:1433;databaseName=TetrisDB;user=sa;password=tam123";
//
//    
//    // Phương thức để đọc điểm số cao nhất từ file
//    public static int loadHighestScore() {
//        int highestScore = 0;
//        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
//            String line = reader.readLine();
//            if (line != null && !line.isEmpty()) {
//                highestScore = Integer.parseInt(line);
//            }
//        } catch (IOException | NumberFormatException e) {
//            e.printStackTrace();
//        }
//        return highestScore;
//    }
//    
//    public static void updateHighestScore(int newScore) {
//        int currentHighestScore = loadHighestScore();
//        if (newScore > currentHighestScore) {
//            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
//                writer.write(Integer.toString(newScore));
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//    
//    
//    public static void updateHighestScore1(int newScore) {
//        try (Connection con = DriverManager.getConnection(DB_URL);
//            Statement s = con.createStatement()) {
//            String insertQuery = "INSERT INTO Score (scores) VALUES (" + String.valueOf(newScore) + ")";
//            s.executeUpdate(insertQuery);
//        } catch (Exception ex) {
//            ex.printStackTrace();
//        }
//    }
//}
