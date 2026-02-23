
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
class CodeTicTacToeGUI extends JFrame {

    boolean gameOver = false;
    boolean turnX = true;
    JLabel label = new JLabel();
    JPanel panel = new JPanel();
    Random random = new Random();

    JButton[][] buttons = new JButton[3][3];
    JPanel boardPanel = new JPanel();
    int[][][] waysToWin = {
            {{0,0}, {0,1}, {0,2}},
            {{1,0}, {1,1}, {1,2}},
            {{2,0}, {2,1}, {2,2}},
            {{0,0}, {1,0}, {2,0}},
            {{0,1}, {1,1}, {2,1}},
            {{0,2}, {1,2}, {2,2}},
            {{0,0}, {1,1}, {2,2}},
            {{0,2}, {1,1}, {2,0}},
    };

    // Add required fields here
    public CodeTicTacToeGUI() {
        setTitle("Tic Tac Toe") ;
        setSize(800, 600); // You can change the size if you wish to
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setVisible(true);
        setResizable(false);

        label.setFont(new Font("Arial", Font.BOLD, 50));
        label.setText("Tic Tac Toe");
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setOpaque(true);
        panel.setLayout(new BorderLayout());
        panel.add(label);
        add(panel, BorderLayout.NORTH);

        boardPanel.setLayout(new GridLayout(3, 3));
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col ++) {
                int r = row;
                int c = col;
                buttons[row][col] = new JButton("");
                buttons[row][col].setFont(new Font("Arial", Font.BOLD, 50));

                buttons[row][col].addActionListener(e -> playerMove(r, c));
                boardPanel.add(buttons[row][col]);
            }
        }
        add(boardPanel, BorderLayout.CENTER);
    }

    public void playerMove(int row, int col) {
        if (gameOver) return;

        if (buttons[row][col].getText().equals("")){
            buttons[row][col].setText("X");
            turnX = false;
            checkWinner();

            if (!gameOver) {
                aiMove();
            }
        }
    }

    public void aiMove() {
        int row, col;
        do {
            row = random.nextInt(3);
            col = random.nextInt(3);
        } while (!buttons[row][col].getText().equals(""));

        buttons[row][col].setText("O");
        turnX = true;
        checkWinner();

    }

    public void checkWinner() {
        for (int i = 0; i < waysToWin.length; i++) {
            int row1 = waysToWin[i][0][0];
            int row2 = waysToWin[i][1][0];
            int row3 = waysToWin[i][2][0];
            int col1 = waysToWin[i][0][1];
            int col2 = waysToWin[i][1][1];
            int col3 = waysToWin[i][2][1];

            String a = buttons[row1][col1].getText();
            String b = buttons[row2][col2].getText();
            String c = buttons[row3][col3].getText();

            if (a.equals("X") && b.equals("X") && c.equals("X")) {
                gameOver = true;
                label.setText("Winner: X");
                return;
            }

            if (a.equals("O") && b.equals("O") && c.equals("O")) {
                gameOver = true;
                label.setText("Winner: O");
                return;
            }
        }
        boolean fullGrid = true;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (buttons[row][col].getText().equals("")) {
                    fullGrid = false;
                    break;
                }
            }
        }
        if (fullGrid) {
            gameOver = true;
            label.setText("Draw");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CodeTicTacToeGUI());
    }
}


