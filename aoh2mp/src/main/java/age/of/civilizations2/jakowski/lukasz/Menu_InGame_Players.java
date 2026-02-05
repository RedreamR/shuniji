//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

class Menu_InGame_Players extends SliderMenu {
    protected static int iSort = 4;

    protected Menu_InGame_Players(int tInit) {
        ArrayList<MenuElement> menuElements = new ArrayList();
        int tempWidth = (int)((float)CFG.CIV_INFO_MENU_WIDTH * 2.75F);
        int tempMenuPosY = ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.BUTTON_HEIGHT * 3 / 5 + CFG.PADDING * 2;
        if (tempWidth > CFG.GAME_WIDTH) {
            tempWidth = CFG.GAME_WIDTH - CFG.PADDING * 4;
        }

        this.initMenu((SliderMenuTitle)null, CFG.GAME_WIDTH - CFG.PADDING * 4 - tempWidth, tempMenuPosY, tempWidth, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - tempMenuPosY - CFG.PADDING, menuElements, false, false);
    }

    protected Menu_InGame_Players() {
        ArrayList<MenuElement> menuElements = new ArrayList();
        int tPosY = 0;
        int tempWidth = (int) (CFG.BUTTON_WIDTH * 2.5f);
        int tElemHeight = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
        int tElemHeight2 = CFG.TEXT_HEIGHT + CFG.PADDING * 2;
        menuElements.add(new Text_CivInfo(CFG.langManager.get("Room")+":"+CFG.manager.getRoomName(),2,0));
        tPosY += menuElements.get(0).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_CivInfo(CFG.langManager.get("Password")+":"+CFG.manager.getPassword(),2,tPosY));
        tPosY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("Civilizations"), CFG.PADDING * 2, 2, tPosY, CFG.BUTTON_WIDTH * 2, tElemHeight) {
            protected int getWidth() {
                return Menu_InGame_Players.this.getElementW() * 2 + CFG.PADDING * 2 - 2;
            }

            protected Color getColor(boolean isActive) {
                return Menu_InGame_Players.iSort == 0 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
            }
        });
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("PopulationScore"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, tPosY, CFG.BUTTON_WIDTH, tElemHeight) {
            protected int getPosX() {
                return Menu_InGame_Players.this.getElementW() * 2 + CFG.PADDING * 2;
            }

            protected int getWidth() {
                return Menu_InGame_Players.this.getElementW();
            }

            protected Color getColor(boolean isActive) {
                return Menu_InGame_Players.iSort == 1 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
            }
        });
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("EconomicScore"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 3, tPosY, CFG.BUTTON_WIDTH, tElemHeight) {
            protected int getPosX() {
                return Menu_InGame_Players.this.getElementW() * 3 + CFG.PADDING * 2;
            }

            protected int getWidth() {
                return Menu_InGame_Players.this.getElementW();
            }

            protected Color getColor(boolean isActive) {
                return Menu_InGame_Players.iSort == 2 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
            }
        });
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("Prestige"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 4, tPosY, CFG.BUTTON_WIDTH, tElemHeight) {
            protected int getPosX() {
                return Menu_InGame_Players.this.getElementW() * 4 + CFG.PADDING * 2;
            }

            protected int getWidth() {
                return Menu_InGame_Players.this.getElementW();
            }

            protected Color getColor(boolean isActive) {
                return Menu_InGame_Players.iSort == 3 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
            }
        });
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("TotalScore"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 5, tPosY, CFG.BUTTON_WIDTH, tElemHeight) {
            protected int getPosX() {
                return Menu_InGame_Players.this.getElementW() * 5 + CFG.PADDING * 2;
            }

            protected int getWidth() {
                return Menu_InGame_Players.this.getW() - Menu_InGame_Players.this.getElementW() * 5 + CFG.PADDING * 2 - 2;
            }

            protected Color getColor(boolean isActive) {
                return Menu_InGame_Players.iSort == 4 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
            }
        });
        int i4 = 0;
        tPosY += CFG.PADDING + CFG.TEXT_HEIGHT + CFG.PADDING * 4;
        for(PlayerInfo p : CFG.manager.players.values()) {
            int cid = p.countryId;
            String nick = p.nick;
            final boolean ready = p.ready;
            ++i4;
            menuElements.add(new Button_Statistics_Flag_Clip(cid, "" + i4 + ". " + nick, CFG.PADDING, CFG.PADDING * 2, tPosY, CFG.BUTTON_WIDTH * 2, tElemHeight2) {
                protected int getWidth() {
                    return Menu_InGame_Players.this.getElementW() * 2;
                }

                protected Color getColor(boolean isActive) {
                    if (ready) {
                        return isActive ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_MODIFIER_POSITIVE_HOVER : CFG.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                    } else {
                        return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                    }
                }
            });
            menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + CFG.gameAction.buildRank_Score_Population(cid)), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                protected int getPosX() {
                    return Menu_InGame_Players.this.getElementW() * 2 + CFG.PADDING * 2;
                }

                protected int getWidth() {
                    return Menu_InGame_Players.this.getElementW();
                }
            });
            menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + CFG.gameAction.buildRank_Score_Economy(cid)), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 3, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                protected int getPosX() {
                    return Menu_InGame_Players.this.getElementW() * 3 + CFG.PADDING * 2;
                }

                protected int getWidth() {
                    return Menu_InGame_Players.this.getElementW();
                }
            });
            menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + CFG.gameAction.buildRank_Score_Prestige(cid)), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 4, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                protected int getPosX() {
                    return Menu_InGame_Players.this.getElementW() * 4 + CFG.PADDING * 2;
                }

                protected int getWidth() {
                    return Menu_InGame_Players.this.getElementW();
                }
            });
            menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + CFG.game.getCiv(cid).getRankScore()), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 5, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                protected int getPosX() {
                    return Menu_InGame_Players.this.getElementW() * 5 + CFG.PADDING * 2;
                }

                protected int getWidth() {
                    return Menu_InGame_Players.this.getElementW();
                }
            });
            final int nowSize = menuElements.size();
            menuElements.add(new Button_Statistics_Flag_Clip(cid,  CFG.langManager.get("kick"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 6, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                protected int getWidth() {
                    return Menu_InGame_Players.this.getElementW();
                }
                protected int getPosX() {
                    return Menu_InGame_Players.this.getElementW() * 6 + CFG.PADDING * 2;
                }

                protected Color getColor(boolean isActive) {
                    return CFG.COLOR_TEXT_MODIFIER_NEGATIVE;
                }

                @Override
                protected void actionElement(int iID) {
                    Gdx.app.log("AoC","Clicked "+ Menu_InGame_Players.this.getMenuElement(nowSize - 5).getText());
                    if(CFG.manager.isPlayerHost() && iCivID != CFG.manager.getCountry()) {
                        CFG.manager.sendMessage("k", Menu_InGame_Players.this.getMenuElement(nowSize - 5).getText().substring(2).trim());
                    }else {
                        CFG.toast.setInView("CannotKick",CFG.COLOR_TEXT_MODIFIER_NEGATIVE);
                    }
                }
            });
            tPosY += tElemHeight2;
        }

        for(String p : CFG.manager.queue) {
            ++i4;
            menuElements.add(new Button_Statistics_Flag_Clip(-1, i4 + ". " + p, CFG.PADDING, CFG.PADDING * 2, tPosY, CFG.BUTTON_WIDTH * 2, tElemHeight2) {
                protected int getWidth() {
                    return Menu_InGame_Players.this.getElementW() * 2;
                }

                protected Color getColor(boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_MODIFIER_NEGATIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            final int nowSize = menuElements.size();
            menuElements.add(new Button_Statistics_Flag_Clip(-1,  CFG.langManager.get("kick"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 6, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                protected int getWidth() {
                    return Menu_InGame_Players.this.getElementW();
                }

                protected Color getColor(boolean isActive) {
                    return CFG.COLOR_TEXT_MODIFIER_NEGATIVE;
                }

                @Override
                protected void actionElement(int iID) {
                    if(CFG.manager.isPlayerHost() && iCivID != CFG.manager.getCountry()) {
                        CFG.manager.sendMessage("k", Menu_InGame_Players.this.getMenuElement(nowSize - 2).getText().substring(2).trim());
                    }
                }
            });
            tPosY += tElemHeight2;
        }

        int tempMenuPosY = ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.BUTTON_HEIGHT * 3 / 5 + CFG.PADDING * 2;
        this.initMenu(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 5, true, true) {
            protected void draw(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), nWidth - ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight());
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.dialog_title).getWidth() + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight(), true, false);
                oSB.setColor(new Color(0.11764706F, 0.30588236F, 0.40784314F, 0.165F));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + 2 + iTranslateX, nPosY - this.getHeight() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth - 4, this.getHeight() - 2, false, true);
                oSB.setColor(new Color(0.11764706F, 0.30588236F, 0.40784314F, 0.375F));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - this.getHeight() * 2 / 3 - ImageManager.getImage(Images.gradient).getHeight(), nWidth - 4, this.getHeight() * 2 / 3, false, true);
                oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - CFG.PADDING - ImageManager.getImage(Images.gradient).getHeight(), nWidth - 4, CFG.PADDING, false, true);
                oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth - 4, 1);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.45F));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), (nWidth - 4) / 2, 1);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + 2 + (nWidth - 4) - (nWidth - 4) / 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), (nWidth - 4) / 2, 1, true, false);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.425F));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + CFG.PADDING * 2 + iTranslateX, nPosY + 1 - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)(((float)(nWidth - CFG.PADDING * 6) - (float)this.getTextWidth() * 0.8F) / 2.0F), 1, true, false);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth / 2 + CFG.PADDING + (int)((float)this.getTextWidth() * 0.8F / 2.0F) + iTranslateX, nPosY + 1 - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)(((float)(nWidth - CFG.PADDING * 6) - (float)this.getTextWidth() * 0.8F) / 2.0F), 1);
                oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.325F));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + CFG.PADDING * 2 + iTranslateX, nPosY + 2 - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)(((float)(nWidth - CFG.PADDING * 6) - (float)this.getTextWidth() * 0.8F) / 2.0F), 1, true, false);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth / 2 + CFG.PADDING + (int)((float)this.getTextWidth() * 0.8F / 2.0F) + iTranslateX, nPosY + 2 - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)(((float)(nWidth - CFG.PADDING * 6) - (float)this.getTextWidth() * 0.8F) / 2.0F), 1);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + CFG.PADDING * 2 + iTranslateX, nPosY - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)(((float)(nWidth - CFG.PADDING * 6) - (float)this.getTextWidth() * 0.8F) / 2.0F), 1, true, false);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth / 2 + CFG.PADDING + (int)((float)this.getTextWidth() * 0.8F / 2.0F) + iTranslateX, nPosY - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)(((float)(nWidth - CFG.PADDING * 6) - (float)this.getTextWidth() * 0.8F) / 2.0F), 1);
                oSB.setColor(Color.WHITE);
                CFG.fontMain.getData().setScale(0.8F);
                CFG.drawText(oSB, this.getText(), nPosX + (int)((float)nWidth - (float)this.getTextWidth() * 0.8F) / 2 + iTranslateX, 2 + nPosY - this.getHeight() + (int)((float)this.getHeight() - (float)this.getTextHeight() * 0.8F) / 2, Color.WHITE);
                CFG.fontMain.getData().setScale(1.0F);
            }
        }, CFG.GAME_WIDTH / 2 - tempWidth / 2, tempMenuPosY, tempWidth, menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING, menuElements, true, true);
        this.updateLanguage();

        for(int i5 = 0; i5 < this.getMenuElementsSize(); ++i5) {
            this.getMenuElement(i5).setCurrent(i5 / 5 % 2);
        }

    }

    protected void updateLanguage() {
        try {
            this.getTitle().setText(CFG.langManager.get("Players"));
        } catch (NullPointerException var2) {
        }

    }

    protected void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth(), this.getHeight() + 2, false, true);
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, ImageManager.getImage(Images.new_game_top_edge).getWidth(), this.getHeight() + 2, true, true);
        oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth() - 4, this.getHeight() / 4);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth() - 4, 1);
        oSB.setColor(Color.WHITE);
        this.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.65F));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + this.getMenuElement(0).getPosX() + iTranslateX, this.getMenuPosY() - 1 + this.getMenuElement(0).getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + this.getMenuElement(0).getHeight() + iTranslateY, this.getWidth() - 4, 1);
        oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.getMenuElement(0).getPosX() + iTranslateX, this.getMenuPosY() + this.getMenuElement(0).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getMenuElement(0).getHeight() + iTranslateY, this.getWidth() - 4, 1);
        oSB.setColor(Color.WHITE);
        this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }

    protected void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }

    }

    protected final void actionElement(int iID) {
        getMenuElement(iID).actionElement(iID);

    }

    protected final int getW() {
        return this.getWidth() - CFG.PADDING * 4;
    }

    protected final int getElementW() {
        return this.getW() / 7;
    }
}
