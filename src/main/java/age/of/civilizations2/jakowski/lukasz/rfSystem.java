package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.utils.GdxRuntimeException;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

import static age.of.civilizations2.jakowski.lukasz.CFG.menuManager;


public class rfSystem {
    public boolean enableFluctlight;
    public static rfSystem INSTANCE = new rfSystem();
    public ArrayList<Image> bgImages = new ArrayList<>();
    public int background;
    public float backgroundAlpha = 1.00f;
    public Thread bgThread;

    public rfSystem() {
        enableFluctlight = Gdx.files.internal("Rainfall/Fluctlight").exists();
        loadBG();
    }

    public static void changePlayerCiv(int civID) {
        Player player = CFG.game.getPlayer(CFG.PLAYER_TURNID);
        player.setCivID(civID);
        int tempID = CFG.game.getCiv(civID).getCapitalProvinceID();
        CFG.map.getMapCoordinates().centerToProvinceID(tempID);
        CFG.game.setActiveProvinceID(tempID);
        CFG.toast.setInView(CFG.game.getCiv(civID).getCivName());
        player.loadPlayersFlag();
        CFG.gameAction.buildFogOfWar(CFG.PLAYER_TURNID);
        if (CFG.FOG_OF_WAR == 2) {
            CFG.game.getPlayer(CFG.PLAYER_TURNID).buildMetProvincesAndCivs();
        }
    }

    //FROM X SYSTEM
    // type0    标题
    // type1    内容/列表
    @SafeVarargs
    public static void setMyView(Class<? extends SliderMenu>... types) {
        try {
            menuManager.resetHoverActive();
            // CFG.menuManager.keyboard.setVisible(false);
            final Field keyboardField = MenuManager.class.getDeclaredField("keyboard");
            keyboardField.setAccessible(true);
            ((SliderMenu) keyboardField.get(menuManager)).setVisible(false);
            // CFG.menuManager.fromViewID = CFG.menuManager.viewID;
            final Field fromViewIDField = MenuManager.class.getDeclaredField("fromViewID");
            fromViewIDField.setAccessible(true);
            fromViewIDField.setInt(menuManager, menuManager.getViewID());
            // CFG.menuManager.viewID = CFG.menuManager.getViewID(eMenu);
            final Field viewIDField = MenuManager.class.getDeclaredField("viewID");
            viewIDField.setAccessible(true);
            final Class<? extends SliderMenu> type = types[0];
            final Field menuField = type.getField("CustomMenuID");
            int menuID = menuField.getInt(null);
            if (menuID == -1) {
                final Method addMenuMethod = MenuManager.class.getDeclaredMethod("addMenu", SliderMenu.class);
                addMenuMethod.setAccessible(true);
                menuID = (Integer) addMenuMethod.invoke(menuManager, type.getDeclaredConstructor().newInstance());
                menuField.setInt(null, menuID);
                for (int i = 1; i < types.length; i++) {
                    menuManager.addNextMenuToView(menuID, types[i].getDeclaredConstructor().newInstance());
                }
            } else {
                final Field menusField = MenuManager.class.getDeclaredField("menus");
                menusField.setAccessible(true);
                final List<SliderMenu> menuList = ((List<List<SliderMenu>>) menusField.get(menuManager)).get(menuID);
                for (int i = 0; i < types.length; i++) {
                    menuList.set(i, types[i].getDeclaredConstructor().newInstance());
                }
            }
            viewIDField.setInt(menuManager, menuField.getInt(null));
            // CFG.menuManager.toViewID = CFG.menuManager.viewID;
            final Field toViewIDField = MenuManager.class.getDeclaredField("toViewID");
            toViewIDField.setAccessible(true);
            toViewIDField.setInt(menuManager, viewIDField.getInt(menuManager));
            // CFG.menuManager.updateViewID();
            final Method updateViewIDMethod = MenuManager.class.getDeclaredMethod("updateViewID");
            updateViewIDMethod.setAccessible(true);
            updateViewIDMethod.invoke(menuManager);
            CFG.setRender_3(true);
        } catch (Exception e) {
            Gdx.app.log("AoC","setMyView ERROR",e);
            menuManager.setViewID(Menu.eMAINMENU);
        }
    }

