//package tetris_game;
//
//import com.sun.source.tree.Scope;
//import java.awt.Color;
//import java.awt.Font;
//import java.awt.Graphics;
//import java.awt.Rectangle;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//import java.awt.event.KeyEvent;
//import java.awt.event.KeyListener;
//import java.awt.event.MouseEvent;
//import java.awt.event.MouseListener;
//import java.awt.event.MouseMotionListener;
//import java.awt.image.BufferedImage;
//import java.util.Random;
//
//import javax.swing.JPanel;
//import javax.swing.Timer;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.ResultSet;
//import java.sql.Statement;
////import javax.swing.JButton;
//
//public class Board extends JPanel implements KeyListener, MouseListener, MouseMotionListener {
//    //3 trạng thái của game//
//    public static int STATE_GAME_PLAY = 0;
//    public static int STATE_GAME_PAUSE = 1;
//    public static int STATE_GAME_OVER = 2;
//    
//    private int state = STATE_GAME_PLAY;
//    
//    private static int FPS = 60;
//    private static int delay = 1000/FPS;
//    
//    public static final int BOARD_WIDTH = 10;//////////////
//    public static final int BOARD_HEIGHT = 20;////////////
//    public static final int BLOCK_SIZE = 30;//////////// 
//    private Timer looper;
//    //mỗi ô board đại diện cho một ô trong bảng trò chơi//
//    private Color[][] board = new Color[BOARD_HEIGHT][BOARD_WIDTH];
//    
//    private Random random;
//    
//    private BufferedImage pause, refresh;
//    private Rectangle stopBounds, refreshBounds;
//    private int mouseX, mouseY;
//
//    
//    private Color[] colors = {Color.decode("#ed1c24"), Color.decode("#ff7f27"), Color.decode("#fff200"), 
//        Color.decode("#22b14c"), Color.decode("#00a2e8"), Color.decode("#a349a4"), Color.decode("#3f48cc")};
//    
//    private Shape[] shapes = new Shape[7];
//    private Shape currentShape;
//    private Shape nextShape;
//    
//    private int score = 0;
//    private int highestCore = 0;
//    private int highestScoreFromFile;
//    
////    private JButton viewScoresButton;
//    
//    public Board() {
//        setLayout(null); // Sử dụng null layout
//        
//        pause = ImageLoader.loadImage("/pause.png");
//        refresh = ImageLoader.loadImage("/refresh.png");
//        
//        stopBounds = new Rectangle(350, 500, pause.getWidth(), pause.getHeight() + pause.getHeight() / 2);
//        refreshBounds = new Rectangle(350, 500 - refresh.getHeight() - 20, refresh.getWidth(),
//                refresh.getHeight() + refresh.getHeight() / 2);
//        
////        viewScoresButton = new JButton("Quit");
////        viewScoresButton.setBounds(WindowGame.WIDTH -180, WindowGame.HEIGHT / 2 + 80, 150, 30);
////        add(viewScoresButton);
//        
//        random = new Random();
//        
//        shapes[0] = new Shape(new int[][]{
//            {1, 1, 1, 1} // I shape;
//        }, this, colors[0]);
//
//        shapes[1] = new Shape(new int[][]{
//            {1, 1, 1},
//            {0, 1, 0}, // T shape;
//        }, this, colors[1]);
//
//        shapes[2] = new Shape(new int[][]{
//            {1, 1, 1},
//            {1, 0, 0}, // L shape;
//        }, this, colors[2]);
//
//        shapes[3] = new Shape(new int[][]{
//            {1, 1, 1},
//            {0, 0, 1}, // J shape;
//        }, this, colors[3]);
//
//        shapes[4] = new Shape(new int[][]{
//            {0, 1, 1},
//            {1, 1, 0}, // S shape;
//        }, this, colors[4]);
//
//        shapes[5] = new Shape(new int[][]{
//            {1, 1, 0},
//            {0, 1, 1}, // Z shape;
//        }, this, colors[5]);
//
//        shapes[6] = new Shape(new int[][]{
//            {1, 1},
//            {1, 1}, // O shape;
//        }, this, colors[6]);
//  
//        currentShape = shapes[0];
//        
//        looper = new Timer(delay, new ActionListener() {//////////////
//            int n = 0;
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                update();
//                repaint();//JPanel//
//            }
//        });
//        looper.start();
//        //lấy khối kế tiếp sau khối đầu tiên được thả//
//        nextShape = nextShape();
//    }
//    
//    private void update() {
//        if(state == STATE_GAME_PLAY) {
//            currentShape.update();    
//        }
//    }
//    
//    private Shape nextShape() {
//        return shapes[random.nextInt(shapes.length)];
//    }
//    
//    public void setCurrentShape() {
////        currentShape = shapes[random.nextInt(shapes.length)];
//        currentShape = nextShape;
//        nextShape = nextShape();
//        currentShape.reset();
//        checkOverGame();
//    }
//    
//    private void checkOverGame() {
//        int[][] coords = currentShape.getCoords();
//        for(int row = 0; row < coords.length; row++) {
//            for(int col = 0; col < coords[0].length; col++) {
//                if(coords[row][col] != 0) {
//                    if(board[row + currentShape.getY()][col + currentShape.getX()] != null) {
//                        state = STATE_GAME_OVER;    
//                    }
//                }
//            }
//        }
//    }
//    
//    public Color[][] getBoard() {
//        return board;
//    }
//
//    private void startGame() {
//        for (int row = 0; row < board.length; row++) {
//            for (int col = 0; col < board[row].length; col++) {
//                board[row][col] = null;
//            }
//        }
//        setCurrentShape();
//        state = STATE_GAME_PLAY;
//        //////////////////////////////////////////////////////////////////////////
////        highestCore = score;
//        int currentScore = score;
//        ////////////////////////////////////////////////////////
//        ScoreManager.updateHighestScore(Math.max(currentScore, highestScoreFromFile));
////        ScoreManager.updateHighestScore1(Math.max(currentScore, highestScoreFromFile));
//        score = 0;
//    }
//
//    public void setHighestScore(int highsetScore) {
//        highestScoreFromFile = highsetScore;
//    }
//    @Override
//    protected void paintComponent(Graphics g) {
//        super.paintComponent(g);
//        g.setColor(Color.black);
//        g.fillRect(0, 0, getWidth(), getHeight());
//        
//        currentShape.render(g);
//
//        //dựa trên phần thiết lập màu ở update tô màu lên bảng//
//        for(int row = 0; row < board.length; row++) {
//            for(int col = 0; col < board[row].length; col++) {
//     
//                if(board[row][col] != null) {
//                    g.setColor(board[row][col]);
//                    g.fillRect(col * BLOCK_SIZE, row * BLOCK_SIZE, BLOCK_SIZE, BLOCK_SIZE);
//                }
//            }
//        }
//        
//        //ve bang
//        g.setColor(Color.white);
//        for(int row = 0; row < BOARD_HEIGHT; row++) {
//            g.drawLine(0, BLOCK_SIZE * row, BLOCK_SIZE * BOARD_WIDTH, BLOCK_SIZE * row);
//        }
//        
//        for(int col = 0; col < BOARD_WIDTH + 1; col++) {
//            g.drawLine(BLOCK_SIZE * col, 0, BLOCK_SIZE * col, BLOCK_SIZE * BOARD_HEIGHT);
//        }
//        
//        /////////////////////////////
//        if (stopBounds.contains(mouseX, mouseY)) {
//            g.drawImage(pause.getScaledInstance(pause.getWidth() + 3, pause.getHeight() + 3, BufferedImage.SCALE_DEFAULT), stopBounds.x + 3, stopBounds.y + 3, null);
//        } 
//        else {
//            g.drawImage(pause, stopBounds.x, stopBounds.y, null);
//        }
//
//        if (refreshBounds.contains(mouseX, mouseY)) {
//            g.drawImage(refresh.getScaledInstance(refresh.getWidth() + 3, refresh.getHeight() + 3,
//                    BufferedImage.SCALE_DEFAULT), refreshBounds.x + 3, refreshBounds.y + 3, null);
//        } 
//        else {
//            g.drawImage(refresh, refreshBounds.x, refreshBounds.y, null);
//        }
//        
//        //vẽ menu
//        g.setColor(Color.white);
//        g.setFont(new Font("Georgia", Font.BOLD, 20));
//        
//        
//        g.drawString("NEXT BLOCK", WindowGame.WIDTH - 195, WindowGame.HEIGHT / 2 - 300);
//        g.drawString("HIGHEST SCORE", WindowGame.WIDTH - 195, WindowGame.HEIGHT / 2 - 30);
//        g.drawString(highestScoreFromFile + "", WindowGame.WIDTH - 195, WindowGame.HEIGHT / 2);
//        g.drawString("SCORE", WindowGame.WIDTH - 195, WindowGame.HEIGHT / 2 + 30);
//        g.drawString(score + "", WindowGame.WIDTH - 195, WindowGame.HEIGHT / 2 + 60);
//        //gọi hàm ở đây vì khi repaint() được gọi nó mới có thể được vẽ lên cửa sổ//
//        drawNextShape(g);
//        
//        //hiển thị khi game state thay đổi
//        if(state == STATE_GAME_OVER) {
//            g.setColor(Color.white);
//            g.drawString("GAME OVER", 75, 270);
//        }
//        
//        if(state == STATE_GAME_PAUSE) {
//            g.setColor(Color.white);
//            g.drawString("GAME PAUSE", 75, 270);
//        }
//    }
//    
//    ////////////////////////////////////////////////////
//    private void drawNextShape(Graphics g) {
//        int[][] coords = nextShape.getCoords();
//        Color color = nextShape.getColor();
//        int offsetX = WindowGame.WIDTH - 195; // Độ lệch ngang
//        int offsetY = WindowGame.HEIGHT / 2 - 300 + BLOCK_SIZE * 2; // Độ lệch dọc
//
//        // Vẽ khối tiếp theo
//        for (int row = 0; row < coords.length; row++) {
//            for (int col = 0; col < coords[0].length; col++) {
//                if (coords[row][col] != 0) {
//                    g.setColor(color);
//                    // Vẽ khối tiếp theo sau khối hiện tại
//                    g.fillRect(offsetX + col * BLOCK_SIZE + 35, offsetY + row * BLOCK_SIZE, BLOCK_SIZE, BLOCK_SIZE);
//                    g.setColor(Color.black);
//                    g.drawRect(offsetX + col * BLOCK_SIZE + 35, offsetY + row * BLOCK_SIZE, BLOCK_SIZE, BLOCK_SIZE);
//                }
//            }
//        }
//    }
//     
//    @Override
//    public void keyTyped(KeyEvent e) {}
//
//    @Override
//    public void keyPressed(KeyEvent e) {
//        if(e.getKeyCode()== KeyEvent.VK_DOWN) {
//            currentShape.speedUp();
//        } 
//        else if(e.getKeyCode()== KeyEvent.VK_RIGHT) {
//            currentShape.moveRight();
//        }
//        else if(e.getKeyCode()== KeyEvent.VK_LEFT) {
//            currentShape.moveLeft();
//        }
//        else if(e.getKeyCode()== KeyEvent.VK_UP) {
//            currentShape.rotateShape();
//        }
//        
//        //bat dau lai khi thua
//        if(state == STATE_GAME_OVER) {
//            if(e.getKeyCode() == KeyEvent.VK_ENTER) {
//                startGame();
//                highestScoreFromFile = ScoreManager.loadHighestScore();
//            }
//        }
//        
//        //tam dung game
//        if(e.getKeyCode() == KeyEvent.VK_SPACE) {
//            if(state == STATE_GAME_PLAY) {
//                state = STATE_GAME_PAUSE;
//            }
//            else if(state == STATE_GAME_PAUSE) {
//                state = STATE_GAME_PLAY;
//            }
//        }
//        
//    }
//
//    @Override
//    public void keyReleased(KeyEvent e) {
//        if(e.getKeyCode()== KeyEvent.VK_DOWN) {
//            currentShape.speedDown();
//        }
//    }
//
//    @Override
//    public void mouseClicked(MouseEvent e) {
//        mouseX = e.getX();
//        mouseY = e.getY();
//        if (stopBounds.contains(mouseX, mouseY)) {
//            if (state == STATE_GAME_PAUSE) {
//                state = STATE_GAME_PLAY; // Nếu không còn pause, tiếp tục trò chơi
//            } 
//            else {
//                state = STATE_GAME_PAUSE; // Nếu trạng thái không phải pause, tạm dừng trò ch
//            }
//        }
//        
//        if(refreshBounds.contains(mouseX, mouseY)) {
//            startGame();
//            highestScoreFromFile = ScoreManager.loadHighestScore();
//        }
//    }
//
//    @Override
//    public void mousePressed(MouseEvent e) {
//        
//    }
//
//    @Override
//    public void mouseReleased(MouseEvent e) {
//        
//    }
//
//    @Override
//    public void mouseEntered(MouseEvent e) {
//        
//    }
//
//    @Override
//    public void mouseExited(MouseEvent e) {
//        
//    }
//
//    @Override
//    public void mouseDragged(MouseEvent e) {
//        
//    }
//
//    @Override
//    public void mouseMoved(MouseEvent e) {
//        mouseX = e.getX();
//        mouseY = e.getY();
//    }
//    
//    public void addScore() {
//        score++;
//    }
//}
//
//
//
//
//
//
//
//
//
//
//
//
//
//








