package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import team.rainfall.finality.luminosity2.annotations.Mixin;
import team.rainfall.finality.luminosity2.annotations.Overwrite;

import static age.of.civilizations2.jakowski.lukasz.CFG.*;

@Mixin(mixinClass = "age.of.civilizations2.jakowski.lukasz.CFG")
public class MixinCFG {
    public static boolean menuLeftAlign = false; // Added by Implementation Plan
    public static boolean occupyTool = true; // Added by Scenario Editor Occupation

    @Overwrite
    protected static final String getNumber_SHORT(int nValue) {
        return NumberFormatUtil.getNumber_SHORT_LONG((long) nValue);
    }

    // ========== 视图切换动画优化 ==========

    /**
     * 动画开始时间戳（毫秒）。
     * 当 animationStepID <= 1 时重置，表示新动画开始。
     */
    private static long viewAnimStartTime = -1;

    /**
     * 视图切换动画持续时间（毫秒）。
     * 原版13帧在60FPS下约 217ms，这里稍微延长以使动画更明显。
     */
    private static final long VIEW_ANIM_DURATION = 300;

    /**
     * 覆写原始的 changeAnimationPos 方法。
     *
     * 原始逻辑：硬编码 13 步 switch-case，每帧移动固定百分比
     * （2.5%→5%→10%→15%→10%→5%→2.5%→瞬移），与帧率强绑定。
     *
     * 新逻辑：使用 System.currentTimeMillis() 追踪动画进度，
     * 应用 Ease-out cubic 曲线 (1 - (1-t)^3) 实现：
     * - 快速启动：动画开始时移动速度较快
     * - 平滑减速：接近目标位置时逐渐减速
     * - 帧率无关：无论 30FPS 还是 144FPS，动画时长都一致
     *
     * @param animationStepID        动画步骤 ID（仅用于检测动画开始）
     * @param animationChangeViewPos 当前动画位置（不再使用，由时间计算替代）
     * @param backAnimation          是否为返回动画（方向取反）
     * @param nWidth                 动画移动总宽度（通常为 GAME_WIDTH）
     * @return 当前帧应处于的位置
     */
    @Overwrite
    protected static final float changeAnimationPos(
            int animationStepID, float animationChangeViewPos,
            boolean backAnimation, int nWidth) {

        // 检测动画开始：stepID 为 0 或 1 时重置起始时间
        if (animationStepID <= 1) {
            viewAnimStartTime = System.currentTimeMillis();
        }

        // 计算已过时间和进度 t ∈ [0, 1]
        long elapsed = System.currentTimeMillis() - viewAnimStartTime;
        float t = Math.min(1.0f, (float) elapsed / (float) VIEW_ANIM_DURATION);

        // Ease-out cubic: f(t) = 1 - (1 - t)^3
        // 特点：开头快、结尾慢，手感自然
        float oneMinusT = 1.0f - t;
        float easedT = 1.0f - (oneMinusT * oneMinusT * oneMinusT);

        // 计算位移：总宽度 × 缓动进度 × 方向
        int direction = backAnimation ? -1 : 1;
        return (float) (-nWidth) * easedT * (float) direction;
    }

    protected static final void drawVersion_LEFT_BOT(SpriteBatch oSB, int iTranslateX) {
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawText(oSB, CFG.sVERSION + ": " + CFG.VERSION, PADDING + iTranslateX,
                (CFG.GAME_HEIGHT - PADDING) - ((int) (TEXT_HEIGHT * 0.7f)), new Color(1.0f, 1.0f, 1.0f, 0.25f));
        CFG.drawText(oSB, "Shuniji test Engine by Team Rainfall", PADDING + iTranslateX,
                (CFG.GAME_HEIGHT - PADDING - PADDING) - ((int) (TEXT_HEIGHT * 1.4f)),
                new Color(1.0f, 1.0f, 1.0f, 0.25f));

        fontMain.getData().setScale(1.0f);
    }

