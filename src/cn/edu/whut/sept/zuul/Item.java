package cn.edu.whut.sept.zuul;

/**
 * 表示游戏中的物件，具有名称、描述和重量.
 * <p>物件名称用于在take、drop等命令中指定该物件。</p>
 *
 * @author  thiscall
 * @version 1.0
 */
public class Item
{
    /** 物件名称. */
    private String name;

    /** 物件描述. */
    private String description;

    /** 物件重量. */
    private int weight;

    /**
     * 创建一个物件.
     *
     * @param name        物件名称
     * @param description 物件描述
     * @param weight      物件重量
     */
    public Item(String name, String description, int weight)
    {
        this.name = name;
        this.description = description;
        this.weight = weight;
    }

    /**
     * 获取物件名称.
     *
     * @return 物件名称
     */
    public String getName()
    {
        return name;
    }

    /**
     * 获取物件描述.
     *
     * @return 物件描述
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * 获取物件重量.
     *
     * @return 物件重量
     */
    public int getWeight()
    {
        return weight;
    }

    /**
     * 获取包含名称、重量和描述的物件文本.
     *
     * @return 物件文本
     */
    @Override
    public String toString()
    {
        return name + " (weight: " + weight + ") - " + description;
    }
}
