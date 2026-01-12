package com.yirannianhua.ui;

import com.yirannianhua.User;

import javax.swing.*;
import java.awt.event.MouseListener;
import java.util.ArrayList;

/**
 * &#064;class  LoginFrame: 登录界面相关逻辑
 */
public class LoginFrame extends JFrame {
    static ArrayList<User> allUsers = new ArrayList<>();
    static{
        allUsers.add(new User("zhangsan", "123"));
        allUsers.add(new User("lisi", "1234"));
    }

    JButton register = new JButton(); // 注册按钮
    JButton login = new JButton(); // 登录按钮
    JTextField userName = new JTextField(); // 用户名
    JPasswordField password = new JPasswordField(); // 密码

    JTextField code = new JTextField(); // 验证码

    /**
     * @function: 构造方法
     */
    public LoginFrame(){
        // 初始化界面
        initFrame();

        this.setVisible(true);
    }

    public void initFrame(){
        this.setSize(488, 430);
        this.setTitle("拼图, 登录");
        this.setAlwaysOnTop(true); // 设置界面置顶
        this.setLocationRelativeTo(null); // 设置界面显示在画面中央
        this.setDefaultCloseOperation(EXIT_ON_CLOSE); // 设置关闭模式


        // 初始化界面


        // 2. 加载用户名
        JLabel userNameImg = new JLabel(new ImageIcon("images/login/用户名.png"));
        userNameImg.setBounds(116, 135, 51, 19);
        this.getContentPane().add(userNameImg);
        // 添加用户名输入文本框
        userName.setBounds(195, 134, 200, 30);
        this.getContentPane().add(userName);

        // 3. 加载密码
        JLabel passwordImg = new JLabel(new ImageIcon("images/login/密码.png"));
        passwordImg.setBounds(130, 195, 35, 18);
        this.getContentPane().add(passwordImg);
        // 添加用户名输入文本框
        password.setBounds(195, 195, 200, 30);
        this.getContentPane().add(password);

        // 4. 登录按钮
        login.setBounds(123, 310, 128, 47);
        login.setIcon(new ImageIcon("images/login/登录按钮.png"));
        login.setBorderPainted(false);
        login.setContentAreaFilled(false);
        // 绑定鼠标点击事件
        login.addActionListener(e -> {
            System.out.println("鼠标被点击了登录按钮");
            String userNameInput = userName.getText();
            String passwordInput = password.getText();
            User userInfo = new User(userNameInput, passwordInput);
            System.out.println("用户名：" + userNameInput + ", 密码：" + passwordInput);
            if(userNameInput.length() == 0 || passwordInput.length() == 0){
                System.out.println("用户名和密码不能为空！");
                showDialog("用户名和密码不能为空！");
            }else if(contains(userInfo)){
                System.out.println("登录成功！");
                showDialog("登录成功！");
                this.setVisible(false);
                new GameFrame(); // 进入游戏界面
            }else{
                System.out.println("用户名或密码错误");
                showDialog("用户名或密码错误");
            }
        });
        this.getContentPane().add(login);


        // 5. 注册按钮
        register.setBounds(256, 310, 128, 47);
        register.setIcon(new ImageIcon("images/login/注册按钮.png"));
        register.setBorderPainted(false);
        register.setContentAreaFilled(false);
        register.addActionListener(e -> {
            System.out.println("鼠标被点击了注册按钮");
            //allUsers.add(new User(userName.getText(), password.getText()));



        });
        this.getContentPane().add(register);

        // 1. 加载背景图片
        JLabel loginBackground = new JLabel(new ImageIcon("images/login/background.png"));
        loginBackground.setBounds(0, 0, 470, 390);
        this.getContentPane().add(loginBackground);
    }

    public void showDialog(String contents){
        // 创建一个对话框
        JDialog dialog = new JDialog();
        // 设置大小
        dialog.setSize(200, 150);
        // 让弹窗置顶
        dialog.setAlwaysOnTop(true);
        // 让弹窗居中
        dialog.setLocationRelativeTo(null);
        // 弹窗不关闭，就永远无法操作后面的东西
        dialog.setModal(true);

        JLabel warningContent = new JLabel(contents);
        warningContent.setBounds(0, 0, 200, 150);
        dialog.getContentPane().add(warningContent);

        dialog.setVisible(true);
    }


    public boolean contains(User user){
        for (int i = 0; i < allUsers.size(); i++) {
            if(user.name.equals(allUsers.get(i).name) && user.password.equals(allUsers.get(i).password)){
                return true;
            }
        }
        return false;
    }
}