    protected static final void showKeyboard(int nActiveSliderMenuID, int nMenuElemenID) {
        if (Keyboard.colorPickerMode || Keyboard.commandsMode) {
            Keyboard.colorPickerMode = false;
            Keyboard.commandsMode = false;
        }

        updateKeyboard_Actions();
        X.updateKeyboard_Actions(); // Added by X Plugin for search functionality
        if (Keyboard.numbers) {
            Keyboard.numbers = false;
            menuManager.getKeyboard().actionClose();
        }

        menuManager.setKeyboardActiveSliderMenuID(nActiveSliderMenuID);
        menuManager.setKeyboardActiveMenuElementID(nMenuElemenID);
        keyboardMessage = menuManager.getActiveMenu().get(menuManager.getKeyboardActiveSliderMenuID())
                .getMenuElement(menuManager.getKeyboardActiveMenuElementID()).getText();
        menuManager.getKeyboard().setVisible(true);
        Gdx.input.setOnscreenKeyboardVisible(true);
    }

    // ========== 覆写 getNumberWithSpaces：大数字自动缩略 ==========

    /**
     * 覆写原始的 getNumberWithSpaces 方法。
     * 当数字长度 >= 7 位（百万级以上）时，自动切换到缩略显示（K/M/B/T）。
     * 否则保持原始的空格分隔格式。
     *
     * @param nValue 数字字符串
     * @return 格式化后的字符串
     */
    protected static final String getNumberWithSpaces(String nValue) {
        // 去除可能的负号来判断数字长度
        String absValue = nValue.startsWith("-") ? nValue.substring(1) : nValue;

        // 从配置读取缩略阈值（默认 7 位）
        int minDigits = 7;
        try {
            minDigits = ShunijiConfig.getInstance().getAbbreviationMinDigits();
            if (minDigits < 1)
                minDigits = 1;
        } catch (Exception e) {
            // 配置未加载时使用默认值
        }

        // 达到阈值时使用缩略显示
        if (absValue.length() >= minDigits) {
            try {
                long longValue = Long.parseLong(nValue);
                return NumberFormatUtil.getNumber_SHORT_LONG(longValue);
            } catch (NumberFormatException e) {
                // 解析失败，走原始逻辑
            }
        }

        // 原始逻辑：空格分隔千位
        String nOut = "";
        for (int i = nValue.length(); i > 0; i -= 3) {
            nOut = " " + nValue.substring(i - 3 > 0 ? i - 3 : 0, i) + nOut;
        }
        return nOut.charAt(0) == ' ' ? nOut.substring(1, nOut.length()) : nOut;
    }

    // ========== 文本自动换行修复 (适配 TextSlider_Line) ==========

    /**
     * 将长字符串根据指定的最大宽度自动切割为多行 ArrayList。
     * 检测到换行符或当前行累计宽度超出 maxWidth 时进行切割。
     * 
     * @param text     需要被分割的原始字符串
     * @param maxWidth 允许的最大像素宽度
     * @return 包含分割后各行字符串的列表
     */
    public static java.util.ArrayList<String> wrapText(String text, float maxWidth) {
        java.util.ArrayList<String> lines = new java.util.ArrayList<>();
        if (text == null || text.length() == 0 || maxWidth <= 0.0f) {
            lines.add(text == null ? "" : text);
            return lines;
        }

        StringBuilder currentLine = new StringBuilder();

        for (int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);

            // 识别手动换行符
            if (c == '\n') {
                lines.add(currentLine.toString());
                currentLine.setLength(0);
                continue;
            }

            // 测试加入新字符后的整行宽度
            currentLine.append(c);
            CFG.glyphLayout.setText(CFG.fontMain, currentLine.toString());
            float currentWidth = CFG.glyphLayout.width;

            // 若整行超出最大宽度，并且当前行不止一个字符
            if (currentWidth > maxWidth && currentLine.length() > 1) {
                // 移除刚才加上的字符
                currentLine.deleteCharAt(currentLine.length() - 1);
                lines.add(currentLine.toString());
                // 新行以刚才那个字符开头
                currentLine.setLength(0);
                currentLine.append(c);
            }
        }

        // 收集最后剩余的文本行
        if (currentLine.length() > 0) {
            lines.add(currentLine.toString());
        }