    public void loadBG() {
        FileHandle folder = Gdx.files.internal("UI");
        if (folder.isDirectory()) {
            //Gdx.app.log("AoC", "isDirectory true");
            for (FileHandle fileHandle : folder.list()) {
                Gdx.app.log("AoC", "bg fn " + fileHandle.name());
                if (fileHandle.name().startsWith("StartBG")) {
                    Gdx.app.log("AoC", "Load BG " + fileHandle.name());
                    bgImages.add(new Image(new Texture(fileHandle)));
                }
            }
        }
        if (bgImages.isEmpty()) {
            Gdx.app.log("AoC", "WTF BG IS EMPTY!!!!!");
        } else {
            bgThread = new Thread(new Runnable() {
                @Override
                public void run() {
                    while (true) {
                        rfSystem.this.background = ThreadLocalRandom.current().nextInt(0, rfSystem.this.bgImages.size() - 1);
                        backgroundAlpha = 0.0f;
                        while (backgroundAlpha < 1.0f) {
                            try {
                                TimeUnit.MILLISECONDS.sleep(10L);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                            backgroundAlpha += 0.01f;
                        }
                    }
                }
            });
        }
    }

    public static void loadFontMain() {
        if (CFG.fontMain != null) {
            CFG.fontMain.dispose();
            CFG.fontMain = null;
        }

        String sFont = CFG.langManager.get("font");
        if (sFont.equals("font")) {
            sFont = "rbold.ttf";
        }

        CFG.loadedRobotoFont = sFont.equals("rbold.ttf");
        FreeTypeFontGenerator genarator = null;

        try {
            genarator = new FreeTypeFontGenerator(Gdx.files.internal("game/fonts/" + sFont));
        } catch (GdxRuntimeException var3) {
            genarator = new FreeTypeFontGenerator(Gdx.files.internal("game/fonts/rbold.ttf"));
        }

        FreeTypeFontGenerator.FreeTypeFontParameter params = new FreeTypeFontGenerator.FreeTypeFontParameter();
        Gdx.app.log("AoC", CFG.langManager.get("charset"));
        //params.characters = langManager.get("charset");
        params.size = Math.max(CFG.settingsManager.FONT_MAIN_SIZE, 6);
        params.color = Color.WHITE;
        params.minFilter = Texture.TextureFilter.Linear;
        params.magFilter = Texture.TextureFilter.Linear;
        params.incremental = true;
        CFG.fontMain = genarator.generateFont(params);
        //genarator.dispose();
        CFG.glyphLayout.setText(CFG.fontMain, "AyӏdZOP38901ERLj");
        CFG.TEXT_HEIGHT = (int) CFG.glyphLayout.height;
        CFG.glyphLayout.setText(CFG.fontMain, CFG.langManager.get("charset"));
        CFG.glyphLayout.setText(CFG.fontMain, "AyӏdZOP38901ERLj");
        CFG.settingsManager.updateCitiesFontScale();
    }

    public void rebuildPoliticsView(int nCivId){
        Menu_InGame_Politics.iCivID = nCivId;
        if(Menu_InGame_Politics.menuID == -1){
            Menu_InGame_Politics.menuID = menuManager.addNextMenuToView(menuManager.INGAME,new Menu_InGame_Politics());
        }
        menuManager.menus.get(menuManager.INGAME).get(Menu_InGame_Politics.menuID).setVisible(false);
        int tPosX = (menuManager.menus.get(menuManager.INGAME).get(Menu_InGame_Politics.menuID)).getPosX();
        int tPosY = ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getPosY();
        int tWidth = ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getWidth();
        int tHeight = ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getHeight();
        ((List)menuManager.menus.get(menuManager.INGAME)).set(Menu_InGame_Politics.menuID, new Menu_InGame_Politics());
        if (tHeight > ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElement(((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElementsSize() - 1).getPosY() + ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElement(((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElementsSize() - 1).getHeight() + CFG.PADDING) {
            tHeight = ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElement(((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElementsSize() - 1).getPosY() + ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElement(((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElementsSize() - 1).getHeight() + CFG.PADDING;
        } else if (tHeight < ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElement(((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElementsSize() - 1).getPosY() + ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElement(((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElementsSize() - 1).getHeight() + CFG.PADDING) {
            tHeight = ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElement(((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElementsSize() - 1).getPosY() + ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElement(((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).getMenuElementsSize() - 1).getHeight() + CFG.PADDING;
        }

        ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).setPosX(tPosX);
        ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).setPosY(tPosY);
        ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).setWidth(tWidth);
        ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).setHeight(tHeight);
        ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).setVisible(true);
        menuManager.setOrderOfMenu(Menu_InGame_Politics.menuID);
        ((SliderMenu)((List)menuManager.menus.get(menuManager.INGAME)).get(Menu_InGame_Politics.menuID)).updateMenuElements_IsInView();
    }
}