package tetris_game;

import com.sun.source.tree.Scope;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferedImage;
import java.util.Random;

import javax.swing.JPanel;
import javax.swing.Timer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
//import javax.swing.JButton;

public class Board extends JPanel implements KeyListener, MouseListener, MouseMotionListener {
    //3 trạng thái của game//
    public static int STATE_GAME_PLAY = 0;
    public static int STATE_GAME_PAUSE = 1;
    public static int STATE_GAME_OVER = 2;
    
    private int state = STATE_GAME_PLAY;
    
    private static int FPS = 60;
    private static int delay = 1000/FPS;
    
    public static final int BOARD_WIDTH = 10;//////////////
    public static final int BOARD_HEIGHT = 20;////////////
    public static final int BLOCK_SIZE = 30;//////////// 
    private Timer looper;
    //mỗi ô board đại diện cho một ô trong bảng trò chơi//
    private Color[][] board = new Color[BOARD_HEIGHT][BOARD_WIDTH];
    
    private Random random;
    
    private BufferedImage pause, refresh;
    private Rectangle stopBounds, refreshBounds;
    private int mouseX, mouseY;

    
    private Color[] colors = {Color.decode("#ed1c24"), Color.decode("#ff7f27"), Color.decode("#fff200"), 
        Color.decode("#22b14c"), Color.decode("#00a2e8"), Color.decode("#a349a4"), Color.decode("#3f48cc")};
    
