package tp_ihm;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static java.lang.Math.min;

import javax.swing.*;

/**
 * @Aftis Aissa
 */
public class TP_IHM extends JFrame {

    private final JMenu menu;
    private final JMenuItem item1;
    private final JMenuItem item2;
    private final JButton btn1;
    private final JButton btn2;
    private final JButton btn3;
    private final JPanel pan;
    private final GridBagConstraints g;
    private final JProgressBar p;
    
    public TP_IHM(){
        
        setTitle("Gestion de clics");
        setSize(350 , 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        
        menu = new JMenu("Fichier");
        item1 = new JMenuItem("Nouvelle Feneter");
        item2 = new JMenuItem("Quitter");
        menu.add(item1);
        menu.add(item2);
        menuBar.add(menu);
        
        pan = new JPanel(new GridBagLayout());
        setLayout(new BorderLayout());
        add(pan , BorderLayout.CENTER);
        g = new GridBagConstraints();
        g.gridx = 0; g.gridy = 0;
        g.gridheight = 1; g.gridwidth = 3;
        p = new JProgressBar(0 , 100);
        p.setValue(0);
        p.setStringPainted(true);
        pan.add(p , g);
        btn1 = new JButton("+5");
        g.gridx = 0; g.gridy = 1;
        g.gridheight = 1; g.gridwidth = 1;
        pan.add(btn1 , g);
        btn2 = new JButton("+10");
        g.gridx = 1; g.gridy = 1;
        g.gridheight = 1; g.gridwidth = 1;
        pan.add(btn2 , g);
        btn3 = new JButton("Lire");
        g.gridx = 2; g.gridy = 1;
        g.gridheight = 1; g.gridwidth = 1;
        pan.add(btn3 , g);
        
        item1.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                JFrame fenter = new JFrame();
                fenter.setTitle("La nouvelle fenter");
                fenter.setSize(350 , 100);
                fenter.setResizable(false);
                fenter.setLocation(200 , 200);
                fenter.setVisible(true);
                
            }
        });
        
        
        item2.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                System.exit(0);
            }
        });
        
        btn1.addActionListener(new ActionListener(){
           public void actionPerformed(ActionEvent e){
               incrementProgress(5);
           } 
        });
        
        btn2.addActionListener(new ActionListener(){
           public void actionPerformed(ActionEvent e){
               incrementProgress(10);
           } 
        });
        
        btn3.addActionListener(new ActionListener(){
           public void actionPerformed(ActionEvent e){
               JOptionPane.showMessageDialog(null,"Progress = " + p.getValue() + "%","Message" , JOptionPane.INFORMATION_MESSAGE);
           } 
        });
    
    }
    
    private void incrementProgress(int value){
        int current = p.getValue();
        p.setValue(min(current + value , 100));
    }
    public static void main(String[] args) {
        TP_IHM t = new TP_IHM();
        t.setVisible(true);
    }
    
}
