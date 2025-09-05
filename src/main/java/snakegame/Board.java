package snakegame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.*;

import javax.swing.*;

public class Board extends JPanel implements ActionListener{
		
	private Image apple;
	private Image dot;
	private Image head;
	
	private final int ALL_DOTS = 900;
	private final int DOT_SIZE = 10;
	private final int RANDOM_POSITION = 30;
	
	private int apple_x;
	private int apple_y;
	
	
	private final int x[] = new int[ALL_DOTS];
	private final int y[] = new int[ALL_DOTS];
	
	private boolean leftDirection  = false;
	private boolean rightDirection = true ; 
	private boolean upDirection = false ; 
	private boolean downDirection = false ;
	
	private boolean inGame = true;
	private boolean isGameStarted = false;
	
	
	private int dots;
	private Timer timer;
	
	Board(){
		
		addKeyListener(new TAdapter());

		setBackground(Color.black);
		setPreferredSize(new Dimension(400 , 400));
		setFocusable(true);
		
		LoadImages(); 
		initGame();
		
	}
	
	public void LoadImages() {
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/apple.png"));
		apple = i1.getImage();
		
		ImageIcon i2 = new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/dot.png"));
		dot = i2.getImage();

		ImageIcon i3 = new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/head.png"));
		head = i3.getImage();
	}
	
	public void initGame() {
		dots = 3;
		
		for(int i = 0; i< dots; i++){
			
			y[i] = 50;
			x[i] = 50 - i * DOT_SIZE;
		}
		
		locateApple();
		
		timer = new Timer(140, this);
		timer.start();
	}
	
	
	public void locateApple() {
		int r = (int) (Math.random() * RANDOM_POSITION);
		apple_x = r* DOT_SIZE;
			
		r = (int) (Math.random() * RANDOM_POSITION);
		apple_y = r * DOT_SIZE;
	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		draw(g);
	}
	
	public void draw(Graphics g) {
        if (!isGameStarted) {
            // Draw a "Game Started" message if the game hasn't begun
            String msg = "Press SPACE to start";
            Font font = new Font("SansSerif", Font.BOLD, 20);
            g.setFont(font);
            g.setColor(Color.WHITE);
            FontMetrics metrics = getFontMetrics(font);
            g.drawString(msg, (400 - metrics.stringWidth(msg)) / 2, 400 / 2);
        } else {
            // Draw the game elements once the game has started
            if (inGame) {
                g.drawImage(apple, apple_x, apple_y, this);
                for(int i = 0; i<dots; i++) {
                    if(i==0) {
                        g.drawImage(head, x[i], y[i] , this);
                    } else {
                        g.drawImage(dot, x[i], y[i],this );
                    }
                }
                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOver(g);
            }
        }
    }
	
//	public void gameOver(Graphics g) {
//		String msg = "Game Over";
//		
//		Font font = new Font("SAN_SERIF" , Font.BOLD, 40);
//		FontMetrics metrices = getFontMetrics(font);
//		
//		g.drawString(msg, (400-metrices.stringWidth(msg)) / 2, 400/2);
//	}
	
	public void gameOver(Graphics g) {
	    String msg = "Game Over";

	    // Set the font to a larger size and bold style
	    Font font = new Font("SansSerif", Font.BOLD, 50); // Changed font to SansSerif and size to 50
	    g.setFont(font);

	    // Set the color to red
	    g.setColor(Color.RED);

	    // Get font metrics again with the new font
	    FontMetrics metrics = getFontMetrics(font);

	    // Draw the string
	    g.drawString(msg, (400 - metrics.stringWidth(msg)) / 2, 400 / 2);
	}
	
	public void move() {
		for(int i = dots ; i>0 ; i--) 
		{
			x[i] = x[i-1];
			y[i] = y[i-1];
		}
		if (leftDirection) {
			x[0] = x[0] - DOT_SIZE;
		}
		
		if (rightDirection) {
			x[0] = x[0] + DOT_SIZE;
		}
		
		if (upDirection) {
			y[0] = y[0] - DOT_SIZE;
		}
		
		if (downDirection) {
			y[0] = y[0] + DOT_SIZE;
		}
		
//	    x[0] += DOT_SIZE;
//		y[0] += DOT_SIZE;
		
	}
	public void checkApple() {
		if((x[0]== apple_x) && (y[0]== apple_y)) {
			dots ++ ;
			locateApple();
		}
	}
	
	public void checkCollision() {
	    for (int i = dots ; i > 0; i--) {
	        if((i > 4) && (x[0] == x[i]) && (y[0] == y[i])) {
	            inGame = false;
	        }
	    }
	    // Correct boundary checks
	    if (y[0] >= 400) {
	        inGame = false;
	    }
	    if (x[0] >= 400) {
	        inGame = false;
	    }
	    if (y[0] < 0) { // Check for hitting the top boundary
	        inGame = false;
	    }
	    if (x[0] < 0) { // Check for hitting the left boundary
	        inGame = false;
	    }

	    if(!inGame) {
	        timer.stop();
	    }
	}
	
	public  void actionPerformed(ActionEvent ae) {
		if ( inGame) {
			
			checkApple();
			checkCollision();
			move();
			
		}
		
		repaint();
	}
	
public class TAdapter extends KeyAdapter {
		
		@Override
		public void keyPressed(KeyEvent e) {
			int key = e.getKeyCode();
			
			 if (!isGameStarted) {
	                if (key == KeyEvent.VK_SPACE) {
	                    isGameStarted = true; // Start the game
	                    initGame();
	                }
	                return; // Ignore other key presses before the game starts
	            }
		
			if (key == KeyEvent.VK_LEFT && (!rightDirection)) 
			{
				leftDirection = true;
				upDirection = false;
				downDirection = false;
			}
			
			if (key == KeyEvent.VK_RIGHT && (!leftDirection)) 
			{
				rightDirection = true;
				upDirection = false;
				downDirection = false;
			}
			
			if (key == KeyEvent.VK_UP && (!downDirection)) 
			{
				upDirection = true;
				leftDirection = false;
				rightDirection = false;
			}
			
			if (key == KeyEvent.VK_DOWN && (!upDirection)) 
			{
				downDirection = true;
				rightDirection = false;
				leftDirection = false;
			}
			
		}
	}
	
}