    private Shape[] shapes = new Shape[7];
    private Shape currentShape;
    private Shape nextShape;
    
    private int score = 0;
    private int highestCore = 0;
    private int highestScoreFromFile;
    
//    private JButton viewScoresButton;
    
    public Board() {
        setLayout(null); // Sử dụng null layout
        
        pause = ImageLoader.loadImage("/pause.png");
        refresh = ImageLoader.loadImage("/refresh.png");
        
        stopBounds = new Rectangle(350, 500, pause.getWidth(), pause.getHeight() + pause.getHeight() / 2);
        refreshBounds = new Rectangle(350, 500 - refresh.getHeight() - 20, refresh.getWidth(),
                refresh.getHeight() + refresh.getHeight() / 2);
        
//        viewScoresButton = new JButton("Quit");
//        viewScoresButton.setBounds(WindowGame.WIDTH -180, WindowGame.HEIGHT / 2 + 80, 150, 30);
//        add(viewScoresButton);
        
        random = new Random();
        
        shapes[0] = new Shape(new int[][]{
            {1, 0, 0, 0}
        }, this, colors[0]);

        shapes[1] = new Shape(new int[][]{
            {1, 1, 0, 0}
        }, this, colors[0]);
        
        shapes[2] = new Shape(new int[][]{
            {1, 1, 1, 0}
        }, this, colors[0]);
        
        shapes[3] = new Shape(new int[][]{
            {1, 1, 1, 1}
        }, this, colors[0]);
        
        shapes[4] = new Shape(new int[][]{
            {1, 1, 1, 1}
        }, this, colors[0]);
        
        shapes[5] = new Shape(new int[][]{
            {1, 1, 0, 0}
        }, this, colors[0]);

        shapes[6] = new Shape(new int[][]{
            {1, 1},
            {1, 1}, // O shape;
        }, this, colors[6]);
  
        currentShape = shapes[0];
        
        looper = new Timer(delay, new ActionListener() {//////////////
            int n = 0;
            @Override
            public void actionPerformed(ActionEvent e) {
                update();
                repaint();//JPanel//
            }
        });
        looper.start();
        //lấy khối kế tiếp sau khối đầu tiên được thả//
        nextShape = nextShape();
    }
    
