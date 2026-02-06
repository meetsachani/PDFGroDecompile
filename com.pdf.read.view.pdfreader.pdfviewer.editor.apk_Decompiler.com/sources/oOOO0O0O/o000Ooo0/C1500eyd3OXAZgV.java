package oOOO0O0O.o000Ooo0;

import android.text.SpannableStringBuilder;

/* renamed from: oOOO0O0O.o000Ooo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1500eyd3OXAZgV {
    private static final int DEFAULT_FLAGS = 2;
    private static final int DIR_LTR = -1;
    private static final int DIR_RTL = 1;
    private static final int DIR_UNKNOWN = 0;
    private static final String EMPTY_STRING = "";
    private static final int FLAG_STEREO_RESET = 2;
    public static final OooO00o HISPj7KHQ7;
    private static final char LRE = '‪';
    private static final char LRM = '‎';
    private static final String LRM_STRING = Character.toString(LRM);
    private static final char PDF = '‬';
    private static final char RLE = '‫';
    private static final char RLM = '‏';
    private static final String RLM_STRING = Character.toString(RLM);
    public static final C1500eyd3OXAZgV Wja3o2vx62;
    public static final C1500eyd3OXAZgV eyd3OXAZgV;
    private final C1497R7N8DF4OVS mDefaultTextDirectionHeuristicCompat;
    private final int mFlags;
    private final boolean mIsRtlContext;

    static {
        OooO00o oooO00o = OooO0O0.eyd3OXAZgV;
        HISPj7KHQ7 = oooO00o;
        Wja3o2vx62 = new C1500eyd3OXAZgV(false, 2, oooO00o);
        eyd3OXAZgV = new C1500eyd3OXAZgV(true, 2, oooO00o);
    }

    public C1500eyd3OXAZgV(boolean z, int i, C1497R7N8DF4OVS r7n8df4ovs) {
        this.mIsRtlContext = z;
        this.mFlags = i;
        this.mDefaultTextDirectionHeuristicCompat = r7n8df4ovs;
    }

    public final SpannableStringBuilder HISPj7KHQ7(CharSequence charSequence) {
        return Wja3o2vx62(charSequence, this.mDefaultTextDirectionHeuristicCompat);
    }

    public final SpannableStringBuilder Wja3o2vx62(CharSequence charSequence, C1497R7N8DF4OVS r7n8df4ovs) {
        if (charSequence == null) {
            return null;
        }
        boolean Wja3o2vx622 = ((OyIbF7L6XB) r7n8df4ovs).Wja3o2vx62(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = "";
        if ((this.mFlags & 2) != 0) {
            boolean Wja3o2vx623 = (Wja3o2vx622 ? OooO0O0.Wja3o2vx62 : OooO0O0.HISPj7KHQ7).Wja3o2vx62(charSequence, charSequence.length());
            spannableStringBuilder.append((this.mIsRtlContext || (!Wja3o2vx623 && new C1498Wja3o2vx62(charSequence).Wja3o2vx62() != 1)) ? (!this.mIsRtlContext || (Wja3o2vx623 && new C1498Wja3o2vx62(charSequence).Wja3o2vx62() != -1)) ? str : RLM_STRING : LRM_STRING);
        }
        if (Wja3o2vx622 != this.mIsRtlContext) {
            spannableStringBuilder.append(Wja3o2vx622 ? RLE : LRE);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(PDF);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean Wja3o2vx624 = (Wja3o2vx622 ? OooO0O0.Wja3o2vx62 : OooO0O0.HISPj7KHQ7).Wja3o2vx62(charSequence, charSequence.length());
        if (!this.mIsRtlContext && (Wja3o2vx624 || new C1498Wja3o2vx62(charSequence).eyd3OXAZgV() == 1)) {
            str = LRM_STRING;
        } else if (this.mIsRtlContext && (!Wja3o2vx624 || new C1498Wja3o2vx62(charSequence).eyd3OXAZgV() == -1)) {
            str = RLM_STRING;
        }
        spannableStringBuilder.append(str);
        return spannableStringBuilder;
    }

    public final String eyd3OXAZgV(String str) {
        C1497R7N8DF4OVS r7n8df4ovs = this.mDefaultTextDirectionHeuristicCompat;
        if (str == null) {
            return null;
        }
        return Wja3o2vx62(str, r7n8df4ovs).toString();
    }
}
