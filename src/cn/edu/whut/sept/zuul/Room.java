package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * 表示游戏中的一个房间.
 * <p>每个房间有文字描述，并通过方向名到相邻房间的映射保存其出口。</p>
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Room
{
    /** 房间的文字描述. */
    private String description;

    /** 出口映射：方向名 → 相邻房间. */
    private HashMap<String, Room> exits;

    /** 房间内的物件. */
    private List<Item> items = new ArrayList<>();

    /**
     * 创建一个房间.
     *
     * @param description 房间的描述文字
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
    }

    /**
     * 设置房间在指定方向上的出口.
     *
     * @param direction 出口方向名，如"east"
     * @param neighbor  该方向上的相邻房间
     */
    public void setExit(String direction, Room neighbor)
    {
        exits.put(direction, neighbor);
    }

    /**
     * 获取房间的简短描述.
     *
     * @return 房间描述文字
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * 获取房间的完整描述，包括房间描述、所有出口和房间内的物件.
     *
     * @return 形如"You are ... .\nExits: east west\nItems: none"的描述文本
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString() + "\n" + getItemString();
    }

    /**
     * 获取房间内所有物件.
     *
     * @return 只读的物件列表
     */
    public List<Item> getItems()
    {
        return Collections.unmodifiableList(items);
    }

    /**
     * 把物件放入房间.
     *
     * @param item 待放入的物件
     */
    public void addItem(Item item)
    {
        items.add(item);
    }

    /**
     * 按名称获取房间内的物件.
     *
     * @param name 物件名称
     * @return 匹配的物件；房间内没有该物件时返回null
     */
    public Item getItem(String name)
    {
        for (Item item : items) {
            if (item.getName().equals(name)) {
                return item;
            }
        }
        return null;
    }

    /**
     * 按名称移除房间内的物件.
     *
     * @param name 物件名称
     * @return 被移除的物件；房间内没有该物件时返回null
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
     * 计算房间内所有物件的总重量.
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

    /**
     * 拼接出房间内所有物件的文本.
     *
     * @return 形如"Items:\n  cookie ..."的物件列表
     */
    private String getItemString()
    {
        if (items.isEmpty()) {
            return "Items: none";
        }
        String returnString = "Items:";
        for (Item item : items) {
            returnString += "\n  " + item;
        }
        return returnString;
    }

    /**
     * 拼接出房间所有出口的文本.
     *
     * @return 形如"Exits: east west"的出口列表
     */
    private String getExitString()
    {
        String returnString = "Exits:";
        // 遍历出口集合，逐个追加方向名
        Set<String> keys = exits.keySet();
        for(String exit : keys) {
            returnString += " " + exit;
        }
        return returnString;
    }

    /**
     * 获取指定方向上的相邻房间.
     *
     * @param direction 出口方向名
     * @return 该方向上的房间；不存在该出口时返回null
     */
    public Room getExit(String direction)
    {
        return exits.get(direction);
    }
}
