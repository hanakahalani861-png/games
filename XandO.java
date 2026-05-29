import java.util.Scanner;
import java.awt.*;
import javax.swing.*;
import java.util.Random;
public class XandO
{
    static int[][] theGameBoard = new int[3][3];
    static JFrame game = new JFrame("seven boom");
    static JFrame someoneWin = new JFrame("a mas");
    static JLabel mas = new JLabel();
    static Button[] button = new Button[9];
    static Random r = new Random();

    private static int theLines(int n, int m)
    {
        for(int i = 0; i<3; i++)
        {
            if(theGameBoard[i][0]==n)
            {
                if(theGameBoard[i][1]==n && theGameBoard[i][2]==m)
                    return 3*(i+1);
                if(theGameBoard[i][2]==n && theGameBoard[i][1]==m)
                    return 3*(i+1)-1;
            }
            else if(theGameBoard[i][2]==n && theGameBoard[i][1]==n && theGameBoard[i][0]==m)
                return 3*(i+1)-2;
        }
        return -1;
    }

    private static int theColumns(int n, int m)
    {
        for(int i = 0; i<3; i++)
        {
            if(theGameBoard[0][i]==n)
            {
                if(theGameBoard[1][i]==n && theGameBoard[2][i]==m)
                    return 7+i;
                if(theGameBoard[2][i]==n && theGameBoard[1][i]==m)
                    return 4+i;
            }
            else if(theGameBoard[2][i]==n && theGameBoard[1][i]==n && theGameBoard[0][i]==m)
                return 1+i;
        }
        return -1;
    }

    private static int theDiagonals(int n, int m)
    {
        if(theGameBoard[1][1]==n)
        {
            if(theGameBoard[0][0]==n && theGameBoard[2][2]==m)
                return 9;
            if(theGameBoard[2][2]==n && theGameBoard[0][0]==m)
                return 1;
            if(theGameBoard[2][0]==n && theGameBoard[0][2]==m)
                return 3;
            if(theGameBoard[0][2]==n && theGameBoard[2][0]==m)
                return 7;
        }

        else if(theGameBoard[1][1]==m)
        {
            if(theGameBoard[0][0]==n && theGameBoard[2][2]==n)
                return 5;
            if(theGameBoard[2][0]==n && theGameBoard[0][2]==n)
                return 5;
        }
        return -1;
    }

    private static int check(int n)
    {        
        int numHelp = theLines(n, 0);
        if(numHelp != -1)
            return numHelp;
        numHelp = theColumns(n, 0);
        if(numHelp != -1)
            return numHelp;
        numHelp = theDiagonals(n, 0);
        return numHelp;
    }

    private static int whatToDo(int n)
    {
        isSomeoneWon();
        int m = check(n);
        if(m != -1)
            return m-1;

        n = (n-2)*(n-2)+1;
        m = check(n);
        if(m != -1)
            return m-1;
        m = r.nextInt(8);

        while(theGameBoard[m/3][m%3] != 0 && someoneWin()==0)
            m = r.nextInt(8);
        return m;
    }

    private static int someoneWin()
    {
        for (int i=1; i<3; i++){
            int numHelp = theLines(i, i);
            if(numHelp != -1)
                return i;
            numHelp = theColumns(i, i);
            if(numHelp != -1)
                return i;
            numHelp = theDiagonals(i, i);
            if(numHelp != -1)
                return i;
        }
        for(int i=0; i<3; i++)
            for(int j=0; j<3; j++)
                if(theGameBoard[i][j] == 0)
                    return 0;
        return -1;
    }

    private static void sheDoes(int n)
    {
        isSomeoneWon();
        JLabel X = new JLabel();
        X.setText("<html>\\\u00A0\u00A0/<br>\u00A0\\/ <br>\u00A0/\\<br>/\u00A0\u00A0\\</html>");

        JLabel O = new JLabel();
        O.setText("<html>/--\\<br>|\u00A0\u00A0\u00A0|<br>|\u00A0\u00A0\u00A0|<br>\\--/</html>");

        theGameBoard[n/3][n%3] = 2;
        X.setBounds((n%3)*150 +80 -(n/3)*10,(int)(n/3)*150-10-(int)(n/3)*10, 150, 150);
        game.add(X);
        button[n].setVisible(false);

        isSomeoneWon();

        int num = whatToDo(1);
        theGameBoard[num/3][num%3] = 1;
        int m1 = (num%3)*150 +80 -(num/3)*10;
        int m2 = (int)(num/3)*150-10-(int)(num/3)*10;
        O.setBounds(m1,m2, 150, 150);
        game.add(O);
        button[num].setVisible(false);

        isSomeoneWon();
    }
    
