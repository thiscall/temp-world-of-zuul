package cn.edu.whut.sept.zuul;

/**
 * 表示用户输入的一条游戏命令.
 * <p>命令由命令词（第一个单词）和可选的第二单词（参数）构成，
 * 由 {@link Parser} 解析用户输入后创建。</p>
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Command
{
    /** 命令词；为null时表示该命令无法被识别. */
    private String commandWord;

    /** 命令的第二个单词（参数）；没有参数时为null. */
    private String secondWord;

    /**
     * 创建一个命令对象.
     *
     * @param firstWord  命令词，无法识别时为null
     * @param secondWord 命令的第二个单词，可为null
     */
    public Command(String firstWord, String secondWord)
    {
        commandWord = firstWord;
        this.secondWord = secondWord;
    }

    /**
     * 获取命令词.
     *
     * @return 命令词，无法识别时返回null
     */
    public String getCommandWord()
    {
        return commandWord;
    }

    /**
     * 获取命令的第二个单词.
     *
     * @return 第二个单词，若未提供则返回null
     */
    public String getSecondWord()
    {
        return secondWord;
    }

    /**
     * 判断该命令是否为无法识别的命令.
     *
     * @return 命令词为null时返回true，否则返回false
     */
    public boolean isUnknown()
    {
        return (commandWord == null);
    }

    /**
     * 判断该命令是否带有第二个单词.
     *
     * @return 存在第二个单词时返回true，否则返回false
     */
    public boolean hasSecondWord()
    {
        return (secondWord != null);
    }
}
