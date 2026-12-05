package cn.edu.whut.sept.zuul;

/**
 * eat命令的处理器，让玩家吃掉魔法饼干以提高负重上限.
 *
 * @author  thiscall
 * @version 1.0
 */
public class EatCommand implements CommandHandler
{
    /**
     * 执行eat命令.
     *
     * @param command 待执行的命令，第二个单词必须为cookie
     * @param game    命令所作用的游戏对象
     * @return 始终返回false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        if (!command.hasSecondWord()) {
            System.out.println("Eat what?");
            return false;
        }
        if (!command.getSecondWord().equals("cookie")) {
            System.out.println("You cannot eat that.");
            return false;
        }

        Item item = game.getPlayer().removeItem("cookie");
        if (item == null) {
            item = game.getCurrentRoom().removeItem("cookie");
        }
        if (!(item instanceof MagicCookie)) {
            System.out.println("There is no magic cookie here.");
            return false;
        }

        MagicCookie cookie = (MagicCookie) item;
        game.getPlayer().increaseMaxWeight(cookie.getExtraWeight());
        System.out.println("You eat the magic cookie. Your carrying capacity increases by "
                + cookie.getExtraWeight() + ".");
        return false;
    }
}
