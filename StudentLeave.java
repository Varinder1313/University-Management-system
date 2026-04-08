package MmUniversityManagementSystem;
import java.awt.Choice;

import java.awt.Color;
import java.awt.Font;
import java.sql.ResultSet;
import java.sql.*;
import java.awt.event.*;

import javax.swing.*;


import com.toedter.calendar.JDateChooser;

public class StudentLeave extends JFrame implements ActionListener{
	Choice crollno,ctime;
	JDateChooser dcdate;
	JButton submit,cancel;
	
	StudentLeave(){
		setSize(500,550);
		setLocation(400,100);
		setLayout(null);
		
		getContentPane().setBackground(Color.WHITE);
		
		JLabel heading= new JLabel("Apply leave (Student)");
		heading.setBounds(40, 50, 300, 30);
		heading.setFont(new Font ("Tahoma", Font.BOLD ,20));
		add(heading);
		
		JLabel lblrollno = new JLabel("Search By Roll Number ");
		lblrollno.setBounds(60,100,220,20);
		lblrollno.setFont(new Font ("Tahoma", Font.PLAIN ,20));

        add(lblrollno);
		
        crollno =new Choice();
        crollno.setBounds(60,130,200,20);
        add(crollno);
        try {
        	Conn c= new Conn();
        	ResultSet rs= c.s.executeQuery("select * from student0");
        	while(rs.next()) {
        		crollno.add(rs.getString("rollno"));
        	}
        }catch(Exception e) {
        	e.printStackTrace();
        }
        

		JLabel lbldate = new JLabel(" Date ");
		lbldate.setBounds(60,100,200,200);
		lbldate.setFont(new Font ("Tahoma", Font.PLAIN ,20));
        add(lbldate);


		dcdate = new JDateChooser();
		dcdate.setBounds(60,210,200,25);
		add(dcdate);
		
		JLabel lbltime = new JLabel("Time Duration ");
		lbltime.setBounds(60,260,200,30);
		lbltime.setFont(new Font ("Tahoma", Font.PLAIN ,20));

        add(lbltime);
		
        ctime =new Choice();
        ctime.setBounds(60,300,200,25);
        ctime.add("Full Day");
        ctime.add("Half Day");
        add(ctime);

      //button
	    submit = new JButton("Submit");
	    submit.setBounds(60,350,100,30);
		submit.setBackground(Color.BLACK);
		submit.setForeground(Color.WHITE);
		submit.addActionListener((ActionListener) this);
		submit.setFont(new Font("Tahoma", Font.BOLD ,17));
		add(submit);
		
	    cancel = new JButton("Cancel");
	    cancel.setBounds(200,350,100,30);
	    cancel.setBackground(Color.BLACK);
	    cancel.setForeground(Color.WHITE);
		cancel.addActionListener((ActionListener) this);
	    cancel.setFont(new Font("Tahoma", Font.BOLD ,17));
		add(cancel);
			
        
        
		setVisible(true);
		
	}
	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource() == submit) {
			String rollno = crollno.getSelectedItem();
			String date=((JTextField) dcdate.getDateEditor().getUiComponent()).getText();
			String duration=ctime.getSelectedItem();
			String query= "insert into studentleave values('"+rollno+"','"+date+"','"+duration+"')";
			
			try {
				Conn c = new Conn();
				c.s.executeUpdate(query);
				JOptionPane.showMessageDialog(null,"Leave Confirmed");
				setVisible(false);
			}catch(Exception e) {
				e.printStackTrace();
			}
		}else {
			setVisible(false);
		}
	}
	public static void main(String[] args) {
		new StudentLeave();

	}

}
