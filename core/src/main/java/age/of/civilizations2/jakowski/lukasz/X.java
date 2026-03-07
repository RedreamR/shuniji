package age.of.civilizations2.jakowski.lukasz;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/**
 * X系统核心工具类。
 * 1:1 翻译自 X.smali。
 * 包含菜单管理、搜索重建、键盘绑定等功能。
 */
public final class X {
    public static final String VERSION = "TKB2023.1";

    /**
     * 切换玩家文明。
     * 设置玩家的CivID，将地图中心移动到新文明的首都，显示Toast提示，
     * 重新加载旗帜，重建战争迷雾。
     */
    public static void changePlayerCiv(int civID) {
        Player player = CFG.game.getPlayer(CFG.PLAYER_TURNID);
        player.setCivID(civID);

        int capitalID = CFG.game.getCiv(civID).getCapitalProvinceID();
        CFG.map.getMapCoordinates().centerToProvinceID(capitalID);
        CFG.game.setActiveProvinceID(capitalID);

        CFG.toast.setInView(CFG.game.getCiv(civID).getCivName());
        player.loadPlayersFlag();

        CFG.gameAction.buildFogOfWar(CFG.PLAYER_TURNID);
        if (CFG.FOG_OF_WAR == 2) {
            CFG.game.getPlayer(CFG.PLAYER_TURNID).buildMetProvincesAndCivs();
        }
    }

    /**
     * 重建决策选择列表。
     * 通过反射访问 MenuManager.menus，替换当前view的第1个菜单为新的
     * Menu_CreateScenario_Events_SelectDecision_List 实例。
     * 根据 CFG.sSearch 设置搜索文本。
     */
    public static void rebuildSelectDecisionList() {
        try {
            Field menusField = MenuManager.class.getDeclaredField("menus");
            menusField.setAccessible(true);
            List menus = (List) menusField.get(CFG.menuManager);
            int viewID = CFG.menuManager.getViewID();

            // 先调用旧菜单的onBackPressed
            List viewMenus = (List) menus.get(viewID);
            ((SliderMenu) viewMenus.get(1)).onBackPressed();

            // 替换为新实例
            viewMenus = (List) menus.get(viewID);
            viewMenus.set(1, new Menu_CreateScenario_Events_SelectDecision_List());

            // 设置搜索文本
            if (CFG.sSearch == null) {
                ((SliderMenu) ((List) menus.get(viewID)).get(0)).getMenuElement(1).setText("");
            } else {
                ((SliderMenu) ((List) menus.get(viewID)).get(0)).getMenuElement(1).setText(CFG.sSearch);
            }
        } catch (ReflectiveOperationException e) {
            CFG.exceptionStack(e);
        }
    }

    /**
     * 重建事件选择列表2（SelectEvent_List）。
     * 与 rebuildSelectDecisionList 结构相同，但替换为
     * Menu_CreateScenario_Events_SelectEvent_List。
     */
    public static void rebuildSelectEvents2List() {
        try {
            Field menusField = MenuManager.class.getDeclaredField("menus");
            menusField.setAccessible(true);
            List menus = (List) menusField.get(CFG.menuManager);
            int viewID = CFG.menuManager.getViewID();

            ((SliderMenu) ((List) menus.get(viewID)).get(1)).onBackPressed();
            ((List) menus.get(viewID)).set(1, new Menu_CreateScenario_Events_SelectEvent_List());

            if (CFG.sSearch == null) {
                ((SliderMenu) ((List) menus.get(viewID)).get(0)).getMenuElement(1).setText("");
            } else {
                ((SliderMenu) ((List) menus.get(viewID)).get(0)).getMenuElement(1).setText(CFG.sSearch);
            }
        } catch (ReflectiveOperationException e) {
            CFG.exceptionStack(e);
        }
    }

