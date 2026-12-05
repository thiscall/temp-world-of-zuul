package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 解析器：从标准输入读取用户输入，并将其转换为 {@link Command} 对象.
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Parser
{
    /** 合法命令词集合. */
    private CommandWords commands;

    /** 标准输入读取器. */
    private Scanner reader;

    /**
     * 创建一个解析器，初始化输入读取器.
     *
     * @param commands 合法命令词集合，由游戏创建并注册命令处理器
     */
    public Parser(CommandWords commands)
    {
        this.commands = commands;
        reader = new Scanner(System.in);
    }

    /**
     * 读取一行用户输入并生成对应的命令对象.
     * <p>输入中的第一个单词作为命令词，第二个单词作为参数；
     * 命令词不合法时返回无法识别的命令（命令词为null）。</p>
     *
     * @return 解析得到的命令对象
     */
    public Command getCommand()
    {
        String inputLine;
        String word1 = null;
        String word2 = null;

        System.out.print("> ");

        // 读取一整行输入
        inputLine = reader.nextLine();

        // 以空白字符切分输入行，最多取前两个单词
        Scanner tokenizer = new Scanner(inputLine);
        if(tokenizer.hasNext()) {
            word1 = tokenizer.next();
            if(tokenizer.hasNext()) {
                word2 = tokenizer.next();
            }
        }

        // 校验命令词，合法则生成命令，否则生成未知命令
        if(commands.isCommand(word1)) {
            return new Command(word1, word2);
        }
        else {
            return new Command(null, word2);
        }
    }

    /**
     * 打印所有合法命令词.
     */
    public void showCommands()
    {
        commands.showAll();
    }
}
