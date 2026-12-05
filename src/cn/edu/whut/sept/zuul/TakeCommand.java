package cn.edu.whut.sept.zuul;

/**
 * take命令的处理器，把当前房间中的指定物件放入玩家随身物品中.
 *
 * @author  thiscall
 * @version 1.0
 */
public class TakeCommand implements CommandHandler
{
    /**
     * 执行take命令.
     *
     * @param command 待执行的命令，第二个单词为物件名称
     * @param game    命令所作用的游戏对象
     * @return 始终返回false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        if (!command.hasSecondWord()) {
            System.out.println("Take what?");
            return false;
        }
        String name = command.getSecondWord();
        Item item = game.getCurrentRoom().getItem(name);
        if (item == null) {
            System.out.println("There is no " + name + " here.");
            return false;
        }
        if (!game.getPlayer().canCarry(item)) {
            System.out.println("You cannot carry that much weight.");
            return false;
        }
        game.getCurrentRoom().removeItem(name);
        game.getPlayer().addItem(item);
        System.out.println("You take the " + name + ".");
        return false;
    }
}
