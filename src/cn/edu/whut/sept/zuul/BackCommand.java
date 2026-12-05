package cn.edu.whut.sept.zuul;

/**
 * back命令的处理器，把玩家逐层带回之前走过的房间.
 *
 * @author  thiscall
 * @version 1.0
 */
public class BackCommand implements CommandHandler
{
    /**
     * 执行back命令.
     *
     * @param command 待执行的命令
     * @param game    命令所作用的游戏对象
     * @return 始终返回false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        if (command.hasSecondWord()) {
            System.out.println("Back what?");
            return false;
        }
        if (!game.goBack()) {
            System.out.println("You are already at the beginning.");
        }
        return false;
    }
}
