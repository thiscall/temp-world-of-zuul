package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 表示具有传输功能的房间，玩家进入后会被随机传送到另一个房间.
 *
 * @author  thiscall
 * @version 1.0
 */
public class TransportRoom extends Room
{
    /** 可被随机传送到的房间. */
    private List<Room> destinations = new ArrayList<>();

    /**
     * 创建一个传送房间.
     *
     * @param description 房间的描述文字
     */
    public TransportRoom(String description)
    {
        super(description);
    }

    /**
     * 添加一个可被随机传送到的房间.
     *
     * @param room 目的房间
     */
    public void addDestination(Room room)
    {
        destinations.add(room);
    }

    /**
     * 随机选择一个目的房间.
     *
     * @param random 随机数生成器
     * @return 随机选中的房间；未设置目的房间时返回当前房间
     */
    public Room getRandomDestination(Random random)
    {
        if (destinations.isEmpty()) {
            return this;
        }
        return destinations.get(random.nextInt(destinations.size()));
    }
}
