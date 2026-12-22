
    import java.awt.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class tictactoe extends JFrame {
    JButton[] buttons = new JButton[9];
    char[] board = new char[9];
    JLabel status;
    boolean gameOver = false;

    Color background = new Color(35, 15, 70);
    Color tile = new Color(55, 25, 100);

    int[][] wins = {
        {0,1,2}, {3,4,5}, {6,7,8},
        {0,3,6}, {1,4,7}, {2,5,8},
        {0,4,8}, {2,4,6}
    };

    public tictactoe() {
        setTitle("Tic Tac Toe");
        setSize(500, 570);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(background);
        main.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        status = new JLabel("Your turn! (X)", SwingConstants.CENTER);
        status.setFont(new Font("Arial", Font.BOLD, 26));
        status.setForeground(Color.WHITE);
        main.add(status, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 3, 8, 8));
        grid.setBackground(background);

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton();
            buttons[i].setFont(new Font("Arial", Font.BOLD, 60));
            buttons[i].setBackground(tile);
            buttons[i].setFocusPainted(false);

            final int index = i;
            buttons[i].addActionListener(e -> playerMove(index));
            grid.add(buttons[i]);
        }

        main.add(grid, BorderLayout.CENTER);

        JButton restart = new JButton("Restart Game");
        restart.setFont(new Font("Arial", Font.BOLD, 18));
        restart.setBackground(new Color(170, 70, 240));
        restart.setForeground(Color.WHITE);
        restart.addActionListener(e -> resetGame());

        main.add(restart, BorderLayout.SOUTH);
        add(main);
        setVisible(true);
    }

    void playerMove(int i) {
        if (board[i] != 0 || gameOver) return;

        place(i, 'X');
        if (checkGame()) return;

        botMove();
        checkGame();
    }

    void place(int i, char mark) {
        board[i] = mark;
        buttons[i].setText(String.valueOf(mark));
        buttons[i].setForeground(mark == 'X'
            ? Color.CYAN : Color.MAGENTA);
    }

    char winner() {
        for (int[] line : wins) {
            if (board[line[0]] != 0 &&
                board[line[0]] == board[line[1]] &&
                board[line[1]] == board[line[2]]) {
                return board[line[0]];
            }
        }
        return 0;
    }

    boolean checkGame() {
        char w = winner();

        if (w != 0) {
            status.setText(w == 'X' ? "You Win!" : "Bot Wins!");
            gameOver = true;
            return true;
        }

        for (char c : board) {
            if (c == 0) return false;
        }

        status.setText("It's a Draw!");
        gameOver = true;
        return true;
    }

    void botMove() {
        // Win if possible, or block the player.
        for (char mark : new char[]{'O', 'X'}) {
            for (int i = 0; i < 9; i++) {
                if (board[i] == 0) {
                    board[i] = mark;
                    boolean winsNow = winner() == mark;
                    board[i] = 0;

                    if (winsNow) {
                        place(i, 'O');
                        return;
                    }
                }
            }
        }

        if (board[4] == 0) {
            place(4, 'O');
            return;
        }

        ArrayList<Integer> empty = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            if (board[i] == 0) empty.add(i);
        }

        if (!empty.isEmpty()) {
            place(empty.get(new Random().nextInt(empty.size())), 'O');
        }
    }

    void resetGame() {
        gameOver = false;
        for (int i = 0; i < 9; i++) {
            board[i] = 0;
            buttons[i].setText("");
        }
        status.setText("Your turn! (X)");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(tictactoe::new);
    }
}


