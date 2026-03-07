package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import team.rainfall.finality.luminosity2.annotations.Mixin;
import team.rainfall.finality.luminosity2.annotations.Overwrite;
import team.rainfall.finality.luminosity2.annotations.Shadow;

/**
 * 滚动惯性动画优化 Mixin。
 *
 * 原始问题：
 * - 固定 *= 0.97 衰减，帧率越高停得越快
 * - 浮点转整数导致低速时突然停止（丢失小数部分）
 *
 * 优化方案：
 * - 基于 deltaTime 的摩擦衰减，帧率无关
 * - 亚像素累积器，防止低速时的离散化抖动
 * - 更慢的衰减系数（0.93），让惯性滚动更持久、更有"丝滑"感
 */
@Mixin(mixinClass = "age.of.civilizations2.jakowski.lukasz.SliderMenu")
public class MixinSliderMenu {

    @Shadow
    private boolean scrollModeY;
    @Shadow
    private float fScrollNewMenuPosY;
    @Shadow
    private int iMenuPosY;
    @Shadow
    private int iNewMenuPositionY;

    @Shadow
    private boolean scrollModeX;
    @Shadow
    private float fScrollNewMenuPosX;
    @Shadow
    private int iMenuPosX;
    @Shadow
    private int iNewMenuPositionX;

    @Shadow
    private boolean scrollableX;

    /** Y轴亚像素累积器 */
    private float accumulatorY = 0f;
    /** X轴亚像素累积器 */
    private float accumulatorX = 0f;

    @Shadow
    protected void updateMenuPosY(int nMenuPosY) {
    }

    @Shadow
    protected void updateMenuPosX(int nMenuPosX) {
    }

    @Shadow
    protected void updateMenuElements_IsInView() {
    }

    /**
     * 覆写 SliderMenu 的 update 方法。
     * 提供帧率无关的平滑滚动惯性。
     */
    @Overwrite
    protected void update() {
        float dt = Gdx.graphics.getDeltaTime();
        // 防止卡顿时产生巨大跳跃
        if (dt > 0.1f)
            dt = 0.1f;

        // 将 dt 归一化到 60FPS 参考帧
        float frameRatio = dt * 60.0f;

        // ===== Y轴滚动惯性 =====
        if (this.scrollModeY) {
            // 衰减系数 0.93：比原版 0.97 更慢衰减 → 惯性更持久
            // 通过 pow(base, frameRatio) 实现帧率无关
            float friction = (float) Math.pow(0.93, frameRatio);

            if (Math.abs(this.fScrollNewMenuPosY) > 0.5f) {
                // 本帧移动距离 = 速度 × 帧比率
                float moveDist = this.fScrollNewMenuPosY * frameRatio;

                // 亚像素累积：避免浮点→整数截断导致的抖动
                this.accumulatorY += moveDist;
                int moveInt = (int) this.accumulatorY;

                if (moveInt != 0) {
                    this.updateMenuPosY(this.iMenuPosY + moveInt);
                    this.accumulatorY -= moveInt;
                }

                // 应用摩擦衰减
                this.fScrollNewMenuPosY *= friction;
            } else {
                this.scrollModeY = false;
                this.fScrollNewMenuPosY = 0f;
                this.accumulatorY = 0f;
            }
            CFG.setRender_3(true);
        }

        // ===== X轴滚动惯性 =====
        if (this.scrollModeX) {
            float friction = (float) Math.pow(0.93, frameRatio);

            if (Math.abs(this.fScrollNewMenuPosX) > 0.5f) {
                float moveDist = this.fScrollNewMenuPosX * frameRatio;

                this.accumulatorX += moveDist;
                int moveInt = (int) this.accumulatorX;

                if (moveInt != 0) {
                    this.updateMenuPosX(this.iMenuPosX + moveInt);
                    this.accumulatorX -= moveInt;
                }

                this.fScrollNewMenuPosX *= friction;
            } else {
                this.scrollModeX = false;
                this.fScrollNewMenuPosX = 0f;
                this.accumulatorX = 0f;
            }
            CFG.setRender_3(true);
        }

        // ===== 位置同步 =====
        if (this.scrollableX && this.iNewMenuPositionX != this.iMenuPosX) {
            this.iMenuPosX = this.iNewMenuPositionX;
            this.updateMenuElements_IsInView();
            CFG.setRender_3(true);
        }

        if (this.iNewMenuPositionY != this.iMenuPosY) {
            this.iMenuPosY = this.iNewMenuPositionY;
            this.updateMenuElements_IsInView();
            CFG.setRender_3(true);
        }
    }
}
