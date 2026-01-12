package com.yirannianhua.ui;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class GameFrame extends JFrame implements KeyListener {
    int[][] data = new int[4][4]; // 用来管理数据, 加载图片的时候根据二维数组的数据进行加载
    String imgRootPath = "images";
    String categoryPath = "animal"; // 类别
    String indexPath = "animal"; // 类别下的具体哪一个图片
    int index = 1; // 图片索引号

    String imgPath = imgRootPath + "/" + categoryPath + "/" + indexPath + index + "/";


    // 用于保存当前空白格子的位置, 初始化为 0
    int blackX = 0;
    int blackY = 0;

    // 保存当前操作步骤数
    int step = 0;

    // 正确坐标
    int[][] win = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,0}
    };

    public GameFrame(){
        // 初始化窗口
        initFrame();

        // 初始化菜单
        initMenu();

        // 初始化数据
        initData();

        // 初始化图片
        initImage(imgPath);

        this.addKeyListener(this);
        // 显示界面
        this.setVisible(true);
    }

    public void initMenu(){
        // 创建一个菜单对象
        JMenuBar menuBar = new JMenuBar();
        // 设置菜单的宽高
        menuBar.setSize(514, 20);
        // 创建一个选项
        JMenu functionMenu = new JMenu("功能");
        JMenu contactMenu = new JMenu("联系我们");

        // 创建子选项
        JMenuItem replayGameItem = new JMenuItem("重新游戏");
        JMenu changeImageMenu = new JMenu("更换图片");
        JMenuItem reLoginItem = new JMenuItem("重新登录");
        JMenuItem exitItem = new JMenuItem("退出");
        JMenuItem accountItem = new JMenuItem("公众号");

        // 为更换图片添加子选项
        JMenuItem animals = new JMenuItem("动物");
        JMenuItem sports = new JMenuItem("运动");
        JMenuItem girls = new JMenuItem("美女");



        // 添加子选项
        functionMenu.add(replayGameItem);
        functionMenu.add(changeImageMenu);
        functionMenu.add(reLoginItem);
        functionMenu.add(exitItem);
        functionMenu.add(accountItem);

        // 为更换图片添加子项目
        changeImageMenu.add(animals);
        changeImageMenu.add(sports);
        changeImageMenu.add(girls);

        // 给每个子选项绑定事件
        replayGameItem.addActionListener(e-> {
            // 重玩游戏逻辑
            System.out.println("重新游戏");
            // 计数器清零
            step = 0;
            // 重新执行初始化操作
            initData();
            initImage(imgPath);
        });

        reLoginItem.addActionListener(e -> {
            // 重新登录逻辑
            System.out.println("重新登录");
            this.setVisible(false); // 重新加载登录窗口
            new LoginFrame();
        });
        exitItem.addActionListener(e ->{
            // 退出逻辑
            System.out.println("关闭游戏");
            System.exit(0);
        });
        accountItem.addActionListener(e->{
            // 显示公众号逻辑
            System.out.println("显示公众号");

        });


        animals.addActionListener(e -> {
            System.out.println("更换图片类型为动物");
            categoryPath = "animal";
            step = 0;
            // 随机挑选里面的一幅图片
            index = new Random().nextInt(15) + 1;
            imgPath = imgRootPath + "/" + categoryPath + "/" + categoryPath + index + "/";
            initData();
            initImage(imgPath);
        });

        sports.addActionListener(e->{
            System.out.println("更换图片类型为运动");
            categoryPath = "sport";
            step = 0;
            // 随机挑选里面的一幅图片
            index = new Random().nextInt(15) + 1;
            imgPath = imgRootPath + "/" + categoryPath + "/" + categoryPath + index + "/";
            initData();
            initImage(imgPath);
        });
        girls.addActionListener(e->{
            System.out.println("更换图片类型为美女");
            categoryPath = "girl";
            step = 0;
            // 随机挑选里面的一幅图片
            index = new Random().nextInt(15) + 1;
            imgPath = imgRootPath + "/" + categoryPath + "/" + categoryPath + index + "/";
            initData();
            initImage(imgPath);
        });

        // 菜单添加主选项
        menuBar.add(functionMenu);
        menuBar.add(contactMenu);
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
            if(tempArr[i] == 0){
                blackX = i / 4;
                blackY = i % 4;
            }
            data[i / 4][i % 4] = tempArr[i];
        }
    }



    public void initImage(String imgPath){
        System.out.println("加载图片");
        // 首先清空原本的图片
        this.getContentPane().removeAll();

        // 之后判断是否胜利
        if(isVictory()){
            // 显示胜利
            JLabel victoryImage = new JLabel(new ImageIcon("images/win.png"));
            victoryImage.setBounds(203, 283, 197, 73);
            this.getContentPane().add(victoryImage);
        }

        // 显示步数
        JLabel stepNum = new JLabel("步数: " + step);
        stepNum.setBounds(50, 30, 100, 20);
        this.getContentPane().add(stepNum);



        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int num = data[i][j];
                System.out.println("加载图片: " + "[" + i + ", " + j + "]");
                // 创建一个 label 对象
                JLabel jLabel = new JLabel(new ImageIcon(imgPath +
                        num + ".jpg"));
                // 指定图片位置
                jLabel.setBounds(105 * j + 83, 105 * i + 134, 105, 105);
                jLabel.setBorder(new BevelBorder(BevelBorder.RAISED));
                // 将 label 添加到管理容器中
                this.getContentPane().add(jLabel);
            }
        }
        // 加载背景图片
        JLabel background = new JLabel(new ImageIcon("images/background.png"));
        background.setBounds(40, 40, 508, 560);
        this.getContentPane().add(background);

        // 刷新界面
        this.getContentPane().repaint();
    }


    @Override
    public void keyTyped(KeyEvent e) {

    }

    /**
     * 键盘按下不松开的时候调用这个方法, 临时显示正确答案
     * @param e the event to be processed
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int pressCode = e.getKeyCode();
        System.out.println("按下了" + (char)pressCode + "键!");
        switch(pressCode){
            case 65 -> {
                // 把界面中所有的图片都删除
                this.getContentPane().removeAll();
                // 加载第一张完整图片
                String imgPath = imgRootPath + "/" + categoryPath + "/" + categoryPath + index + "/";
                JLabel add = new JLabel(new ImageIcon(imgPath + "all.jpg"));
                add.setBounds(40, 40, 508, 560);
                this.getContentPane().add(add);

                // 加载背景图片
                JLabel background = new JLabel(new ImageIcon("images/background.png"));
                background.setBounds(40, 40, 508, 560);
                this.getContentPane().add(background);

                // 刷新界面
                this.getContentPane().repaint();

            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // 左: 37, 上: 38, 右: 39, 下: 40
        int code = e.getKeyCode();
        System.out.println("按下了" + (char)code + "键!");
        switch (code){
            case 37 -> {
                System.out.println("向左移动");
                if(blackY == 3){
                    return; // 防止越界
                }
                data[blackX][blackY] = data[blackX][blackY + 1];
                data[blackX][blackY + 1] = 0;
                blackY++;
                // 每移动一次, 就让计数器++
                step++;
                // 之后重新加载图片
                initImage(imgPath);
            }
            case 38 -> {
                System.out.println("向上移动");
                if(blackX == 3){
                    return; // 防止越界
                }
                data[blackX][blackY] = data[blackX + 1][blackY];
                data[blackX + 1][blackY] = 0;
                blackX++;
                // 每移动一次, 就让计数器++
                step++;
                // 之后重新加载图片
                initImage(imgPath);
            }
            case 39 -> {
                System.out.println("向右移动");
                if(blackY == 0){
                    return; // 防止越界
                }
                data[blackX][blackY] = data[blackX][blackY - 1];
                data[blackX][blackY - 1] = 0;
                blackY--;
                // 每移动一次, 就让计数器++
                step++;
                // 之后重新加载图片
                initImage(imgPath);
            }
            case 40 ->{
                System.out.println("向下移动");
                if(blackX == 0){
                    return; // 防止越界
                }
                data[blackX][blackY] = data[blackX - 1][blackY];
                data[blackX - 1][blackY] = 0;
                blackX--;
                // 每移动一次, 就让计数器++
                step++;
                // 之后重新加载图片
                initImage(imgPath);
            }
            case 65 -> {
                initImage(imgPath);
            }
            case 87 -> {
                data = new int[][]{
                        {1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12},
                        {13, 14, 15, 0}
                };
                initImage(imgPath);
            }
            default -> {
                System.out.println("无效输入");
            }
        }
    }

    public boolean isVictory(){
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                if(data[i][j] != win[i][j]){
                    return false;
                }
            }
        }
        return true;
    }
}