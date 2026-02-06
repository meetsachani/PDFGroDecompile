package oOOO0O0O.OoooO0;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import oOOO0O0O.o000Oo0O.Wja3o2vx62;
import oOOO0O0O.o000Oo0O.eyd3OXAZgV;

/* renamed from: oOOO0O0O.OoooO0.OooOo0o  reason: case insensitive filesystem */
public class C0686OooOo0o {
    private static final int[] TINT_ATTRS = {16843067, 16843068};
    private Bitmap mSampleTile;
    private final ProgressBar mView;

    public C0686OooOo0o(ProgressBar progressBar) {
        this.mView = progressBar;
    }

    public final Bitmap HISPj7KHQ7() {
        return this.mSampleTile;
    }

    public void Wja3o2vx62(AttributeSet attributeSet, int i) {
        C0734o0000Ooo OooOO0O = C0734o0000Ooo.OooOO0O(this.mView.getContext(), attributeSet, TINT_ATTRS, i, 0);
        Drawable SJowARcXwM = OooOO0O.SJowARcXwM(0);
        if (SJowARcXwM != null) {
            ProgressBar progressBar = this.mView;
            if (SJowARcXwM instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) SJowARcXwM;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable eyd3OXAZgV = eyd3OXAZgV(animationDrawable.getFrame(i2), true);
                    eyd3OXAZgV.setLevel(10000);
                    animationDrawable2.addFrame(eyd3OXAZgV, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                SJowARcXwM = animationDrawable2;
            }
            progressBar.setIndeterminateDrawable(SJowARcXwM);
        }
        Drawable SJowARcXwM2 = OooOO0O.SJowARcXwM(1);
        if (SJowARcXwM2 != null) {
            this.mView.setProgressDrawable(eyd3OXAZgV(SJowARcXwM2, false));
        }
        OooOO0O.OooOOO0();
    }

    public final Drawable eyd3OXAZgV(Drawable drawable, boolean z) {
        if (drawable instanceof Wja3o2vx62) {
            ((eyd3OXAZgV) ((Wja3o2vx62) drawable)).getClass();
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i = 0; i < numberOfLayers; i++) {
                int id = layerDrawable.getId(i);
                drawableArr[i] = eyd3OXAZgV(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
            }
            LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                layerDrawable2.setId(i2, layerDrawable.getId(i2));
                layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
            }
            return layerDrawable2;
        } else if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (this.mSampleTile == null) {
                this.mSampleTile = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, (RectF) null, (float[]) null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        return drawable;
    }
}
