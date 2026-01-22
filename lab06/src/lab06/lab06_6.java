package lab06;

	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.*;

	public class lab06_6 {

	    private static final int THUMB_SIZE = 120;
	    private static final int LARGE_SIZE = 800;

	    public static void main(String[] args) {

	        JFrame frame = new JFrame("แกลเลอรีรูปภาพ");
	        frame.setSize(700, 450);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        frame.setLocationRelativeTo(null);

	        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

	        // อย่างน้อย 5 รูป
	        String[] images = {
	                "C:\\Users\\acer\\Downloads/78d92e9f2088b13cdb739d5b3408c2a7.jpg",
	                "C:\\Users\\acer\\Downloads/6f61cdfa0541f50b0c11a3b665f58f39.jpg",
	                "C:\\Users\\acer\\Downloads/40f5a0d0ca870c421f8c3172485410d7.jpg",
	                "C:\\Users\\acer\\Downloads/f212531505634595c3766ca334113ad4.jpg",
	                "C:\\Users\\acer\\Downloads/b6f63b065172360af287b5c9998253e7.jpg"
	        };

	        for (String path : images) {

	            // โหลดรูปต้นฉบับ
	            ImageIcon originalIcon = new ImageIcon(path);

	            // ทำ thumbnail (ย่อให้พอดี 120x120 แบบรักษาสัดส่วน)
	            Image thumbImg = scaleToFit(originalIcon.getImage(), THUMB_SIZE, THUMB_SIZE);
	            JLabel label = new JLabel(new ImageIcon(thumbImg));
	            label.setCursor(new Cursor(Cursor.HAND_CURSOR));
	            label.setToolTipText("คลิกเพื่อดูรูปใหญ่: " + path);

	            // เมื่อคลิกรูป thumbnail
	            label.addMouseListener(new MouseAdapter() {
	                @Override
	                public void mouseClicked(MouseEvent e) {
	                    showLargeImage(path);
	                }
	            });

	            panel.add(label);
	        }

	        // ใส่ Scroll เผื่อรูปเยอะ
	        JScrollPane scrollPane = new JScrollPane(panel);
	        frame.add(scrollPane);

	        frame.setVisible(true);
	    }

	    // แสดงรูปขนาดใหญ่ 800x800
	    private static void showLargeImage(String path) {
	        JFrame imgFrame = new JFrame("รูปขนาดใหญ่");
	        imgFrame.setSize(LARGE_SIZE, LARGE_SIZE);
	        imgFrame.setLocationRelativeTo(null);
	        imgFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

	        ImageIcon originalIcon = new ImageIcon(path);

	        // ปรับรูปให้พอดี 800x800 (รักษาสัดส่วน)
	        Image bigImg = scaleToFit(originalIcon.getImage(), LARGE_SIZE - 50, LARGE_SIZE - 70);
	        JLabel imgLabel = new JLabel(new ImageIcon(bigImg));
	        imgLabel.setHorizontalAlignment(JLabel.CENTER);

	        imgFrame.add(new JScrollPane(imgLabel));
	        imgFrame.setVisible(true);
	    }

	    // ฟังก์ชันปรับขนาดภาพให้พอดีกับกรอบ โดยรักษาสัดส่วน
	    private static Image scaleToFit(Image img, int maxW, int maxH) {
	        int w = img.getWidth(null);
	        int h = img.getHeight(null);

	        // กันกรณีโหลดรูปไม่เจอ (w/h = -1)
	        if (w <= 0 || h <= 0) {
	            return img;
	        }

	        double scale = Math.min((double) maxW / w, (double) maxH / h);
	        int newW = (int) (w * scale);
	        int newH = (int) (h * scale);

	        return img.getScaledInstance(newW, newH, Image.SCALE_SMOOTH);
	    }
	}