        return lines;
    }

    // ========== 增量加载字体 (打字机效果) ==========

    @Overwrite
    protected static final void loadFontBorder() {
        if (fontBorder != null) {
            fontBorder.dispose();
            fontBorder = null;
        }

        String sFont = langManager.get("font2");
        if (sFont.equals("font2")) {
            sFont = "rbold.ttf";
        }

        com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator genarator = null;

        try {
            genarator = new com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator(
                    Gdx.files.internal("game/fonts/" + sFont));
        } catch (com.badlogic.gdx.utils.GdxRuntimeException var3) {
            genarator = new com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator(
                    Gdx.files.internal("game/fonts/rbold.ttf"));
        }

        com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter params = new com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter();

        params.size = settingsManager.FONT_BORDER_SIZE;
        params.color = new Color(
                settingsManager.civNamesFontColor.getR(),
                settingsManager.civNamesFontColor.getG(),
                settingsManager.civNamesFontColor.getB(),
                settingsManager.civNamesFontColor_ALPHA);
        params.minFilter = com.badlogic.gdx.graphics.Texture.TextureFilter.Linear;
        params.magFilter = com.badlogic.gdx.graphics.Texture.TextureFilter.Linear;
        params.borderColor = new Color(
                settingsManager.civNamesFontColorBorder.getR(),
                settingsManager.civNamesFontColorBorder.getG(),
                settingsManager.civNamesFontColorBorder.getB(),
                settingsManager.civNamesFontColorBorder_ALPHA);
        params.borderWidth = (float) settingsManager.FONT_BORDER_WIDTH_OF_BORDER;

        // --- 核心修改：从配置读取是否启用增量加载优化 (打字机效果) ---
        if (ShunijiConfig.getInstance().isIncrementalFontEnabled()) {
            params.incremental = true;
            // 启用增量时不预设全体字符集，避免瞬间生成几千个中文字符卡死或直接崩溃
        } else {
            params.incremental = false;
            params.characters = langManager.get("charset");
        }

        fontBorder = genarator.generateFont(params);

        // 如果开启了增量字体，不能 dispose genarator，否则 LibGDX 在后续需要生成新字形时调用被销毁的本地指针导致闪退
        if (!params.incremental) {
            genarator.dispose();
        }
    }

    @Overwrite
    protected static final void loadFontMain() {
        if (fontMain != null) {
            fontMain.dispose();
            fontMain = null;
        }

        String sFont = langManager.get("font");
        if (sFont.equals("font")) {
            sFont = "rbold.ttf";
        }

        loadedRobotoFont = sFont.equals("rbold.ttf");
        com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator genarator = null;

        try {
            genarator = new com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator(
                    Gdx.files.internal("game/fonts/" + sFont));
        } catch (com.badlogic.gdx.utils.GdxRuntimeException var3) {
            genarator = new com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator(
                    Gdx.files.internal("game/fonts/rbold.ttf"));
        }

        com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter params = new com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter();
        Gdx.app.log("AoC", langManager.get("charset"));

        params.size = Math.max(settingsManager.FONT_MAIN_SIZE, 6);
        params.color = Color.WHITE;
        params.minFilter = com.badlogic.gdx.graphics.Texture.TextureFilter.Linear;
        params.magFilter = com.badlogic.gdx.graphics.Texture.TextureFilter.Linear;

        // --- 核心修改：从配置文件读取是否通过增量加载来优化卡顿/实现打字机效果 ---
        if (ShunijiConfig.getInstance().isIncrementalFontEnabled()) {
            params.incremental = true;
        } else {
            params.incremental = false;
            params.characters = langManager.get("charset");
        }

        fontMain = genarator.generateFont(params);

        // 增量加载依赖持久存在的 Native FreeType 面板，切勿 dispose
        if (!params.incremental) {
            genarator.dispose();
        }
        glyphLayout.setText(fontMain, "AyӏdZOP38901ERLj");
        TEXT_HEIGHT = (int) glyphLayout.height;
        settingsManager.updateCitiesFontScale();
    }

}
