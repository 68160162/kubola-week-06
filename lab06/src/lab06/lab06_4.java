package lab06;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class lab06_4 {

    public static void main(String[] args) {

        // หน้าต่างหลัก
        JFrame f = new JFrame("Button with Image");
        f.setSize(300, 250);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        // โหลดรูปภาพต้นฉบับ
        ImageIcon originalIcon = new ImageIcon("C:\\Users\\acer\\Downloads/d8ef80a322efbdacbd735739aafd0653.jpg");

        // ปรับรูปให้เล็กสำหรับปุ่ม
        Image smallImg = originalIcon.getImage()
                .getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        ImageIcon smallIcon = new ImageIcon(smallImg);

        // สร้างปุ่มรูปภาพ
        JButton b1 = new JButton(smallIcon);
        b1.setPreferredSize(new Dimension(150, 150));

        // เมื่อคลิกปุ่ม
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // สร้างหน้าต่างใหม่
                JFrame imgFrame = new JFrame("Large Image");
                imgFrame.setSize(500, 500);
                imgFrame.setLocationRelativeTo(null);

                // ปรับรูปให้ใหญ่
                Image bigImg = originalIcon.getImage()
                        .getScaledInstance(450, 450, Image.SCALE_SMOOTH);
                ImageIcon bigIcon = new ImageIcon(bigImg);

                // แสดงรูปใน JLabel
                JLabel imgLabel = new JLabel(bigIcon);
                imgLabel.setHorizontalAlignment(JLabel.CENTER);

                imgFrame.add(imgLabel);
                imgFrame.setVisible(true);
            }
        });

        // จัด layout
        f.setLayout(new FlowLayout());
        f.add(b1);

        // แสดงหน้าต่างหลัก
        f.setVisible(true);
    }
}
