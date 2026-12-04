package cn.edu.whut.sept.zuul;

/**
 * 程序的启动类，负责创建游戏对象并启动游戏主循环.
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Main {

    /**
     * 程序入口.
     *
     * @param args 命令行参数（未使用）
     */
    public static void main(String[] args) {
        Game game = new Game();  // 创建游戏并初始化房间与解析器
        game.play();             // 进入游戏主循环
    }
}
