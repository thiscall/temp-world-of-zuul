package cn.edu.whut.sept.zuul;

import java.util.List;

/**
 * items命令的处理器，打印当前房间和玩家随身携带的物件及各自总重量.
 *
 * @author  thiscall
 * @version 1.0
 */
public class ItemsCommand implements CommandHandler
{
    /**
     * 执行items命令.
     *
     * @param command 待执行的命令
     * @param game    命令所作用的游戏对象
     * @return 始终返回false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        Room room = game.getCurrentRoom();
        Player player = game.getPlayer();

        System.out.println("Items in the room:");
        printItems(room.getItems());
        System.out.println("Total weight: " + room.getTotalWeight());
        System.out.println();

        System.out.println("Items carried by " + player.getName() + ":");
        printItems(player.getItems());
        System.out.println("Total weight: " + player.getTotalWeight() + " (max: " + player.getMaxWeight() + ")");
        return false;
    }

    /**
     * 打印物件列表.
     *
     * @param items 待打印的物件列表
     */
    private void printItems(List<Item> items)
    {
        if (items.isEmpty()) {
            System.out.println("  nothing");
            return;
        }
        for (Item item : items) {
            System.out.println("  " + item);
        }
    }
}
