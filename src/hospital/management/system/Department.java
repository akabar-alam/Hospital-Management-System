package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame {

    Department(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,690,490);
        panel.setLayout(null);
        panel.setBackground(new Color(90,156,163));
        add(panel);

        JTable table = new JTable();
        table.setBounds(0,40,700,350);
        table.setBackground(new Color(90,156,163));
        table.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(table);

        try{
            conn con = new conn();
            String q = "select * from department";
            ResultSet resultSet = con.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel l1 = new JLabel("Department");
        l1.setFont(new Font("Tahoma",Font.BOLD,14));
        l1.setBounds(145,11,105,20);
        panel.add(l1);

        JLabel l2 = new JLabel("Phone Number");
        l2.setFont(new Font("Tahoma",Font.BOLD,14));
        l2.setBounds(431,11,150,20);
        panel.add(l2);

        JButton b1 = new JButton("BACK");
        b1.setBackground(Color.black);
        b1.setBounds(400,410,130,30);
        b1.setForeground(Color.white);
        panel.add(b1);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });


        setUndecorated(true);
        setSize(700,500);
        setLayout(null);
        setLocation(350,250);
        setVisible(true);
    }
    static void main(String[] args) {
        new Department();

    }
}
