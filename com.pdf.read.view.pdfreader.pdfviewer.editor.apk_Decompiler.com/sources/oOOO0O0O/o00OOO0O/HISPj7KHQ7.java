package oOOO0O0O.o00OOO0O;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import com.google.common.collect.ImmutableList;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.R7N8DF4OVS;
import oOOO0O0O.o00OO0o.C2265OooO0oO;
import oOOO0O0O.o00OO0o.C2266OooO0oo;
import oOOO0O0O.o00OO0o.C2274eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class HISPj7KHQ7 implements C2266OooO0oo {
    private static final int DEFAULT_COLOR = -1;
    private static final int DEFAULT_FONT_FACE = 0;
    private static final String DEFAULT_FONT_FAMILY = "sans-serif";
    private static final float DEFAULT_VERTICAL_PLACEMENT = 0.85f;
    private static final int FONT_FACE_BOLD = 1;
    private static final int FONT_FACE_ITALIC = 2;
    private static final int FONT_FACE_UNDERLINE = 4;
    private static final int SIZE_ATOM_HEADER = 8;
    private static final int SIZE_SHORT = 2;
    private static final int SIZE_STYLE_RECORD = 12;
    private static final int SPAN_PRIORITY_HIGH = 0;
    private static final int SPAN_PRIORITY_LOW = 16711680;
    private static final String TAG = "Tx3gParser";
    private static final String TX3G_SERIF = "Serif";
    private static final int TYPE_STYL = 1937013100;
    private static final int TYPE_TBOX = 1952608120;
    private final int calculatedVideoTrackHeight;
    private final boolean customVerticalPlacement;
    private final int defaultColorRgba;
    private final int defaultFontFace;
    private final String defaultFontFamily;
    private final float defaultVerticalPlacement;
    private final C1913OooOOOo parsableByteArray = new C1913OooOOOo();

    public HISPj7KHQ7(List list) {
        String str = "sans-serif";
        boolean z = false;
        if (list.size() == 1 && (((byte[]) list.get(0)).length == 48 || ((byte[]) list.get(0)).length == 53)) {
            byte[] bArr = (byte[]) list.get(0);
            this.defaultFontFace = bArr[24];
            this.defaultColorRgba = ((bArr[26] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[27] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[28] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[29] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.defaultFontFamily = TX3G_SERIF.equals(new String(bArr, 43, bArr.length - 43, C5391OyIbF7L6XB.eyd3OXAZgV)) ? C.SERIF_NAME : str;
            int i = bArr[25] * 20;
            this.calculatedVideoTrackHeight = i;
            z = (bArr[0] & 32) != 0 ? true : z;
            this.customVerticalPlacement = z;
            if (z) {
                this.defaultVerticalPlacement = C1919OooOo0o.cWbN6pumKk(((float) ((bArr[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8))) / ((float) i), 0.0f, 0.95f);
            } else {
                this.defaultVerticalPlacement = DEFAULT_VERTICAL_PLACEMENT;
            }
        } else {
            this.defaultFontFace = 0;
            this.defaultColorRgba = -1;
            this.defaultFontFamily = str;
            this.customVerticalPlacement = false;
            this.defaultVerticalPlacement = DEFAULT_VERTICAL_PLACEMENT;
            this.calculatedVideoTrackHeight = -1;
        }
    }

    public static void BsUTWEAMAI(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = true;
            boolean z2 = (i & 1) != 0;
            boolean z3 = (i & 2) != 0;
            if (z2) {
                if (z3) {
                    OooOOO0.OooOO0(3, spannableStringBuilder, i3, i4, i6);
                } else {
                    OooOOO0.OooOO0(1, spannableStringBuilder, i3, i4, i6);
                }
            } else if (z3) {
                OooOOO0.OooOO0(2, spannableStringBuilder, i3, i4, i6);
            }
            if ((i & 4) == 0) {
                z = false;
            }
            if (z) {
                OooOOO0.OooOOO0(spannableStringBuilder, i3, i4, i6);
            }
            if (!z && !z2 && !z3) {
                OooOOO0.OooOO0(0, spannableStringBuilder, i3, i4, i6);
            }
        }
    }

    public static void DxDJysLV5r(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2, C2265OooO0oO oooO0oO, R7N8DF4OVS r7n8df4ovs) {
        String str;
        int i3;
        int i4;
        int i5 = i;
        R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        this.parsableByteArray.OooOoo0(bArr, i5 + i2);
        this.parsableByteArray.OooOooO(i5);
        C1913OooOOOo oooOOOo = this.parsableByteArray;
        boolean z = true;
        int i6 = 2;
        boolean z2 = false;
        C8253OooO0Oo.OooO0oo(oooOOOo.HISPj7KHQ7() >= 2);
        int OooOo = oooOOOo.OooOo();
        if (OooOo == 0) {
            str = "";
        } else {
            int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
            Charset OooOoO = oooOOOo.OooOoO();
            int BsUTWEAMAI2 = OooOo - (oooOOOo.BsUTWEAMAI() - BsUTWEAMAI);
            if (OooOoO == null) {
                OooOoO = C5391OyIbF7L6XB.eyd3OXAZgV;
            }
            str = oooOOOo.OooOOOo(BsUTWEAMAI2, OooOoO);
        }
        if (str.isEmpty()) {
            r7n8df4ovs2.accept(new C2274eyd3OXAZgV(ImmutableList.of(), C.TIME_UNSET, C.TIME_UNSET));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        BsUTWEAMAI(spannableStringBuilder2, this.defaultFontFace, 0, 0, spannableStringBuilder.length(), SPAN_PRIORITY_LOW);
        DxDJysLV5r(spannableStringBuilder2, this.defaultColorRgba, -1, 0, spannableStringBuilder.length(), SPAN_PRIORITY_LOW);
        String str2 = this.defaultFontFamily;
        int length = spannableStringBuilder.length();
        if (str2 != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str2), 0, length, 16711713);
        }
        float f = this.defaultVerticalPlacement;
        while (this.parsableByteArray.HISPj7KHQ7() >= 8) {
            int BsUTWEAMAI3 = this.parsableByteArray.BsUTWEAMAI();
            int OooO0OO = this.parsableByteArray.OooO0OO();
            int OooO0OO2 = this.parsableByteArray.OooO0OO();
            if (OooO0OO2 == TYPE_STYL) {
                C8253OooO0Oo.OooO0oo(this.parsableByteArray.HISPj7KHQ7() >= i6 ? z : z2);
                int OooOo2 = this.parsableByteArray.OooOo();
                int i7 = z2;
                while (i7 < OooOo2) {
                    C1913OooOOOo oooOOOo2 = this.parsableByteArray;
                    C8253OooO0Oo.OooO0oo(oooOOOo2.HISPj7KHQ7() >= 12 ? z : z2);
                    int OooOo3 = oooOOOo2.OooOo();
                    int OooOo4 = oooOOOo2.OooOo();
                    oooOOOo2.OooOooo(i6);
                    int OooOOo = oooOOOo2.OooOOo();
                    oooOOOo2.OooOooo(z ? 1 : 0);
                    int OooO0OO3 = oooOOOo2.OooO0OO();
                    if (OooOo4 > spannableStringBuilder.length()) {
                        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(OooOo4, "Truncating styl end (", ") to cueText.length() (");
                        OooOO0.append(spannableStringBuilder.length());
                        OooOO0.append(").");
                        OooO.R7N8DF4OVS(TAG, OooOO0.toString());
                        i4 = spannableStringBuilder.length();
                    } else {
                        i4 = OooOo4;
                    }
                    if (OooOo3 >= i4) {
                        OooO.R7N8DF4OVS(TAG, C5436HISPj7KHQ7.BsUTWEAMAI(OooOo3, i4, "Ignoring styl with start (", ") >= end (", ")."));
                    } else {
                        SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder;
                        int i8 = OooOo3;
                        int i9 = i4;
                        BsUTWEAMAI(spannableStringBuilder3, OooOOo, this.defaultFontFace, i8, i9, 0);
                        DxDJysLV5r(spannableStringBuilder3, OooO0OO3, this.defaultColorRgba, i8, i9, 0);
                    }
                    i7++;
                    z = true;
                    i6 = 2;
                    z2 = false;
                }
                i3 = i6;
            } else if (OooO0OO2 != TYPE_TBOX || !this.customVerticalPlacement) {
                i3 = 2;
            } else {
                i3 = 2;
                C8253OooO0Oo.OooO0oo(this.parsableByteArray.HISPj7KHQ7() >= 2);
                f = C1919OooOo0o.cWbN6pumKk(((float) this.parsableByteArray.OooOo()) / ((float) this.calculatedVideoTrackHeight), 0.0f, 0.95f);
            }
            this.parsableByteArray.OooOooO(BsUTWEAMAI3 + OooO0OO);
            i6 = i3;
            z = true;
            z2 = false;
        }
        oOOO0O0O.o00O00.HISPj7KHQ7 hISPj7KHQ7 = new oOOO0O0O.o00O00.HISPj7KHQ7();
        hISPj7KHQ7.OooO0o(spannableStringBuilder);
        hISPj7KHQ7.SJowARcXwM(f, 0);
        hISPj7KHQ7.OyIbF7L6XB(0);
        r7n8df4ovs2.accept(new C2274eyd3OXAZgV(ImmutableList.of(hISPj7KHQ7.HISPj7KHQ7()), C.TIME_UNSET, C.TIME_UNSET));
    }

    public final int eyd3OXAZgV() {
        return 2;
    }
}
