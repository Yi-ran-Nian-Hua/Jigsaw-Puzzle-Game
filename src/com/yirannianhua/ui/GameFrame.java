package com.yirannianhua.ui;

import javax.swing.*;
import java.util.Random;

public class GameFrame extends JFrame {
    int[][] data = new int[4][4]; // 用来管理数据, 加载图片的时候根据二维数组的数据进行加载
    public GameFrame(){
        // 初始化窗口
        initFrame();

        // 初始化菜单
        initMenu();

        // 初始化数据
        initData();

        // 初始化图片
        initImage();

        // 显示界面
        this.setVisible(true);
    }

    public void initMenu(){
        // 创建一个菜单对象
        JMenuBar menuBar = new JMenuBar();
        // 设置菜单的宽高
        menuBar.setSize(514, 20);
        // 创建一个选项
        JMenu jMenu1 = new JMenu("功能");
        JMenu jMenu2 = new JMenu("联系我们");
        JMenu jMenu3 = new JMenu("充值入口");

        // 创建子选项
        JMenuItem jMenuItem1 = new JMenuItem("重新游戏");
        JMenuItem jMenuItem2 = new JMenuItem("选择难度");
        JMenuItem jMenuItem3 = new JMenuItem("退出");
        JMenuItem jMenuItem4 = new JMenuItem("一键通关");
        // 添加子选项
        jMenu1.add(jMenuItem1);
        jMenu1.add(jMenuItem2);
        jMenu1.add(jMenuItem3);
        jMenu1.add(jMenuItem4);

        // 菜单添加主选项
        menuBar.add(jMenu1);
        menuBar.add(jMenu2);
        menuBar.add(jMenu3);
        this.setJMenuBar(menuBar);
    }
    public void initFrame(){
        // 设置界面的宽高
        this.setSize(603, 680);
        // 设置界面的标题
        this.setTitle("拼图单机版, v1.0");
        // 设置界面居中
        this.setLocationRelativeTo(null);
        // 设置关闭模式
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        // 取消默认的居中放置, 只有取消了才会按照 xy 轴的形式添加组件
        this.setLayout(null);

    }

    public void initData(){
        int[] tempArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        Random r = new Random();
        for (int i = 0; i < tempArr.length; i++) {
            int randomIndex = r.nextInt(tempArr.length);
            // 交换元素
            int temp = tempArr[i];
            tempArr[i] = tempArr[randomIndex];
            tempArr[randomIndex] = temp;
        }

        // 将一维数组的值存储在二维数组中
        for (int i = 0; i < tempArr.length; i++) {
            data[i / 4][i % 4] = tempArr[i];
        }
    }



    public void initImage(){
        System.out.println("加载图片");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int num = data[i][j];
                System.out.println("加载图片: " + "[" + i + ", " + j + "]");
                // 创建一个 label 对象
                JLabel jLabel = new JLabel(new ImageIcon("images/animal/animal3/" +
                        num + ".jpg"));
                // 指定图片位置
                jLabel.setBounds(105 * j, 105 * i, 105, 105);
                // 将 label 添加到管理容器中
                this.getContentPane().add(jLabel);
            }
        }
    }

}
