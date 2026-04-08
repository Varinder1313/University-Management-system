package MmUniversityManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class StudentDetails extends JFrame implements ActionListener{
	
	Choice crollno;
	JTable table;
	JButton Search,Print,Update,Add,Cancel;
	
	StudentDetails(){
		
		getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Search By Roll Number ");
        heading.setBounds(20,20,150,20);
        add(heading);
		
        crollno =new Choice();
        crollno.setBounds(180,20,150,20);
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
        //table
        table= new JTable();
        
        JScrollPane jsp= new JScrollPane(table);
        jsp.setBounds(0,100,900,600);
        add(jsp);
        
        try {
        	Conn c= new Conn();
        	ResultSet rs= c.s.executeQuery("select * from student0");
        	table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e) {
        	e.printStackTrace();
        }
		
		
		setSize(900,700);
		setLocation(200,30);
		setVisible(true);
		
		//buttons
		Search= new JButton("Search");
		Search.setBounds(20,70,80,20);
		Search.addActionListener(this);
		add(Search);
		
		Print= new JButton("Print");
		Print.setBounds(120,70,80,20);
		Print.addActionListener(this);
		add(Print);
		
		Update= new JButton("Update");
		Update.setBounds(220,70,80,20);
		Update.addActionListener(this);
		add(Update);
		
		Add= new JButton("Add");
		Add.setBounds(320,70,80,20);
		Add.addActionListener(this);
		add(Add);
		
		Cancel= new JButton("Cancel");
		Cancel.setBounds(420,70,80,20);
		Cancel.addActionListener(this);
		add(Cancel);
		
	}
	
	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource() == Search) {
			String query = "select * from student0 where rollno = '"+crollno.getSelectedItem()+"'";
			try {
				Conn c= new Conn();
				ResultSet rs= c.s.executeQuery(query);
				table.setModel(DbUtils.resultSetToTableModel(rs));
			}catch (Exception e) {
				e.printStackTrace();
			}
		}else if (ae.getSource() == Print) {
			try {
				table.print();
			}catch (Exception e) {
				e.printStackTrace();
			}
		}else if (ae.getSource() == Add) {
			setVisible(false);
			new AddStudent();
		}else if (ae.getSource() == Update) {
			setVisible(false);
			//new UpdateStudent();
			
		}else if (ae.getSource() == Cancel) {
			setVisible(false);
		}
		
	}
	
	
	public static void main(String[]args) {
		new StudentDetails();
		
	}

}