    private void update() {
        if(state == STATE_GAME_PLAY) {
            currentShape.update();    
        }
    }
    
    public int i = 1;
    public int j = 1;
    
    private Shape nextShape() {
        return shapes[i];
    }
    
    public void setCurrentShape() {
//        currentShape = shapes[random.nextInt(shapes.length)];
        if(j==12) state = STATE_GAME_PAUSE;
        currentShape = nextShape;
        j++;
        if(i==5) i=0;
        else  i++;
        nextShape = nextShape();
        currentShape.reset();
        checkOverGame();
    }
    
    private void checkOverGame() {
        int[][] coords = currentShape.getCoords();
        for(int row = 0; row < coords.length; row++) {
            for(int col = 0; col < coords[0].length; col++) {
                if(coords[row][col] != 0) {
                    if(board[row + currentShape.getY()][col + currentShape.getX()] != null) {
                        state = STATE_GAME_OVER;    
                    }
                }
            }
        }
    }
    
    public Color[][] getBoard() {
        return board;
    }

    private void startGame() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = null;
            }
        }
        setCurrentShape();
        state = STATE_GAME_PLAY;
        //////////////////////////////////////////////////////////////////////////
//        highestCore = score;
        int currentScore = score;
        ////////////////////////////////////////////////////////
        ScoreManager.updateHighestScore(Math.max(currentScore, highestScoreFromFile));
