import javax.swing.JFrame;

public class App {
    public static void main(String[] args) throws Exception {
        int rowCount = 21;
        int columnCount = 19;
        int tileSize = 32;
        int boardWidth = columnCount * tileSize;
        int boardHeight = rowCount * tileSize;

        JFrame frame = new JFrame("Pac - Man");
        // frame.setVisible(true);             // Make the window visible
        frame.setSize(boardWidth, boardHeight);  // Set the size of the window
        frame.setLocationRelativeTo(null);  // Center the window on the screen
        frame.setResizable(false);  // Disable resizing the window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Exit the application when the window is closed
        

        PacMan pacmanGame = new PacMan();
        frame.add(pacmanGame);  // To add the JPanel on window
        frame.pack();   // To full size JPanel in window 
        pacmanGame.requestFocus(); // To request focus for the JPanel to receive key events
        frame.setVisible(true); // Make the window visible on screen
    }
}
