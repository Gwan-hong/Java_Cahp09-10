package Chap14;

import javax.swing.*;
import java.awt.*;

class FirstFrame3 extends JFrame  {
    public FirstFrame3(){
        Container ct = getContentPane();
        JButton jb = new JButton("테스트버튼");
        ct.add(jb);
        setTitle("세 번째 CUI 프로그램");
        setSize(400,300);
        setVisible(true);
    }
}
public class FrameTest02{
    public static void main(String[] args) {

        new FirstFrame3();
    }
}