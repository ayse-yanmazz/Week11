package week11;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TrafficLightController extends JPanel {

    private int activeLight = 0;
    private int seconds = 0;
    private Timer timer;

    public TrafficLightController() {
        setPreferredSize(new Dimension(220, 410));

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seconds++;

                if (activeLight == 0 && seconds == 10) {
                    activeLight = 1; 
                    seconds = 0;
                } else if (activeLight == 1 && seconds == 3) {
                    activeLight = 2;
                    seconds = 0;
                } else if (activeLight == 2 && seconds == 7) {
                    activeLight = 0; 
                    seconds = 0;
                }

                repaint();
            }
        });

        timer.start();
    }

    public void restartCycle() {
        activeLight = 0; 
        seconds = 0;    
        repaint();       
        timer.restart(); 
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.black);
        g.fillRect(60, 25, 100, 310);

        if (activeLight == 0) {
            g.setColor(Color.RED);
        } else {
            g.setColor(Color.RED.darker().darker());
        }
        g.fillOval(75, 40, 70, 70);

        if (activeLight == 1) {
            g.setColor(Color.YELLOW);
        } else {
            g.setColor(Color.YELLOW.darker().darker());
        }
        g.fillOval(75, 140, 70, 70);

        if (activeLight == 2) {
            g.setColor(Color.GREEN);
        } else {
            g.setColor(Color.GREEN.darker().darker());
        }
        g.fillOval(75, 240, 70, 70);

        String lightName = "";
        int remainingTime = 0;

        if (activeLight == 0) {
            lightName = "Red";
            remainingTime = 10 - seconds;
        } else if (activeLight == 1) {
            lightName = "Yellow";
            remainingTime = 3 - seconds;
        } else if (activeLight == 2) {
            lightName = "Green";
            remainingTime = 7 - seconds;
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString(lightName + " (" + remainingTime + " s)", 65, 370);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Traffic Light Controller");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        TrafficLightController lightPanel = new TrafficLightController();
        frame.add(lightPanel, BorderLayout.CENTER);

        JButton restartButton = new JButton("Restart");
        restartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lightPanel.restartCycle();
            }
        });
        frame.add(restartButton, BorderLayout.SOUTH);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}