//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.JsonValue;
import java.util.ArrayList;

public class Menu_Multiplayer_JoinRoom extends SliderMenu {
    private String sRoomName = "";
    private String sPassword = "";
    private String sNickname = "";
    JsonValue room;

    protected Menu_Multiplayer_JoinRoom() {
        this.room = (JsonValue)CFG.manager.selectedRoom.get();
        int tempW = (int)((float)CFG.CIV_INFO_MENU_WIDTH * 1.25F);
        ArrayList<MenuElement> menuElements = new ArrayList();
        int tY = CFG.PADDING;
        menuElements.add(new Button_New_Game_Players_Special(this.sRoomName, CFG.PADDING * 2, CFG.PADDING, tY, tempW - CFG.PADDING * 2 - 2, this.room == null) {
            protected String getTextToDraw() {
                if (Menu_Multiplayer_JoinRoom.this.room == null) {
                    CFG.manager.setRoomName(super.getText());
                    return Menu_Multiplayer_JoinRoom.this.sRoomName + ": " + super.getText();
                } else {
                    CFG.manager.setRoomName(((JsonValue)CFG.manager.selectedRoom.get()).get(0).asString());
                    return Menu_Multiplayer_JoinRoom.this.sRoomName + ": " + CFG.manager.getRoomName();
                }
            }
        });
        int var4;
        menuElements.add(new Button_New_Game_Players_Special(this.sPassword, CFG.PADDING * 2, CFG.PADDING, var4 = tY + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING, tempW - CFG.PADDING * 2 - 2, this.room == null ? true : ((JsonValue)CFG.manager.selectedRoom.get()).get(2).asInt() == 1) {
            protected String getTextToDraw() {
                CFG.manager.setPassword(super.getText());
                return Menu_Multiplayer_JoinRoom.this.sPassword + ": " + super.getText();
            }
        });
        menuElements.add(new Button_New_Game_Players_Special(CFG.manager.getNickname() != null ? CFG.manager.getNickname() : this.sNickname, CFG.PADDING * 2, CFG.PADDING, tY = var4 + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING, tempW - CFG.PADDING * 2 - 2, true) {
            protected String getTextToDraw() {
                CFG.manager.setNickname(super.getText());
                return Menu_Multiplayer_JoinRoom.this.sNickname + ": " + super.getText();
            }
        });
        int var6;
        menuElements.add(new Button_New_Game_Players((String)null, -1, CFG.PADDING, var6 = tY + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING, tempW - CFG.PADDING * 2 - 2, true));
        menuElements.add(new Button_New_Game_Players((String)null, -1, CFG.PADDING, var6 + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING, tempW - CFG.PADDING * 2 - 2, true));
        this.initMenu(new SliderMenuTitle((String)null, CFG.BUTTON_HEIGHT * 3 / 4, false, false) {
            protected void draw(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.new_game_top_edge_title).draw2(oSB, Menu_Multiplayer_JoinRoom.this.getPosX(), Menu_Multiplayer_JoinRoom.this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_title).getHeight() - this.getHeight(), (Menu_Multiplayer_JoinRoom.this.getWidth() + 2) / 2, this.getHeight(), false, false);
                ImageManager.getImage(Images.new_game_top_edge_title).draw2(oSB, Menu_Multiplayer_JoinRoom.this.getPosX() - 2 + iTranslateX + (Menu_Multiplayer_JoinRoom.this.getWidth() + 2) / 2, Menu_Multiplayer_JoinRoom.this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_title).getHeight() - this.getHeight(), (Menu_Multiplayer_JoinRoom.this.getWidth() + 2) / 2, this.getHeight(), true, false);
                oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.425F));
                ImageManager.getImage(Images.gradient).draw(oSB, Menu_Multiplayer_JoinRoom.this.getPosX() + iTranslateX, Menu_Multiplayer_JoinRoom.this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() - this.getHeight() * 3 / 4, Menu_Multiplayer_JoinRoom.this.getWidth(), this.getHeight() * 3 / 4, false, true);
                oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
                ImageManager.getImage(Images.gradient).draw(oSB, Menu_Multiplayer_JoinRoom.this.getPosX() + iTranslateX, Menu_Multiplayer_JoinRoom.this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() - CFG.PADDING, Menu_Multiplayer_JoinRoom.this.getWidth(), CFG.PADDING, false, true);
                oSB.setColor(new Color(0.451F, 0.329F, 0.11F, 1.0F));
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, Menu_Multiplayer_JoinRoom.this.getPosX() + iTranslateX, Menu_Multiplayer_JoinRoom.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), Menu_Multiplayer_JoinRoom.this.getWidth());
                oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.9F));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, Menu_Multiplayer_JoinRoom.this.getPosX() + iTranslateX, Menu_Multiplayer_JoinRoom.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight(), Menu_Multiplayer_JoinRoom.this.getWidth(), 1);
                oSB.setColor(Color.WHITE);
                CFG.fontMain.getData().setScale(0.75F);
                CFG.drawText(oSB, this.getText(), nPosX + nWidth / 2 - (int)((float)this.getTextWidth() * 0.75F / 2.0F) + iTranslateX, nPosY - this.getHeight() + this.getHeight() / 2 + 1 - (int)((float)this.getTextHeight() * 0.75F / 2.0F), CFG.COLOR_TEXT_MODIFIER_NEUTRAL);
                CFG.fontMain.getData().setScale(1.0F);
            }
        }, CFG.GAME_WIDTH / 2 - tempW / 2, CFG.GAME_HEIGHT / 3, tempW, Math.min(((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING, CFG.GAME_HEIGHT - (CFG.BUTTON_HEIGHT * 2 + CFG.PADDING * 4 + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT * 3 / 4) - CFG.BUTTON_HEIGHT - CFG.PADDING * 3), menuElements);
        this.updateLanguage();
    }

    protected void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }

    }

    protected void updateLanguage() {
        this.sRoomName = CFG.langManager.get("RoomName");
        this.sPassword = CFG.langManager.get("Password");
        this.sNickname = CFG.langManager.get("Nickname");
        this.getTitle().setText(CFG.langManager.get("JoinARoom"));
        this.getMenuElement(3).setText(CFG.langManager.get("Join"));
        this.getMenuElement(4).setText(CFG.langManager.get("Back"));
    }

    protected void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        ImageManager.getImage(Images.new_game_top_edge_line).draw2(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line).getHeight() + iTranslateY, this.getWidth() + 2, this.getHeight(), true, true);
        super.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getHeight(), this.getWidth());
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4F));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() + this.getHeight(), this.getWidth(), 1);
        oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() + this.getHeight(), this.getWidth() + 2);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 1.0F));
        ImageManager.getImage(Images.line_11).draw(oSB, this.getPosX(), this.getPosY(), 1, this.getHeight());
        oSB.setColor(Color.WHITE);
    }

    protected void actionElement(int iID) {
        switch (iID) {
            case 0, 2, 1:
                CFG.showKeyboard();
                return;
            case 3:
                CFG.manager.joinRoom();
                return;
            case 4:
                CFG.menuManager.setViewID(Menu.eMAINMENU);
            default:
        }
    }
}
