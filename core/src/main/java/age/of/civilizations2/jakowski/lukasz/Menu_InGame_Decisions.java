/*
 * Shuniji 扩展：游戏内决议菜单
 */
package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import java.util.ArrayList;

class Menu_InGame_Decisions extends SliderMenu {
    protected static final int ANIMATION_TIME = 175;
    protected static long lTime = 0L;
    protected static boolean hideAnimation = true;
    /** 最近一次检测 CD 到期时的回合 ID，用于缩减重复刷新的频率 */
    private static int lastCDCheckTurnID = -1;

    protected Menu_InGame_Decisions() {
        int i;
        ArrayList<MenuElement> menuElements = new ArrayList<MenuElement>();
        int tY = CFG.PADDING * 2;
        int tempWidth = CFG.CIV_INFO_MENU_WIDTH;
        if (tempWidth < CFG.GAME_WIDTH / 4) {
            tempWidth = CFG.GAME_WIDTH / 4;
        }
        final int tMenuWidth = tempWidth;

        int playerCivID = CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID();

        for (i = 0; i < CFG.eventsManager.getEventsSize(); ++i) {
            final Event_GameData currentEvent = CFG.eventsManager.getEvent(i);

            // 1. 判断是否是决议
            if (!currentEvent.isDecision) {
                continue;
            }

            // 2. 判定单次执行/重复执行
            if (!currentEvent.getRepeatable() && currentEvent.getWasFired()) {
                continue;
            }

            // 3. 收件人判定
            if (currentEvent.getCivID() > 0 && currentEvent.getCivID() != playerCivID) {
                continue;
            }

            // 4. 触发条件检查
            boolean canShow = isCanShow(currentEvent);

            if (!canShow) {
                // 若 showPopUp=true，条件不满足也灰显；否则跳过
                if (!currentEvent.getEvent_PopUp().showPopUp) {
                    continue;
                }
            }

            // 5. 允许触发时间范围检查 (Since / Until，逻辑与原版 EventsManager.checkEvents 一致)
            boolean inDateRange = isInDateRange(currentEvent);

            // 6. 冷却CD检查 (Java反序列化向后兼容保护：无默认值的旧事件其为0，必须校正为从未触发的-99999以防被卡回合)
            if (currentEvent.lastTriggeredTurn == 0) {
                currentEvent.lastTriggeredTurn = -99999;
            }
            if (currentEvent.decisionCD > 0) {
                if (Game_Calendar.TURN_ID - currentEvent.lastTriggeredTurn < currentEvent.decisionCD) {
                    continue; // 尚在冷却期内
                }
            }

            // 条件满足 且 在时间范围内 才可点击；时间范围外或条件不满足则置灰
            final boolean isClickable = canShow && inDateRange;
            final boolean conditionsMet = canShow;
            final boolean dateRangeOk = inDateRange;
            final int eventIndex = i;
            menuElements.add(new Button_Diplomacy_Action(Images.diplo_message, currentEvent.getEventName(), 0, 0,
                    tY, tMenuWidth, CFG.BUTTON_HEIGHT * 3 / 4, isClickable) {
                @Override
                protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
                    // 第偶行加深色覆盖整个按钮
                    if (this.getCurrent() == 1) {
                        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g,
                                CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.1f));
                        ImageManager.getImage(Images.pix255_255_255).draw(oSB,
                                this.getPosX() + iTranslateX,
                                this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY,
                                this.getWidth(), this.getHeight());
                    }
                    // 悬停或选中时加亮
                    if (isActive || this.getIsHovered()) {
                        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g,
                                CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.45f));
                        ImageManager.getImage(Images.line_32_off1).draw(oSB,
                                this.getPosX() + iTranslateX,
                                this.getPosY() + 1 - ImageManager.getImage(Images.line_32_off1).getHeight()
                                        + iTranslateY,
                                this.getWidth(), this.getHeight() - 2, true, false);
                    }
                    // 上下分隔线
                    oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g,
                            CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.85f));
                    ImageManager.getImage(Images.line_32_off1).draw(oSB,
                            this.getPosX() + iTranslateX,
                            this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY,
                            this.getWidth(), 1);
                    ImageManager.getImage(Images.line_32_off1).draw(oSB,
                            this.getPosX() + iTranslateX,
                            this.getPosY() + this.getHeight() - 1
                                    - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY,
                            this.getWidth(), 1);
                    oSB.setColor(Color.WHITE);
                }

                @Override
                protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
                    ImageManager.getImage(Images.diplo_message).draw(oSB,
                            this.getPosX() + CFG.PADDING * 2 + iTranslateX,
                            this.getPosY() + this.getHeight() / 2
                                    - ImageManager.getImage(Images.diplo_message).getHeight() / 2 + iTranslateY);
                    CFG.fontMain.getData().setScale(0.8f);
                    CFG.drawText(oSB, this.getText(),
                            this.getPosX() + ImageManager.getImage(Images.diplo_message).getWidth() + CFG.PADDING * 4
                                    + iTranslateX,
                            this.getPosY() + this.getHeight() / 2
                                    - (int) ((float) this.getTextHeight() * 0.8f / 2.0f) + iTranslateY,
                            this.getColor(isActive));
                    CFG.fontMain.getData().setScale(1.0f);
                }

                @Override
                protected void buildElementHover() {
                    ArrayList<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                    ArrayList<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                    com.badlogic.gdx.graphics.Color RED = new com.badlogic.gdx.graphics.Color(1f, 0.4f, 0.4f, 1f);
                    com.badlogic.gdx.graphics.Color GREEN = new com.badlogic.gdx.graphics.Color(0.5f, 1f, 0.5f, 1f);

                    // == 事件介绍文本 ==
                    String desc = currentEvent.getEvent_PopUp().sText;
                    if (desc != null && !desc.isEmpty()) {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Description") + ": ",
                                CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(desc));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                    }

                    // == 是否可重复 ==
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Repeatable") + ": ",
                            CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(
                            currentEvent.getRepeatable() ? CFG.langManager.get("Yes") : CFG.langManager.get("No")));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();

                    // == 触发时间范围 (直接显示日期区间，未设置则显示 ∞) ==
                    Event_Date since = currentEvent.getEventDate_Since();
                    Event_Date until = currentEvent.getEventDate_Until();
                    boolean sinceDefault = (since.iEventYear == Event_Date.NOT_SET_UPED);
                    boolean untilDefault = (until.iEventYear == Event_Date.NOT_SET_UPED);
                    if (!sinceDefault || !untilDefault) {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(
                                CFG.langManager.get("DateRange") + ": ",
                                CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        String sinceStr = sinceDefault ? "\u221e"
                                : (since.iEventYear + "/" + since.iEventMonth + "/" + since.iEventDay);
                        String untilStr = untilDefault ? "\u221e"
                                : (until.iEventYear + "/" + until.iEventMonth + "/" + until.iEventDay);
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(
                                sinceStr + " ~ " + untilStr,
                                dateRangeOk ? CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE : RED));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                    }

                    // == 触发条件列表 (逐组、逐条显示，满足绿/不满足红) ==
                    if (!currentEvent.lTriggers.isEmpty()) {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(
                                "--- " + CFG.langManager.get("Conditions") + " ---",
                                CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();

                        for (int ti = 0; ti < currentEvent.lTriggers.size(); ti++) {
                            Event_Trigger trigger = currentEvent.lTriggers.get(ti);
                            boolean groupMet = trigger.getTriggerOut();
                            String groupType = CFG.eventsManager.getEventTypeText(trigger.triggerType);
                            // 触发组标题行
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(
                                    "[" + groupType + "]",
                                    groupMet ? GREEN : RED));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();

                            // 该组内每个条件
                            for (int ci = 0; ci < trigger.lConditions.size(); ci++) {
                                Event_Conditions cond = trigger.lConditions.get(ci);
                                boolean rawMet = cond.outCondition();
                                boolean condMet = (cond.conditionType == Event_Type.NOT) ? !rawMet : rawMet;
                                String condText = cond.getConditionText();
                                if (condText == null || condText.isEmpty()) {
                                    condText = CFG.eventsManager.getEventTypeText(cond.conditionType);
                                }
                                nData.add(new MenuElement_Hover_v2_Element_Type_Text(
                                        "  " + condText,
                                        condMet ? CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE : RED));
                                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                                nData.clear();
                            }
                        }
                    }

                    this.menuElementHover = new MenuElement_Hover_v2(nElements);
                }

                @Override
                protected void actionElement(int iID) {
                    // 防止同一回合重复触发（无论该决议是否被标记为可重复，当回合内最多仅触发1次防连点）
                    Event_GameData targetDecision = CFG.eventsManager.getEvent(eventIndex);
                    if (targetDecision.lastTriggeredTurn == Game_Calendar.TURN_ID) {
                        return;
                    }
                    // 记录触发回合
                    targetDecision.lastTriggeredTurn = Game_Calendar.TURN_ID;
                    targetDecision.setWasFired(!targetDecision.getRepeatable());

                    // 当回合立即触发事件弹窗/静默执行
                    CFG.eventsManager.runDecisionEventNow(eventIndex);
                }
            });

            tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        }

        if (menuElements.isEmpty()) {
            menuElements.add(new Text(CFG.langManager.get("NoAvailableDecisions"), CFG.PADDING, tY) {
                @Override
                protected int getWidth() {
                    return tMenuWidth - CFG.PADDING * 2;
                }
            });
            tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        }

        // 垫底的透明按钮，撑开滚动高度
        menuElements.add(new Button_Transparent(0, 0, tMenuWidth - 1, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, false));

        // 稍微空除一点顶部高度，将距顶部的间隙从两个按钮减少到一个按钮
        int startY = ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT;
        int panelHeight = CFG.GAME_HEIGHT - startY - CFG.BUTTON_HEIGHT; // 底部也留出一个按钮防贴底

        this.initMenu(
                new SliderMenuTitle(CFG.langManager.get("NationalDecisions"), CFG.BUTTON_HEIGHT * 3 / 4, false, true),
                0 + AoCGame.LEFT, // 靠左
                startY, tMenuWidth,
                panelHeight, menuElements,
                false, true); // 设置不需要全屏背景(false)且可垂直滚动(true)

        this.updateLanguage();
        for (i = 0; i < this.getMenuElementsSize(); ++i) {
            this.getMenuElement(i).setCurrent(i % 2);
        }
    }

    private static boolean isCanShow(Event_GameData currentEvent) {
        boolean canShow = false;
        if (currentEvent.lTriggers.isEmpty()) {
            canShow = true;
        } else {
            for (int j = 0; j < currentEvent.lTriggers.size(); ++j) {
                if (currentEvent.lTriggers.get(j).triggerType == Event_Type.OR
                        && currentEvent.lTriggers.get(j).getTriggerOut()) {
                    canShow = true;
                    break;
                }
            }

            if (!canShow) {
                canShow = true;
                boolean checked = false;
                for (int j = 0; j < currentEvent.lTriggers.size(); ++j) {
                    if (currentEvent.lTriggers.get(j).triggerType != Event_Type.OR) {
                        if (currentEvent.lTriggers.get(j).triggerType == Event_Type.AND) {
                            if (!currentEvent.lTriggers.get(j).getTriggerOut()) {
                                canShow = false;
                                break;
                            }
                            checked = true;
                        } else if (currentEvent.lTriggers.get(j).triggerType == Event_Type.NOT) {
                            if (currentEvent.lTriggers.get(j).getTriggerOut()) {
                                canShow = false;
                                break;
                            }
                            checked = true;
                        }
                    }
                }
                if (!checked) {
                    canShow = false;
                }
            }
        }
        return canShow;
    }

    /**
     * 判断当前游戏日期是否在该决议的允许触发时间范围 [Since, Until] 内。
     * 逻辑与 EventsManager.checkEvents 中 Since 判定完全一致：
     * - Since: 当前日期 >= eventDate_Since（只要到了那一天就算）
     * - Until: 当前日期 <= eventDate_Until（9999999 表示无截止，始终满足）
     */
    private static boolean isInDateRange(Event_GameData ev) {
        // ---- Since 检查：当前日期是否已到达 Since 日期 ----
        Event_Date since = ev.getEventDate_Since();
        boolean afterSince = since.iEventYear < Game_Calendar.currentYear
                || (since.iEventYear == Game_Calendar.currentYear
                        && since.iEventMonth < Game_Calendar.currentMonth)
                || (since.iEventYear == Game_Calendar.currentYear
                        && since.iEventMonth == Game_Calendar.currentMonth
                        && since.iEventDay <= Game_Calendar.currentDay);
        if (!afterSince) {
            return false;
        }

        // ---- Until 检查：当前日期是否未超过 Until 日期（9999999 = 无上限）----
        Event_Date until = ev.getEventDate_Until();
        if (until.iEventYear == Event_Date.NOT_SET_UPED) {
            return true; // 未设置截止日期，视为永远有效
        }
        boolean beforeUntil = until.iEventYear > Game_Calendar.currentYear
                || (until.iEventYear == Game_Calendar.currentYear
                        && until.iEventMonth > Game_Calendar.currentMonth)
                || (until.iEventYear == Game_Calendar.currentYear
                        && until.iEventMonth == Game_Calendar.currentMonth
                        && until.iEventDay >= Game_Calendar.currentDay);
        return beforeUntil;
    }

    @Override
    protected void updateLanguage() {
    }

    @Override
    protected void actionElement(int iID) {
        this.getMenuElement(iID).actionElement(iID);
    }

    @Override
    protected void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        if (lTime + 175L >= System.currentTimeMillis()) {
            iTranslateX = hideAnimation
                    ? (iTranslateX -= (int) ((float) this.getWidth()
                            * ((float) (System.currentTimeMillis() - lTime) / 175.0f)))
                    : (iTranslateX += -this.getWidth() + (int) ((float) this.getWidth()
                            * ((float) (System.currentTimeMillis() - lTime) / 175.0f)));
            CFG.setRender_3(true);
        } else if (hideAnimation) {
            super.setVisible(false);
            return;
        }

        // 顶部描边
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + iTranslateX,
                this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY,
                this.getWidth(), this.getHeight(), true, false);

        // 主体背景下半渐变
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_LIGHTER_DARK_BLUE.r, CFG.COLOR_GRADIENT_LIGHTER_DARK_BLUE.g,
                CFG.COLOR_GRADIENT_LIGHTER_DARK_BLUE.b, 1.0f));
        ImageManager.getImage(Images.gradient)
                .draw(oSB, this.getPosX() + iTranslateX,
                        this.getMenuPosY() - ImageManager.getImage(Images.gradient).getHeight() + this.getHeight()
                                - this.getHeight() / 2 + iTranslateY,
                        this.getWidth() - 2, this.getHeight() / 2, false, true);

        // 底部边框
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
        ImageManager.getImage(Images.pix255_255_255)
                .draw(oSB, this.getPosX() + iTranslateX, this.getMenuPosY() + this.getHeight()
                        - ImageManager.getImage(Images.pix255_255_255).getHeight() - 2 + iTranslateY,
                        this.getWidth() - 2, 1);
        oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
        ImageManager.getImage(Images.pix255_255_255)
                .draw(oSB, this.getPosX() + iTranslateX, this.getMenuPosY() + this.getHeight()
                        - ImageManager.getImage(Images.pix255_255_255).getHeight() - 1 + iTranslateY,
                        this.getWidth() - 2, 1);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.65f));
        ImageManager.getImage(Images.line_32_off1)
                .draw(oSB, this.getPosX() + iTranslateX, this.getMenuPosY() + this.getHeight()
                        - ImageManager.getImage(Images.line_32_off1).getHeight() - 1 + iTranslateY, this.getWidth() - 2,
                        1);

        // 底部内阴影
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.8f));
        ImageManager.getImage(Images.slider_gradient).draw(
                oSB, this.getPosX() + iTranslateX, this.getMenuPosY() + this.getHeight()
                        - ImageManager.getImage(Images.slider_gradient).getHeight() - 1 + iTranslateY,
                this.getWidth() / 4, 1);
        ImageManager.getImage(Images.slider_gradient)
                .draw(oSB, this.getPosX() + this.getWidth() - 2 - this.getWidth() / 4 + iTranslateX,
                        this.getMenuPosY() + this.getHeight()
                                - ImageManager.getImage(Images.slider_gradient).getHeight() - 1 + iTranslateY,
                        this.getWidth() / 4, 1, true, false);
        oSB.setColor(Color.WHITE);

        super.draw(oSB, iTranslateX, 1 + iTranslateY, sliderMenuIsActive);

        // 每回合重建一次决议列表（保证时间范围/条件/CD全部实时更新）
        // setVisibleInGame_Decisions(true) 会创建新对象并调用 setVisible(true)，
        // 保持面板可见状态不变，同时刷新列表内容。
        if (lastCDCheckTurnID != Game_Calendar.TURN_ID) {
            lastCDCheckTurnID = Game_Calendar.TURN_ID;
            CFG.menuManager.setVisibleInGame_Decisions(true);
        }

        // 绘制左右边界分隔线
        if (AoCGame.LEFT != 0) {
            oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
            ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX,
                    this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1,
                    this.getHeight(), true, false);
            oSB.setColor(Color.WHITE);
        }

        // 右边黑色细线
        oSB.setColor(Color.BLACK);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.getWidth() - 1 + iTranslateX,
                this.getPosY() - 1 + iTranslateY, 1, this.getHeight());
        oSB.setColor(Color.WHITE);
    }

    @Override
    protected void drawCloseButton(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        this.getCloseButtonImage(sliderMenuIsActive).draw(oSB,
                this.getPosX() + this.getWidth() - ImageManager.getImage(Images.btn_close).getWidth() * 3 / 5
                        + iTranslateX,
                this.getPosY() - this.getTitle().getHeight() - ImageManager.getImage(Images.btn_close).getHeight()
                        + iTranslateY,
                ImageManager.getImage(Images.btn_close).getWidth() * 3 / 5,
                ImageManager.getImage(Images.btn_close).getHeight() * 3 / 5);
    }

    @Override
    protected final void onBackPressed() {
        CFG.menuManager.setVisibleInGame_Decisions(false);
    }

    @Override
    protected void setVisible(boolean visible) {
        if (visible) {
            super.setVisible(visible);
            this.setHideAnimation(false);
        } else {
            this.setHideAnimation(true);
        }
    }

    protected final void setHideAnimation(boolean hideAnimation) {
        if (hideAnimation != Menu_InGame_Decisions.hideAnimation) {
            lTime = lTime > System.currentTimeMillis() - 175L
                    ? System.currentTimeMillis() - (175L - (System.currentTimeMillis() - lTime))
                    : System.currentTimeMillis();
            CFG.setRender_3(true);
        }
        Menu_InGame_Decisions.hideAnimation = hideAnimation;
    }
}
