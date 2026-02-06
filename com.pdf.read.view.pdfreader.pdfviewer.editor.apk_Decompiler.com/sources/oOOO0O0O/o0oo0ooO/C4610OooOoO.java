package oOOO0O0O.o0Oo0OOo;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.annotation.Nullable;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooOoO  reason: case insensitive filesystem */
public final class C4610OooOoO {
    private static final float INNER_PADDING_RATIO = 0.125f;
    private static final String TAG = "SubtitlePainter";
    private int backgroundColor;
    private final Paint bitmapPaint;
    private Rect bitmapRect;
    private float bottomPaddingFraction;
    @Nullable
    private Bitmap cueBitmap;
    private float cueBitmapHeight;
    private float cueLine;
    private int cueLineAnchor;
    private int cueLineType;
    private float cuePosition;
    private int cuePositionAnchor;
    private float cueSize;
    @Nullable
    private CharSequence cueText;
    @Nullable
    private Layout.Alignment cueTextAlignment;
    private float cueTextSizePx;
    private float defaultTextSizePx;
    private int edgeColor;
    private StaticLayout edgeLayout;
    private int edgeType;
    private int foregroundColor;
    private final float outlineWidth;
    private int parentBottom;
    private int parentLeft;
    private int parentRight;
    private int parentTop;
    private final float shadowOffset;
    private final float shadowRadius;
    private final float spacingAdd;
    private final float spacingMult;
    private StaticLayout textLayout;
    private int textLeft;
    private int textPaddingX;
    private final TextPaint textPaint;
    private int textTop;
    private int windowColor;
    private final Paint windowPaint;

