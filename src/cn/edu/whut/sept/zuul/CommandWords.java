package cn.edu.whut.sept.zuul;

/**
 * 保存游戏支持的所有命令词，并提供命令词的校验与输出功能.
 * <p>新增游戏命令时，只需在命令词数组 validCommands 中登记命令词。</p>
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class CommandWords
{
    /** 游戏支持的全部合法命令词. */
    private static final String[] validCommands = {
            "go", "quit", "help"
    };

    /**
     * 创建一个命令词集合.
     * 当前实现无初始化内容。
     */
    public CommandWords()
    {
        // 目前无需初始化任何数据
    }

    /**
     * 判断给定的单词是否为合法的命令词.
     *
     * @param aString 待校验的单词，可为null
     * @return 是合法命令词时返回true，否则返回false
     */
    public boolean isCommand(String aString)
    {
        // 顺序遍历命令词表逐一比较
        for(int i = 0; i < validCommands.length; i++) {
            if(validCommands[i].equals(aString))
                return true;
        }
        return false;
    }

    /**
     * 将所有合法命令词打印到标准输出，供help命令显示.
     */
    public void showAll()
    {
        for(String command: validCommands) {
            System.out.print(command + "  ");
        }
        System.out.println();
    }
}