    /**
     * 重建事件列表 (Menu_CreateScenario_Events_List)。
     * 通过反射获取 CREATE_SCENARIO_EVENTS 和 CREATE_SCENARIO_EVENTS_LIST 索引，
     * 替换对应位置的菜单实例。
     */
    public static void rebuildSelectEventsList() {
        try {
            Field menusField = MenuManager.class.getDeclaredField("menus");
            menusField.setAccessible(true);
            List menus = (List) menusField.get(CFG.menuManager);

            Field eventsField = MenuManager.class.getDeclaredField("CREATE_SCENARIO_EVENTS");
            eventsField.setAccessible(true);
            int eventsViewID = eventsField.getInt(CFG.menuManager);

            Field eventsListField = MenuManager.class.getDeclaredField("CREATE_SCENARIO_EVENTS_LIST");
            eventsListField.setAccessible(true);
            int eventsListIdx = eventsListField.getInt(CFG.menuManager);

            // 先调用旧菜单的onBackPressed
            ((SliderMenu) ((List) menus.get(eventsViewID)).get(eventsListIdx)).onBackPressed();

            // 替换为新实例
            ((List) menus.get(eventsViewID)).set(eventsListIdx, new Menu_CreateScenario_Events_List());

            // 设置搜索文本
            if (CFG.sSearch == null) {
                ((SliderMenu) ((List) menus.get(eventsViewID)).get(eventsListIdx))
                        .getMenuElement(0).setText("");
            } else {
                ((SliderMenu) ((List) menus.get(eventsViewID)).get(eventsListIdx))
                        .getMenuElement(0).setText(CFG.sSearch);
            }
        } catch (ReflectiveOperationException e) {
            CFG.exceptionStack(e);
        }
    }

    /**
     * 重建领袖选择列表。
     * 与 rebuildSelectDecisionList 结构相同，但替换为
     * Menu_CreateScenario_Events_SelectLeader_List。
     */
    public static void rebuildSelectLeaderList() {
        try {
            Field menusField = MenuManager.class.getDeclaredField("menus");
            menusField.setAccessible(true);
            List menus = (List) menusField.get(CFG.menuManager);
            int viewID = CFG.menuManager.getViewID();

            ((SliderMenu) ((List) menus.get(viewID)).get(1)).onBackPressed();
            ((List) menus.get(viewID)).set(1, new Menu_CreateScenario_Events_SelectLeader_List());

            if (CFG.sSearch == null) {
                ((SliderMenu) ((List) menus.get(viewID)).get(0)).getMenuElement(1).setText("");
            } else {
                ((SliderMenu) ((List) menus.get(viewID)).get(0)).getMenuElement(1).setText(CFG.sSearch);
            }
        } catch (ReflectiveOperationException e) {
            CFG.exceptionStack(e);
        }
    }

    /**
     * 运行自定义事件（使用默认玩家回合ID）。
     */
    public static void runMyEvent(String eventTag) {
        runMyEvent(CFG.PLAYER_TURNID, eventTag);
    }

    /**
     * 运行自定义事件。
     * 遍历事件列表，找到匹配eventTag的事件，添加到文明的运行队列。
     */
    public static void runMyEvent(int civID, String eventTag) {
        for (int i = 0; i < CFG.eventsManager.eventsGD.lEvents.size(); i++) {
            Event_GameData event = (Event_GameData) CFG.eventsManager.eventsGD.lEvents.get(i);
            if (eventTag.equals(event.getEventTag())) {
                CFG.game.getCiv(civID).addEventToRunID(i);
                event.setWasFired(!event.getRepeatable());
                break;
            }
        }
    }

