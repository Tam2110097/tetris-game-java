package tetris_game;

import javax.swing.JFrame;

public class WindowGame {
    public static final int WIDTH = 315, HEIGHT = 636; //WIDTH = 500
    
    private Board board;
    private JFrame window;
    
    public WindowGame() {
        window = new JFrame("Tetris");
        window.setSize(WIDTH, HEIGHT);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);//khong cho phep thay doi kich thuoc cua so//
        window.setLocationRelativeTo(null);//cửa số xuất hiện ngay trung tâm màn hình//
        
        
        
        board = new Board();
        window.add(board);//thêm đối tượng board vào cửa sổ Jrame//
        window.addKeyListener(board);//nhận sự kiện bàn phím//
        window.setVisible(true);//cho phép cửa sổ xuất hiện trên màn hình//
        window.addMouseListener(board);
        window.addMouseMotionListener(board);
        int highestScoreFromDB = ScoreManager.loadHighestScore();
        board.setHighestScore(highestScoreFromDB);
       
        
    }
    
    public static void main(String[] args) {
        new WindowGame();//tạo một đối tượng của lớp window//
    }

}
