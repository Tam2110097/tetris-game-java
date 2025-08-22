package tetris_game;

import java.awt.Color;
import java.awt.Graphics;
import static tetris_game.Board.BLOCK_SIZE;
import static tetris_game.Board.BOARD_HEIGHT;

/**
 *
 * @author admin
 */
public class Shape {
    private int x = 4, y = 0;
    private int normal = 600;
    private int fast = 50;
    private int delayTimeForMovement = normal;
    private long beginTime;//mac dinh duoc set la 0//
    
    private int deltaX = 0;
    private boolean collision = false;
    
    //coords một mảng 2 chiều dùng để thể hiện cho các hình//
    private int[][] coords;
    private Board board;
    private Color color;
    
    public Shape(int[][] coords, Board board, Color color) {////truyền board vào để có thể tương tác với bảng như là giới hạn di chuyển, dừng lại ở cuối bảng
        this.coords = coords;
        this.board = board;
        this.color = color;
    }
    
    public void setX(int x) {///////////////
        this.x = x;
    }
    
    public void setY(int y) {/////////////
        this.y = y;
    }
    
    public void reset(){/////////////////
        this.x = 4;
        this.y = 0;
        this.collision = false;
    }
    
    public void update() {
        //khi một khối chạm đáy hoặc chạm khối khác
        if(collision) {
            //tránh tình trạng các khối sau bị dính phím mà tăng tốc tự động
            delayTimeForMovement = normal;
            //bắt đầu vẽ khối đó lên bảng
            //thiết lập màu cho mỗi cell của các khối//
            for(int row = 0; row < coords.length; row++) {
                for(int col = 0; col < coords[0].length; col++) {
                    if(coords[row][col] != 0) {
                        board.getBoard()[y + row][x + col] = color;
                    }
                }
            }
            //////
            checkLine();
            board.addScore();
            //set current shape
            board.setCurrentShape();
            return;
        }
                
                
        //kiểm tra giới hạn di chuyển
        //giới hạn không cho phép vượt ra ngoài bảng ở 2 bên
        boolean moveX = true;
        if(!(x + deltaX + coords[0].length > 10) && !(x + deltaX < 0)) {
            ////////////////////////////////////
            for(int row = 0; row < coords.length; row++) {
                for(int col = 0; col < coords[row].length; col++) {
                    if(coords[row][col] != 0) {
                        if(board.getBoard()[y + row][x + deltaX + col] != null) {
                            moveX = false;
                        }
                    }
                }
            }
            if(moveX) {
                x+=deltaX;
            }
        }
        deltaX = 0;
        if(System.currentTimeMillis() - beginTime > delayTimeForMovement) {//////////cong dung cua delayTimeForMovement///////////////////
            //di chuyển thẳng xuống và kiểm tra dừng lại ở cuối bảng
            if(!(y + 1 + coords.length > BOARD_HEIGHT-5)) {
                //Kiểm tra dừng lại khi gặp khối khác//
                for(int row = 0; row < coords.length; row++) {
                    for(int col = 0; col < coords[row].length; col++) {
                        if(coords[row][col] != 0) {
                            //y + 1 + row kiểm tra trước 1 ô đã được tô màu hay chưa nếu không +1 
                            if(board.getBoard()[y + 1 + row][x + deltaX + col] != null) {
                                collision = true;
                            }
                        }
                    }
                }
                if(!collision) {
                    y++;
                }
            } 
            else {
                collision = true;
            }
            beginTime = System.currentTimeMillis();
        }
    }
    
    private void checkLine() {
        int bottomLine = board.getBoard().length - 1;
        for(int topLine = board.getBoard().length - 1; topLine > 0; topLine--) {
            int count = 0;
            //chạy hàng ngang qua bảng
            for(int col = 0; col < board.getBoard()[0].length; col++) {
                
                if(board.getBoard()[topLine][col] != null) {
                    count++;
                }
                //hàng ở dưới nếu đủ sẽ ghi đè dữ liệu hàng trên xuống hàng dưới do đó hàng dưới sẽ bị hàng trên xóa
                board.getBoard()[bottomLine][col] = board.getBoard()[topLine][col];
            }
            if(count < board.getBoard()[0].length) {
                bottomLine--;
            }
        }
    }
    
    public void rotateShape() {
        int[][] rotatedShape = transposeMatrix(coords);
        reverseRows(rotatedShape);
        
        //kiểm tra giới hạn khi lật tránh khi lật bị tràn ra khỏi bảng
        if((x + rotatedShape[0].length > Board.BOARD_WIDTH) || (y + rotatedShape.length > 20)) {
            return;
        }
        
        //kiểm tra dừng khi chạm với các khối khác
        for(int row = 0; row < rotatedShape.length; row++) {
            for(int col = 0; col < rotatedShape[row].length; col++) {
                if(rotatedShape[row][col] != 0) {
                    if(board.getBoard()[y + row][x + col] != null) {
                        return;
                    }
                }
            }
        }
        coords = rotatedShape;
    }
    
    //đổi vị trí các cell
    private int[][] transposeMatrix(int[][] matrix) {
        int[][] temp = new int[matrix[0].length][matrix.length];
        for(int row = 0; row < matrix.length; row++) {
            for(int col = 0; col < matrix[0].length; col++) {
                temp[col][row] = matrix[row][col];
            }
        }
        return temp;
    }
    
    //đổi vị trí các cell tạo cảm giác đảo ngược
    private void reverseRows(int[][] matrix) {
        int middled = matrix.length /  2;
        for(int row = 0; row < middled; row++) {
            int[] temp = matrix[row];
            matrix[row] = matrix[matrix.length - row - 1];
            matrix[matrix.length - row - 1] = temp;
        }
    }
    
    public void render(Graphics g) {
        //ve cac khoi, shape[0].length tra ve so phan tu trong hang thu 0 
        for(int row = 0; row < coords.length; row++) {
            for(int col = 0; col < coords[0].length; col++) {
                if(coords[row][col] != 0) {
                    g.setColor(color);
                    g.fillRect(col * BLOCK_SIZE + x * BLOCK_SIZE, row * BLOCK_SIZE + y * BLOCK_SIZE, BLOCK_SIZE, BLOCK_SIZE);
                }
            }
        }
    }
    
    public int[][] getCoords() {
        return coords;
    }
    
    public void speedUp() {
        delayTimeForMovement = fast;
    }
    
    public void speedDown() {
        delayTimeForMovement = normal;
    }
    
    public void moveRight() {
        deltaX = 1;
    }
    
    public void moveLeft() {
        deltaX = -1;
    }
    
    public int getY() {
        return y;
    }
    
    public int getX() {
        return x;
    }
    
    public Color getColor() {
        return color;
    }
}