    public static void isSomeoneWon()
    {
        if(someoneWin() == -1){
            try
            {
                Thread.sleep(2000);
            }
            catch (InterruptedException ie)
            {
                ie.printStackTrace();
            }
            mas.setText("<html> \u00A0\u00A0\u00A0\u00A0\u00A0\u00A0no one won <br> maybe next time </html>");
            game.setVisible(false);
            someoneWin.setVisible(true);
        }
        if(someoneWin() != 0){
            try
            {
                Thread.sleep(2000);
            }
            catch (InterruptedException ie)
            {
                ie.printStackTrace();
            }
            mas.setText("<html> \u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0not bad <br> maybe next time </html>");
            game.setVisible(false);
            someoneWin.setVisible(true);
        }
    }

    public static void main(String[] args) 
    {
        game.setVisible(true);   // שיראו את החלון
        game.setSize(450,450);  // גודל החלון
        game.setLocationRelativeTo(null);   // מיקום חלון באמצע
        game.setResizable(false);   // שלא יהיה אפשרות להגדיל ולהקטין את החלון כי זה יכול להפריע למשחק
        game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // שיהיה אפשרות ללחוץ על איקס בסיום   
        game.setLayout(null);  // שנוכל להחליט את הנראות
        game.setTitle("XandO");   // השם של החלון
        game.getContentPane().setBackground(Color.blue);

        someoneWin.setSize(200,160);  // גודל החלון
        someoneWin.setLocationRelativeTo(null);   // מיקום חלון באמצע
        someoneWin.setResizable(false);   // שלא יהיה אפשרות להגדיל ולהקטין את החלון כי זה יכול להפריע למשחק
        someoneWin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // שיהיה אפשרות ללחוץ על איקס בסיום   
        someoneWin.setLayout(null); //שנוכל להחליט את הנראות
        mas.setText("<html> congratulations <br> \u00A0\u00A0\u00A0\u00A0\u00A0you won!! </html>");
        mas.setVerticalAlignment(JLabel.CENTER);
        mas.setBounds(40,10,100, 50);
        //mas.setHorizontalAlignment(JLabel.CENTER);
        //mas.setVerticalAlignment(JLabel.CENTER);
        someoneWin.add(mas);
        String[] s = {};
        Button b = new Button("play again");
        b.setBounds(60,70,70,30);
        someoneWin.add(b);
        b.addActionListener((e -> {
                        theGameBoard = new int[3][3];
                        game.getContentPane().removeAll();
                        main(s);
                }));

        for(int i = 0; i < 9; i++){
            button[i] = new Button("click");  // הגדרת כפתור קליק
            button[i].setBounds((i%3)*150 + 35-(i%3)*10,(int)(i/3)*150+35-(int)(i/3)*10, 100, 50);   // מיקום הכפתור
            game.add(button[i]);
        }

        JLabel board = new JLabel();
        board.setBounds(0,0,450,450);
        String s1 = "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0";
        String s2 = "--------------------------------------------------------------------------------------------------------";
        String s3 = "<html>";
        for(int i = 0; i < 29; i++){
            if((i+1)%9==0)
                s3 += s2 + "<br>";
            else
                s3 += s1 + "|" + s1 + "|" + s1 + "<br>";
        }
        board.setHorizontalAlignment(JLabel.CENTER);
        board.setVerticalAlignment(JLabel.CENTER);
        s3 += "</html>";
        board.setText(s3);
        game.add(board);

        button[0].addActionListener((e -> {
                        sheDoes(0);
                        board.setVisible(false);
                        board.setVisible(true);
                }));
        button[1].addActionListener((e -> {
                        sheDoes(1);
                        board.setVisible(false);
                        board.setVisible(true);
                }));
        button[2].addActionListener((e -> {
                        sheDoes(2);
                        board.setVisible(false);
                        board.setVisible(true);
                }));
        button[3].addActionListener((e -> {
                        sheDoes(3);
                        board.setVisible(false);
                        board.setVisible(true);
                }));
        button[4].addActionListener((e -> {
                        sheDoes(4);
                        board.setVisible(false);
                        board.setVisible(true);
                }));
        button[5].addActionListener((e -> {
                        sheDoes(5);
                        board.setVisible(false);
                        board.setVisible(true);
                }));
        button[6].addActionListener((e -> {
                        sheDoes(6);
                        board.setVisible(false);
                        board.setVisible(true);
                }));
        button[7].addActionListener((e -> {
                        sheDoes(7);
                        board.setVisible(false);
                        board.setVisible(true);
                }));
        button[8].addActionListener((e -> {
                        sheDoes(8);
                        board.setVisible(false);
                        board.setVisible(true);
                }));
                
        if(r.nextInt(2) ==0){
            JLabel O = new JLabel();
            O.setText("<html>/--\\<br>|\u00A0\u00A0\u00A0|<br>|\u00A0\u00A0\u00A0|<br>\\--/</html>");
            int num = whatToDo(1);
            theGameBoard[num/3][num%3] = 1;
            int m1 = (num%3)*150 +80 -(num/3)*10;
            int m2 = (int)(num/3)*150-10-(int)(num/3)*10;
            O.setBounds(m1,m2, 150, 150);
            game.add(O);
            button[num].setVisible(false);
        }
    }
}