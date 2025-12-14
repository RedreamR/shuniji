package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: C:\Users\NINGMEI\AppData\Local\Temp\BNZ.66cc499e33d818\classes.dex */
public class Menu_InGame_Politics extends SliderMenu {
    public static int iCivID;
    public static int menuID = -1;

    protected Menu_InGame_Politics() {
        ArrayList<MenuElement> menuElements = new ArrayList<>();
        int tempWidth = (int) (512.0F * CFG.GUI_SCALE) + CFG.PADDING * 2;
        if (tempWidth > CFG.GAME_WIDTH) {
            tempWidth = CFG.GAME_WIDTH - CFG.PADDING * 4;
        }
        int tY = CFG.PADDING;
        for (PoliticCategoryConfigData category : rfPolitics.INSTANCE.configData.categories) {
            menuElements.add(new Text_Scale(CFG.langManager.get(category.name), -1, 2, tY, tempWidth - 4, CFG.BUTTON_HEIGHT / 2, 0.75F) {
                protected int getWidth() {
                    return Menu_InGame_Politics.this.getElementW() * 2;
                }
            });
            ((MenuElement) menuElements.get(menuElements.size() - 1)).setClickable(false);
            tY += ((MenuElement) menuElements.get(menuElements.size() - 1)).getHeight();
            menuElements.add(new Button_FlagActionSliderStyle(CFG.langManager.get(category.politics.get(0).name), -1, 2, tY, (tempWidth - 4) / 2, true) {
                @Override
                protected void actionElement(int iID) {
                    CFG.toast.setInView(CFG.langManager.get("PoliticsApplied"),CFG.COLOR_TEXT_MODIFIER_POSITIVE);
                    rfPolitics.INSTANCE.applyPolitics(category.name + "#" + category.politics.get(0).name, CFG.game.getCiv(iCivID).civGameData);
                }
            });
            menuElements.add(new Button_FlagActionSliderStyle(CFG.langManager.get(category.politics.get(1).name), -1, 2 + (tempWidth - 4) / 2, tY, (tempWidth - 4) / 2, true) {
                @Override
                protected void actionElement(int iID) {
                    CFG.toast.setInView(CFG.langManager.get("PoliticsApplied"),CFG.COLOR_TEXT_MODIFIER_POSITIVE);
                    rfPolitics.INSTANCE.applyPolitics(category.name + "#" + category.politics.get(1).name, CFG.game.getCiv(iCivID).civGameData);
                }
            });
            tY += ((MenuElement) menuElements.get(menuElements.size() - 1)).getHeight();
            menuElements.add(new Button_FlagActionSliderStyle(CFG.langManager.get(category.politics.get(2).name), -1, 2, tY, (tempWidth - 4) / 2, true) {
                @Override
                protected void actionElement(int iID) {
                    CFG.toast.setInView(CFG.langManager.get("PoliticsApplied"),CFG.COLOR_TEXT_MODIFIER_POSITIVE);
                    rfPolitics.INSTANCE.applyPolitics(category.name + "#" + category.politics.get(2).name, CFG.game.getCiv(iCivID).civGameData);
                }
            });
            menuElements.add(new Button_FlagActionSliderStyle(CFG.langManager.get(category.politics.get(3).name), -1, 2 + (tempWidth - 4) / 2, tY, (tempWidth - 4) / 2, true) {
                @Override
                protected void actionElement(int iID) {
                    CFG.toast.setInView(CFG.langManager.get("PoliticsApplied"),CFG.COLOR_TEXT_MODIFIER_POSITIVE);
                    rfPolitics.INSTANCE.applyPolitics(category.name + "#" + category.politics.get(3).name, CFG.game.getCiv(iCivID).civGameData);
                }
            });
            tY += ((MenuElement) menuElements.get(menuElements.size() - 1)).getHeight();
        }

        menuElements.add(new Button_FlagActionSliderStyle(CFG.langManager.get("Close"), -1, CFG.PADDING, tY, CFG.BUTTON_WIDTH, true) {
            protected int getWidth() {
                return Menu_InGame_Politics.this.getElementW() * 2 - CFG.PADDING * 2;
            }
        });
        int i = ImageManager.getImage(Images.top_left2).getHeight() + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT * 3 / 5;
        this.initMenu(new SliderMenuTitle(CFG.langManager.get("Politics"), CFG.BUTTON_HEIGHT * 3 / 5, true, true) {
            protected void draw(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX - 2 + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), nWidth + 4 - ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight());
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + nWidth + 2 - ImageManager.getImage(Images.dialog_title).getWidth() + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight(), true, false);
                oSB.setColor(new Color(0.49803922F, 0.16470589F, 0.16470589F, 0.165F));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, this.getHeight() - 2, false, true);
                oSB.setColor(new Color(0.49803922F, 0.16470589F, 0.16470589F, 0.375F));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() * 2 / 3 - ImageManager.getImage(Images.gradient).getHeight(), nWidth, this.getHeight() * 2 / 3, false, true);
                oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + iTranslateX, nPosY - CFG.PADDING - ImageManager.getImage(Images.gradient).getHeight(), nWidth, CFG.PADDING, false, true);
                oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, 1);
                oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + iTranslateX, nPosY - 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, 1);
                oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.8F));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, 1);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.45F));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, 1);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth - nWidth / 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, 1, true, false);
                oSB.setColor(Color.WHITE);
                ImageManager.getImage(Images.diplo_non_aggression).draw(oSB, nPosX + (int) ((float) nWidth - ((float) this.getTextWidth() * 0.8F + (float) ImageManager.getImage(Images.diplo_loan).getWidth() + (float) CFG.PADDING)) / 2 + iTranslateX, Menu_InGame_Politics.this.getPosY() - this.getHeight() / 2 - ImageManager.getImage(Images.diplo_loan).getHeight() / 2);
                CFG.fontMain.getData().setScale(0.8F);
                CFG.drawText(oSB, this.getText(), nPosX + (int) ((float) nWidth - ((float) this.getTextWidth() * 0.8F + (float) ImageManager.getImage(Images.diplo_loan).getWidth() + (float) CFG.PADDING)) / 2 + ImageManager.getImage(Images.diplo_loan).getWidth() + CFG.PADDING + iTranslateX, 2 + nPosY - this.getHeight() + (int) ((float) this.getHeight() - (float) this.getTextHeight() * 0.8F) / 2, Color.WHITE);
                CFG.fontMain.getData().setScale(1.0F);
            }
        }, CFG.GAME_WIDTH / 2 - tempWidth / 2, i, tempWidth, ((MenuElement) menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement) menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING + i > CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 ? Math.max(CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - i, (CFG.TEXT_HEIGHT + CFG.PADDING * 2) * 6) : ((MenuElement) menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement) menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING, menuElements, true, true);
        this.updateLanguage();
    }

    /* JADX INFO: Access modifiers changed from: protected */

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // age.of.civilizations2.jakowski.lukasz.SliderMenu
    public void updateLanguage() {

    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // age.of.civilizations2.jakowski.lukasz.SliderMenu
    public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        if (Menu_InGame_OfferAlliance.lTime + 200L >= System.currentTimeMillis()) {
            Rectangle clipBounds = new Rectangle((float) (this.getPosX() - 2), (float) (CFG.GAME_HEIGHT - this.getPosY()), (float) (this.getWidth() + 4), (float) (-((int) ((float) (this.getHeight() + CFG.PADDING) * ((float) (System.currentTimeMillis() - Menu_InGame_OfferAlliance.lTime) / 200.0F)))));
            oSB.flush();
            ScissorStack.pushScissors(clipBounds);
            oSB.setColor(Color.WHITE);
            ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth() + 4, this.getHeight() + CFG.PADDING, false, true);
            ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + 2 + this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, ImageManager.getImage(Images.new_game_top_edge).getWidth(), this.getHeight() + CFG.PADDING, true, true);
            oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth() - 4, this.getHeight() / 4);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth() - 4, 1);
            oSB.setColor(Color.WHITE);
            this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
            oSB.setColor(Color.WHITE);
            oSB.setColor(Color.WHITE);
            CFG.setRender_3(true);
            this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        } else {
            oSB.setColor(Color.WHITE);
            ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth() + 4, this.getHeight() + CFG.PADDING, false, true);
            ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + 2 + this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, ImageManager.getImage(Images.new_game_top_edge).getWidth(), this.getHeight() + CFG.PADDING, true, true);
            oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth() - 4, this.getHeight() / 4);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth() - 4, 1);
            oSB.setColor(Color.WHITE);
            this.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
            this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
            oSB.setColor(Color.WHITE);
            this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // age.of.civilizations2.jakowski.lukasz.SliderMenu
    public void drawScrollPos(SpriteBatch spriteBatch, int i, int i2, boolean z) {
        if (z) {
            super.drawScrollPos(spriteBatch, i, i2, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // age.of.civilizations2.jakowski.lukasz.SliderMenu
    public synchronized final void actionElement(int i) {
        if (i == this.getMenuElementsSize() - 1) {
            this.setVisible(false);
        } else {
            this.getMenuElement(i).actionElement(i);
        }
    }

    protected final int getW() {
        return getWidth() - 4;
    }

    protected final int getElementW() {
        return getW() / 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // age.of.civilizations2.jakowski.lukasz.SliderMenu
    public void setVisible(boolean z) {
        super.setVisible(z);
        if (!z) {
            for (int i = 0; i < getMenuElementsSize(); i++) {
                getMenuElement(i).setVisible(false);
            }
        }
    }
}