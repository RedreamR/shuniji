package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;

import java.util.ArrayList;
import java.util.List;

/**
 * 事件效果：更换文明领袖。
 * 1:1 翻译自 Event_Outcome_Leader.smali。
 */
public final class Event_Outcome_Leader extends Event_Outcome {
    public static final long serialVersionUID = -0x68c652b2a46aff92L;

    /** 目标文明ID */
    private int iCivID = -1;
    /** 领袖数据 */
    private LeaderOfCiv_GameData data = new LeaderOfCiv_GameData();

    @Override
    protected int getCivID() {
        return this.iCivID;
    }

    @Override
    protected void setCivID(int nCivID) {
        this.iCivID = nCivID;
    }

    /** 获取领袖数据 */
    public LeaderOfCiv_GameData getLeader() {
        return this.data;
    }

    /** 设置领袖数据 */
    public void setLeader(LeaderOfCiv_GameData data) {
        this.data = data;
    }

    /**
     * 检查是否可以执行此效果。
     * 条件：CivID >= 0 且 CivID < 文明总数 且 该文明有省份。
     */
    public boolean canMakeAction() {
        boolean result = false;
        try {
            if (getCivID() >= 0 && getCivID() < CFG.game.getCivsSize()) {
                if (CFG.game.getCiv(getCivID()).getNumOfProvinces() > 0) {
                    result = true;
                }
            }
        } catch (IndexOutOfBoundsException e) {
            // 忽略异常
        }
        return result;
    }

    /**
     * 编辑视图ID：通过 X.setMyView 注册领袖编辑菜单。
     */
    @Override
    protected final void editViewID() {
        X.setMyView(new Class[] { Menu_CreateScenario_Events_Out_Leader.class });
    }

    /**
     * 获取效果条件文本。
     * 格式："{UpdateLeader}: {文明名}, {领袖名}"
     */
    @Override
    protected String getConditionText() {
        String key = "UpdateLeader";
        try {
            return CFG.langManager.get(key) + ": "
                    + CFG.game.getCiv(getCivID()).getCivName()
                    + ", " + getLeader().getName();
        } catch (IndexOutOfBoundsException e) {
            return CFG.langManager.get(key);
        }
    }

    /**
     * 获取悬停文本。
     * 如果领袖名与当前领袖相同，显示"WillUpdate"；否则显示"BecomeNewLeader"。
     */
    @Override
    protected List<MenuElement_Hover_v2_Element2> getHoverText() {
        try {
            List<MenuElement_Hover_v2_Element2> tElements = new ArrayList<>();
            List<MenuElement_Hover_v2_Element_Type> tData = new ArrayList<>();

            // 国旗图标
            tData.add(new MenuElement_Hover_v2_Element_Type_Flag(getCivID()));

            // 领袖名称（使用活跃颜色）
            tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                    CFG.langManager.get(this.data.getName()),
                    CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));

            // 判断是否与当前领袖相同
            String currentLeaderName = "";
            try {
                currentLeaderName = CFG.game.getCiv(this.iCivID).civGameData.leaderData.getName();
            } catch (Exception e) {
            }

