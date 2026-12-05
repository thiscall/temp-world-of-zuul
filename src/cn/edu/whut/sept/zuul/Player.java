package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * 表示游戏玩家，保存玩家的姓名、当前所在房间和随身携带的物件.
 * <p>玩家随身物件的总重量不能超过负重上限，负重上限可通过吃掉魔法饼干提高。</p>
 *
 * @author  thiscall
 * @version 1.0
 */
public class Player
{
    /** 玩家姓名. */
    private String name;

    /** 玩家当前所在的房间. */
    private Room currentRoom;

    /** 玩家随身携带的物件. */
    private List<Item> items = new ArrayList<>();

    /** 玩家可携带物件的重量上限. */
    private int maxWeight;

    /**
     * 创建一个玩家.
     *
     * @param name        玩家姓名
     * @param currentRoom 玩家初始所在的房间
     * @param maxWeight   玩家可携带物件的重量上限
     */
    public Player(String name, Room currentRoom, int maxWeight)
    {
        this.name = name;
        this.currentRoom = currentRoom;
        this.maxWeight = maxWeight;
    }

    /**
     * 获取玩家姓名.
     *
     * @return 玩家姓名
     */
    public String getName()
    {
        return name;
    }

    /**
     * 获取玩家当前所在的房间.
     *
     * @return 玩家当前所在的房间
     */
    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 设置玩家当前所在的房间.
     *
     * @param room 玩家要进入的房间
     */
    public void setCurrentRoom(Room room)
    {
        currentRoom = room;
    }

    /**
     * 获取玩家可携带物件的重量上限.
     *
     * @return 重量上限
     */
    public int getMaxWeight()
    {
        return maxWeight;
    }

    /**
     * 增加玩家可携带物件的重量上限.
     *
     * @param amount 增加量
     */
    public void increaseMaxWeight(int amount)
    {
        maxWeight += amount;
    }

    /**
     * 获取玩家随身携带的所有物件.
     *
     * @return 只读的物件列表
     */
    public List<Item> getItems()
    {
        return Collections.unmodifiableList(items);
    }

    /**
     * 判断玩家能否再携带指定物件.
     *
     * @param item 待携带的物件
     * @return 携带后总重量不超过上限时返回true，否则返回false
     */
    public boolean canCarry(Item item)
    {
        return getTotalWeight() + item.getWeight() <= maxWeight;
    }

    /**
     * 把物件放入玩家随身物品中.
     *
     * @param item 待携带的物件
     */
    public void addItem(Item item)
    {
        items.add(item);
    }

    /**
     * 按名称移除玩家随身携带的物件.
     *
     * @param name 物件名称
     * @return 被移除的物件；未携带该物件时返回null
     */
    public Item removeItem(String name)
    {
        Iterator<Item> iterator = items.iterator();
        while (iterator.hasNext()) {
            Item item = iterator.next();
            if (item.getName().equals(name)) {
                iterator.remove();
                return item;
            }
        }
        return null;
    }

    /**
     * 移除玩家随身携带的全部物件.
     *
     * @return 被移除的物件列表
     */
    public List<Item> removeAllItems()
    {
        List<Item> removed = new ArrayList<>(items);
        items.clear();
        return removed;
    }

    /**
     * 计算玩家随身携带物件的总重量.
     *
     * @return 总重量
     */
    public int getTotalWeight()
    {
        int total = 0;
        for (Item item : items) {
            total += item.getWeight();
        }
        return total;
    }
}
