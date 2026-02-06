package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000Ooo0.OooO0O0;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000oooO.C1863Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;
import oOOO0O0O.o0OoOo00.C5112OooOO0O;
import oOOO0O0O.o0OoOo00.C5113OooOO0o;
import oOOO0O0O.o0OoOoO0.C5133R7N8DF4OVS;
import oOOO0O0O.o0OoOoO0.C5135Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

public final class Wja3o2vx62 {
    private static final boolean DEBUG_DRAW = false;
    @NonNull
    private static final Paint DEBUG_DRAW_PAINT = null;
    private static final String ELLIPSIS_NORMAL = "…";
    private static final float FADE_MODE_THRESHOLD_FRACTION_RELATIVE = 0.5f;
    private static final String TAG = "CollapsingTextHelper";
    private static final boolean USE_SCALING_TEXTURE = false;
    private boolean boundsChanged;
    @NonNull
    private final Rect collapsedBounds;
    private float collapsedDrawX;
    private float collapsedDrawY;
    private C5135Wja3o2vx62 collapsedFontCallback;
    private float collapsedLetterSpacing;
    private ColorStateList collapsedShadowColor;
    private float collapsedShadowDx;
    private float collapsedShadowDy;
    private float collapsedShadowRadius;
    private float collapsedTextBlend;
    private ColorStateList collapsedTextColor;
    private int collapsedTextGravity = 16;
    private float collapsedTextSize = 15.0f;
    private float collapsedTextWidth;
    private Typeface collapsedTypeface;
    private Typeface collapsedTypefaceBold;
    private Typeface collapsedTypefaceDefault;
    @NonNull
    private final RectF currentBounds;
    private float currentDrawX;
    private float currentDrawY;
    private float currentLetterSpacing;
    private int currentOffsetY;
    private int currentShadowColor;
    private float currentShadowDx;
    private float currentShadowDy;
    private float currentShadowRadius;
    private float currentTextSize;
    private Typeface currentTypeface;
    @NonNull
    private final Rect expandedBounds;
    private float expandedDrawX;
    private float expandedDrawY;
    private C5135Wja3o2vx62 expandedFontCallback;
    private float expandedFraction;
    private float expandedLetterSpacing;
    private int expandedLineCount;
    private ColorStateList expandedShadowColor;
    private float expandedShadowDx;
    private float expandedShadowDy;
    private float expandedShadowRadius;
    private float expandedTextBlend;
    private ColorStateList expandedTextColor;
    private int expandedTextGravity = 16;
    private float expandedTextSize = 15.0f;
    @Nullable
    private Bitmap expandedTitleTexture;
    private Typeface expandedTypeface;
    private Typeface expandedTypefaceBold;
    private Typeface expandedTypefaceDefault;
    private boolean fadeModeEnabled;
    private float fadeModeStartFraction;
    private float fadeModeThresholdFraction;
    private int hyphenationFrequency = 1;
    private boolean isRtl;
    private boolean isRtlTextDirectionHeuristicsEnabled = true;
    private float lineSpacingAdd = 0.0f;
    private float lineSpacingMultiplier = 1.0f;
    private int maxLines = 1;
    private TimeInterpolator positionInterpolator;
    private float scale;
    private int[] state;
    @Nullable
    private C5113OooOO0o staticLayoutBuilderConfigurer;
    @Nullable
    private CharSequence text;
    private StaticLayout textLayout;
    @NonNull
    private final TextPaint textPaint;
    private TimeInterpolator textSizeInterpolator;
    @Nullable
    private CharSequence textToDraw;
    private CharSequence textToDrawCollapsed;
    private Paint texturePaint;
    private TextUtils.TruncateAt titleTextEllipsize = TextUtils.TruncateAt.END;
    @NonNull
    private final TextPaint tmpPaint;
    private boolean useTexture;
    private final View view;

    public Wja3o2vx62(View view2) {
        this.view = view2;
        TextPaint textPaint2 = new TextPaint(129);
        this.textPaint = textPaint2;
        this.tmpPaint = new TextPaint(textPaint2);
        this.collapsedBounds = new Rect();
        this.expandedBounds = new Rect();
        this.currentBounds = new RectF();
        float f = this.fadeModeStartFraction;
        this.fadeModeThresholdFraction = C2371HISPj7KHQ7.Wja3o2vx62(1.0f, f, FADE_MODE_THRESHOLD_FRACTION_RELATIVE, f);
        OooO0o0(view2.getContext().getResources().getConfiguration());
    }