    public C4610OooOoO(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{16843287, 16843288}, 0, 0);
        this.spacingAdd = (float) obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.spacingMult = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = (float) Math.round((((float) context.getResources().getDisplayMetrics().densityDpi) * 2.0f) / 160.0f);
        this.outlineWidth = round;
        this.shadowRadius = round;
        this.shadowOffset = round;
        TextPaint textPaint2 = new TextPaint();
        this.textPaint = textPaint2;
        textPaint2.setAntiAlias(true);
        textPaint2.setSubpixelText(true);
        Paint paint = new Paint();
        this.windowPaint = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.bitmapPaint = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:142:0x0348  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x034b  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x039f  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x03fd  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0400  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x019f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62 r28, oOOO0O0O.o0Oo0OOo.C4586BsUTWEAMAI r29, float r30, float r31, float r32, android.graphics.Canvas r33, int r34, int r35, int r36, int r37) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r6 = r33
            r7 = r34
            r8 = r35
            r9 = r36
            r10 = r37
            android.graphics.Bitmap r11 = r1.o0000OOo
            if (r11 != 0) goto L_0x001c
            r14 = 1
            goto L_0x001d
        L_0x001c:
            r14 = 0
        L_0x001d:
            java.lang.CharSequence r15 = r1.o0000OO0
            if (r14 == 0) goto L_0x0032
            boolean r16 = android.text.TextUtils.isEmpty(r15)
            if (r16 == 0) goto L_0x0028
            return
        L_0x0028:
            boolean r13 = r1.o0000oO0
            if (r13 == 0) goto L_0x002f
            int r13 = r1.o0000oOO
            goto L_0x0034
        L_0x002f:
            int r13 = r2.eyd3OXAZgV
            goto L_0x0034
        L_0x0032:
            r13 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L_0x0034:
            java.lang.CharSequence r12 = r0.cueText
            float r6 = r1.o0000o
            r18 = r14
            float r14 = r1.o0000o0o
            int r10 = r1.o0000o0O
            float r9 = r1.o0000o0
            int r8 = r1.o0000OoO
            int r7 = r1.o0000Oo
            float r5 = r1.o0000Oo0
            android.text.Layout$Alignment r1 = r1.o0000OO
            if (r12 == r15) goto L_0x005f
            if (r12 == 0) goto L_0x0053
            boolean r12 = r12.equals(r15)
            if (r12 == 0) goto L_0x0053
            goto L_0x005f
        L_0x0053:
            r4 = r6
            r12 = r10
            r6 = r5
            r10 = r8
            r5 = r33
        L_0x0059:
            r8 = r7
            r7 = r9
            r9 = r18
            goto L_0x0151
        L_0x005f:
            android.text.Layout$Alignment r12 = r0.cueTextAlignment
            boolean r12 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7(r12, r1)
            if (r12 == 0) goto L_0x0053
            android.graphics.Bitmap r12 = r0.cueBitmap
            if (r12 != r11) goto L_0x0053
            float r12 = r0.cueLine
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 != 0) goto L_0x0053
            int r12 = r0.cueLineType
            if (r12 != r7) goto L_0x0053
            int r12 = r0.cueLineAnchor
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r19 = r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            boolean r5 = r12.equals(r5)
            if (r5 == 0) goto L_0x014a
            float r5 = r0.cuePosition
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 != 0) goto L_0x014a
            int r5 = r0.cuePositionAnchor
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            boolean r5 = r5.equals(r12)
            if (r5 == 0) goto L_0x014a
            float r5 = r0.cueSize
            int r5 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r5 != 0) goto L_0x014a
            float r5 = r0.cueBitmapHeight
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L_0x014a
            int r5 = r0.foregroundColor
            int r12 = r2.HISPj7KHQ7
            if (r5 != r12) goto L_0x014a
            int r5 = r0.backgroundColor
            int r12 = r2.Wja3o2vx62
            if (r5 != r12) goto L_0x014a
            int r5 = r0.windowColor
            if (r5 != r13) goto L_0x014a
            int r5 = r0.edgeType
            int r12 = r2.DxDJysLV5r
            if (r5 != r12) goto L_0x014a
            int r5 = r0.edgeColor
            int r12 = r2.BsUTWEAMAI
            if (r5 != r12) goto L_0x014a
            android.text.TextPaint r5 = r0.textPaint
            android.graphics.Typeface r5 = r5.getTypeface()
            android.graphics.Typeface r12 = r2.R7N8DF4OVS
            boolean r5 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7(r5, r12)
            if (r5 == 0) goto L_0x014a
            float r5 = r0.defaultTextSizePx
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x014a
            float r5 = r0.cueTextSizePx
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r5 != 0) goto L_0x014a
            float r5 = r0.bottomPaddingFraction
            r12 = r32
            r26 = r19
            r19 = r6
            r6 = r26
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r5 != 0) goto L_0x0142
            int r5 = r0.parentLeft
            r20 = r8
            r8 = r7
            r7 = r34
            if (r5 != r7) goto L_0x0137
            int r5 = r0.parentTop
            r21 = r9
            r9 = r35
            r26 = r20
            r20 = r10
            r10 = r26
            if (r5 != r9) goto L_0x012c
            int r5 = r0.parentRight
            r9 = r36
            r7 = r21
            if (r5 != r9) goto L_0x0123
            int r5 = r0.parentBottom
            r9 = r37
            r12 = r20
            if (r5 != r9) goto L_0x011c
            r5 = r33
            r9 = r18
            r0.Wja3o2vx62(r5, r9)
            return
        L_0x011c:
            r5 = r33
            r9 = r18
            r4 = r19
            goto L_0x0151
        L_0x0123:
            r5 = r33
            r9 = r18
            r4 = r19
            r12 = r20
            goto L_0x0151
        L_0x012c:
            r5 = r33
            r9 = r18
            r4 = r19
            r12 = r20
            r7 = r21
            goto L_0x0151
        L_0x0137:
            r5 = r33
            r7 = r9
            r12 = r10
            r9 = r18
            r4 = r19
            r10 = r20
            goto L_0x0151
        L_0x0142:
            r5 = r33
            r12 = r10
            r4 = r19
        L_0x0147:
            r10 = r8
            goto L_0x0059
        L_0x014a:
            r5 = r33
            r4 = r6
            r12 = r10
            r6 = r19
            goto L_0x0147
        L_0x0151:
            r0.cueText = r15
            r0.cueTextAlignment = r1
            r0.cueBitmap = r11
            r0.cueLine = r6
            r0.cueLineType = r8
            r0.cueLineAnchor = r10
            r0.cuePosition = r7
            r0.cuePositionAnchor = r12
            r0.cueSize = r14
            r0.cueBitmapHeight = r4
            int r1 = r2.HISPj7KHQ7
            r0.foregroundColor = r1
            int r1 = r2.Wja3o2vx62
            r0.backgroundColor = r1
            r0.windowColor = r13
            int r1 = r2.DxDJysLV5r
            r0.edgeType = r1
            int r1 = r2.BsUTWEAMAI
            r0.edgeColor = r1
            android.text.TextPaint r1 = r0.textPaint
            android.graphics.Typeface r2 = r2.R7N8DF4OVS
            r1.setTypeface(r2)
            r0.defaultTextSizePx = r3
            r1 = r31
            r0.cueTextSizePx = r1
            r1 = r32
            r0.bottomPaddingFraction = r1
            r1 = r34
            r0.parentLeft = r1
            r1 = r35
            r2 = r36
            r0.parentTop = r1
            r0.parentRight = r2
            r1 = r37
            r12 = r9
            r0.parentBottom = r1
            r1 = 2
            r2 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            if (r12 == 0) goto L_0x039f
            java.lang.CharSequence r3 = r0.cueText
            r3.getClass()
            java.lang.CharSequence r3 = r0.cueText
            boolean r4 = r3 instanceof android.text.SpannableStringBuilder
            if (r4 == 0) goto L_0x01ad
            android.text.SpannableStringBuilder r3 = (android.text.SpannableStringBuilder) r3
            goto L_0x01b4
        L_0x01ad:
            android.text.SpannableStringBuilder r3 = new android.text.SpannableStringBuilder
            java.lang.CharSequence r4 = r0.cueText
            r3.<init>(r4)
        L_0x01b4:
            int r4 = r0.parentRight
            int r6 = r0.parentLeft
            int r4 = r4 - r6
            int r6 = r0.parentBottom
            int r7 = r0.parentTop
            int r6 = r6 - r7
            android.text.TextPaint r7 = r0.textPaint
            float r8 = r0.defaultTextSizePx
            r7.setTextSize(r8)
            float r7 = r0.defaultTextSizePx
            r8 = 1040187392(0x3e000000, float:0.125)
            float r7 = r7 * r8
            r8 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 + r8
            int r7 = (int) r7
            int r8 = r7 * 2
            int r9 = r4 - r8
            float r10 = r0.cueSize
            int r11 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r11 == 0) goto L_0x01db
            float r9 = (float) r9
            float r9 = r9 * r10
            int r9 = (int) r9
        L_0x01db:
            java.lang.String r10 = "SubtitlePainter"
            if (r9 > 0) goto L_0x01e8
            java.lang.String r1 = "Skipped drawing subtitle cue (insufficient space)"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r10, r1)
            r32 = r12
            goto L_0x039b
        L_0x01e8:
            float r11 = r0.cueTextSizePx
            r13 = 0
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            r14 = 16711680(0xff0000, float:2.3418052E-38)
            if (r11 <= 0) goto L_0x0202
            android.text.style.AbsoluteSizeSpan r11 = new android.text.style.AbsoluteSizeSpan
            float r15 = r0.cueTextSizePx
            int r15 = (int) r15
            r11.<init>(r15)
            int r15 = r3.length()
            r13 = 0
            r3.setSpan(r11, r13, r15, r14)
            goto L_0x0203
        L_0x0202:
            r13 = 0
        L_0x0203:
            android.text.SpannableStringBuilder r11 = new android.text.SpannableStringBuilder
            r11.<init>(r3)
            int r15 = r0.edgeType
            r2 = 1
            if (r15 != r2) goto L_0x0227
            int r2 = r11.length()
            java.lang.Class<android.text.style.ForegroundColorSpan> r15 = android.text.style.ForegroundColorSpan.class
            java.lang.Object[] r2 = r11.getSpans(r13, r2, r15)
            android.text.style.ForegroundColorSpan[] r2 = (android.text.style.ForegroundColorSpan[]) r2
            int r13 = r2.length
            r15 = 0
        L_0x021b:
            if (r15 >= r13) goto L_0x0227
            r14 = r2[r15]
            r11.removeSpan(r14)
            int r15 = r15 + 1
            r14 = 16711680(0xff0000, float:2.3418052E-38)
            goto L_0x021b
        L_0x0227:
            int r2 = r0.backgroundColor
            int r2 = android.graphics.Color.alpha(r2)
            if (r2 <= 0) goto L_0x0259
            int r2 = r0.edgeType
            if (r2 == 0) goto L_0x0235
            if (r2 != r1) goto L_0x0239
        L_0x0235:
            r14 = 0
            r15 = 16711680(0xff0000, float:2.3418052E-38)
            goto L_0x024b
        L_0x0239:
            android.text.style.BackgroundColorSpan r2 = new android.text.style.BackgroundColorSpan
            int r13 = r0.backgroundColor
            r2.<init>(r13)
            int r13 = r11.length()
            r14 = 0
            r15 = 16711680(0xff0000, float:2.3418052E-38)
            r11.setSpan(r2, r14, r13, r15)
            goto L_0x0259
        L_0x024b:
            android.text.style.BackgroundColorSpan r2 = new android.text.style.BackgroundColorSpan
            int r13 = r0.backgroundColor
            r2.<init>(r13)
            int r13 = r3.length()
            r3.setSpan(r2, r14, r13, r15)
        L_0x0259:
            android.text.Layout$Alignment r2 = r0.cueTextAlignment
            if (r2 != 0) goto L_0x025f
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_CENTER
        L_0x025f:
            android.text.StaticLayout r13 = new android.text.StaticLayout
            android.text.TextPaint r14 = r0.textPaint
            float r15 = r0.spacingMult
            float r1 = r0.spacingAdd
            r25 = 1
            r18 = r13
            r19 = r3
            r20 = r14
            r21 = r9
            r22 = r2
            r23 = r15
            r24 = r1
            r18.<init>(r19, r20, r21, r22, r23, r24, r25)
            r0.textLayout = r13
            int r1 = r13.getHeight()
            android.text.StaticLayout r13 = r0.textLayout
            int r13 = r13.getLineCount()
            r14 = 0
            r15 = 0
        L_0x0288:
            if (r14 >= r13) goto L_0x02a5
            r31 = r13
            android.text.StaticLayout r13 = r0.textLayout
            float r13 = r13.getLineWidth(r14)
            r32 = r12
            double r12 = (double) r13
            double r12 = java.lang.Math.ceil(r12)
            int r12 = (int) r12
            int r15 = java.lang.Math.max(r12, r15)
            int r14 = r14 + 1
            r13 = r31
            r12 = r32
            goto L_0x0288
        L_0x02a5:
            r32 = r12
            float r12 = r0.cueSize
            r13 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 == 0) goto L_0x02b3
            if (r15 >= r9) goto L_0x02b3
            goto L_0x02b4
        L_0x02b3:
            r9 = r15
        L_0x02b4:
            int r9 = r9 + r8
            float r8 = r0.cuePosition
            int r12 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r12 == 0) goto L_0x02e0
            float r4 = (float) r4
            float r4 = r4 * r8
            int r4 = java.lang.Math.round(r4)
            int r8 = r0.parentLeft
            int r4 = r4 + r8
            int r12 = r0.cuePositionAnchor
            r13 = 1
            if (r12 == r13) goto L_0x02cf
            r13 = 2
            if (r12 == r13) goto L_0x02cd
            goto L_0x02d4
        L_0x02cd:
            int r4 = r4 - r9
            goto L_0x02d4
        L_0x02cf:
            r13 = 2
            int r4 = r4 * 2
            int r4 = r4 - r9
            int r4 = r4 / r13
        L_0x02d4:
            int r4 = java.lang.Math.max(r4, r8)
            int r9 = r9 + r4
            int r8 = r0.parentRight
            int r8 = java.lang.Math.min(r9, r8)
            goto L_0x02e8
        L_0x02e0:
            r13 = 2
            int r4 = r4 - r9
            int r4 = r4 / r13
            int r8 = r0.parentLeft
            int r4 = r4 + r8
            int r8 = r4 + r9
        L_0x02e8:
            int r8 = r8 - r4
            if (r8 > 0) goto L_0x02f2
            java.lang.String r1 = "Skipped drawing subtitle cue (invalid horizontal positioning)"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r10, r1)
            goto L_0x039b
        L_0x02f2:
            float r9 = r0.cueLine
            r10 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r10 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r10 == 0) goto L_0x0351
            int r10 = r0.cueLineType
            if (r10 != 0) goto L_0x0316
            float r6 = (float) r6
            float r6 = r6 * r9
            int r6 = java.lang.Math.round(r6)
            int r9 = r0.parentTop
            int r6 = r6 + r9
            int r9 = r0.cueLineAnchor
            r10 = 2
            if (r9 != r10) goto L_0x030e
            goto L_0x0341
        L_0x030e:
            r12 = 1
            if (r9 != r12) goto L_0x0342
            int r6 = r6 * 2
            int r6 = r6 - r1
            int r6 = r6 / r10
            goto L_0x0342
        L_0x0316:
            android.text.StaticLayout r6 = r0.textLayout
            r9 = 0
            int r6 = r6.getLineBottom(r9)
            android.text.StaticLayout r10 = r0.textLayout
            int r9 = r10.getLineTop(r9)
            int r6 = r6 - r9
            float r9 = r0.cueLine
            r10 = 0
            int r10 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r10 < 0) goto L_0x0335
            float r6 = (float) r6
            float r9 = r9 * r6
            int r6 = java.lang.Math.round(r9)
            int r9 = r0.parentTop
            int r6 = r6 + r9
            goto L_0x0342
        L_0x0335:
            r10 = 1065353216(0x3f800000, float:1.0)
            float r9 = r9 + r10
            float r6 = (float) r6
            float r9 = r9 * r6
            int r6 = java.lang.Math.round(r9)
            int r9 = r0.parentBottom
            int r6 = r6 + r9
        L_0x0341:
            int r6 = r6 - r1
        L_0x0342:
            int r9 = r6 + r1
            int r10 = r0.parentBottom
            if (r9 <= r10) goto L_0x034b
            int r6 = r10 - r1
            goto L_0x035b
        L_0x034b:
            int r1 = r0.parentTop
            if (r6 >= r1) goto L_0x035b
            r6 = r1
            goto L_0x035b
        L_0x0351:
            int r9 = r0.parentBottom
            int r9 = r9 - r1
            float r1 = (float) r6
            float r6 = r0.bottomPaddingFraction
            float r1 = r1 * r6
            int r1 = (int) r1
            int r6 = r9 - r1
        L_0x035b:
            android.text.StaticLayout r1 = new android.text.StaticLayout
            android.text.TextPaint r9 = r0.textPaint
            float r10 = r0.spacingMult
            float r12 = r0.spacingAdd
            r25 = 1
            r18 = r1
            r19 = r3
            r20 = r9
            r21 = r8
            r22 = r2
            r23 = r10
            r24 = r12
            r18.<init>(r19, r20, r21, r22, r23, r24, r25)
            r0.textLayout = r1
            android.text.StaticLayout r1 = new android.text.StaticLayout
            android.text.TextPaint r3 = r0.textPaint
            float r9 = r0.spacingMult
            float r10 = r0.spacingAdd
            r24 = 1
            r17 = r1
            r18 = r11
            r19 = r3
            r20 = r8
            r21 = r2
            r22 = r9
            r23 = r10
            r17.<init>(r18, r19, r20, r21, r22, r23, r24)
            r0.edgeLayout = r1
            r0.textLeft = r4
            r0.textTop = r6
            r0.textPaddingX = r7
        L_0x039b:
            r12 = r32
            goto L_0x0415
        L_0x039f:
            r32 = r12
            android.graphics.Bitmap r1 = r0.cueBitmap
            r1.getClass()
            android.graphics.Bitmap r1 = r0.cueBitmap
            int r2 = r0.parentRight
            int r3 = r0.parentLeft
            int r2 = r2 - r3
            int r4 = r0.parentBottom
            int r6 = r0.parentTop
            int r4 = r4 - r6
            float r3 = (float) r3
            float r2 = (float) r2
            float r7 = r0.cuePosition
            float r7 = r7 * r2
            float r7 = r7 + r3
            float r3 = (float) r6
            float r4 = (float) r4
            float r6 = r0.cueLine
            float r6 = r6 * r4
            float r6 = r6 + r3
            float r3 = r0.cueSize
            float r2 = r2 * r3
            int r2 = java.lang.Math.round(r2)
            float r3 = r0.cueBitmapHeight
            r8 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r8 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r8 == 0) goto L_0x03d4
            float r4 = r4 * r3
            int r1 = java.lang.Math.round(r4)
            goto L_0x03e5
        L_0x03d4:
            float r3 = (float) r2
            int r4 = r1.getHeight()
            float r4 = (float) r4
            int r1 = r1.getWidth()
            float r1 = (float) r1
            float r4 = r4 / r1
            float r4 = r4 * r3
            int r1 = java.lang.Math.round(r4)
        L_0x03e5:
            int r3 = r0.cuePositionAnchor
            r4 = 2
            if (r3 != r4) goto L_0x03ed
            float r3 = (float) r2
        L_0x03eb:
            float r7 = r7 - r3
            goto L_0x03f4
        L_0x03ed:
            r4 = 1
            if (r3 != r4) goto L_0x03f4
            int r3 = r2 / 2
            float r3 = (float) r3
            goto L_0x03eb
        L_0x03f4:
            int r3 = java.lang.Math.round(r7)
            int r4 = r0.cueLineAnchor
            r7 = 2
            if (r4 != r7) goto L_0x0400
            float r4 = (float) r1
        L_0x03fe:
            float r6 = r6 - r4
            goto L_0x0407
        L_0x0400:
            r7 = 1
            if (r4 != r7) goto L_0x0407
            int r4 = r1 / 2
            float r4 = (float) r4
            goto L_0x03fe
        L_0x0407:
            int r4 = java.lang.Math.round(r6)
            android.graphics.Rect r6 = new android.graphics.Rect
            int r2 = r2 + r3
            int r1 = r1 + r4
            r6.<init>(r3, r4, r2, r1)
            r0.bitmapRect = r6
            goto L_0x039b
        L_0x0415:
            r0.Wja3o2vx62(r5, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OOo.C4610OooOoO.HISPj7KHQ7(oOOO0O0O.o0Oo0O0.Wja3o2vx62, oOOO0O0O.o0Oo0OOo.BsUTWEAMAI, float, float, float, android.graphics.Canvas, int, int, int, int):void");
    }

    public final void Wja3o2vx62(Canvas canvas, boolean z) {
        if (z) {
            StaticLayout staticLayout = this.textLayout;
            StaticLayout staticLayout2 = this.edgeLayout;
            if (staticLayout != null && staticLayout2 != null) {
                int save = canvas.save();
                canvas.translate((float) this.textLeft, (float) this.textTop);
                if (Color.alpha(this.windowColor) > 0) {
                    this.windowPaint.setColor(this.windowColor);
                    canvas.drawRect((float) (-this.textPaddingX), 0.0f, (float) (staticLayout.getWidth() + this.textPaddingX), (float) staticLayout.getHeight(), this.windowPaint);
                }
                int i = this.edgeType;
                boolean z2 = true;
                if (i == 1) {
                    this.textPaint.setStrokeJoin(Paint.Join.ROUND);
                    this.textPaint.setStrokeWidth(this.outlineWidth);
                    this.textPaint.setColor(this.edgeColor);
                    this.textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
                    staticLayout2.draw(canvas);
                } else if (i == 2) {
                    TextPaint textPaint2 = this.textPaint;
                    float f = this.shadowRadius;
                    float f2 = this.shadowOffset;
                    textPaint2.setShadowLayer(f, f2, f2, this.edgeColor);
                } else if (i == 3 || i == 4) {
                    if (i != 3) {
                        z2 = false;
                    }
                    int i2 = -1;
                    int i3 = z2 ? -1 : this.edgeColor;
                    if (z2) {
                        i2 = this.edgeColor;
                    }
                    float f3 = this.shadowRadius / 2.0f;
                    this.textPaint.setColor(this.foregroundColor);
                    this.textPaint.setStyle(Paint.Style.FILL);
                    float f4 = -f3;
                    this.textPaint.setShadowLayer(this.shadowRadius, f4, f4, i3);
                    staticLayout2.draw(canvas);
                    this.textPaint.setShadowLayer(this.shadowRadius, f3, f3, i2);
                }
                this.textPaint.setColor(this.foregroundColor);
                this.textPaint.setStyle(Paint.Style.FILL);
                staticLayout.draw(canvas);
                this.textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                canvas.restoreToCount(save);
                return;
            }
            return;
        }
        this.bitmapRect.getClass();
        this.cueBitmap.getClass();
        canvas.drawBitmap(this.cueBitmap, (Rect) null, this.bitmapRect, this.bitmapPaint);
    }
}
