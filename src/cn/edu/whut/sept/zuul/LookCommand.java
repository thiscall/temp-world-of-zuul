package cn.edu.whut.sept.zuul;

/**
 * look命令的处理器，打印玩家当前所在房间的信息和房间内的物件.
 *
 * @author  thiscall
 * @version 1.0
 */
public class LookCommand implements CommandHandler
{
    /**
     * 执行look命令.
     *
     * @param command 待执行的命令
     * @param game    命令所作用的游戏对象
     * @return 始终返回false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        System.out.println(game.getCurrentRoom().getLongDescription());
        return false;
    }
}
