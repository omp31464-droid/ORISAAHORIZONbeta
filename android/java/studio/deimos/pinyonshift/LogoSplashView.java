package studio.deimos.pinyonshift;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;

/** A short, black-screen OP identity reveal shown before the game starts. */
final class LogoSplashView extends View {
    private final Paint logo = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint glow = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint beam = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path mark = new Path();
    private float progress;

    LogoSplashView(Context context) {
        super(context);
        setBackgroundColor(Color.BLACK);
        setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        buildMark();
        ValueAnimator reveal = ValueAnimator.ofFloat(0f, 1f);
        reveal.setDuration(2350);
        reveal.setInterpolator(new AccelerateDecelerateInterpolator());
        reveal.addUpdateListener(animation -> {
            progress = (float) animation.getAnimatedValue();
            invalidate();
        });
        reveal.start();
    }

    private void buildMark() {
        // Angular hexagonal O, with its center cut out.
        mark.setFillType(Path.FillType.EVEN_ODD);
        mark.moveTo(105, 45);
        mark.lineTo(285, 45);
        mark.lineTo(365, 135);
        mark.lineTo(285, 225);
        mark.lineTo(105, 225);
        mark.lineTo(25, 135);
        mark.close();
        mark.moveTo(135, 92);
        mark.lineTo(260, 92);
        mark.lineTo(305, 135);
        mark.lineTo(260, 178);
        mark.lineTo(135, 178);
        mark.lineTo(90, 135);
        mark.close();

        // The connected, forward-cut P ribbon and its open counter.
        mark.moveTo(355, 45);
        mark.lineTo(555, 45);
        mark.quadTo(590, 45, 615, 78);
        mark.lineTo(650, 120);
        mark.lineTo(610, 165);
        mark.quadTo(590, 190, 555, 190);
        mark.lineTo(450, 190);
        mark.lineTo(325, 310);
        mark.lineTo(325, 245);
        mark.lineTo(420, 150);
        mark.lineTo(555, 150);
        mark.quadTo(570, 150, 580, 137);
        mark.lineTo(585, 130);
        mark.quadTo(592, 118, 580, 106);
        mark.lineTo(565, 90);
        mark.lineTo(395, 90);
        mark.close();
    }

    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float scale = Math.min(getWidth() / 720f, getHeight() / 390f) * 0.88f;
        float cx = getWidth() * 0.5f;
        float cy = getHeight() * 0.5f;
        canvas.save();
        canvas.translate(cx - 337.5f * scale, cy - 177.5f * scale);
        canvas.scale(scale, scale);

        float reveal = Math.min(1f, progress * 1.35f);
        int alpha = (int) (255 * reveal);
        logo.setStyle(Paint.Style.FILL);
        logo.setShader(new LinearGradient(0, 35, 0, 315,
                new int[] {0xFFFFFFFF, 0xFFE8F1FF, 0xFF9EB8D9},
                null, Shader.TileMode.CLAMP));
        logo.setAlpha(alpha);
        logo.setShadowLayer(18f * (1f - progress * 0.45f), 0, 5,
                0xFF087DFF);
        canvas.save();
        float pop = 0.94f + 0.06f * reveal;
        canvas.scale(pop, pop, 337.5f, 177.5f);
        canvas.drawPath(mark, logo);
        canvas.restore();
        logo.clearShadowLayer();
        logo.setShader(null);

        // A moving electric-blue scan line gives the reveal its motion.
        if (progress < 0.88f) {
            float x = -180f + progress * 1050f;
            beam.setShader(new LinearGradient(x - 115, 0, x + 115, 0,
                    new int[] {Color.TRANSPARENT, 0xFF18A9FF, 0xFFBDEBFF,
                            0xFF18A9FF, Color.TRANSPARENT},
                    null, Shader.TileMode.CLAMP));
            beam.setAlpha((int) (235 * (1f - progress * 0.35f)));
            canvas.drawRect(x - 125, 128, x + 125, 143, beam);
            beam.setShader(null);
        }
        canvas.restore();
    }
}
