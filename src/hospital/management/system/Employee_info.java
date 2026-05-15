package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee_info extends JFrame {
    Employee_info(){

        JPanel panel=new JPanel();
        panel.setBounds(5,5,990,590);
        panel.setBackground(new Color(109,164,170));
        panel.setLayout(null);
        add(panel);

        JTable table=new JTable();
        table.setBounds(10,34,980,450);
        table.setBackground(new Color(109,164,170));
        table.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(table);

        try{
            conn c = new conn();
            String q ="select * from EMP_INFO";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel l=new JLabel("Name");
        l.setBounds(41,9,70,20);
        l.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(l);


        JLabel l1=new JLabel("Age");
        l1.setBounds(185,9,70,20);
        l1.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(l1);

        JLabel l2=new JLabel("Phone Number");
        l2.setBounds(350,9,150,20);
        l2.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(l2);

        JLabel l3=new JLabel("Salary");
        l3.setBounds(530,9,70,20);
        l3.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(l3);

        JLabel l4=new JLabel("Gmail ID");
        l4.setBounds(680,9,70,20);
        l4.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(l4);

        JLabel l5=new JLabel("NID Number");
        l5.setBounds(840,9,150,20);
        l5.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(l5);


        JButton button=new JButton(" Back");
        button.setBounds(350,500,120,30);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        panel.add(button);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });




        setUndecorated(true);
        setSize(1000,600);
        setLocation(350,230);
        setLayout(null);
        setVisible(true);

    }
   public static void main(String[] args) {
        new Employee_info();
    }
}
