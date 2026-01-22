package lab06;

import javax.swing.*;
public class lab06_1 {

	public static void main(String[] args) {


		        // สร้าง JFrame
		        JFrame frame = new JFrame("แสดงรูปภาพบน JLabel");
		        frame.setSize(400, 300);
		        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		        // โหลดรูปภาพ (ใส่ path ของรูป)
		        ImageIcon icon = new ImageIcon("C:\\Users\\acer\\Downloads/d07876037af352c92bb79f5357486e6e.jpg");

		        // สร้าง JLabel และใส่รูปภาพ
		        JLabel label = new JLabel(icon);
		        label.setHorizontalAlignment(JLabel.CENTER);

		        // เพิ่ม JLabel ลงใน JFrame
		        frame.add(label);

		        // แสดงหน้าต่าง
		        frame.setVisible(true);
		    }
		}
