package MmUniversityManagementSystem;

import java.awt.*;
import java.awt.event.ActionListener;

import javax.swing.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class AddTeacher extends JFrame implements ActionListener{

	JTextField tfname ,tffname, tfaddress, tfphone ,tfemail,tfx,tfxii,tfaadhar;
	JLabel labelempid;
    JDateChooser dcdob;
    JComboBox cbqual,cbdept,cbdesig;
    JButton submit,cancel;
	Random ran = new Random();
	long first4 = Math.abs((ran.nextLong() % 9000L) + 1000L);
	AddTeacher(){
		
		setSize(900 ,700);
		setLocation(250,50);
		setVisible(true);
		setLayout(null);
		
		JLabel heading = new JLabel("New Teacher Details");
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
		
		//empid
		JLabel lblempid = new JLabel("Employee Id ");
		lblempid.setBounds(50,200,200,30);
		lblempid.setFont(new Font("serif",Font.BOLD ,20));
		add(lblempid);
		
		labelempid = new JLabel("1124"+ first4);
		labelempid.setBounds(200,200,200,30);
		labelempid.setFont(new Font("serif",Font.BOLD ,20));
		add(labelempid);
		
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
		
		//Qualification
		JLabel lblqual = new JLabel("Qualification ");
		lblqual.setBounds(50,400,150,30);
		lblqual.setFont(new Font("serif",Font.BOLD ,20));
		add(lblqual);
		
		String qual[]= {"B.Tech","BSc","BBA","BCA","BCom","BA","BPharma","DPharma","MTech","Msc","MBA","MCA","MCom","MA"};
		
		cbqual = new JComboBox(qual);
		cbqual.setBackground(Color.WHITE);
		cbqual.setBounds(200,400,150,30);
		add(cbqual);
		
		//Department
		JLabel lbldept = new JLabel("Department ");
		lbldept.setBounds(400,400,150,30);
		lbldept.setFont(new Font("serif",Font.BOLD ,20));
		add(lbldept);
		
		String dept[]= { "CSE","Electronics","Mech.","Civil","Biotech","IT"};
		
		cbdept = new JComboBox(dept);
		cbdept.setBackground(Color.WHITE);
		cbdept.setBounds(600,400,150,30);
		add(cbdept);
		
		//Designation
		JLabel lbldesig = new JLabel("Designation ");
		lbldesig.setBounds(50,450,150,30);
		lbldesig.setFont(new Font("serif",Font.BOLD ,20));
		add(lbldesig);
		
		String desig[]= { "Assistant Professor","Associate Professor","Professor"};
		
		cbdesig = new JComboBox(desig);
		cbdesig.setBackground(Color.WHITE);
		cbdesig.setBounds(200,450,150,30);
		add(cbdesig);
		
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
			String empid = labelempid.getText();
			String dob = ( (JTextField) dcdob.getDateEditor().getUiComponent()).getText();
			String address =tfaddress.getText();
			String phone= tfphone.getText();
			String email= tfemail.getText();
			String x= tfx.getText();
			String xii= tfxii.getText();
			String aadhar= tfaadhar.getText();
			String qual= (String) cbqual.getSelectedItem();
			String dept= (String) cbdept.getSelectedItem();
			String desig= (String) cbdesig.getSelectedItem();

			try {
				
				String query = "insert into teacher values('"+name+"','"+fname+"', '"+empid+"','"+dob+"','"+address+"','"+phone+"','"+email+"','"+x+"','"+xii+"','"+aadhar+"','"+qual+"','"+dept+"','"+desig+"')";
//				
				Conn con= new Conn();
				con.s.executeUpdate(query);
				
				JOptionPane.showMessageDialog(null, "Teacher Details Inserted Successfully");
				setVisible(false);                                                                                                                      
			
			}catch(Exception e) {
				e.printStackTrace();
			}
		}else {
			setVisible(false);
		}
	}
	
	public static void main(String[]args) {
		new AddTeacher();
	}
}
