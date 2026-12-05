# World-of-Zuul 实训报告

## 一、代码结构

整体分成“主类 + 命令 + 房间 + 玩家”几块，类图如下：

```mermaid
classDiagram
    class Main
    class Game {
        -Parser parser
        -CommandWords commands
        -Player player
        -Deque history
        +play()
        +goToRoom(Room)
        +goBack() boolean
    }
    class Parser {
        +getCommand() Command
        +showCommands()
    }
    class Command {
        -String commandWord
        -String secondWord
        +isUnknown() boolean
        +hasSecondWord() boolean
    }
    class CommandWords {
        -Map handlers
        +register(String, CommandHandler)
        +isCommand(String) boolean
        +getHandler(String) CommandHandler
    }
    class CommandHandler {
        <<interface>>
        +execute(Command, Game) boolean
    }
    class GoCommand
    class BackCommand
    class LookCommand
    class HelpCommand
    class QuitCommand
    class TakeCommand
    class DropCommand
    class ItemsCommand
    class EatCommand
    class Player {
        -String name
        -Room currentRoom
        -List items
        -int maxWeight
    }
    class Room {
        -String description
        -HashMap exits
        -List items
    }
    class TransportRoom
    class Item {
        -String name
        -String description
        -int weight
    }
    class MagicCookie

    Main ..> Game : 创建
    Game *-- Parser
    Game *-- CommandWords
    Game *-- Player
    Game --> Room : 当前房间/历史
    Parser --> CommandWords
    Parser ..> Command : 创建
    CommandWords o-- CommandHandler
    Game ..> CommandHandler : 调用
    CommandHandler <|.. GoCommand
    CommandHandler <|.. BackCommand
    CommandHandler <|.. LookCommand
    CommandHandler <|.. HelpCommand
    CommandHandler <|.. QuitCommand
    CommandHandler <|.. TakeCommand
    CommandHandler <|.. DropCommand
    CommandHandler <|.. ItemsCommand
    CommandHandler <|.. EatCommand
    Room o-- Room : 出口
    Room o-- Item
    Player o-- Item
    TransportRoom --|> Room
    MagicCookie --|> Item
```

- Main：程序入口，创建 Game 后调用 play()。
- Game：游戏中枢，建房间、建命令表、建玩家，跑主循环，把命令交给对应的处理器。
- Parser / Command：Parser 读一行输入，切成两个单词，包装成 Command。
- CommandWords / CommandHandler：命令词到处理器的映射，新增命令只要实现接口再注册一下。
- Room / TransportRoom：房间保存描述、出口和物品；TransportRoom 继承 Room，进去会被随机传走。
- Player / Item / MagicCookie：Player 管姓名、当前房间、背包和负重上限；Item 是物品；MagicCookie 是能加负重的特殊物品。

## 二、改进的功能

1. 命令分派去掉 if。原来 processCommand() 里一堆 if，现在每个命令一个 CommandHandler（go、back、take、drop……），CommandWords 查表，Game 只管调用。加命令时写个新类、注册一行就行。
2. 房间里能放东西。Room 里用 List 存物品，物品有名字、描述和重量，look 和房间描述都会列出来。
3. 新增 Player 类。玩家有名字、当前房间、随身物品和负重上限，随身物品总重不能超过上限。
4. take / drop / items 命令。take 捡房间里的东西，超重会提示；drop 能丢单个也能 drop all 全丢；items 打印房间和背包里的物品及各自总重。
5. 魔法饼干。初始化时随机在某个房间放一个 cookie，eat cookie 可以永久提高负重上限。
6. back 命令。用栈记录走过的房间，back 能一层层退回起点。
7. 传送房间。新增 TransportRoom，玩家一进去就被随机丢到别的房间。

## 三、单元测试

用 JUnit 5，测试代码在 `src/test/java/cn/edu/whut/sept/zuul/` 下（和主源码同包），一共 46 个用例：

- Item、Room、Player、Command、CommandWords、TransportRoom 的基础行为；
- Game 的初始房间、房间连接、back 回退、传送；
- go、back、take、drop、items、eat、look、help、quit 各命令的正常和异常分支。

用 JUnit 控制台实际跑过，46 个用例全部通过。IDE 里把 `src/test/java` 标成测试目录，用 JUnit 5 跑就行。
