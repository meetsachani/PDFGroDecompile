package oOOO0O0O.o00ooO00;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import androidx.core.graphics.BlendModeCompat;
import com.airbnb.lottie.utils.OffscreenLayer$RenderStrategy;
import oOOO0O0O.o000Oo00.DxDJysLV5r;
import oOOO0O0O.o00O0O00.C2068OooO0oO;
import oOOO0O0O.o00oOooo.C3211HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00ooO00.OooO0O0  reason: case insensitive filesystem */
public final class C3319OooO0O0 {
    private static final Matrix IDENTITY_MATRIX = new Matrix();
    public Matrix HISPj7KHQ7;
    public float[] Wja3o2vx62;
    private Bitmap bitmap;
    private Canvas bitmapCanvas;
    private Rect bitmapSrcRect;
    private C3211HISPj7KHQ7 clearPaint;
    private Paint composePaint;
    private OffscreenLayer$RenderStrategy currentStrategy;
    private Rect intRectIncludingShadow;
    private C3324Wja3o2vx62 lastRenderNodeShadow;
    private float lastShadowBlurRadius = 0.0f;
    private C3318OooO00o op;
    private Canvas parentCanvas;
    private RectF rectIncludingShadow;
    private RenderNode renderNode;
    private RectF scaledBounds;
    private RectF scaledRectIncludingShadow;
    private Bitmap shadowBitmap;
    private Canvas shadowBitmapCanvas;
    private Rect shadowBitmapSrcRect;
    private BlurMaskFilter shadowBlurFilter;
    private Bitmap shadowMaskBitmap;
    private Canvas shadowMaskBitmapCanvas;
    private C3211HISPj7KHQ7 shadowPaint;
    private RenderNode shadowRenderNode;
    private RectF targetRect;
    private RectF tmpRect;

    public static boolean DxDJysLV5r(Bitmap bitmap2, RectF rectF) {
        return bitmap2 == null || rectF.width() >= ((float) bitmap2.getWidth()) || rectF.height() >= ((float) bitmap2.getHeight()) || rectF.width() < ((float) bitmap2.getWidth()) * 0.75f || rectF.height() < ((float) bitmap2.getHeight()) * 0.75f;
    }

    public static Bitmap HISPj7KHQ7(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap((int) Math.ceil(((double) rectF.width()) * 1.05d), (int) Math.ceil(((double) rectF.height()) * 1.05d), config);
    }