    public static int HISPj7KHQ7(float f, int i, int i2) {
        float f2 = 1.0f - f;
        return Color.argb(Math.round((((float) Color.alpha(i2)) * f) + (((float) Color.alpha(i)) * f2)), Math.round((((float) Color.red(i2)) * f) + (((float) Color.red(i)) * f2)), Math.round((((float) Color.green(i2)) * f) + (((float) Color.green(i)) * f2)), Math.round((((float) Color.blue(i2)) * f) + (((float) Color.blue(i)) * f2)));
    }

    public static float OooO0Oo(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return C5010HISPj7KHQ7.HISPj7KHQ7(f, f2, f3);
    }

    public final void BsUTWEAMAI(Canvas canvas) {
        Canvas canvas2 = canvas;
        int save = canvas.save();
        if (this.textToDraw != null && this.currentBounds.width() > 0.0f && this.currentBounds.height() > 0.0f) {
            this.textPaint.setTextSize(this.currentTextSize);
            float f = this.currentDrawX;
            float f2 = this.currentDrawY;
            boolean z = this.useTexture && this.expandedTitleTexture != null;
            float f3 = this.scale;
            if (f3 != 1.0f && !this.fadeModeEnabled) {
                canvas2.scale(f3, f3, f, f2);
            }
            if (z) {
                canvas2.drawBitmap(this.expandedTitleTexture, f, f2, this.texturePaint);
                canvas2.restoreToCount(save);
                return;
            }
            if (this.maxLines <= 1 || ((this.isRtl && !this.fadeModeEnabled) || this.useTexture || (this.fadeModeEnabled && this.expandedFraction <= this.fadeModeThresholdFraction))) {
                canvas2.translate(f, f2);
                this.textLayout.draw(canvas2);
            } else {
                float lineStart = this.currentDrawX - ((float) this.textLayout.getLineStart(0));
                int alpha = this.textPaint.getAlpha();
                canvas2.translate(lineStart, f2);
                if (!this.fadeModeEnabled) {
                    this.textPaint.setAlpha((int) (this.expandedTextBlend * ((float) alpha)));
                    if (Build.VERSION.SDK_INT >= 31) {
                        TextPaint textPaint2 = this.textPaint;
                        textPaint2.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, C5032HISPj7KHQ7.HISPj7KHQ7(this.currentShadowColor, textPaint2.getAlpha()));
                    }
                    this.textLayout.draw(canvas2);
                }
                if (!this.fadeModeEnabled) {
                    this.textPaint.setAlpha((int) (this.collapsedTextBlend * ((float) alpha)));
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    TextPaint textPaint3 = this.textPaint;
                    textPaint3.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, C5032HISPj7KHQ7.HISPj7KHQ7(this.currentShadowColor, textPaint3.getAlpha()));
                }
                int lineBaseline = this.textLayout.getLineBaseline(0);
                CharSequence charSequence = this.textToDrawCollapsed;
                float f4 = (float) lineBaseline;
                canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f4, this.textPaint);
                if (i >= 31) {
                    this.textPaint.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, this.currentShadowColor);
                }
                if (!this.fadeModeEnabled) {
                    String trim = this.textToDrawCollapsed.toString().trim();
                    if (trim.endsWith(ELLIPSIS_NORMAL)) {
                        trim = C0810OooO0o.SJowARcXwM(1, 0, trim);
                    }
                    String str = trim;
                    this.textPaint.setAlpha(alpha);
                    canvas.drawText(str, 0, Math.min(this.textLayout.getLineEnd(0), str.length()), 0.0f, f4, this.textPaint);
                }
            }
            canvas2.restoreToCount(save);
        }
    }

    public final void DxDJysLV5r(float f, boolean z) {
        float f2;
        float f3;
        Typeface typeface;
        StaticLayout staticLayout;
        Layout.Alignment alignment;
        if (this.text != null) {
            float width = (float) this.collapsedBounds.width();
            float width2 = (float) this.expandedBounds.width();
            boolean z2 = false;
            if (Math.abs(f - 1.0f) < 1.0E-5f) {
                f3 = this.collapsedTextSize;
                f2 = this.collapsedLetterSpacing;
                this.scale = 1.0f;
                typeface = this.collapsedTypeface;
            } else {
                float f4 = this.expandedTextSize;
                float f5 = this.expandedLetterSpacing;
                Typeface typeface2 = this.expandedTypeface;
                if (Math.abs(f - 0.0f) < 1.0E-5f) {
                    this.scale = 1.0f;
                } else {
                    this.scale = OooO0Oo(this.expandedTextSize, this.collapsedTextSize, f, this.textSizeInterpolator) / this.expandedTextSize;
                }
                float f6 = this.collapsedTextSize / this.expandedTextSize;
                width = (z || this.fadeModeEnabled || width2 * f6 <= width) ? width2 : Math.min(width / f6, width2);
                f3 = f4;
                f2 = f5;
                typeface = typeface2;
            }
            if (width > 0.0f) {
                boolean z3 = this.currentTextSize != f3;
                boolean z4 = this.currentLetterSpacing != f2;
                boolean z5 = this.currentTypeface != typeface;
                StaticLayout staticLayout2 = this.textLayout;
                boolean z6 = z3 || z4 || (staticLayout2 != null && (width > ((float) staticLayout2.getWidth()) ? 1 : (width == ((float) staticLayout2.getWidth()) ? 0 : -1)) != 0) || z5 || this.boundsChanged;
                this.currentTextSize = f3;
                this.currentLetterSpacing = f2;
                this.currentTypeface = typeface;
                this.boundsChanged = false;
                TextPaint textPaint2 = this.textPaint;
                if (this.scale != 1.0f) {
                    z2 = true;
                }
                textPaint2.setLinearText(z2);
                z2 = z6;
            }
            if (this.textToDraw == null || z2) {
                this.textPaint.setTextSize(this.currentTextSize);
                this.textPaint.setTypeface(this.currentTypeface);
                this.textPaint.setLetterSpacing(this.currentLetterSpacing);
                boolean Wja3o2vx62 = Wja3o2vx62(this.text);
                this.isRtl = Wja3o2vx62;
                int i = this.maxLines;
                if (i <= 1 || ((Wja3o2vx62 && !this.fadeModeEnabled) || this.useTexture)) {
                    i = 1;
                }
                if (i == 1) {
                    try {
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    } catch (StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException e) {
                        Log.e(TAG, e.getCause().getMessage(), e);
                        staticLayout = null;
                    }
                } else {
                    int absoluteGravity = Gravity.getAbsoluteGravity(this.expandedTextGravity, Wja3o2vx62 ? 1 : 0) & 7;
                    alignment = absoluteGravity != 1 ? absoluteGravity != 5 ? this.isRtl ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.isRtl ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
                }
                C5112OooOO0O oooOO0O = new C5112OooOO0O((int) width, this.text, this.textPaint);
                oooOO0O.eyd3OXAZgV(this.titleTextEllipsize);
                oooOO0O.R7N8DF4OVS(Wja3o2vx62);
                oooOO0O.Wja3o2vx62(alignment);
                oooOO0O.BsUTWEAMAI();
                oooOO0O.SJowARcXwM(i);
                oooOO0O.cWbN6pumKk(this.lineSpacingAdd, this.lineSpacingMultiplier);
                oooOO0O.DxDJysLV5r(this.hyphenationFrequency);
                staticLayout = oooOO0O.HISPj7KHQ7();
                staticLayout.getClass();
                this.textLayout = staticLayout;
                this.textToDraw = staticLayout.getText();
            }
        }
    }

    public final void OooO(int i) {
        C5133R7N8DF4OVS r7n8df4ovs = new C5133R7N8DF4OVS(this.view.getContext(), i);
        if (r7n8df4ovs.SJowARcXwM() != null) {
            this.collapsedTextColor = r7n8df4ovs.SJowARcXwM();
        }
        if (r7n8df4ovs.OyIbF7L6XB() != 0.0f) {
            this.collapsedTextSize = r7n8df4ovs.OyIbF7L6XB();
        }
        ColorStateList colorStateList = r7n8df4ovs.HISPj7KHQ7;
        if (colorStateList != null) {
            this.collapsedShadowColor = colorStateList;
        }
        this.collapsedShadowDx = r7n8df4ovs.BsUTWEAMAI;
        this.collapsedShadowDy = r7n8df4ovs.R7N8DF4OVS;
        this.collapsedShadowRadius = r7n8df4ovs.cWbN6pumKk;
        this.collapsedLetterSpacing = r7n8df4ovs.OyIbF7L6XB;
        C5135Wja3o2vx62 wja3o2vx62 = this.collapsedFontCallback;
        if (wja3o2vx62 != null) {
            wja3o2vx62.eyd3OXAZgV();
        }
        this.collapsedFontCallback = new C5135Wja3o2vx62(new SJowARcXwM(this, 18), r7n8df4ovs.BsUTWEAMAI());
        r7n8df4ovs.cWbN6pumKk(this.view.getContext(), this.collapsedFontCallback);
        OooO0o(false);
    }

    public final int OooO00o(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.state;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final float OooO0O0() {
        TextPaint textPaint2 = this.tmpPaint;
        textPaint2.setTextSize(this.expandedTextSize);
        textPaint2.setTypeface(this.expandedTypeface);
        textPaint2.setLetterSpacing(this.expandedLetterSpacing);
        return -this.tmpPaint.ascent();
    }

    public final float OooO0OO() {
        return this.expandedFraction;
    }

    public final void OooO0o(boolean z) {
        StaticLayout staticLayout;
        if ((this.view.getHeight() > 0 && this.view.getWidth() > 0) || z) {
            DxDJysLV5r(1.0f, z);
            CharSequence charSequence = this.textToDraw;
            if (!(charSequence == null || (staticLayout = this.textLayout) == null)) {
                this.textToDrawCollapsed = TextUtils.ellipsize(charSequence, this.textPaint, (float) staticLayout.getWidth(), this.titleTextEllipsize);
            }
            CharSequence charSequence2 = this.textToDrawCollapsed;
            int i = 0;
            float f = 0.0f;
            if (charSequence2 != null) {
                this.collapsedTextWidth = this.textPaint.measureText(charSequence2, 0, charSequence2.length());
            } else {
                this.collapsedTextWidth = 0.0f;
            }
            int absoluteGravity = Gravity.getAbsoluteGravity(this.collapsedTextGravity, this.isRtl ? 1 : 0);
            int i2 = absoluteGravity & 112;
            if (i2 == 48) {
                this.collapsedDrawY = (float) this.collapsedBounds.top;
            } else if (i2 != 80) {
                this.collapsedDrawY = ((float) this.collapsedBounds.centerY()) - ((this.textPaint.descent() - this.textPaint.ascent()) / 2.0f);
            } else {
                this.collapsedDrawY = this.textPaint.ascent() + ((float) this.collapsedBounds.bottom);
            }
            int i3 = absoluteGravity & 8388615;
            if (i3 == 1) {
                this.collapsedDrawX = ((float) this.collapsedBounds.centerX()) - (this.collapsedTextWidth / 2.0f);
            } else if (i3 != 5) {
                this.collapsedDrawX = (float) this.collapsedBounds.left;
            } else {
                this.collapsedDrawX = ((float) this.collapsedBounds.right) - this.collapsedTextWidth;
            }
            DxDJysLV5r(0.0f, z);
            StaticLayout staticLayout2 = this.textLayout;
            float height = staticLayout2 != null ? (float) staticLayout2.getHeight() : 0.0f;
            StaticLayout staticLayout3 = this.textLayout;
            if (staticLayout3 == null || this.maxLines <= 1) {
                CharSequence charSequence3 = this.textToDraw;
                if (charSequence3 != null) {
                    f = this.textPaint.measureText(charSequence3, 0, charSequence3.length());
                }
            } else {
                f = (float) staticLayout3.getWidth();
            }
            StaticLayout staticLayout4 = this.textLayout;
            if (staticLayout4 != null) {
                i = staticLayout4.getLineCount();
            }
            this.expandedLineCount = i;
            int absoluteGravity2 = Gravity.getAbsoluteGravity(this.expandedTextGravity, this.isRtl ? 1 : 0);
            int i4 = absoluteGravity2 & 112;
            if (i4 == 48) {
                this.expandedDrawY = (float) this.expandedBounds.top;
            } else if (i4 != 80) {
                this.expandedDrawY = ((float) this.expandedBounds.centerY()) - (height / 2.0f);
            } else {
                this.expandedDrawY = this.textPaint.descent() + (((float) this.expandedBounds.bottom) - height);
            }
            int i5 = absoluteGravity2 & 8388615;
            if (i5 == 1) {
                this.expandedDrawX = ((float) this.expandedBounds.centerX()) - (f / 2.0f);
            } else if (i5 != 5) {
                this.expandedDrawX = (float) this.expandedBounds.left;
            } else {
                this.expandedDrawX = ((float) this.expandedBounds.right) - f;
            }
            Bitmap bitmap = this.expandedTitleTexture;
            if (bitmap != null) {
                bitmap.recycle();
                this.expandedTitleTexture = null;
            }
            OooOOo(this.expandedFraction);
            eyd3OXAZgV(this.expandedFraction);
        }
    }

    public final void OooO0o0(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.collapsedTypefaceDefault;
            if (typeface != null) {
                this.collapsedTypefaceBold = C8258OooOO0.OooOo0o(configuration, typeface);
            }
            Typeface typeface2 = this.expandedTypefaceDefault;
            if (typeface2 != null) {
                this.expandedTypefaceBold = C8258OooOO0.OooOo0o(configuration, typeface2);
            }
            Typeface typeface3 = this.collapsedTypefaceBold;
            if (typeface3 == null) {
                typeface3 = this.collapsedTypefaceDefault;
            }
            this.collapsedTypeface = typeface3;
            Typeface typeface4 = this.expandedTypefaceBold;
            if (typeface4 == null) {
                typeface4 = this.expandedTypefaceDefault;
            }
            this.expandedTypeface = typeface4;
            OooO0o(true);
        }
    }

    public final void OooO0oO(ColorStateList colorStateList) {
        if (this.collapsedTextColor != colorStateList || this.expandedTextColor != colorStateList) {
            this.collapsedTextColor = colorStateList;
            this.expandedTextColor = colorStateList;
            OooO0o(false);
        }
    }

    public final void OooO0oo(Rect rect) {
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        Rect rect2 = this.collapsedBounds;
        if (rect2.left != i || rect2.top != i2 || rect2.right != i3 || rect2.bottom != i4) {
            rect2.set(i, i2, i3, i4);
            this.boundsChanged = true;
        }
    }

    public final void OooOO0(ColorStateList colorStateList) {
        if (this.collapsedTextColor != colorStateList) {
            this.collapsedTextColor = colorStateList;
            OooO0o(false);
        }
    }

    public final void OooOO0O(int i) {
        if (this.collapsedTextGravity != i) {
            this.collapsedTextGravity = i;
            OooO0o(false);
        }
    }

    public final boolean OooOO0o(Typeface typeface) {
        C5135Wja3o2vx62 wja3o2vx62 = this.collapsedFontCallback;
        if (wja3o2vx62 != null) {
            wja3o2vx62.eyd3OXAZgV();
        }
        if (this.collapsedTypefaceDefault == typeface) {
            return false;
        }
        this.collapsedTypefaceDefault = typeface;
        Typeface OooOo0o = C8258OooOO0.OooOo0o(this.view.getContext().getResources().getConfiguration(), typeface);
        this.collapsedTypefaceBold = OooOo0o;
        if (OooOo0o == null) {
            OooOo0o = this.collapsedTypefaceDefault;
        }
        this.collapsedTypeface = OooOo0o;
        return true;
    }

    public final void OooOOO(float f) {
        if (this.expandedLetterSpacing != f) {
            this.expandedLetterSpacing = f;
            OooO0o(false);
        }
    }

    public final void OooOOO0(Rect rect) {
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        Rect rect2 = this.expandedBounds;
        if (rect2.left != i || rect2.top != i2 || rect2.right != i3 || rect2.bottom != i4) {
            rect2.set(i, i2, i3, i4);
            this.boundsChanged = true;
        }
    }

    public final void OooOOOO(int i) {
        if (this.expandedTextGravity != i) {
            this.expandedTextGravity = i;
            OooO0o(false);
        }
    }

    public final void OooOOOo(float f) {
        if (this.expandedTextSize != f) {
            this.expandedTextSize = f;
            OooO0o(false);
        }
    }

    public final void OooOOo(float f) {
        boolean z = false;
        DxDJysLV5r(f, false);
        if (USE_SCALING_TEXTURE && this.scale != 1.0f) {
            z = true;
        }
        this.useTexture = z;
        if (z && this.expandedTitleTexture == null && !this.expandedBounds.isEmpty() && !TextUtils.isEmpty(this.textToDraw)) {
            eyd3OXAZgV(0.0f);
            int width = this.textLayout.getWidth();
            int height = this.textLayout.getHeight();
            if (width > 0 && height > 0) {
                this.expandedTitleTexture = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                this.textLayout.draw(new Canvas(this.expandedTitleTexture));
                if (this.texturePaint == null) {
                    this.texturePaint = new Paint(3);
                }
            }
        }
        View view2 = this.view;
        int i = C1550OoooOo0.HISPj7KHQ7;
        view2.postInvalidateOnAnimation();
    }

    public final void OooOOo0(float f) {
        float OooO00o = C8252OooO0OO.OooO00o(f, 0.0f, 1.0f);
        if (OooO00o != this.expandedFraction) {
            this.expandedFraction = OooO00o;
            eyd3OXAZgV(OooO00o);
        }
    }

    public final void OooOOoo(LinearInterpolator linearInterpolator) {
        this.positionInterpolator = linearInterpolator;
        OooO0o(false);
    }

    public final void OooOo0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.text, charSequence)) {
            this.text = charSequence;
            this.textToDraw = null;
            Bitmap bitmap = this.expandedTitleTexture;
            if (bitmap != null) {
                bitmap.recycle();
                this.expandedTitleTexture = null;
            }
            OooO0o(false);
        }
    }

    public final boolean OooOo00(int[] iArr) {
        ColorStateList colorStateList;
        this.state = iArr;
        ColorStateList colorStateList2 = this.collapsedTextColor;
        if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = this.expandedTextColor) == null || !colorStateList.isStateful())) {
            return false;
        }
        OooO0o(false);
        return true;
    }

    public final void OooOo0O(LinearInterpolator linearInterpolator) {
        this.textSizeInterpolator = linearInterpolator;
        OooO0o(false);
    }

    public final void OooOo0o(Typeface typeface) {
        boolean z;
        boolean OooOO0o = OooOO0o(typeface);
        C5135Wja3o2vx62 wja3o2vx62 = this.expandedFontCallback;
        if (wja3o2vx62 != null) {
            wja3o2vx62.eyd3OXAZgV();
        }
        if (this.expandedTypefaceDefault != typeface) {
            this.expandedTypefaceDefault = typeface;
            Typeface OooOo0o = C8258OooOO0.OooOo0o(this.view.getContext().getResources().getConfiguration(), typeface);
            this.expandedTypefaceBold = OooOo0o;
            if (OooOo0o == null) {
                OooOo0o = this.expandedTypefaceDefault;
            }
            this.expandedTypeface = OooOo0o;
            z = true;
        } else {
            z = false;
        }
        if (OooOO0o || z) {
            OooO0o(false);
        }
    }

    public final int OyIbF7L6XB() {
        return OooO00o(this.collapsedTextColor);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0080  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R7N8DF4OVS(android.graphics.RectF r9, int r10, int r11) {
        /*
            r8 = this;
            java.lang.CharSequence r0 = r8.text
            boolean r0 = r8.Wja3o2vx62(r0)
            r8.isRtl = r0
            r1 = 5
            r2 = 1073741824(0x40000000, float:2.0)
            r3 = 8388613(0x800005, float:1.175495E-38)
            r4 = 1
            r5 = 17
            if (r11 == r5) goto L_0x0040
            r6 = r11 & 7
            if (r6 != r4) goto L_0x0018
            goto L_0x0040
        L_0x0018:
            r6 = r11 & r3
            if (r6 == r3) goto L_0x0031
            r6 = r11 & 5
            if (r6 != r1) goto L_0x0021
            goto L_0x0031
        L_0x0021:
            if (r0 == 0) goto L_0x002b
            android.graphics.Rect r0 = r8.collapsedBounds
            int r0 = r0.right
            float r0 = (float) r0
            float r6 = r8.collapsedTextWidth
            goto L_0x0045
        L_0x002b:
            android.graphics.Rect r0 = r8.collapsedBounds
            int r0 = r0.left
        L_0x002f:
            float r0 = (float) r0
            goto L_0x0046
        L_0x0031:
            if (r0 == 0) goto L_0x0038
            android.graphics.Rect r0 = r8.collapsedBounds
            int r0 = r0.left
            goto L_0x002f
        L_0x0038:
            android.graphics.Rect r0 = r8.collapsedBounds
            int r0 = r0.right
            float r0 = (float) r0
            float r6 = r8.collapsedTextWidth
            goto L_0x0045
        L_0x0040:
            float r0 = (float) r10
            float r0 = r0 / r2
            float r6 = r8.collapsedTextWidth
            float r6 = r6 / r2
        L_0x0045:
            float r0 = r0 - r6
        L_0x0046:
            android.graphics.Rect r6 = r8.collapsedBounds
            int r6 = r6.left
            float r6 = (float) r6
            float r0 = java.lang.Math.max(r0, r6)
            r9.left = r0
            android.graphics.Rect r6 = r8.collapsedBounds
            int r7 = r6.top
            float r7 = (float) r7
            r9.top = r7
            if (r11 == r5) goto L_0x0080
            r5 = r11 & 7
            if (r5 != r4) goto L_0x005f
            goto L_0x0080
        L_0x005f:
            r10 = r11 & r3
            if (r10 == r3) goto L_0x0074
            r10 = r11 & 5
            if (r10 != r1) goto L_0x0068
            goto L_0x0074
        L_0x0068:
            boolean r10 = r8.isRtl
            if (r10 == 0) goto L_0x0070
            int r10 = r6.right
        L_0x006e:
            float r10 = (float) r10
            goto L_0x0086
        L_0x0070:
            float r10 = r8.collapsedTextWidth
            float r10 = r10 + r0
            goto L_0x0086
        L_0x0074:
            boolean r10 = r8.isRtl
            if (r10 == 0) goto L_0x007d
            float r10 = r8.collapsedTextWidth
            float r0 = r0 + r10
            r10 = r0
            goto L_0x0086
        L_0x007d:
            int r10 = r6.right
            goto L_0x006e
        L_0x0080:
            float r10 = (float) r10
            float r10 = r10 / r2
            float r11 = r8.collapsedTextWidth
            float r11 = r11 / r2
            float r10 = r10 + r11
        L_0x0086:
            int r11 = r6.right
            float r11 = (float) r11
            float r10 = java.lang.Math.min(r10, r11)
            r9.right = r10
            android.graphics.Rect r10 = r8.collapsedBounds
            int r10 = r10.top
            float r10 = (float) r10
            float r11 = r8.SJowARcXwM()
            float r11 = r11 + r10
            r9.bottom = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.Wja3o2vx62.R7N8DF4OVS(android.graphics.RectF, int, int):void");
    }

    public final float SJowARcXwM() {
        TextPaint textPaint2 = this.tmpPaint;
        textPaint2.setTextSize(this.collapsedTextSize);
        textPaint2.setTypeface(this.collapsedTypeface);
        textPaint2.setLetterSpacing(this.collapsedLetterSpacing);
        return -this.tmpPaint.ascent();
    }

    public final boolean Wja3o2vx62(CharSequence charSequence) {
        View view2 = this.view;
        int i = C1550OoooOo0.HISPj7KHQ7;
        boolean z = true;
        if (view2.getLayoutDirection() != 1) {
            z = false;
        }
        if (!this.isRtlTextDirectionHeuristicsEnabled) {
            return z;
        }
        return (z ? OooO0O0.DxDJysLV5r : OooO0O0.eyd3OXAZgV).Wja3o2vx62(charSequence, charSequence.length());
    }

    public final ColorStateList cWbN6pumKk() {
        return this.collapsedTextColor;
    }

    public final void eyd3OXAZgV(float f) {
        float f2;
        if (this.fadeModeEnabled) {
            this.currentBounds.set(f < this.fadeModeThresholdFraction ? this.expandedBounds : this.collapsedBounds);
        } else {
            this.currentBounds.left = OooO0Oo((float) this.expandedBounds.left, (float) this.collapsedBounds.left, f, this.positionInterpolator);
            this.currentBounds.top = OooO0Oo(this.expandedDrawY, this.collapsedDrawY, f, this.positionInterpolator);
            this.currentBounds.right = OooO0Oo((float) this.expandedBounds.right, (float) this.collapsedBounds.right, f, this.positionInterpolator);
            this.currentBounds.bottom = OooO0Oo((float) this.expandedBounds.bottom, (float) this.collapsedBounds.bottom, f, this.positionInterpolator);
        }
        if (!this.fadeModeEnabled) {
            this.currentDrawX = OooO0Oo(this.expandedDrawX, this.collapsedDrawX, f, this.positionInterpolator);
            this.currentDrawY = OooO0Oo(this.expandedDrawY, this.collapsedDrawY, f, this.positionInterpolator);
            OooOOo(f);
            f2 = f;
        } else if (f < this.fadeModeThresholdFraction) {
            this.currentDrawX = this.expandedDrawX;
            this.currentDrawY = this.expandedDrawY;
            OooOOo(0.0f);
            f2 = 0.0f;
        } else {
            this.currentDrawX = this.collapsedDrawX;
            this.currentDrawY = this.collapsedDrawY - ((float) Math.max(0, this.currentOffsetY));
            OooOOo(1.0f);
            f2 = 1.0f;
        }
        C1863Wja3o2vx62 wja3o2vx62 = C5010HISPj7KHQ7.Wja3o2vx62;
        this.collapsedTextBlend = 1.0f - OooO0Oo(0.0f, 1.0f, 1.0f - f, wja3o2vx62);
        View view2 = this.view;
        int i = C1550OoooOo0.HISPj7KHQ7;
        view2.postInvalidateOnAnimation();
        this.expandedTextBlend = OooO0Oo(1.0f, 0.0f, f, wja3o2vx62);
        this.view.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.collapsedTextColor;
        ColorStateList colorStateList2 = this.expandedTextColor;
        if (colorStateList != colorStateList2) {
            this.textPaint.setColor(HISPj7KHQ7(f2, OooO00o(colorStateList2), OooO00o(this.collapsedTextColor)));
        } else {
            this.textPaint.setColor(OooO00o(colorStateList));
        }
        int i2 = Build.VERSION.SDK_INT;
        float f3 = this.collapsedLetterSpacing;
        float f4 = this.expandedLetterSpacing;
        if (f3 != f4) {
            this.textPaint.setLetterSpacing(OooO0Oo(f4, f3, f, wja3o2vx62));
        } else {
            this.textPaint.setLetterSpacing(f3);
        }
        this.currentShadowRadius = C5010HISPj7KHQ7.HISPj7KHQ7(this.expandedShadowRadius, this.collapsedShadowRadius, f);
        this.currentShadowDx = C5010HISPj7KHQ7.HISPj7KHQ7(this.expandedShadowDx, this.collapsedShadowDx, f);
        this.currentShadowDy = C5010HISPj7KHQ7.HISPj7KHQ7(this.expandedShadowDy, this.collapsedShadowDy, f);
        int HISPj7KHQ7 = HISPj7KHQ7(f, OooO00o(this.expandedShadowColor), OooO00o(this.collapsedShadowColor));
        this.currentShadowColor = HISPj7KHQ7;
        this.textPaint.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, HISPj7KHQ7);
        if (this.fadeModeEnabled) {
            int alpha = this.textPaint.getAlpha();
            float f5 = this.fadeModeThresholdFraction;
            this.textPaint.setAlpha((int) ((f <= f5 ? C5010HISPj7KHQ7.Wja3o2vx62(1.0f, 0.0f, this.fadeModeStartFraction, f5, f) : C5010HISPj7KHQ7.Wja3o2vx62(0.0f, 1.0f, f5, 1.0f, f)) * ((float) alpha)));
            if (i2 >= 31) {
                TextPaint textPaint2 = this.textPaint;
                textPaint2.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, C5032HISPj7KHQ7.HISPj7KHQ7(this.currentShadowColor, textPaint2.getAlpha()));
            }
        }
        this.view.postInvalidateOnAnimation();
    }
}
