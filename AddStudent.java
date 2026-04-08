package MmUniversityManagementSystem;

import java.awt.*;
import java.awt.event.ActionListener;

import javax.swing.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class AddStudent extends JFrame implements ActionListener{

	JTextField tfname ,tffname, tfaddress, tfphone ,tfemail,tfx,tfxii,tfaadhar;
	JLabel labelrollno;
    JDateChooser dcdob;
    JComboBox cbcourse,cbbranch;
    JButton submit,cancel;
	Random ran = new Random();
	long first4 = Math.abs((ran.nextLong() % 9000L) + 1000L);
	AddStudent(){
		
		setSize(900 ,700);
		setLocation(250,50);
		setVisible(true);
		setLayout(null);
		
		JLabel heading = new JLabel("New Student Details");
		heading.setBounds(310,30,500,50);
		heading.setFont(new Font("serif",Font.BOLD ,30));
		add(heading);
		//name
		JLabel lblname = new JLabel("Name");
		lblname.setBounds(50,150,100,30);
		lblname.setFont(new Font("serif",Font.BOLD ,20));
		add(lblname);
		tfname = new JTextField();
		tfname.setBounds(200,150,150,30);
		add(tfname);
		
		//fathers name
		JLabel lblfname = new JLabel("Father's Name");
		lblfname.setBounds(400,150,200,30);
		lblfname.setFont(new Font("serif",Font.BOLD ,20));
		add(lblfname);
		tffname = new JTextField();
		tffname.setBounds(600,150,150,30);
		add(tffname);
		
		//rollno
		JLabel lblroll = new JLabel("Roll Number ");
	    lblroll.setBounds(50,200,200,30);
		lblroll.setFont(new Font("serif",Font.BOLD ,20));
		add(lblroll);
		
		 labelrollno = new JLabel("1122"+ first4);
		labelrollno.setBounds(200,200,200,30);
		labelrollno.setFont(new Font("serif",Font.BOLD ,20));
		add(labelrollno);
		
		//dob
		JLabel lbldob = new JLabel("Date Of Birth ");
		lbldob.setBounds(400,200,200,30);
		lbldob.setFont(new Font("serif",Font.BOLD ,20));
		add(lbldob);
		
		dcdob = new JDateChooser();
		dcdob.setBounds(600,200,150,30);
		add(dcdob);
		
		//address
		JLabel lbladdress = new JLabel("Address");
		lbladdress.setBounds(50,250,150,30);
		lbladdress.setFont(new Font("serif",Font.BOLD ,20));
		add(lbladdress);
		tfaddress = new JTextField();
		tfaddress.setBounds(200,250,150,30);
		add(tfaddress);
		
		//phone no
		JLabel lblphone = new JLabel("Phone No.");
		lblphone.setBounds(400,250,150,30);
		lblphone.setFont(new Font("serif",Font.BOLD ,20));
		add(lblphone);
		tfphone = new JTextField();
		tfphone.setBounds(600,250,150,30);
		add(tfphone);
		
		// email id
		JLabel lblemail = new JLabel("EMail Id");
		lblemail.setBounds(50,300,150,30);
		lblemail.setFont(new Font("serif",Font.BOLD ,20));
		add(lblemail);
		tfemail = new JTextField();
		tfemail.setBounds(200,300,150,30);
		add(tfemail);
		
		//class x
		JLabel lblx = new JLabel("Class X (%)");
		lblx.setBounds(400,300,150,30);
		lblx.setFont(new Font("serif",Font.BOLD ,20));
		add(lblx);
		tfx = new JTextField();
		tfx.setBounds(600,300,150,30);
		add(tfx);
		
		//class xii
		JLabel lblxii = new JLabel("Class XII (%) ");
		lblxii.setBounds(50,350,150,30);
		lblxii.setFont(new Font("serif",Font.BOLD ,20));
		add(lblxii);
		tfxii = new JTextField();
		tfxii.setBounds(200,350,150,30);
		add(tfxii);
		
		//aadhar no.
		JLabel lblaadhar = new JLabel("Aadhar Number");
		lblaadhar.setBounds(400,350,150,30);
		lblaadhar.setFont(new Font("serif",Font.BOLD ,20));
		add(lblaadhar);
		tfaadhar = new JTextField();
		tfaadhar.setBounds(600,350,150,30);
		add(tfaadhar);
		
		// course
		JLabel lblcourse = new JLabel("Course Name ");
		lblcourse.setBounds(50,400,150,30);
		lblcourse.setFont(new Font("serif",Font.BOLD ,20));
		add(lblcourse);
		
		String course[]= { "B.Tech","BSc","BBA","BCA","BCom","BA","BPharma","DPharma","MTech","Msc","MBA","MCA","MCom","MA"};
		
		cbcourse = new JComboBox(course);
		cbcourse.setBackground(Color.WHITE);
		cbcourse.setBounds(200,400,150,30);
		add(cbcourse);
		
		//branch
		JLabel lblbranch = new JLabel("Branch ");
		lblbranch.setBounds(400,400,150,30);
		lblbranch.setFont(new Font("serif",Font.BOLD ,20));
		add(lblbranch);
		
		String branch[]= { "CSE","Electronics","Mech.","Civil","Biotech","IT"};
		
		cbbranch = new JComboBox(branch);
		cbbranch.setBackground(Color.WHITE);
		cbbranch.setBounds(600,400,150,30);
		add(cbbranch);
		
		//button
	    submit = new JButton("Submit");
	    submit.setBounds(250,500,150,30);
		submit.setBackground(Color.BLACK);
		submit.setForeground(Color.WHITE);
		submit.addActionListener((ActionListener) this);
		submit.setFont(new Font("Tahoma", Font.BOLD ,17));
		add(submit);
		
	    cancel = new JButton("Cancel");
	    cancel.setBounds(450,500,150,30);
	    cancel.setBackground(Color.BLACK);
	    cancel.setForeground(Color.WHITE);
		cancel.addActionListener((ActionListener) this);
	    cancel.setFont(new Font("Tahoma", Font.BOLD ,17));
		add(cancel);
			
		
		
		
		
		setVisible(true);
		

	}
	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource() == submit) {
			String name = tfname.getText();
			String fname = tffname.getText();
			String rollno = labelrollno.getText();
			String dob = ( (JTextField) dcdob.getDateEditor().getUiComponent()).getText();
			String address =tfaddress.getText();
			String phone= tfphone.getText();
			String email= tfemail.getText();
			String x= tfx.getText();
			String xii= tfxii.getText();
			String aadhar= tfaadhar.getText();
			String course= (String) cbcourse.getSelectedItem();
			String branch= (String) cbbranch.getSelectedItem();
			
			try {
				
				String query = "insert into student0 values('"+name+"','"+fname+"', '"+rollno+"','"+dob+"','"+address+"','"+phone+"','"+email+"','"+x+"','"+xii+"','"+aadhar+"','"+course+"','"+branch+"')";
//				String query = "INSERT INTO student0 (name, fname, dob, address, phone, email, x, xii, aadhar, course, branch) "
//			             + "VALUES ('"+name+"', '"+fname+"', '"+dob+"', '"+address+"', '"+phone+"', '"+mail+"', '"
//			             + x+"', '"+xii+"', '"+aadhar+"', '"+course+"', '"+branch+"')";
				Conn con= new Conn();
				con.s.executeUpdate(query);
				
				JOptionPane.showMessageDialog(null, "Student Details Inserted Successfully");
				setVisible(false);                                                                                                                      
			
			}catch(Exception e) {
				e.printStackTrace();
			}
		}else {
			setVisible(false);
		}
	}
	
	public static void main(String[]args) {
		new AddStudent();
	}
}
