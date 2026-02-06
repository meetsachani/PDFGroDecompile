package oOOO0O0O.o0Oo0O0O;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.o0Oo0O0O.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4571BsUTWEAMAI {
    private static final int BORDER_AND_EDGE_TYPE_NONE = 0;
    private static final int BORDER_AND_EDGE_TYPE_UNIFORM = 3;
    private static final int DEFAULT_PRIORITY = 4;
    private static final int DIRECTION_BOTTOM_TO_TOP = 3;
    private static final int DIRECTION_LEFT_TO_RIGHT = 0;
    private static final int DIRECTION_RIGHT_TO_LEFT = 1;
    private static final int DIRECTION_TOP_TO_BOTTOM = 2;
    public static final int HISPj7KHQ7 = cWbN6pumKk(2, 2, 2, 0);
    private static final int HORIZONTAL_SIZE = 209;
    private static final int JUSTIFICATION_CENTER = 2;
    private static final int JUSTIFICATION_FULL = 3;
    private static final int JUSTIFICATION_LEFT = 0;
    private static final int JUSTIFICATION_RIGHT = 1;
    private static final int MAXIMUM_ROW_COUNT = 15;
    private static final int PEN_FONT_STYLE_DEFAULT = 0;
    private static final int PEN_FONT_STYLE_MONOSPACED_WITHOUT_SERIFS = 3;
    private static final int PEN_FONT_STYLE_MONOSPACED_WITH_SERIFS = 1;
    private static final int PEN_FONT_STYLE_PROPORTIONALLY_SPACED_WITHOUT_SERIFS = 4;
    private static final int PEN_FONT_STYLE_PROPORTIONALLY_SPACED_WITH_SERIFS = 2;
    private static final int PEN_OFFSET_NORMAL = 1;
    private static final int PEN_SIZE_STANDARD = 1;
    private static final int[] PEN_STYLE_BACKGROUND;
    private static final int[] PEN_STYLE_EDGE_TYPE = {0, 0, 0, 0, 0, 3, 3};
    private static final int[] PEN_STYLE_FONT_STYLE = {0, 1, 2, 3, 4, 3, 4};
    private static final int RELATIVE_CUE_SIZE = 99;
    private static final int VERTICAL_SIZE = 74;
    private static final int[] WINDOW_STYLE_FILL;
    private static final int[] WINDOW_STYLE_JUSTIFICATION = {0, 0, 0, 0, 0, 2, 0};
    private static final int[] WINDOW_STYLE_PRINT_DIRECTION = {0, 0, 0, 0, 0, 0, 2};
    private static final int[] WINDOW_STYLE_SCROLL_DIRECTION = {3, 3, 3, 3, 3, 3, 1};
    private static final boolean[] WINDOW_STYLE_WORD_WRAP = {false, false, false, true, true, true, false};
    public static final int Wja3o2vx62;
    private int anchorId;
    private int backgroundColor;
    private int backgroundColorStartPosition;
    private final SpannableStringBuilder captionStringBuilder = new SpannableStringBuilder();
    private boolean defined;
    private int foregroundColor;
    private int foregroundColorStartPosition;
    private int horizontalAnchor;
    private int italicsStartPosition;
    private int justification;
    private int penStyleId;
    private int priority;
    private boolean relativePositioning;
    private final List<SpannableString> rolledUpCaptions = new ArrayList();
    private int row;
    private int rowCount;
    private boolean rowLock;
    private int underlineStartPosition;
    private int verticalAnchor;
    private boolean visible;
    private int windowFillColor;
    private int windowStyleId;

    static {
        int cWbN6pumKk = cWbN6pumKk(0, 0, 0, 0);
        Wja3o2vx62 = cWbN6pumKk;
        int cWbN6pumKk2 = cWbN6pumKk(0, 0, 0, 3);
        int i = cWbN6pumKk;
        int i2 = cWbN6pumKk;
        WINDOW_STYLE_FILL = new int[]{cWbN6pumKk, cWbN6pumKk2, i, i2, cWbN6pumKk2, cWbN6pumKk, cWbN6pumKk};
        PEN_STYLE_BACKGROUND = new int[]{cWbN6pumKk, cWbN6pumKk, i, i2, cWbN6pumKk, cWbN6pumKk2, cWbN6pumKk2};
    }

    public C4571BsUTWEAMAI() {
        OooO0O0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int cWbN6pumKk(int r4, int r5, int r6, int r7) {
        /*
            r0 = 4
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0OO(r4, r0)
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0OO(r5, r0)
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0OO(r6, r0)
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0OO(r7, r0)
            r0 = 0
            r1 = 1
            r2 = 255(0xff, float:3.57E-43)
            if (r7 == 0) goto L_0x001b
            if (r7 == r1) goto L_0x001b
            r3 = 2
            if (r7 == r3) goto L_0x001f
            r3 = 3
            if (r7 == r3) goto L_0x001d
        L_0x001b:
            r7 = r2
            goto L_0x0021
        L_0x001d:
            r7 = r0
            goto L_0x0021
        L_0x001f:
            r7 = 127(0x7f, float:1.78E-43)
        L_0x0021:
            if (r4 <= r1) goto L_0x0025
            r4 = r2
            goto L_0x0026
        L_0x0025:
            r4 = r0
        L_0x0026:
            if (r5 <= r1) goto L_0x002a
            r5 = r2
            goto L_0x002b
        L_0x002a:
            r5 = r0
        L_0x002b:
            if (r6 <= r1) goto L_0x002e
            r0 = r2
        L_0x002e:
            int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0O0O.C4571BsUTWEAMAI.cWbN6pumKk(int, int, int, int):int");
    }

    public final void BsUTWEAMAI() {
        this.rolledUpCaptions.clear();
        this.captionStringBuilder.clear();
        this.italicsStartPosition = -1;
        this.underlineStartPosition = -1;
        this.foregroundColorStartPosition = -1;
        this.backgroundColorStartPosition = -1;
        this.row = 0;
    }

    public final SpannableString DxDJysLV5r() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.captionStringBuilder);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.italicsStartPosition != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.italicsStartPosition, length, 33);
            }
            if (this.underlineStartPosition != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.underlineStartPosition, length, 33);
            }
            if (this.foregroundColorStartPosition != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.foregroundColor), this.foregroundColorStartPosition, length, 33);
            }
            if (this.backgroundColorStartPosition != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.backgroundColor), this.backgroundColorStartPosition, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final void HISPj7KHQ7(char c) {
        if (c == 10) {
            this.rolledUpCaptions.add(DxDJysLV5r());
            this.captionStringBuilder.clear();
            if (this.italicsStartPosition != -1) {
                this.italicsStartPosition = 0;
            }
            if (this.underlineStartPosition != -1) {
                this.underlineStartPosition = 0;
            }
            if (this.foregroundColorStartPosition != -1) {
                this.foregroundColorStartPosition = 0;
            }
            if (this.backgroundColorStartPosition != -1) {
                this.backgroundColorStartPosition = 0;
            }
            while (true) {
                if ((this.rowLock && this.rolledUpCaptions.size() >= this.rowCount) || this.rolledUpCaptions.size() >= 15) {
                    this.rolledUpCaptions.remove(0);
                } else {
                    return;
                }
            }
        } else {
            this.captionStringBuilder.append(c);
        }
    }

    public final boolean OooO00o() {
        return this.visible;
    }

    public final void OooO0O0() {
        BsUTWEAMAI();
        this.defined = false;
        this.visible = false;
        this.priority = 4;
        this.relativePositioning = false;
        this.verticalAnchor = 0;
        this.horizontalAnchor = 0;
        this.anchorId = 0;
        this.rowCount = 15;
        this.rowLock = true;
        this.justification = 0;
        this.windowStyleId = 0;
        this.penStyleId = 0;
        int i = Wja3o2vx62;
        this.windowFillColor = i;
        this.foregroundColor = HISPj7KHQ7;
        this.backgroundColor = i;
    }

    public final void OooO0OO(boolean z, boolean z2) {
        if (this.italicsStartPosition != -1) {
            if (!z) {
                this.captionStringBuilder.setSpan(new StyleSpan(2), this.italicsStartPosition, this.captionStringBuilder.length(), 33);
                this.italicsStartPosition = -1;
            }
        } else if (z) {
            this.italicsStartPosition = this.captionStringBuilder.length();
        }
        if (this.underlineStartPosition != -1) {
            if (!z2) {
                this.captionStringBuilder.setSpan(new UnderlineSpan(), this.underlineStartPosition, this.captionStringBuilder.length(), 33);
                this.underlineStartPosition = -1;
            }
        } else if (z2) {
            this.underlineStartPosition = this.captionStringBuilder.length();
        }
    }

    public final void OooO0Oo(int i, int i2) {
        if (!(this.foregroundColorStartPosition == -1 || this.foregroundColor == i)) {
            this.captionStringBuilder.setSpan(new ForegroundColorSpan(this.foregroundColor), this.foregroundColorStartPosition, this.captionStringBuilder.length(), 33);
        }
        if (i != HISPj7KHQ7) {
            this.foregroundColorStartPosition = this.captionStringBuilder.length();
            this.foregroundColor = i;
        }
        if (!(this.backgroundColorStartPosition == -1 || this.backgroundColor == i2)) {
            this.captionStringBuilder.setSpan(new BackgroundColorSpan(this.backgroundColor), this.backgroundColorStartPosition, this.captionStringBuilder.length(), 33);
        }
        if (i2 != Wja3o2vx62) {
            this.backgroundColorStartPosition = this.captionStringBuilder.length();
            this.backgroundColor = i2;
        }
    }

    public final void OooO0o(boolean z) {
        this.visible = z;
    }

    public final void OooO0o0(int i) {
        if (this.row != i) {
            HISPj7KHQ7(10);
        }
        this.row = i;
    }

    public final void OooO0oO(int i, int i2) {
        this.windowFillColor = i;
        this.justification = i2;
    }

    public final boolean OyIbF7L6XB() {
        return !this.defined || (this.rolledUpCaptions.isEmpty() && this.captionStringBuilder.length() == 0);
    }

    public final void R7N8DF4OVS(boolean z, boolean z2, int i, boolean z3, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.defined = true;
        this.visible = z;
        this.rowLock = z2;
        this.priority = i;
        this.relativePositioning = z3;
        this.verticalAnchor = i2;
        this.horizontalAnchor = i3;
        this.anchorId = i5;
        int i8 = i4 + 1;
        if (this.rowCount != i8) {
            this.rowCount = i8;
            while (true) {
                if ((!z2 || this.rolledUpCaptions.size() < this.rowCount) && this.rolledUpCaptions.size() < 15) {
                    break;
                }
                this.rolledUpCaptions.remove(0);
            }
        }
        if (!(i6 == 0 || this.windowStyleId == i6)) {
            this.windowStyleId = i6;
            int i9 = i6 - 1;
            int i10 = WINDOW_STYLE_FILL[i9];
            boolean z4 = WINDOW_STYLE_WORD_WRAP[i9];
            int i11 = WINDOW_STYLE_PRINT_DIRECTION[i9];
            int i12 = WINDOW_STYLE_SCROLL_DIRECTION[i9];
            int i13 = WINDOW_STYLE_JUSTIFICATION[i9];
            this.windowFillColor = i10;
            this.justification = i13;
        }
        if (i7 != 0 && this.penStyleId != i7) {
            this.penStyleId = i7;
            int i14 = i7 - 1;
            int i15 = PEN_STYLE_EDGE_TYPE[i14];
            int i16 = PEN_STYLE_FONT_STYLE[i14];
            OooO0OO(false, false);
            OooO0Oo(HISPj7KHQ7, PEN_STYLE_BACKGROUND[i14]);
        }
    }

    public final boolean SJowARcXwM() {
        return this.defined;
    }

    public final void Wja3o2vx62() {
        int length = this.captionStringBuilder.length();
        if (length > 0) {
            this.captionStringBuilder.delete(length - 1, length);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0Oo0O0O.C4572DxDJysLV5r eyd3OXAZgV() {
        /*
            r14 = this;
            boolean r0 = r14.OyIbF7L6XB()
            if (r0 == 0) goto L_0x0008
            r0 = 0
            return r0
        L_0x0008:
            android.text.SpannableStringBuilder r2 = new android.text.SpannableStringBuilder
            r2.<init>()
            r0 = 0
            r1 = r0
        L_0x000f:
            java.util.List<android.text.SpannableString> r3 = r14.rolledUpCaptions
            int r3 = r3.size()
            if (r1 >= r3) goto L_0x002a
            java.util.List<android.text.SpannableString> r3 = r14.rolledUpCaptions
            java.lang.Object r3 = r3.get(r1)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r2.append(r3)
            r3 = 10
            r2.append(r3)
            int r1 = r1 + 1
            goto L_0x000f
        L_0x002a:
            android.text.SpannableString r1 = r14.DxDJysLV5r()
            r2.append(r1)
            int r1 = r14.justification
            r3 = 1
            r4 = 3
            r5 = 2
            if (r1 == 0) goto L_0x005c
            if (r1 == r3) goto L_0x0059
            if (r1 == r5) goto L_0x0055
            if (r1 != r4) goto L_0x003f
            goto L_0x005c
        L_0x003f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected justification value: "
            r1.<init>(r2)
            int r2 = r14.justification
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0055:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_CENTER
        L_0x0057:
            r6 = r1
            goto L_0x005f
        L_0x0059:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L_0x0057
        L_0x005c:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto L_0x0057
        L_0x005f:
            boolean r1 = r14.relativePositioning
            if (r1 == 0) goto L_0x006e
            int r1 = r14.horizontalAnchor
            float r1 = (float) r1
            r7 = 1120272384(0x42c60000, float:99.0)
            float r1 = r1 / r7
            int r8 = r14.verticalAnchor
            float r8 = (float) r8
            float r8 = r8 / r7
            goto L_0x007b
        L_0x006e:
            int r1 = r14.horizontalAnchor
            float r1 = (float) r1
            r7 = 1129381888(0x43510000, float:209.0)
            float r1 = r1 / r7
            int r7 = r14.verticalAnchor
            float r7 = (float) r7
            r8 = 1116995584(0x42940000, float:74.0)
            float r8 = r7 / r8
        L_0x007b:
            r7 = 1063675494(0x3f666666, float:0.9)
            float r1 = r1 * r7
            r9 = 1028443341(0x3d4ccccd, float:0.05)
            float r10 = r1 + r9
            float r8 = r8 * r7
            float r7 = r8 + r9
            int r1 = r14.anchorId
            int r8 = r1 / 3
            if (r8 != 0) goto L_0x008f
            r8 = r0
            goto L_0x0094
        L_0x008f:
            if (r8 != r3) goto L_0x0093
            r8 = r3
            goto L_0x0094
        L_0x0093:
            r8 = r5
        L_0x0094:
            int r1 = r1 % r4
            if (r1 != 0) goto L_0x0099
            r9 = r0
            goto L_0x009e
        L_0x0099:
            if (r1 != r3) goto L_0x009d
            r9 = r3
            goto L_0x009e
        L_0x009d:
            r9 = r5
        L_0x009e:
            int r11 = r14.windowFillColor
            int r1 = Wja3o2vx62
            if (r11 == r1) goto L_0x00a5
            r0 = r3
        L_0x00a5:
            oOOO0O0O.o0Oo0O0O.DxDJysLV5r r12 = new oOOO0O0O.o0Oo0O0O.DxDJysLV5r
            int r13 = r14.priority
            r1 = r12
            r3 = r6
            r4 = r7
            r5 = r8
            r6 = r10
            r7 = r9
            r8 = r0
            r9 = r11
            r10 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0O0O.C4571BsUTWEAMAI.eyd3OXAZgV():oOOO0O0O.o0Oo0O0O.DxDJysLV5r");
    }
}
