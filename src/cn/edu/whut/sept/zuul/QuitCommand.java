package cn.edu.whut.sept.zuul;

/**
 * quit命令的处理器，处理玩家退出游戏.
 *
 * @author  thiscall
 * @version 1.0
 */
public class QuitCommand implements CommandHandler
{
    /**
     * 执行quit命令.
     *
     * @param command 待执行的命令，不允许带第二个单词
     * @param game    命令所作用的游戏对象
     * @return 命令合法时返回true以结束游戏，带参数时返回false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        if (command.hasSecondWord()) {
            System.out.println("Quit what?");
            return false;
        }
        return true;
    }
}
