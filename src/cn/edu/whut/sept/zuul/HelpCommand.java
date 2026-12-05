package cn.edu.whut.sept.zuul;

/**
 * help命令的处理器，打印游戏帮助信息.
 *
 * @author  thiscall
 * @version 1.0
 */
public class HelpCommand implements CommandHandler
{
    /**
     * 打印帮助信息及所有合法命令词.
     *
     * @param command 待执行的命令
     * @param game    命令所作用的游戏对象
     * @return 始终返回false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        game.showCommands();
        return false;
    }
}