    /**
     * 设置自定义视图（核心菜单注册方法）。
     * 通过反射动态注册菜单到 MenuManager。
     * 1. 重置Hover、隐藏键盘
     * 2. 保存当前viewID到fromViewID
     * 3. 读取第一个菜单类的xMenu字段判断是否已注册
     * 4. 如果xMenu==-1：调用addMenu注册新菜单，设置xMenu值
     * 5. 如果xMenu!=-1：替换已有菜单实例
     * 6. 设置viewID到xMenu值，设置toViewID，调用updateViewID
     */
    @SafeVarargs
    public static void setMyView(Class<? extends SliderMenu>... menuClasses) {
        try {
            CFG.menuManager.resetHoverActive();

            // 隐藏键盘
            Field keyboardField = MenuManager.class.getDeclaredField("keyboard");
            keyboardField.setAccessible(true);
            SliderMenu keyboard = (SliderMenu) keyboardField.get(CFG.menuManager);
            keyboard.setVisible(false);

            // 保存fromViewID
            Field fromViewIDField = MenuManager.class.getDeclaredField("fromViewID");
            fromViewIDField.setAccessible(true);
            fromViewIDField.setInt(CFG.menuManager, CFG.menuManager.getViewID());

            // 获取viewID字段
            Field viewIDField = MenuManager.class.getDeclaredField("viewID");
            viewIDField.setAccessible(true);

            // 获取第一个菜单类的xMenu字段
            Field xMenuField = menuClasses[0].getField("xMenu");
            int xMenuValue = xMenuField.getInt(null);

            if (xMenuValue == -1) {
                // 首次注册：通过addMenu方法注册
                Method addMenuMethod = MenuManager.class.getDeclaredMethod("addMenu", SliderMenu.class);
                addMenuMethod.setAccessible(true);

                // 创建第一个菜单实例并注册
                Constructor<?> ctor0 = menuClasses[0].getDeclaredConstructor();
                ctor0.setAccessible(true);
                SliderMenu firstMenu = (SliderMenu) ctor0.newInstance();
                int newViewID = (Integer) addMenuMethod.invoke(CFG.menuManager, firstMenu);
                xMenuValue = newViewID;
                xMenuField.setInt(null, xMenuValue);

                // 注册其余菜单
                for (int i = 1; i < menuClasses.length; i++) {
                    Constructor<?> ctor = menuClasses[i].getDeclaredConstructor();
                    ctor.setAccessible(true);
                    SliderMenu menu = (SliderMenu) ctor.newInstance();
                    CFG.menuManager.addNextMenuToView(xMenuValue, menu);
                }
            } else {
                // 已注册：替换菜单实例
                Field menusField = MenuManager.class.getDeclaredField("menus");
                menusField.setAccessible(true);
                List menus = (List) menusField.get(CFG.menuManager);
                List viewMenus = (List) menus.get(xMenuValue);

                for (int i = 0; i < menuClasses.length; i++) {
                    Constructor<?> ctor = menuClasses[i].getDeclaredConstructor();
                    ctor.setAccessible(true);
                    SliderMenu menu = (SliderMenu) ctor.newInstance();
                    viewMenus.set(i, menu);
                }
            }

            // 设置viewID
            viewIDField.setInt(CFG.menuManager, xMenuField.getInt(null));

            // 设置toViewID
            Field toViewIDField = MenuManager.class.getDeclaredField("toViewID");
            toViewIDField.setAccessible(true);
            toViewIDField.setInt(CFG.menuManager, viewIDField.getInt(CFG.menuManager));

            // 调用updateViewID
            Method updateViewIDMethod = MenuManager.class.getDeclaredMethod("updateViewID");
            updateViewIDMethod.setAccessible(true);
            updateViewIDMethod.invoke(CFG.menuManager);

            CFG.setRender_3(true);
        } catch (Exception e) {
            CFG.exceptionStack(e);
            CFG.menuManager.setViewID(Menu.eMAINMENU);
        }
    }

    /**
     * 统一省份人口。
     * 清除人口数据，将所有人口设为该省份所属文明的人口。
     */
    public static void unifiedPopulation(int provinceID) {
        Province province = CFG.game.getProvince(provinceID);
        Province_Population popData = province.getPopulationData();
        int totalPop = popData.getPopulation();
        popData.clearData();
        popData.setPopulationOfCivID(province.getCivID(), totalPop);
    }

