package cn.edu.whut.sept.zuul;

/**
 * go命令的处理器，把玩家移动到当前房间指定方向的相邻房间.
 *
 * @author  thiscall
 * @version 1.0
 */
public class GoCommand implements CommandHandler
{
    /**
     * 执行go命令.
     *
     * @param command 待执行的命令，第二个单词为移动方向
     * @param game    命令所作用的游戏对象
     * @return 始终返回false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        if (!command.hasSecondWord()) {
            System.out.println("Go where?");
            return false;
        }

        Room nextRoom = game.getCurrentRoom().getExit(command.getSecondWord());
        if (nextRoom == null) {
            System.out.println("There is no door!");
        }
        else {
            game.setCurrentRoom(nextRoom);
            System.out.println(nextRoom.getLongDescription());
        }
        return false;
    }
}
