package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;

import java.util.ArrayList;

/**
 * 自动化功能侧边弹出菜单，带保存/返回机制。
 */
public class Menu_InGame_AutoActions extends SliderMenu {

        // 临时快照状态
        public static boolean tempAssimilate;
        public static boolean tempFestival;
        public static boolean tempBuilding;
        public static boolean tempInvest;

        public static boolean tempBuildFarm;
        public static boolean tempBuildWorkshop;
        public static boolean tempBuildArmoury;
        public static boolean tempBuildLibrary;
        public static boolean tempBuildSupply;
        public static boolean tempBuildTower;
        public static boolean tempBuildFort;
        public static boolean tempBuildPort;

        /** 从全局管理中读取并覆盖快照 */
        public static void loadSnapshot() {
                tempAssimilate = ShunijiAutoManager.autoAssimilate;
                tempFestival = ShunijiAutoManager.autoFestival;
                tempBuilding = ShunijiAutoManager.autoBuilding;
                tempInvest = ShunijiAutoManager.autoInvest;

                tempBuildFarm = ShunijiAutoManager.buildFarm;
                tempBuildWorkshop = ShunijiAutoManager.buildWorkshop;
                tempBuildArmoury = ShunijiAutoManager.buildArmoury;
                tempBuildLibrary = ShunijiAutoManager.buildLibrary;
                tempBuildSupply = ShunijiAutoManager.buildSupply;
                tempBuildTower = ShunijiAutoManager.buildTower;
                tempBuildFort = ShunijiAutoManager.buildFort;
                tempBuildPort = ShunijiAutoManager.buildPort;
        }

        /** 将快照保存到全局管理 */
        public static void saveSnapshot() {
                ShunijiAutoManager.autoAssimilate = tempAssimilate;
                ShunijiAutoManager.autoFestival = tempFestival;
                ShunijiAutoManager.autoBuilding = tempBuilding;
                ShunijiAutoManager.autoInvest = tempInvest;

                ShunijiAutoManager.buildFarm = tempBuildFarm;
                ShunijiAutoManager.buildWorkshop = tempBuildWorkshop;
                ShunijiAutoManager.buildArmoury = tempBuildArmoury;
                ShunijiAutoManager.buildLibrary = tempBuildLibrary;
                ShunijiAutoManager.buildSupply = tempBuildSupply;
                ShunijiAutoManager.buildTower = tempBuildTower;
                ShunijiAutoManager.buildFort = tempBuildFort;
                ShunijiAutoManager.buildPort = tempBuildPort;
        }