//        ScoreManager.updateHighestScore1(Math.max(currentScore, highestScoreFromFile));
        score = 0;
    }

    public void setHighestScore(int highsetScore) {
        highestScoreFromFile = highsetScore;
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.black);
        g.fillRect(0, 0, getWidth(), getHeight());
        
        currentShape.render(g);

        //dựa trên phần thiết lập màu ở update tô màu lên bảng//
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
     
                if(board[row][col] != null) {
                    g.setColor(board[row][col]);
                    g.fillRect(col * BLOCK_SIZE, row * BLOCK_SIZE, BLOCK_SIZE, BLOCK_SIZE);
                }
            }
        }
        
        //ve bang
//        g.setColor(Color.white);
//        for(int row = 0; row < BOARD_HEIGHT; row++) {
//            g.drawLine(0, BLOCK_SIZE * row, BLOCK_SIZE * BOARD_WIDTH, BLOCK_SIZE * row);
//        }
//        
//        for(int col = 0; col < BOARD_WIDTH + 1; col++) {
//            g.drawLine(BLOCK_SIZE * col, 0, BLOCK_SIZE * col, BLOCK_SIZE * BOARD_HEIGHT);
//        }   
        
        /////////////////////////////
//        if (stopBounds.contains(mouseX, mouseY)) {
//            g.drawImage(pause.getScaledInstance(pause.getWidth() + 3, pause.getHeight() + 3, BufferedImage.SCALE_DEFAULT), stopBounds.x + 3, stopBounds.y + 3, null);
//        } 
//        else {
//            g.drawImage(pause, stopBounds.x, stopBounds.y, null);
//        }
//
//        if (refreshBounds.contains(mouseX, mouseY)) {
//            g.drawImage(refresh.getScaledInstance(refresh.getWidth() + 3, refresh.getHeight() + 3,
//                    BufferedImage.SCALE_DEFAULT), refreshBounds.x + 3, refreshBounds.y + 3, null);
//        } 
//        else {
//            g.drawImage(refresh, refreshBounds.x, refreshBounds.y, null);
//        }
        
        //vẽ menu
