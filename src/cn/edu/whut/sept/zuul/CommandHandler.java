package cn.edu.whut.sept.zuul;

/**
 * 命令处理器接口.
 * <p>每种命令对应一个命令处理器，由 {@link Game} 按命令词分派执行；
 * 新增命令时只需实现该接口并在 {@link CommandWords} 中注册。</p>
 *
 * @author  thiscall
 * @version 1.0
 */
public interface CommandHandler
{
    /**
     * 执行一条游戏命令.
     *
     * @param command 待执行的命令
     * @param game    命令所作用的游戏对象
     * @return 命令执行后若游戏结束则返回true，否则返回false
     */
    boolean execute(Command command, Game game);
}
