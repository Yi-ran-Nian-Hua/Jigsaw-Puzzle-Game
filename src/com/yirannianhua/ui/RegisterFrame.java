package com.yirannianhua.ui;

import javax.swing.*;

public class RegisterFrame extends JFrame {
    public RegisterFrame(){
        this.setSize(488, 500);
        this.setTitle("拼图 注册");
        this.setAlwaysOnTop(true);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setVisible(true);

        getContentPane(); // 后面往里面填写其他组件的时候需要
    }
}
