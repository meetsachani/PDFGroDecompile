package oOOO0O0O.o00O0OOo;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.o0Oo0oo;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O00o0.o00O0O;
import oOOO0O0O.o0Ooo.C5193Oooo00o;

/* renamed from: oOOO0O0O.o00O0OOo.OooO0o0  reason: case insensitive filesystem */
public final class C2132OooO0o0 extends C2133OooO0oO implements Comparable {
    private final boolean hasCaptionRoleFlags;
    private final boolean isDefault;
    private final boolean isForced;
    private final boolean isWithinRendererCapabilities;
    private final int preferredLanguageIndex;
    private final int preferredLanguageScore;
    private final int preferredRoleFlagsScore;
    private final int selectedAudioLanguageScore;
    private final int selectionEligibility;

    public C2132OooO0o0(int i, o000oOoO o000oooo, int i2, OooO0O0 oooO0O0, int i3, String str) {
        super(i, o000oooo, i2);
        int i4;
        int i5 = 0;
        this.isWithinRendererCapabilities = o00O0O.cWbN6pumKk(i3, false);
        int i6 = this.o0000OOo.BsUTWEAMAI & (~oooO0O0.OooOOO0);
        this.isDefault = (i6 & 1) != 0;
        this.isForced = (i6 & 2) != 0;
        ImmutableList immutableList = oooO0O0.OooOO0O;
        ImmutableList of = immutableList.isEmpty() ? ImmutableList.of("") : immutableList;
        int i7 = 0;
        while (true) {
            if (i7 >= of.size()) {
                i7 = Integer.MAX_VALUE;
                i4 = 0;
                break;
            }
            i4 = OooO.OooO0OO(this.o0000OOo, (String) of.get(i7), oooO0O0.OooOOO);
            if (i4 > 0) {
                break;
            }
            i7++;
        }
        this.preferredLanguageIndex = i7;
        this.preferredLanguageScore = i4;
        int OooO00o = OooO.OooO00o(this.o0000OOo.R7N8DF4OVS, oooO0O0.OooOO0o);
        this.preferredRoleFlagsScore = OooO00o;
        this.hasCaptionRoleFlags = (this.o0000OOo.R7N8DF4OVS & 1088) != 0;
        int OooO0OO = OooO.OooO0OO(this.o0000OOo, str, OooO.OooO0o0(str) == null);
        this.selectedAudioLanguageScore = OooO0OO;
        boolean z = i4 > 0 || (immutableList.isEmpty() && OooO00o > 0) || this.isDefault || (this.isForced && OooO0OO > 0);
        if (o00O0O.cWbN6pumKk(i3, oooO0O0.OooOooo) && z) {
            i5 = 1;
        }
        this.selectionEligibility = i5;
    }

    public final int HISPj7KHQ7() {
        return this.selectionEligibility;
    }

    public final /* bridge */ /* synthetic */ boolean Wja3o2vx62(C2133OooO0oO oooO0oO) {
        C2132OooO0o0 oooO0o0 = (C2132OooO0o0) oooO0oO;
        return false;
    }

    /* renamed from: eyd3OXAZgV */
    public final int compareTo(C2132OooO0o0 oooO0o0) {
        C5193Oooo00o DxDJysLV5r = C5193Oooo00o.OooO00o().cWbN6pumKk(this.isWithinRendererCapabilities, oooO0o0.isWithinRendererCapabilities).R7N8DF4OVS(Integer.valueOf(this.preferredLanguageIndex), Integer.valueOf(oooO0o0.preferredLanguageIndex), o0Oo0oo.natural().reverse()).DxDJysLV5r(this.preferredLanguageScore, oooO0o0.preferredLanguageScore).DxDJysLV5r(this.preferredRoleFlagsScore, oooO0o0.preferredRoleFlagsScore).cWbN6pumKk(this.isDefault, oooO0o0.isDefault).R7N8DF4OVS(Boolean.valueOf(this.isForced), Boolean.valueOf(oooO0o0.isForced), this.preferredLanguageScore == 0 ? o0Oo0oo.natural() : o0Oo0oo.natural().reverse()).DxDJysLV5r(this.selectedAudioLanguageScore, oooO0o0.selectedAudioLanguageScore);
        if (this.preferredRoleFlagsScore == 0) {
            DxDJysLV5r = DxDJysLV5r.SJowARcXwM(this.hasCaptionRoleFlags, oooO0o0.hasCaptionRoleFlags);
        }
        return DxDJysLV5r.OyIbF7L6XB();
    }
}
