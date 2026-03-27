package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

/**
 * 事件效果：更改省份名称。
 * 1:1 翻译自 Event_Outcome_ProvinceName.smali。
 */
public final class Event_Outcome_ProvinceName extends Event_Outcome {
    private static final long serialVersionUID = 2252148538061075728L;

    /** 省份ID */
    private int iValue = -1;
    /** 新省份名称 */
    private String sName = "";

    @Override
    public int getValue() {
        return this.iValue;
    }

    @Override
    public void setValue(int iValue) {
        this.iValue = iValue;
    }

    @Override
    protected String getText() {
        return this.sName;
    }

    @Override
    protected void setText(String sName) {
        this.sName = sName;
    }

    /**
     * 检查是否可以执行此效果。
     * 条件：iValue >= 0 且 iValue < 省份总数。
     */
    public boolean canMakeAction() {
        boolean result = false;
        try {
            if (getValue() >= 0 && getValue() < CFG.game.getProvincesSize()) {
                result = true;
            }
        } catch (IndexOutOfBoundsException e) {
            // 忽略异常
        }
        return result;
    }

    /**
     * 编辑视图ID：通过 X.setMyView 注册编辑菜单。
     * 注意 SMALI 使用 Class[] 数组版本。
     */
    @Override
    protected void editViewID() {
        X.setMyView(new Class[] { Menu_CreateScenario_Events_Out_ProvinceName.class });
    }

    /**
     * 获取效果条件文本。
     * 格式："{UpdateProvinceName}: {省份名}, {新名称}"
     */
    @Override
    protected String getConditionText() {
        String key = "UpdateProvinceName";
        try {
            return CFG.langManager.get(key) + ": "
                    + CFG.game.getProvince(this.iValue).getName()
                    + ", " + CFG.langManager.get(getText());
        } catch (IndexOutOfBoundsException ex) {
            return CFG.langManager.get(key);
        }
    }

    /**
     * 获取悬停文本。
     */
    @Override
    protected List<MenuElement_Hover_v2_Element2> getHoverText() {
        try {
            List<MenuElement_Hover_v2_Element2> tElements = new ArrayList<>();
            List<MenuElement_Hover_v2_Element_Type> tData = new ArrayList<>();

            if (canMakeAction()) {
                // 标题行：UpdateProvinceName（使用活跃颜色）
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                        CFG.langManager.get("UpdateProvinceName"),
                        CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));

                // 详情行：省份名, 新名称
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                        CFG.game.getProvince(this.iValue).getName()
                                + ", " + CFG.langManager.get(getText())));

                tElements.add(new MenuElement_Hover_v2_Element2(tData));
                tData.clear();
            }
            return tElements;
        } catch (IndexOutOfBoundsException | NullPointerException e) {
            return new ArrayList<>();
        }
    }

    /**
     * 执行效果：更新省份名称和其城市名称。
     */
    @Override
    protected void outcomeAction() {
        if (!canMakeAction())
            return;

        // 设置省份名称
        Province province = CFG.game.getProvince(this.iValue);
        province.setName(this.sName);

        // 更新该省份的每个城市名称
        for (int i = 0; i < CFG.game.getProvince(this.iValue).getCivsSize(); i++) {
            CFG.game.getProvince(this.iValue).getCity(i).setCityName(this.sName);
            CFG.game.getProvince(this.iValue).getCity(i).updateCityNameWidth();
        }
    }
}
