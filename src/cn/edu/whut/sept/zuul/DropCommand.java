package cn.edu.whut.sept.zuul;

import java.util.List;

/**
 * drop命令的处理器，丢弃玩家随身携带的指定物件或全部物件.
 *
 * @author  thiscall
 * @version 1.0
 */
public class DropCommand implements CommandHandler
{
    /**
     * 执行drop命令.
     *
     * @param command 待执行的命令，第二个单词为物件名称或all
     * @param game    命令所作用的游戏对象
     * @return 始终返回false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        if (!command.hasSecondWord()) {
            System.out.println("Drop what?");
            return false;
        }
        String name = command.getSecondWord();
        if (name.equals("all")) {
            dropAll(game.getPlayer(), game.getCurrentRoom());
            return false;
        }
        Item item = game.getPlayer().removeItem(name);
        if (item == null) {
            System.out.println("You are not carrying " + name + ".");
            return false;
        }
        game.getCurrentRoom().addItem(item);
        System.out.println("You drop the " + name + ".");
        return false;
    }

    /**
     * 丢弃玩家携带的全部物件.
     *
     * @param player 丢弃物件的玩家
     * @param room   物件被放置的房间
     */
    private void dropAll(Player player, Room room)
    {
        List<Item> items = player.removeAllItems();
        for (Item item : items) {
            room.addItem(item);
        }
        if (items.isEmpty()) {
            System.out.println("You are not carrying anything.");
        }
        else {
            System.out.println("You drop all your items.");
        }
    }
}