//        g.setColor(Color.white);
//        g.setFont(new Font("Georgia", Font.BOLD, 20));
//        
//        
//        g.drawString("NEXT BLOCK", WindowGame.WIDTH - 195, WindowGame.HEIGHT / 2 - 300);
//        g.drawString("HIGHEST SCORE", WindowGame.WIDTH - 195, WindowGame.HEIGHT / 2 - 30);
//        g.drawString(highestScoreFromFile + "", WindowGame.WIDTH - 195, WindowGame.HEIGHT / 2);
//        g.drawString("SCORE", WindowGame.WIDTH - 195, WindowGame.HEIGHT / 2 + 30);
//        g.drawString(score + "", WindowGame.WIDTH - 195, WindowGame.HEIGHT / 2 + 60);
        //gọi hàm ở đây vì khi repaint() được gọi nó mới có thể được vẽ lên cửa sổ//
//        drawNextShape(g);
        
        //hiển thị khi game state thay đổi
        if(state == STATE_GAME_OVER) {
            g.setColor(Color.white);
            g.drawString("GAME OVER", 75, 270);
        }
        
//        if(state == STATE_GAME_PAUSE) {
//            g.setColor(Color.white);
//            g.drawString("GAME PAUSE", 75, 270);
//        }
    }
    
    ////////////////////////////////////////////////////
    private void drawNextShape(Graphics g) {
        int[][] coords = nextShape.getCoords();
        Color color = nextShape.getColor();
        int offsetX = WindowGame.WIDTH - 195; // Độ lệch ngang
        int offsetY = WindowGame.HEIGHT / 2 - 300 + BLOCK_SIZE * 2; // Độ lệch dọc

        // Vẽ khối tiếp theo
        for (int row = 0; row < coords.length; row++) {
            for (int col = 0; col < coords[0].length; col++) {
                if (coords[row][col] != 0) {
                    g.setColor(color);
                    // Vẽ khối tiếp theo sau khối hiện tại
                    g.fillRect(offsetX + col * BLOCK_SIZE + 35, offsetY + row * BLOCK_SIZE, BLOCK_SIZE, BLOCK_SIZE);
                    g.setColor(Color.black);
                    g.drawRect(offsetX + col * BLOCK_SIZE + 35, offsetY + row * BLOCK_SIZE, BLOCK_SIZE, BLOCK_SIZE);
                }
            }
        }
    }
     
    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode()== KeyEvent.VK_DOWN) {
            currentShape.speedUp();
        } 
        else if(e.getKeyCode()== KeyEvent.VK_RIGHT) {
            currentShape.moveRight();
        }
        else if(e.getKeyCode()== KeyEvent.VK_LEFT) {
            currentShape.moveLeft();
        }
        else if(e.getKeyCode()== KeyEvent.VK_UP) {
            currentShape.rotateShape();
        }
        
        //bat dau lai khi thua
        if(state == STATE_GAME_OVER) {
            if(e.getKeyCode() == KeyEvent.VK_ENTER) {
                startGame();
                highestScoreFromFile = ScoreManager.loadHighestScore();
            }
        }
        
        //tam dung game
        if(e.getKeyCode() == KeyEvent.VK_SPACE) {
            if(state == STATE_GAME_PLAY) {
                state = STATE_GAME_PAUSE;
            }
            else if(state == STATE_GAME_PAUSE) {
                state = STATE_GAME_PLAY;
            }
        }
        
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getKeyCode()== KeyEvent.VK_DOWN) {
            currentShape.speedDown();
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
        if (stopBounds.contains(mouseX, mouseY)) {
            if (state == STATE_GAME_PAUSE) {
                state = STATE_GAME_PLAY; // Nếu không còn pause, tiếp tục trò chơi
            } 
            else {
                state = STATE_GAME_PAUSE; // Nếu trạng thái không phải pause, tạm dừng trò ch
            }
        }
        
        if(refreshBounds.contains(mouseX, mouseY)) {
            startGame();
            highestScoreFromFile = ScoreManager.loadHighestScore();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        
    }

    @Override
    public void mouseExited(MouseEvent e) {
        
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }
    
    public void addScore() {
        score++;
    }
}