package com.yirannianhua.ui;

import javax.swing.*;

/**
 * &#064;class  LoginFrame: 登录界面相关逻辑
 */
public class LoginFrame extends JFrame {
    /**
     * @function: 构造方法
     */
    public LoginFrame(){
        this.setSize(488, 430);
        this.setTitle("拼图, 登录");
        this.setAlwaysOnTop(true); // 设置界面置顶
        this.setLocationRelativeTo(null); // 设置界面显示在画面中央
        this.setDefaultCloseOperation(EXIT_ON_CLOSE); // 设置关闭模式
        this.setVisible(true);
    }
}