        public Menu_InGame_AutoActions() {
                ArrayList<MenuElement> menuElements = new ArrayList<>();
                int menuWidth = CFG.CIV_INFO_MENU_WIDTH * 2;
                int tY = CFG.PADDING;
                int tX = CFG.PADDING;
                int btnWidth = menuWidth - CFG.PADDING * 2;
                int subTX = CFG.PADDING + 30;

                menuElements.add(new Button_Game_Checkbox(CFG.langManager.get("AutoAssimilate"), -1, tX, tY, btnWidth,
                                true,
                                tempAssimilate));
                tY += menuElements.get(menuElements.size() - 1).getHeight();

                menuElements.add(new Button_Game_Checkbox(CFG.langManager.get("AutoFestival"), -1, tX, tY, btnWidth,
                                true,
                                tempFestival));
                tY += menuElements.get(menuElements.size() - 1).getHeight();

                menuElements.add(new Button_Game_Checkbox(CFG.langManager.get("AutoBuilding"), -1, tX, tY, btnWidth,
                                true,
                                tempBuilding));
                tY += menuElements.get(menuElements.size() - 1).getHeight();

                if (tempBuilding) {
                        int subBtnWidth2 = (menuWidth - CFG.PADDING - 30 - CFG.PADDING) / 2; // 两列，中间相隔 PADDING
                        int subTX2 = subTX + subBtnWidth2 + CFG.PADDING; // 第二列的 X 坐标

                        menuElements.add(new Button_Game_Checkbox(CFG.langManager.get("AutoBuildFarm"), -1, subTX, tY,
                                        subBtnWidth2,
                                        true, tempBuildFarm));
                        menuElements.add(new Button_Game_Checkbox(CFG.langManager.get("AutoBuildWorkshop"), -1, subTX2,
                                        tY,
                                        subBtnWidth2, true, tempBuildWorkshop));
                        tY += menuElements.get(menuElements.size() - 1).getHeight();

                        menuElements.add(
                                        new Button_Game_Checkbox(CFG.langManager.get("AutoBuildArmoury"), -1, subTX, tY,
                                                        subBtnWidth2, true, tempBuildArmoury));
                        menuElements.add(new Button_Game_Checkbox(CFG.langManager.get("AutoBuildLibrary"), -1, subTX2,
                                        tY,
                                        subBtnWidth2, true, tempBuildLibrary));
                        tY += menuElements.get(menuElements.size() - 1).getHeight();

                        menuElements.add(new Button_Game_Checkbox(CFG.langManager.get("AutoBuildSupply"), -1, subTX, tY,
                                        subBtnWidth2, true, tempBuildSupply));
                        menuElements.add(new Button_Game_Checkbox(CFG.langManager.get("AutoBuildTower"), -1, subTX2, tY,
                                        subBtnWidth2, true, tempBuildTower));
                        tY += menuElements.get(menuElements.size() - 1).getHeight();

                        menuElements.add(new Button_Game_Checkbox(CFG.langManager.get("AutoBuildFort"), -1, subTX, tY,
                                        subBtnWidth2, true, tempBuildFort));
                        menuElements.add(new Button_Game_Checkbox(CFG.langManager.get("AutoBuildPort"), -1, subTX2, tY,
                                        subBtnWidth2, true, tempBuildPort));
                        tY += menuElements.get(menuElements.size() - 1).getHeight();
                }

                menuElements.add(
                                new Button_Game_Checkbox(CFG.langManager.get("AutoInvest"), -1, tX, tY, btnWidth, true,
                                                tempInvest));
                tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;

                // 底部操作按钮
                menuElements
                                .add(new Button_FlagActionSliderStyle(CFG.langManager.get("AutoActionsBack"), -1,
                                                CFG.PADDING, tY,
                                                (btnWidth - CFG.PADDING) / 2, true) {
                                        @Override
                                        protected int getWidth() {
                                                return (Menu_InGame_AutoActions.this.getWidth() - CFG.PADDING * 3) / 2;
                                        }
                                });

                menuElements
                                .add(new Button_FlagActionSliderStyle(CFG.langManager.get("AutoActionsSave"), -1,
                                                CFG.PADDING, tY,
                                                (btnWidth - CFG.PADDING) / 2, true) {
                                        @Override
                                        protected int getPosX() {
                                                return Menu_InGame_AutoActions.this.getWidth() / 2 + CFG.PADDING / 2;
                                        }

                                        @Override
                                        protected int getWidth() {
                                                return (Menu_InGame_AutoActions.this.getWidth() - CFG.PADDING * 3) / 2;
                                        }
                                });
                tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;

                int tempMenuPosY = ImageManager.getImage(Images.top_left2).getHeight() + CFG.PADDING * 2
                                + CFG.BUTTON_HEIGHT * 3 / 5;
                this.initMenu(
                                new SliderMenuTitle(CFG.langManager.get("AutoActions"), CFG.BUTTON_HEIGHT * 3 / 5, true,
                                                true) {
                                        @Override
                                        protected void draw(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY,
                                                        int nWidth,
                                                        boolean sliderMenuIsActive) {
                                                ImageManager.getImage(Images.dialog_title).draw2(oSB,
                                                                nPosX - 2 + iTranslateX,
                                                                nPosY - this.getHeight()
                                                                                - ImageManager.getImage(
                                                                                                Images.dialog_title)
                                                                                                .getHeight(),
                                                                nWidth + 4 - ImageManager.getImage(Images.dialog_title)
                                                                                .getWidth(),
                                                                this.getHeight());
                                                ImageManager.getImage(Images.dialog_title).draw2(oSB,
                                                                nPosX + nWidth + 2
                                                                                - ImageManager.getImage(
                                                                                                Images.dialog_title)
                                                                                                .getWidth()
                                                                                + iTranslateX,
                                                                nPosY - this.getHeight()
                                                                                - ImageManager.getImage(
                                                                                                Images.dialog_title)
                                                                                                .getHeight(),
                                                                ImageManager.getImage(Images.dialog_title).getWidth(),
                                                                this.getHeight(), true, false);
                                                oSB.setColor(new Color(0.11372549f, 0.5372549f, 0.07058824f, 0.165f));
                                                ImageManager.getImage(Images.line_32_off1).draw(oSB,
                                                                nPosX + iTranslateX,
                                                                nPosY - this.getHeight() + 2
                                                                                - ImageManager.getImage(
                                                                                                Images.line_32_off1)
                                                                                                .getHeight(),
                                                                nWidth, this.getHeight() - 2, false, true);
                                                oSB.setColor(new Color(0.11372549f, 0.5372549f, 0.07058824f, 0.375f));
                                                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + iTranslateX,
                                                                nPosY - this.getHeight() * 2 / 3
                                                                                - ImageManager.getImage(Images.gradient)
                                                                                                .getHeight(),
                                                                nWidth, this.getHeight() * 2 / 3, false, true);
                                                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
                                                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + iTranslateX,
                                                                nPosY - CFG.PADDING
                                                                                - ImageManager.getImage(Images.gradient)
                                                                                                .getHeight(),
                                                                nWidth,
                                                                CFG.PADDING, false, true);
                                                oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
                                                ImageManager.getImage(Images.pix255_255_255).draw(oSB,
                                                                nPosX + iTranslateX,
                                                                nPosY - 1 - ImageManager.getImage(Images.pix255_255_255)
                                                                                .getHeight(),
                                                                nWidth, 1);
                                                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.55f));
                                                ImageManager.getImage(Images.line_32_off1).draw(oSB,
                                                                nPosX + iTranslateX,
                                                                nPosY - 2 - ImageManager.getImage(Images.line_32_off1)
                                                                                .getHeight(),
                                                                nWidth, 1);
                                                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.8f));
                                                ImageManager.getImage(Images.line_32_off1).draw(oSB,
                                                                nPosX + iTranslateX,
                                                                nPosY - 1 - ImageManager.getImage(Images.line_32_off1)
                                                                                .getHeight(),
                                                                nWidth, 1);
                                                oSB.setColor(Color.WHITE);
                                                CFG.fontMain.getData().setScale(0.8f);
                                                CFG.drawText(oSB, this.getText(),
                                                                nPosX + (int) ((float) nWidth
                                                                                - (float) this.getTextWidth() * 0.8f)
                                                                                / 2 + iTranslateX,
                                                                2 + nPosY - this.getHeight()
                                                                                + (int) ((float) this.getHeight()
                                                                                                - (float) this.getTextHeight()
                                                                                                                * 0.8f)
                                                                                                / 2,
                                                                Color.WHITE);
                                                CFG.fontMain.getData().setScale(1.0f);
                                        }
                                },
                                CFG.GAME_WIDTH / 2 - menuWidth / 2,
                                tempMenuPosY,
                                menuWidth,
                                Math.min(tY, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 2),
                                menuElements,
                                true, true);
                Menu_InGame_OfferAlliance.lTime = System.currentTimeMillis();
        }

        @Override
        protected final void actionElement(int iID) {
                // "保存开启" 按钮
                if (iID == this.getMenuElementsSize() - 1) {
                        saveSnapshot();
                        this.setVisible(false);
                        CFG.toast.setInView(CFG.langManager.get("AutoActionsSaved"), CFG.COLOR_TEXT_MODIFIER_POSITIVE);
                        return;
                }

                // "返回" 按钮
                if (iID == this.getMenuElementsSize() - 2) {
                        this.setVisible(false);
                        return;
                }

                // 处理 Checkbox 点击
                if (!tempBuilding) {
                        switch (iID) {
                                case 0:
                                        tempAssimilate = !tempAssimilate;
                                        break;
                                case 1:
                                        tempFestival = !tempFestival;
                                        break;
                                case 2:
                                        tempBuilding = !tempBuilding;
                                        break;
                                case 3:
                                        tempInvest = !tempInvest;
                                        break;
                        }
                } else {
                        switch (iID) {
                                case 0:
                                        tempAssimilate = !tempAssimilate;
                                        break;
                                case 1:
                                        tempFestival = !tempFestival;
                                        break;
                                case 2:
                                        tempBuilding = !tempBuilding;
                                        break;
                                case 3:
                                        tempBuildFarm = !tempBuildFarm;
                                        break;
                                case 4:
                                        tempBuildWorkshop = !tempBuildWorkshop;
                                        break;
                                case 5:
                                        tempBuildArmoury = !tempBuildArmoury;
                                        break;
                                case 6:
                                        tempBuildLibrary = !tempBuildLibrary;
                                        break;
                                case 7:
                                        tempBuildSupply = !tempBuildSupply;
                                        break;
                                case 8:
                                        tempBuildTower = !tempBuildTower;
                                        break;
                                case 9:
                                        tempBuildFort = !tempBuildFort;
                                        break;
                                case 10:
                                        tempBuildPort = !tempBuildPort;
                                        break;
                                case 11:
                                        tempInvest = !tempInvest;
                                        break;
                        }
                }

                // 所有 Checkbox 点击后，重建此菜单以刷新 UI 状态
                try {
                        java.lang.reflect.Method method = CFG.menuManager.getClass()
                                        .getDeclaredMethod("rebuildInGame_AutoActions");
                        method.invoke(CFG.menuManager);
                } catch (Exception e) {
                        CFG.exceptionStack(e);
                }
        }

        @Override
        protected void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
                if (Menu_InGame_OfferAlliance.lTime + 200L >= System.currentTimeMillis()) {
                        Rectangle clipBounds = new Rectangle(this.getPosX() - 2, CFG.GAME_HEIGHT - this.getPosY(),
                                        this.getWidth() + 4, -((int) ((float) (this.getHeight() + CFG.PADDING)
                                                        * ((float) (System.currentTimeMillis()
                                                                        - Menu_InGame_OfferAlliance.lTime) / 200.0f))));
                        oSB.flush();
                        ScissorStack.pushScissors(clipBounds);
                        oSB.setColor(Color.WHITE);
                        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() - 2 + iTranslateX,
                                        this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight()
                                                        + iTranslateY,
                                        this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth()
                                                        + 4,
                                        this.getHeight() + CFG.PADDING, false, true);
                        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB,
                                        this.getPosX() + 2 + this.getWidth()
                                                        - ImageManager.getImage(Images.new_game_top_edge).getWidth()
                                                        + iTranslateX,
                                        this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight()
                                                        + iTranslateY,
                                        ImageManager.getImage(Images.new_game_top_edge).getWidth(),
                                        this.getHeight() + CFG.PADDING, true,
                                        true);
                        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
                        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + 2 + iTranslateX,
                                        this.getPosY() - ImageManager.getImage(Images.gradient).getHeight()
                                                        + iTranslateY,
                                        this.getWidth() - 4, this.getHeight() / 4);
                        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + 2 + iTranslateX,
                                        this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight()
                                                        + iTranslateY,
                                        this.getWidth() - 4, 1);
                        oSB.setColor(Color.WHITE);
                        this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
                        oSB.setColor(Color.WHITE);
                        CFG.setRender_3(true);
                        this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
                } else {
                        oSB.setColor(Color.WHITE);
                        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() - 2 + iTranslateX,
                                        this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight()
                                                        + iTranslateY,
                                        this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth()
                                                        + 4,
                                        this.getHeight() + CFG.PADDING, false, true);
                        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB,
                                        this.getPosX() + 2 + this.getWidth()
                                                        - ImageManager.getImage(Images.new_game_top_edge).getWidth()
                                                        + iTranslateX,
                                        this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight()
                                                        + iTranslateY,
                                        ImageManager.getImage(Images.new_game_top_edge).getWidth(),
                                        this.getHeight() + CFG.PADDING, true,
                                        true);
                        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
                        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + 2 + iTranslateX,
                                        this.getPosY() - ImageManager.getImage(Images.gradient).getHeight()
                                                        + iTranslateY,
                                        this.getWidth() - 4, this.getHeight() / 4);
                        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + 2 + iTranslateX,
                                        this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight()
                                                        + iTranslateY,
                                        this.getWidth() - 4, 1);
                        oSB.setColor(Color.WHITE);
                        this.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
                        this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
                        oSB.setColor(Color.WHITE);
                        this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
                }
        }
}
