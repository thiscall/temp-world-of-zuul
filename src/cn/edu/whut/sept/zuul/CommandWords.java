package cn.edu.whut.sept.zuul;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 保存游戏支持的所有命令词及其命令处理器.
 * <p>新增游戏命令时，只需实现 {@link CommandHandler} 并在此注册命令词。</p>
 *
 * @author  thiscall
 * @version 1.0
 */
public class CommandWords
{
    /** 命令词到命令处理器的映射，保持命令词的注册顺序. */
    private Map<String, CommandHandler> handlers = new LinkedHashMap<>();

    /**
     * 注册一个命令词及其命令处理器.
     *
     * @param word    命令词
     * @param handler 命令词对应的命令处理器
     */
    public void register(String word, CommandHandler handler)
    {
        handlers.put(word, handler);
    }

    /**
     * 判断给定的单词是否为合法的命令词.
     *
     * @param aString 待校验的单词，可为null
     * @return 是合法命令词时返回true，否则返回false
     */
    public boolean isCommand(String aString)
    {
        return handlers.containsKey(aString);
    }

    /**
     * 获取命令词对应的命令处理器.
     *
     * @param word 命令词
     * @return 对应的命令处理器；命令词不合法时返回null
     */
    public CommandHandler getHandler(String word)
    {
        return handlers.get(word);
    }

    /**
     * 将所有合法命令词打印到标准输出，供help命令显示.
     */
    public void showAll()
    {
        for (String word : handlers.keySet()) {
            System.out.print(word + "  ");
        }
        System.out.println();
    }
}