    /**
     * 更新键盘操作绑定。
     * 根据当前viewID决定键盘的Save/Delete/Write回调。
     * 4种菜单状态 × 3个回调 = 12个匿名内部类。
     */
    public static void updateKeyboard_Actions() {
        try {
            // 获取 CREATE_SCENARIO_EVENTS viewID
            Field eventsField = MenuManager.class.getDeclaredField("CREATE_SCENARIO_EVENTS");
            eventsField.setAccessible(true);
            int currentViewID = CFG.menuManager.getViewID();
            int eventsViewID = eventsField.getInt(CFG.menuManager);

            if (currentViewID == eventsViewID) {
                // 事件列表状态
                if (!CFG.menuManager.getVisibleCreateScenario_Events_Edit()) {
                    // 非编辑模式：绑定事件列表搜索
                    CFG.keyboardSave = new CFG.Keyboard_Action() {
                        @Override
                        public void action() {
                            if (CFG.keyboardMessage.length() > 0) {
                                CFG.sSearch = CFG.keyboardMessage;
                                X.rebuildSelectEventsList();
                            } else {
                                CFG.sSearch = null;
                                X.rebuildSelectEventsList();
                            }
                        }
                    };
                    CFG.keyboardDelete = new CFG.Keyboard_Action() {
                        @Override
                        public void action() {
                            if (CFG.keyboardMessage.length() > 1) {
                                CFG.keyboardMessage = CFG.keyboardMessage.substring(0,
                                        CFG.keyboardMessage.length() - 1);
                            } else {
                                CFG.keyboardMessage = "";
                            }
                            if (CFG.keyboardMessage.length() > 0) {
                                CFG.sSearch = CFG.keyboardMessage;
                                X.rebuildSelectEventsList();
                            } else {
                                CFG.sSearch = null;
                                X.rebuildSelectEventsList();
                            }
                        }
                    };
                    CFG.keyboardWrite = new CFG.Keyboard_Action_Write() {
                        @Override
                        public void action(String s) {
                            CFG.keyboardMessage = CFG.keyboardMessage + s;
                            if (CFG.keyboardMessage.length() > 0) {
                                CFG.sSearch = CFG.keyboardMessage;
                                X.rebuildSelectEventsList();
                            } else {
                                CFG.sSearch = null;
                                X.rebuildSelectEventsList();
                            }
                        }
                    };
                }
                return;
            }

            // 获取 CREATE_SCENARIO_EVENTS_SELECTDECISION viewID
            Field decisionField = MenuManager.class.getDeclaredField("CREATE_SCENARIO_EVENTS_SELECTDECISION");
            decisionField.setAccessible(true);
            int decisionViewID = decisionField.getInt(CFG.menuManager);

            if (currentViewID == decisionViewID) {
                // 决策选择状态
                CFG.keyboardSave = new CFG.Keyboard_Action() {
                    @Override
                    public void action() {
                        if (CFG.keyboardMessage.length() > 0) {
                            CFG.sSearch = CFG.keyboardMessage;
                            X.rebuildSelectDecisionList();
                        } else {
                            CFG.sSearch = null;
                            X.rebuildSelectDecisionList();
                        }
                    }
                };
                CFG.keyboardDelete = new CFG.Keyboard_Action() {
                    @Override
                    public void action() {
                        if (CFG.keyboardMessage.length() > 1) {
                            CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                        } else {
                            CFG.keyboardMessage = "";
                        }
                        if (CFG.keyboardMessage.length() > 0) {
                            CFG.sSearch = CFG.keyboardMessage;
                            X.rebuildSelectDecisionList();
                        } else {
                            CFG.sSearch = null;
                            X.rebuildSelectDecisionList();
                        }
                    }
                };
                CFG.keyboardWrite = new CFG.Keyboard_Action_Write() {
                    @Override
                    public void action(String s) {
                        CFG.keyboardMessage = CFG.keyboardMessage + s;
                        if (CFG.keyboardMessage.length() > 0) {
                            CFG.sSearch = CFG.keyboardMessage;
                            X.rebuildSelectDecisionList();
                        } else {
                            CFG.sSearch = null;
                            X.rebuildSelectDecisionList();
                        }
                    }
                };
                return;
            }

            // 获取 CREATE_SCENARIO_EVENTS_SELECTEVENT viewID
            Field selectEventField = MenuManager.class.getDeclaredField("CREATE_SCENARIO_EVENTS_SELECTEVENT");
            selectEventField.setAccessible(true);
            int selectEventViewID = selectEventField.getInt(CFG.menuManager);

            if (currentViewID == selectEventViewID) {
                // 事件选择状态
                CFG.keyboardSave = new CFG.Keyboard_Action() {
                    @Override
                    public void action() {
                        if (CFG.keyboardMessage.length() > 0) {
                            CFG.sSearch = CFG.keyboardMessage;
                            X.rebuildSelectEvents2List();
                        } else {
                            CFG.sSearch = null;
                            X.rebuildSelectEvents2List();
                        }
                    }
                };
                CFG.keyboardDelete = new CFG.Keyboard_Action() {
                    @Override
                    public void action() {
                        if (CFG.keyboardMessage.length() > 1) {
                            CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                        } else {
                            CFG.keyboardMessage = "";
                        }
                        if (CFG.keyboardMessage.length() > 0) {
                            CFG.sSearch = CFG.keyboardMessage;
                            X.rebuildSelectEvents2List();
                        } else {
                            CFG.sSearch = null;
                            X.rebuildSelectEvents2List();
                        }
                    }
                };
                CFG.keyboardWrite = new CFG.Keyboard_Action_Write() {
                    @Override
                    public void action(String s) {
                        CFG.keyboardMessage = CFG.keyboardMessage + s;
                        if (CFG.keyboardMessage.length() > 0) {
                            CFG.sSearch = CFG.keyboardMessage;
                            X.rebuildSelectEvents2List();
                        } else {
                            CFG.sSearch = null;
                            X.rebuildSelectEvents2List();
                        }
                    }
                };
                return;
            }

            // 领袖选择状态
            if (currentViewID == Menu_CreateScenario_Events_SelectLeader.xMenu) {
                CFG.keyboardSave = new CFG.Keyboard_Action() {
                    @Override
                    public void action() {
                        if (CFG.keyboardMessage.length() > 0) {
                            CFG.sSearch = CFG.keyboardMessage;
                            X.rebuildSelectLeaderList();
                        } else {
                            CFG.sSearch = null;
                            X.rebuildSelectLeaderList();
                        }
                    }
                };
                CFG.keyboardDelete = new CFG.Keyboard_Action() {
                    @Override
                    public void action() {
                        if (CFG.keyboardMessage.length() > 1) {
                            CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                        } else {
                            CFG.keyboardMessage = "";
                        }
                        if (CFG.keyboardMessage.length() > 0) {
                            CFG.sSearch = CFG.keyboardMessage;
                            X.rebuildSelectLeaderList();
                        } else {
                            CFG.sSearch = null;
                            X.rebuildSelectLeaderList();
                        }
                    }
                };
                CFG.keyboardWrite = new CFG.Keyboard_Action_Write() {
                    @Override
                    public void action(String s) {
                        CFG.keyboardMessage = CFG.keyboardMessage + s;
                        if (CFG.keyboardMessage.length() > 0) {
                            CFG.sSearch = CFG.keyboardMessage;
                            X.rebuildSelectLeaderList();
                        } else {
                            CFG.sSearch = null;
                            X.rebuildSelectLeaderList();
                        }
                    }
                };
            }
        } catch (ReflectiveOperationException e) {
            CFG.exceptionStack(e);
        }
    }

    /** 空方法，与SMALI中的虚方法l()对应 */
    public void l() {
    }
}
