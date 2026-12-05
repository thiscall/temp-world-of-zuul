package cn.edu.whut.sept.zuul;

/**
 * 表示魔法饼干，玩家吃掉后可以增加负重上限.
 *
 * @author  thiscall
 * @version 1.0
 */
public class MagicCookie extends Item
{
    /** 吃掉后增加的负重上限. */
    private int extraWeight;

    /**
     * 创建一个魔法饼干.
     *
     * @param weight      饼干重量
     * @param extraWeight 吃掉后增加的负重上限
     */
    public MagicCookie(int weight, int extraWeight)
    {
        super("cookie", "a magic cookie", weight);
        this.extraWeight = extraWeight;
    }

    /**
     * 获取吃掉饼干后增加的负重上限.
     *
     * @return 增加的负重上限
     */
    public int getExtraWeight()
    {
        return extraWeight;
    }
}
