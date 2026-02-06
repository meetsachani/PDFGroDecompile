package oOOO0O0O.OooOooo;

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
import oOOO0O0O.OooOOO.Wja3o2vx62;
import oOOO0O0O.OooOOO.eyd3OXAZgV;

public class OooOOO {
    private static final int[] TINT_ATTRS = {16843067, 16843068};
    private Bitmap mSampleTile;
    private final ProgressBar mView;

    public OooOOO(ProgressBar progressBar) {
        this.mView = progressBar;
    }

    public final Bitmap HISPj7KHQ7() {
        return this.mSampleTile;
    }

    public void Wja3o2vx62(AttributeSet attributeSet, int i) {
        oo000o OooO0oO = oo000o.OooO0oO(this.mView.getContext(), attributeSet, TINT_ATTRS, i, 0);
        Drawable R7N8DF4OVS = OooO0oO.R7N8DF4OVS(0);
        if (R7N8DF4OVS != null) {
            ProgressBar progressBar = this.mView;
            if (R7N8DF4OVS instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) R7N8DF4OVS;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable eyd3OXAZgV = eyd3OXAZgV(animationDrawable.getFrame(i2), true);
                    eyd3OXAZgV.setLevel(10000);
                    animationDrawable2.addFrame(eyd3OXAZgV, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                R7N8DF4OVS = animationDrawable2;
            }
            progressBar.setIndeterminateDrawable(R7N8DF4OVS);
        }
        Drawable R7N8DF4OVS2 = OooO0oO.R7N8DF4OVS(1);
        if (R7N8DF4OVS2 != null) {
            this.mView.setProgressDrawable(eyd3OXAZgV(R7N8DF4OVS2, false));
        }
        OooO0oO.OooO0oo();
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
