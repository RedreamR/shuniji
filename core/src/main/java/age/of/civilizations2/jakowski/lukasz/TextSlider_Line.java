package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class TextSlider_Line {
   private List<String> lText = new ArrayList<>();
   private int iHeight;
   private Align align;

   protected TextSlider_Line(String sText, int nWidth, int extraHeight, Align nAlign, float nFONT_SCALE) {
      this.align = nAlign;

      // 使用我们在 MixinCFG 中的换行算法
      CFG.fontMain.getData().setScale(nFONT_SCALE);

      // nWidth 已经是由外部容器减去过基础 PADDING 的宽度了，所以直接使用即可
      float allowedWidth = (float) nWidth;

      this.lText = MixinCFG.wrapText(sText, allowedWidth);

      // 计算并保存最终所需的高度 (行数 * 行高 + 额外预留高度)
      float singleLineHeight = (float) CFG.TEXT_HEIGHT * nFONT_SCALE + (float) CFG.PADDING;
      this.iHeight = (int) ((float) this.lText.size() * singleLineHeight + (float) extraHeight);

      CFG.fontMain.getData().setScale(1.0f);
   }

   protected void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Color oColor) {
      int i = 0;

      for (int iSize = this.lText.size(); i < iSize; ++i) {
         CFG.drawText(oSB, this.lText.get(i), nPosX, nPosY + (CFG.TEXT_HEIGHT + CFG.PADDING) * i, oColor);
      }
   }

   protected final void setHeight(int iHeight) {
      this.iHeight = iHeight;
   }

   protected final int getHeight() {
      return this.iHeight;
   }

   protected static enum Align {
      LEFT,
      CENTER,
      RIGHT;
   }
}