    /* JADX WARNING: type inference failed for: r13v20, types: [android.graphics.Paint, oOOO0O0O.o00oOooo.HISPj7KHQ7] */
    public final Canvas BsUTWEAMAI(Canvas canvas, RectF rectF, C3318OooO00o oooO00o) {
        OffscreenLayer$RenderStrategy offscreenLayer$RenderStrategy;
        if (this.parentCanvas == null) {
            if (this.Wja3o2vx62 == null) {
                this.Wja3o2vx62 = new float[9];
            }
            if (this.HISPj7KHQ7 == null) {
                this.HISPj7KHQ7 = new Matrix();
            }
            canvas.getMatrix(this.HISPj7KHQ7);
            this.HISPj7KHQ7.getValues(this.Wja3o2vx62);
            float[] fArr = this.Wja3o2vx62;
            float f = fArr[0];
            float f2 = fArr[4];
            if (this.scaledBounds == null) {
                this.scaledBounds = new RectF();
            }
            this.scaledBounds.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
            this.parentCanvas = canvas;
            this.op = oooO00o;
            if (oooO00o.HISPj7KHQ7 >= 255 && !oooO00o.HISPj7KHQ7()) {
                offscreenLayer$RenderStrategy = OffscreenLayer$RenderStrategy.DIRECT;
            } else if (!oooO00o.HISPj7KHQ7()) {
                offscreenLayer$RenderStrategy = OffscreenLayer$RenderStrategy.SAVE_LAYER;
            } else {
                int i = Build.VERSION.SDK_INT;
                offscreenLayer$RenderStrategy = (i < 29 || !canvas.isHardwareAccelerated()) ? OffscreenLayer$RenderStrategy.BITMAP : i <= 31 ? OffscreenLayer$RenderStrategy.BITMAP : OffscreenLayer$RenderStrategy.RENDER_NODE;
            }
            this.currentStrategy = offscreenLayer$RenderStrategy;
            if (this.targetRect == null) {
                this.targetRect = new RectF();
            }
            this.targetRect.set((float) ((int) rectF.left), (float) ((int) rectF.top), (float) ((int) rectF.right), (float) ((int) rectF.bottom));
            if (this.composePaint == null) {
                this.composePaint = new Paint();
            }
            this.composePaint.reset();
            int ordinal = this.currentStrategy.ordinal();
            if (ordinal == 0) {
                canvas.save();
                return canvas;
            } else if (ordinal == 1) {
                this.composePaint.setAlpha(oooO00o.HISPj7KHQ7);
                this.composePaint.setColorFilter((ColorFilter) null);
                C3320OooO0OO.cWbN6pumKk(canvas, rectF, this.composePaint);
                return canvas;
            } else if (ordinal == 2) {
                if (this.clearPaint == null) {
                    ? paint = new Paint();
                    this.clearPaint = paint;
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                if (DxDJysLV5r(this.bitmap, this.scaledBounds)) {
                    Bitmap bitmap2 = this.bitmap;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    this.bitmap = HISPj7KHQ7(this.scaledBounds, Bitmap.Config.ARGB_8888);
                    this.bitmapCanvas = new Canvas(this.bitmap);
                } else {
                    Canvas canvas2 = this.bitmapCanvas;
                    if (canvas2 != null) {
                        canvas2.setMatrix(IDENTITY_MATRIX);
                        this.bitmapCanvas.drawRect(-1.0f, -1.0f, this.scaledBounds.width() + 1.0f, this.scaledBounds.height() + 1.0f, this.clearPaint);
                    } else {
                        throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                    }
                }
                DxDJysLV5r.HISPj7KHQ7(this.composePaint, (BlendModeCompat) null);
                this.composePaint.setColorFilter((ColorFilter) null);
                this.composePaint.setAlpha(oooO00o.HISPj7KHQ7);
                Canvas canvas3 = this.bitmapCanvas;
                canvas3.scale(f, f2);
                canvas3.translate(-rectF.left, -rectF.top);
                return canvas3;
            } else if (ordinal != 3) {
                throw new RuntimeException("Invalid render strategy for OffscreenLayer");
            } else if (Build.VERSION.SDK_INT >= 29) {
                if (this.renderNode == null) {
                    this.renderNode = C2068OooO0oO.BsUTWEAMAI();
                }
                if (oooO00o.HISPj7KHQ7() && this.shadowRenderNode == null) {
                    this.shadowRenderNode = C2068OooO0oO.OooOOo0();
                    this.lastRenderNodeShadow = null;
                }
                this.renderNode.setAlpha(((float) oooO00o.HISPj7KHQ7) / 255.0f);
                if (oooO00o.HISPj7KHQ7()) {
                    RenderNode renderNode2 = this.shadowRenderNode;
                    if (renderNode2 != null) {
                        renderNode2.setAlpha(((float) oooO00o.HISPj7KHQ7) / 255.0f);
                    } else {
                        throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
                    }
                }
                this.renderNode.setHasOverlappingRendering(true);
                RenderNode renderNode3 = this.renderNode;
                RectF rectF2 = this.scaledBounds;
                renderNode3.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                RecordingCanvas DxDJysLV5r = this.renderNode.beginRecording((int) this.scaledBounds.width(), (int) this.scaledBounds.height());
                DxDJysLV5r.setMatrix(IDENTITY_MATRIX);
                DxDJysLV5r.scale(f, f2);
                DxDJysLV5r.translate(-rectF.left, -rectF.top);
                return DxDJysLV5r;
            } else {
                throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
            }
        } else {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
    }

    public final RectF Wja3o2vx62(RectF rectF, C3324Wja3o2vx62 wja3o2vx62) {
        if (this.rectIncludingShadow == null) {
            this.rectIncludingShadow = new RectF();
        }
        if (this.tmpRect == null) {
            this.tmpRect = new RectF();
        }
        this.rectIncludingShadow.set(rectF);
        this.rectIncludingShadow.offsetTo(wja3o2vx62.BsUTWEAMAI() + rectF.left, wja3o2vx62.R7N8DF4OVS() + rectF.top);
        this.rectIncludingShadow.inset(-wja3o2vx62.cWbN6pumKk(), -wja3o2vx62.cWbN6pumKk());
        this.tmpRect.set(rectF);
        this.rectIncludingShadow.union(this.tmpRect);
        return this.rectIncludingShadow;
    }

    /* JADX WARNING: type inference failed for: r5v38, types: [android.graphics.Paint, oOOO0O0O.o00oOooo.HISPj7KHQ7] */
    public final void eyd3OXAZgV() {
        C3211HISPj7KHQ7 hISPj7KHQ7;
        if (this.parentCanvas == null || this.op == null || this.Wja3o2vx62 == null || this.targetRect == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int ordinal = this.currentStrategy.ordinal();
        if (ordinal == 0) {
            this.parentCanvas.restore();
        } else if (ordinal != 1) {
            float f = 1.0f;
            if (ordinal != 2) {
                if (ordinal == 3) {
                    if (this.renderNode != null) {
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 29) {
                            this.parentCanvas.save();
                            Canvas canvas = this.parentCanvas;
                            float[] fArr = this.Wja3o2vx62;
                            canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                            this.renderNode.endRecording();
                            if (this.op.HISPj7KHQ7()) {
                                Canvas canvas2 = this.parentCanvas;
                                C3324Wja3o2vx62 wja3o2vx62 = this.op.Wja3o2vx62;
                                if (this.renderNode == null || this.shadowRenderNode == null) {
                                    throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
                                } else if (i >= 31) {
                                    float[] fArr2 = this.Wja3o2vx62;
                                    float f2 = fArr2 != null ? fArr2[0] : 1.0f;
                                    if (fArr2 != null) {
                                        f = fArr2[4];
                                    }
                                    C3324Wja3o2vx62 wja3o2vx622 = this.lastRenderNodeShadow;
                                    if (wja3o2vx622 == null || !wja3o2vx62.OyIbF7L6XB(wja3o2vx622)) {
                                        RenderEffect DxDJysLV5r = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(wja3o2vx62.DxDJysLV5r(), PorterDuff.Mode.SRC_IN));
                                        if (wja3o2vx62.cWbN6pumKk() > 0.0f) {
                                            float cWbN6pumKk = ((f2 + f) * wja3o2vx62.cWbN6pumKk()) / 2.0f;
                                            DxDJysLV5r = RenderEffect.createBlurEffect(cWbN6pumKk, cWbN6pumKk, DxDJysLV5r, Shader.TileMode.CLAMP);
                                        }
                                        this.shadowRenderNode.setRenderEffect(DxDJysLV5r);
                                        this.lastRenderNodeShadow = wja3o2vx62;
                                    }
                                    RectF Wja3o2vx622 = Wja3o2vx62(this.targetRect, wja3o2vx62);
                                    RectF rectF = new RectF(Wja3o2vx622.left * f2, Wja3o2vx622.top * f, Wja3o2vx622.right * f2, Wja3o2vx622.bottom * f);
                                    this.shadowRenderNode.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
                                    RecordingCanvas DxDJysLV5r2 = this.shadowRenderNode.beginRecording((int) rectF.width(), (int) rectF.height());
                                    DxDJysLV5r2.translate((wja3o2vx62.BsUTWEAMAI() * f2) + (-rectF.left), (wja3o2vx62.R7N8DF4OVS() * f) + (-rectF.top));
                                    DxDJysLV5r2.drawRenderNode(this.renderNode);
                                    this.shadowRenderNode.endRecording();
                                    canvas2.save();
                                    canvas2.translate(rectF.left, rectF.top);
                                    canvas2.drawRenderNode(this.shadowRenderNode);
                                    canvas2.restore();
                                } else {
                                    throw new RuntimeException("RenderEffect is not supported on API level <31");
                                }
                            }
                            this.parentCanvas.drawRenderNode(this.renderNode);
                            this.parentCanvas.restore();
                        } else {
                            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                        }
                    } else {
                        throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                    }
                }
            } else if (this.bitmap != null) {
                if (this.op.HISPj7KHQ7()) {
                    Canvas canvas3 = this.parentCanvas;
                    C3324Wja3o2vx62 wja3o2vx623 = this.op.Wja3o2vx62;
                    RectF rectF2 = this.targetRect;
                    if (rectF2 == null || this.bitmap == null) {
                        throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
                    }
                    RectF Wja3o2vx623 = Wja3o2vx62(rectF2, wja3o2vx623);
                    if (this.intRectIncludingShadow == null) {
                        this.intRectIncludingShadow = new Rect();
                    }
                    this.intRectIncludingShadow.set((int) Math.floor((double) Wja3o2vx623.left), (int) Math.floor((double) Wja3o2vx623.top), (int) Math.ceil((double) Wja3o2vx623.right), (int) Math.ceil((double) Wja3o2vx623.bottom));
                    float[] fArr3 = this.Wja3o2vx62;
                    float f3 = fArr3 != null ? fArr3[0] : 1.0f;
                    if (fArr3 != null) {
                        f = fArr3[4];
                    }
                    if (this.scaledRectIncludingShadow == null) {
                        this.scaledRectIncludingShadow = new RectF();
                    }
                    this.scaledRectIncludingShadow.set(Wja3o2vx623.left * f3, Wja3o2vx623.top * f, Wja3o2vx623.right * f3, Wja3o2vx623.bottom * f);
                    if (this.shadowBitmapSrcRect == null) {
                        this.shadowBitmapSrcRect = new Rect();
                    }
                    this.shadowBitmapSrcRect.set(0, 0, Math.round(this.scaledRectIncludingShadow.width()), Math.round(this.scaledRectIncludingShadow.height()));
                    if (DxDJysLV5r(this.shadowBitmap, this.scaledRectIncludingShadow)) {
                        Bitmap bitmap2 = this.shadowBitmap;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        Bitmap bitmap3 = this.shadowMaskBitmap;
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        this.shadowBitmap = HISPj7KHQ7(this.scaledRectIncludingShadow, Bitmap.Config.ARGB_8888);
                        this.shadowMaskBitmap = HISPj7KHQ7(this.scaledRectIncludingShadow, Bitmap.Config.ALPHA_8);
                        this.shadowBitmapCanvas = new Canvas(this.shadowBitmap);
                        this.shadowMaskBitmapCanvas = new Canvas(this.shadowMaskBitmap);
                    } else {
                        Canvas canvas4 = this.shadowBitmapCanvas;
                        if (canvas4 == null || this.shadowMaskBitmapCanvas == null || (hISPj7KHQ7 = this.clearPaint) == null) {
                            throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
                        }
                        canvas4.drawRect(this.shadowBitmapSrcRect, hISPj7KHQ7);
                        this.shadowMaskBitmapCanvas.drawRect(this.shadowBitmapSrcRect, this.clearPaint);
                    }
                    if (this.shadowMaskBitmap != null) {
                        if (this.shadowPaint == null) {
                            this.shadowPaint = new Paint(1);
                        }
                        RectF rectF3 = this.targetRect;
                        this.shadowMaskBitmapCanvas.drawBitmap(this.bitmap, (float) Math.round((rectF3.left - Wja3o2vx623.left) * f3), (float) Math.round((rectF3.top - Wja3o2vx623.top) * f), (Paint) null);
                        if (this.shadowBlurFilter == null || this.lastShadowBlurRadius != wja3o2vx623.cWbN6pumKk()) {
                            float cWbN6pumKk2 = ((f3 + f) * wja3o2vx623.cWbN6pumKk()) / 2.0f;
                            if (cWbN6pumKk2 > 0.0f) {
                                this.shadowBlurFilter = new BlurMaskFilter(cWbN6pumKk2, BlurMaskFilter.Blur.NORMAL);
                            } else {
                                this.shadowBlurFilter = null;
                            }
                            this.lastShadowBlurRadius = wja3o2vx623.cWbN6pumKk();
                        }
                        this.shadowPaint.setColor(wja3o2vx623.DxDJysLV5r());
                        if (wja3o2vx623.cWbN6pumKk() > 0.0f) {
                            this.shadowPaint.setMaskFilter(this.shadowBlurFilter);
                        } else {
                            this.shadowPaint.setMaskFilter((MaskFilter) null);
                        }
                        this.shadowPaint.setFilterBitmap(true);
                        this.shadowBitmapCanvas.drawBitmap(this.shadowMaskBitmap, (float) Math.round(wja3o2vx623.BsUTWEAMAI() * f3), (float) Math.round(wja3o2vx623.R7N8DF4OVS() * f), this.shadowPaint);
                        canvas3.drawBitmap(this.shadowBitmap, this.shadowBitmapSrcRect, this.intRectIncludingShadow, this.composePaint);
                    } else {
                        throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
                    }
                }
                if (this.bitmapSrcRect == null) {
                    this.bitmapSrcRect = new Rect();
                }
                this.bitmapSrcRect.set(0, 0, (int) (this.targetRect.width() * this.Wja3o2vx62[0]), (int) (this.targetRect.height() * this.Wja3o2vx62[4]));
                this.parentCanvas.drawBitmap(this.bitmap, this.bitmapSrcRect, this.targetRect, this.composePaint);
            } else {
                throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
            }
        } else {
            this.parentCanvas.restore();
        }
        this.parentCanvas = null;
    }
}