            if (this.data.getName().equals(currentLeaderName)) {
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                        CFG.langManager.get("WillUpdate")));
            } else {
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                        " " + CFG.langManager.get("BecomeNewLeader")));
            }

            tElements.add(new MenuElement_Hover_v2_Element2(tData));
            tData.clear();

            return tElements;
        } catch (IndexOutOfBoundsException | NullPointerException e) {
            return new ArrayList<>();
        }
    }

    /**
     * 更新文明ID在移除后的偏移。
     */
    @Override
    protected boolean updateCivIDAfterRemove(int nRemovedCivID) {
        if (this.iCivID == nRemovedCivID) {
            this.iCivID = -1;
            return true;
        }
        if (nRemovedCivID < this.iCivID) {
            this.iCivID--;
        }
        return false;
    }

    /**
     * 执行效果：更换领袖并更新游戏内UI。
     * 如果目标文明是当前活跃文明且处于外交模式，还会更新UI显示。
     */
    @Override
    protected void outcomeAction() {
        String leaderImgPath = "game/leadersIMG/";

        if (!canMakeAction()) {
            // 无法执行时，仍需调整UI布局（SMALI中的cond_202分支）
            updateUIForNoLeader();
            return;
        }

        // 设置新领袖
        Save_Civ_GameData civGameData = CFG.game.getCiv(getCivID()).civGameData;
        civGameData.setLeader(this.data);

        // 如果目标文明是当前活跃文明且处于外交模式
        if (getCivID() != CFG.getActiveCivInfo())
            return;
        if (CFG.viewsManager.getActiveViewID() != ViewsManager.VIEW_DIPLOMACY_MODE)
            return;

        LeaderOfCiv_GameData leaderData = CFG.game.getCiv(CFG.getActiveCivInfo()).civGameData.leaderData;

        // v2 = 2.0f, v3 = 0.8f
        float v2 = 2.0f;
        float v3 = 0.8f;
        // v4 = 3, v5 = 0, v6 = 1, v7 = 4, v8 = 2

        if (leaderData != null && leaderData.getImage().length() > 0) {
            // 有领袖图片：显示领袖信息
            SliderMenu civInfo = CFG.menuManager.getInGame_CivInfo();
            civInfo.getMenuElement(4).setVisible(true); // 领袖名称元素可见

            // 设置领袖名称文本
            civInfo.getMenuElement(4).setText(
                    CFG.game.getCiv(CFG.getActiveCivInfo()).civGameData.leaderData.getName());

            // 调整UI元素高度
            civInfo.getMenuElement(3).setHeight(CFG.PADDING * 2 + CFG.TEXT_HEIGHT); // element[3]
            civInfo.getMenuElement(4).setHeight(CFG.PADDING * 2 + CFG.TEXT_HEIGHT); // element[4]

            // 计算元素位置
            int menuHeight = civInfo.getHeight();
            float totalH = (float) CFG.TEXT_HEIGHT + (float) CFG.TEXT_HEIGHT * v3 * v2
                    + (float) (CFG.PADDING * 2);
            int availH = menuHeight - (int) totalH;
            int el2PosY = civInfo.getMenuElement(2).getPosY();
            availH = Math.min(availH, el2PosY * 2);

            // 设置element[1]位置
            civInfo.getMenuElement(1).setPosY(availH / 2);

            // 设置element[4]位置
            civInfo.getMenuElement(4).setPosY(
                    civInfo.getMenuElement(1).getPosY() + CFG.TEXT_HEIGHT + CFG.PADDING);

            // 设置element[3]位置
            civInfo.getMenuElement(3).setPosY(
                    (int) ((float) civInfo.getMenuElement(4).getPosY()
                            + (float) CFG.TEXT_HEIGHT * v3 + (float) CFG.PADDING));

            // 加载领袖图片
            try {
                Image leaderImg = new Image(
                        new Texture(Gdx.files.internal(
                                leaderImgPath + leaderData.getImage())),
                        Texture.TextureFilter.Linear);
                CFG.activeCivLeader = leaderImg;
            } catch (com.badlogic.gdx.utils.GdxRuntimeException e) {
                // 内部加载失败，尝试本地路径
                try {
                    Image leaderImg = new Image(
                            new Texture(Gdx.files.local(
                                    leaderImgPath + leaderData.getImage())),
                            Texture.TextureFilter.Linear);
                    CFG.activeCivLeader = leaderImg;

                    // Stats面板元素设为不可见
                    SliderMenu statsMenu = CFG.menuManager.getInGame_CivInfo_Stats();
                    statsMenu.getMenuElement(0).setVisible(false);
                    statsMenu.getMenuElement(2).setVisible(false);
                    statsMenu.getMenuElement(4).setVisible(false);
                } catch (OutOfMemoryError | RuntimeException ex) {
                    handleLeaderImageError(ex);
                }
            } catch (OutOfMemoryError | RuntimeException e) {
                handleLeaderImageError(e);
            }
        } else {
            // 无领袖图片：仅调整UI布局（cond_202分支）
            updateUIForNoLeader();
        }
    }

    /**
     * 处理领袖图片加载失败时的UI调整。
     * 对应SMALI中的goto_1d0分支。
     */
    private void handleLeaderImageError(Throwable e) {
        CFG.activeCivLeader = null;

        SliderMenu statsMenu = CFG.menuManager.getInGame_CivInfo_Stats();
        statsMenu.getMenuElement(0).setVisible(true);
        statsMenu.getMenuElement(2).setVisible(true);
        statsMenu.getMenuElement(4).setVisible(true);

        if (CFG.LOGS) {
            CFG.exceptionStack(e);
        }
    }

    /**
     * 无领袖时的UI布局调整。
     * 对应SMALI中的cond_202分支。
     */
    private void updateUIForNoLeader() {
        SliderMenu civInfo = CFG.menuManager.getInGame_CivInfo();

        // 隐藏领袖名称元素
        civInfo.getMenuElement(4).setVisible(false);

        // 调整element[3]高度
        civInfo.getMenuElement(3).setHeight(CFG.PADDING * 4 + CFG.TEXT_HEIGHT);

        // 计算element[1]的Y位置
        int el2PosY = civInfo.getMenuElement(2).getPosY();
        int el2Height = civInfo.getMenuElement(2).getHeight();
        int posY = el2PosY + el2Height / 2;
        float totalH = (float) CFG.TEXT_HEIGHT + (float) CFG.TEXT_HEIGHT * 0.8f
                + (float) (CFG.PADDING * 2);
        posY -= (int) (totalH / 2.0f);
        civInfo.getMenuElement(1).setPosY(posY);

        // 设置element[3]位置
        civInfo.getMenuElement(3).setPosY(
                civInfo.getMenuElement(1).getPosY() + CFG.TEXT_HEIGHT + CFG.PADDING);
    }
}
