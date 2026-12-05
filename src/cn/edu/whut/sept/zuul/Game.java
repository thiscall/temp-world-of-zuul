/**
 * 该类是“World-of-Zuul”应用程序的主类。
 * 《World of Zuul》是一款简单的文本冒险游戏。用户可以在一些房间组成的迷宫中探险。
 * 你们可以通过扩展该游戏的功能使它更有趣!.
 *
 * 如果想开始执行这个游戏，用户需要创建Game类的一个实例并调用“play”方法。
 *
 * Game类的实例将创建并初始化所有其他类:它创建所有房间，并将它们连接成迷宫；它创建解析器
 * 接收用户输入，并将用户输入转换成命令后开始运行游戏。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */
package cn.edu.whut.sept.zuul;

public class Game
{
    /** 命令解析器，负责把用户输入转换为命令对象. */
    private Parser parser;

    /** 命令词集合，保存命令词与命令处理器的对应关系. */
    private CommandWords commands;

    /** 玩家当前所在的房间. */
    private Room currentRoom;

    /**
     * 创建游戏并初始化内部数据和解析器.
     */
    public Game()
    {
        createRooms();
        commands = createCommands();
        parser = new Parser(commands);
    }

    /**
     * 创建命令词集合并为每个命令词注册命令处理器.
     *
     * @return 注册完成的命令词集合
     */
    private CommandWords createCommands()
    {
        CommandWords commandWords = new CommandWords();
        commandWords.register("go", new GoCommand());
        commandWords.register("quit", new QuitCommand());
        commandWords.register("help", new HelpCommand());
        return commandWords;
    }

    /**
     * 创建所有房间对象并连接其出口用以构建迷宫.
     */
    private void createRooms()
    {
        Room outside, theater, pub, lab, office;

        // create the rooms
        outside = new Room("outside the main entrance of the university");
        theater = new Room("in a lecture theater");
        pub = new Room("in the campus pub");
        lab = new Room("in a computing lab");
        office = new Room("in the computing admin office");

        // initialise room exits
        // 建立各房间之间的出口连接
        outside.setExit("east", theater);
        outside.setExit("south", lab);
        outside.setExit("west", pub);

        theater.setExit("west", outside);

        pub.setExit("east", outside);

        lab.setExit("north", outside);
        lab.setExit("east", office);

        office.setExit("west", lab);

        currentRoom = outside;  // start game outside
    }

    /**
     *  游戏主控循环，直到用户输入退出命令后结束整个程序.
     */
    public void play()
    {
        printWelcome();

        // Enter the main command loop.  Here we repeatedly read commands and
        // execute them until the game is over.

        // 主命令循环：读取命令并执行，直到收到退出指令
        boolean finished = false;
        while (! finished) {
            Command command = parser.getCommand();
            finished = processCommand(command);
        }
        System.out.println("Thank you for playing.  Good bye.");
    }

    /**
     * 向用户输出欢迎信息.
     */
    private void printWelcome()
    {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("World of Zuul is a new, incredibly boring adventure game.");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        // 输出当前房间的描述与出口
        System.out.println(currentRoom.getLongDescription());
    }

    /**
     * 执行用户输入的游戏指令.
     * @param command 待处理的游戏指令，由解析器从用户输入内容生成.
     * @return 如果执行的是游戏结束指令，则返回true，否则返回false.
     */
    private boolean processCommand(Command command)
    {
        if (command.isUnknown()) {
            System.out.println("I don't know what you mean...");
            return false;
        }
        return commands.getHandler(command.getCommandWord()).execute(command, this);
    }

    /**
     * 获取玩家当前所在的房间.
     *
     * @return 玩家当前所在的房间
     */
    Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 设置玩家当前所在的房间.
     *
     * @param room 玩家要进入的房间
     */
    void setCurrentRoom(Room room)
    {
        currentRoom = room;
    }

    /**
     * 打印所有合法命令词.
     */
    void showCommands()
    {
        parser.showCommands();
    }
}
