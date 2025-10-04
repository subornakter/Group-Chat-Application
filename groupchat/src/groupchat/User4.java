


package groupchat;

import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.swing.*;
import javax.swing.border.EmptyBorder;


public class User4 implements ActionListener,Runnable{
     JTextField text;
     JPanel a1;
      static Box vartical=Box.createVerticalBox();
     static JFrame f =new JFrame();
      static DataOutputStream dout;
      BufferedReader reader;
      BufferedWriter writer;
      String name ="adithi";
    User4(){
        f.setLayout(null);
        JPanel p1 =new JPanel();
        p1.setBackground(Color.blue);
        p1.setBounds(0,0,350,60);
        p1.setLayout(null);
        f.add(p1);
       // ImageIcon i1= new ImageIcon("C:/UsersSubornaOneDrive/Documents/NetBeansProjects/groupchat/src/icon/3.png");
       ImageIcon i1 = new ImageIcon(getClass().getResource("/icon/3.png"));
       Image i2 =i1.getImage().getScaledInstance(25, 25,Image.SCALE_DEFAULT);
       ImageIcon i3= new ImageIcon(i2);
       JLabel b = new JLabel(i3);
        b.setBounds(3, 20, 25, 25);
        p1.add(b);
        
        
        b.addMouseListener(new MouseAdapter(){
        public void mouseClicked(MouseEvent e){
            System.exit(0);
        }
    });
          ImageIcon i4 = new ImageIcon(getClass().getResource("/icon/chat.jpg"));
       Image i5 =i4.getImage().getScaledInstance(50, 50,Image.SCALE_DEFAULT);
       ImageIcon i6= new ImageIcon(i5);
       JLabel pic = new JLabel(i6);
        pic.setBounds(30, 5, 50, 50);
        p1.add(pic);
          ImageIcon i7 = new ImageIcon(getClass().getResource("/icon/video.png"));
       Image i8 =i7.getImage().getScaledInstance(30, 30,Image.SCALE_DEFAULT);
       ImageIcon i9= new ImageIcon(i8);
       JLabel video = new JLabel(i9);
        video.setBounds(220, 13, 30, 30);
        p1.add(video);
          ImageIcon i10 = new ImageIcon(getClass().getResource("/icon/phone.png"));
       Image i11 =i10.getImage().getScaledInstance(35, 30,Image.SCALE_DEFAULT);
       ImageIcon i12= new ImageIcon(i11);
       JLabel phone = new JLabel(i12);
        phone.setBounds(270, 13, 35, 30);
        p1.add(phone);
          ImageIcon i13 = new ImageIcon(getClass().getResource("/icon/3icon.png"));
       Image i14 =i13.getImage().getScaledInstance(10, 25,Image.SCALE_DEFAULT);
       ImageIcon i15= new ImageIcon(i14);
       JLabel dot= new JLabel(i15);
        dot.setBounds(320, 13, 10, 25);
        p1.add(dot);
        JLabel name =new JLabel("BongChong");
        name.setBounds(90, 12, 100, 18);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("SAN_SERIE",Font.BOLD,16));
        p1.add(name);
         JLabel s =new JLabel("adithi,esha,alma,mahfuza,suborna");
        s.setBounds(90, 30, 100, 18);
        s.setForeground(Color.WHITE);
        s.setFont(new Font("SAN_SERIE",Font.BOLD,12));
        p1.add(s);
        
         a1 = new JPanel();
        a1.setBounds(5,50,330,500);
        f.add(a1);
         text=new JTextField();
        text.setBounds(5,560,240,30);
        s.setFont(new Font("SAN_SERIE",Font.PLAIN,16));
        f.add(text);
        
        JButton send=new JButton("Send");
        send.setBounds(250, 560,85,30);
        send.setBackground(Color.blue);
        send.setForeground(Color.WHITE);
        send.addActionListener(this);
        s.setFont(new Font("SAN_SERIE",Font.BOLD,16));
        f.add(send);
        
        f.setSize(340,600);
        f.getContentPane().setBackground(Color.WHITE);   
        f.setUndecorated(true);
        f.setLocation(1026,50);
        f.setVisible(true);
             try{
              Socket socket =new Socket("localhost",2205);
              writer =new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
              reader=new BufferedReader(new InputStreamReader(socket.getInputStream()));
          }catch(Exception e){
              
    System.out.println("Unable to connect to the server. Please check if the server is running.");
              e.printStackTrace();
          }
        
    }
    public void actionPerformed(ActionEvent ae){
             try{
        String out= "<html><p>"+name+"</p><p>"+text.getText()+ "</p></html>";
        //System.out.println(out);
       // JLabel output =new JLabel(out);
        JPanel p2=formatLabel(out);
      //  p2.add(output);
        
        
        a1.setLayout(new BorderLayout());
        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(Color.WHITE);
        right.add(p2,BorderLayout.LINE_END);
        vartical.add(right);
        vartical.add(Box.createVerticalStrut(15));
        
        a1.add(vartical,BorderLayout.PAGE_START);
        
        try{
            writer.write(out);
            writer.write("\r\n");
            writer.flush();
        }catch(Exception e){
            e.printStackTrace();
        }
        text.setText("");
        
        
        f.repaint();
        f.invalidate();
        f.validate();
         } catch (Exception e){
             e.printStackTrace();
         }
    }
         public static JPanel formatLabel(String out){
         JPanel panel =new JPanel();
         panel.setBackground(Color.WHITE);
         panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
         JLabel output =new JLabel("<html><p style =\"width: 150px\">" + out + "</p></html>");
         output.setFont(new Font("Tahoma",Font.PLAIN,16));
         output.setBackground(new Color(0,204,255));
         output.setOpaque(true);
         output.setBorder( new EmptyBorder(0,15,0,50));
         panel.add(output);
         
         Calendar cal =Calendar.getInstance();
         SimpleDateFormat sdf= new SimpleDateFormat("HH:mm");
         JLabel time = new JLabel();
         time.setText(sdf.format(cal.getTime()));
         panel.add(time);
         
          return panel;
     }
     public void run(){
          try{
           
              String msg ="";
              while(true){
                  msg = reader.readLine();
                  if(msg.contains(name)){
                      continue;
                  }
                  
                  JPanel panel =formatLabel(msg);
                  JPanel left = new JPanel(new BorderLayout());
                  left.setBackground(Color.WHITE);
                  left.add(panel,BorderLayout.LINE_START);
                  vartical.add(left);
                  
                  a1.add(vartical,BorderLayout.PAGE_START);
                   f.repaint();
                   f.invalidate();
                   f.validate();
              }
        }catch(Exception e){
            e.printStackTrace();
        }
     }
    public static void main(String[] args){
        //new User();
         User4 four= new User4();
        Thread t1= new Thread(four);
        t1.start();
        
    }
}

