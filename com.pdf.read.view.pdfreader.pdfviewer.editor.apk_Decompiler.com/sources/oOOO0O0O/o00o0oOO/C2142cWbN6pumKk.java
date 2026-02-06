package oOOO0O0O.o00O0OOo;

import android.text.TextUtils;
import androidx.media3.common.Wja3o2vx62;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.o0Oo0oo;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o0.o00O0O;
import oOOO0O0O.o0Ooo.C5193Oooo00o;

/* renamed from: oOOO0O0O.o00O0OOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2142cWbN6pumKk extends C2133OooO0oO implements Comparable {
    private final boolean allowMixedMimeTypes;
    private final int bitrate;
    private final int channelCount;
    private final boolean hasMainOrNoRoleFlag;
    private final boolean isDefaultSelectionFlag;
    private final boolean isWithinConstraints;
    private final boolean isWithinRendererCapabilities;
    private final String language;
    private final int localeLanguageMatchIndex;
    private final int localeLanguageScore;
    private final OooO0O0 parameters;
    private final int preferredLanguageIndex;
    private final int preferredLanguageScore;
    private final int preferredMimeTypeMatchIndex;
    private final int preferredRoleFlagsScore;
    private final int sampleRate;
    private final int selectionEligibility;
    private final boolean usesHardwareAcceleration;
    private final boolean usesPrimaryDecoder;

    public C2142cWbN6pumKk(int i, o000oOoO o000oooo, int i2, OooO0O0 oooO0O0, int i3, boolean z, C2139R7N8DF4OVS r7n8df4ovs, int i4) {
        super(i, o000oooo, i2);
        int i5;
        int i6;
        int i7;
        this.parameters = oooO0O0;
        int i8 = oooO0O0.OooOoo ? 24 : 16;
        int i9 = 1;
        int i10 = 0;
        this.allowMixedMimeTypes = oooO0O0.OooOoO0 && (i4 & i8) != 0;
        this.language = OooO.OooO0o0(this.o0000OOo.DxDJysLV5r);
        this.isWithinRendererCapabilities = o00O0O.cWbN6pumKk(i3, false);
        int i11 = 0;
        while (true) {
            ImmutableList immutableList = oooO0O0.OooO0o0;
            i5 = Integer.MAX_VALUE;
            if (i11 >= immutableList.size()) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            }
            i6 = OooO.OooO0OO(this.o0000OOo, (String) immutableList.get(i11), false);
            if (i6 > 0) {
                break;
            }
            i11++;
        }
        this.preferredLanguageIndex = i11;
        this.preferredLanguageScore = i6;
        this.preferredRoleFlagsScore = OooO.OooO00o(this.o0000OOo.R7N8DF4OVS, oooO0O0.OooO0o);
        Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
        int i12 = wja3o2vx62.R7N8DF4OVS;
        this.hasMainOrNoRoleFlag = i12 == 0 || (i12 & 1) != 0;
        this.isDefaultSelectionFlag = (wja3o2vx62.BsUTWEAMAI & 1) != 0;
        int i13 = wja3o2vx62.OooOOoo;
        this.channelCount = i13;
        this.sampleRate = wja3o2vx62.OooOo00;
        int i14 = wja3o2vx62.OyIbF7L6XB;
        this.bitrate = i14;
        this.isWithinConstraints = (i14 == -1 || i14 <= oooO0O0.OooO0oo) && (i13 == -1 || i13 <= oooO0O0.OooO0oO) && r7n8df4ovs.apply(wja3o2vx62);
        String[] OooOOO = C1919OooOo0o.OooOOO();
        int i15 = 0;
        while (true) {
            if (i15 >= OooOOO.length) {
                i7 = 0;
                i15 = Integer.MAX_VALUE;
                break;
            }
            i7 = OooO.OooO0OO(this.o0000OOo, OooOOO[i15], false);
            if (i7 > 0) {
                break;
            }
            i15++;
        }
        this.localeLanguageMatchIndex = i15;
        this.localeLanguageScore = i7;
        int i16 = 0;
        while (true) {
            ImmutableList immutableList2 = oooO0O0.OooO;
            if (i16 < immutableList2.size()) {
                String str = this.o0000OOo.OooO0o0;
                if (str != null && str.equals(immutableList2.get(i16))) {
                    i5 = i16;
                    break;
                }
                i16++;
            } else {
                break;
            }
        }
        this.preferredMimeTypeMatchIndex = i5;
        this.usesPrimaryDecoder = o00O0O.HISPj7KHQ7(i3) == 128;
        this.usesHardwareAcceleration = o00O0O.R7N8DF4OVS(i3) == 64;
        if (o00O0O.cWbN6pumKk(i3, this.parameters.OooOooo) && (this.isWithinConstraints || this.parameters.OooOo)) {
            OooO0O0 oooO0O02 = this.parameters;
            int i17 = oooO0O02.OooOO0.HISPj7KHQ7;
            Wja3o2vx62 wja3o2vx622 = this.o0000OOo;
            if (i17 != 2 || OooO.OooO0oO(oooO0O02, i3, wja3o2vx622)) {
                if (o00O0O.cWbN6pumKk(i3, false) && this.isWithinConstraints && wja3o2vx622.OyIbF7L6XB != -1) {
                    OooO0O0 oooO0O03 = this.parameters;
                    if (!oooO0O03.OooOOo0 && !oooO0O03.OooOOOo && !((!oooO0O03.Oooo00O && z) || oooO0O03.OooOO0.HISPj7KHQ7 == 2 || (i8 & i3) == 0)) {
                        i9 = 2;
                    }
                }
                i10 = i9;
            }
        }
        this.selectionEligibility = i10;
    }

    public final int HISPj7KHQ7() {
        return this.selectionEligibility;
    }

    public final boolean Wja3o2vx62(C2133OooO0oO oooO0oO) {
        int i;
        String str;
        int i2;
        C2142cWbN6pumKk cwbn6pumkk = (C2142cWbN6pumKk) oooO0oO;
        boolean z = this.parameters.OooOoOO;
        Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000OOo;
        Wja3o2vx62 wja3o2vx622 = this.o0000OOo;
        if ((z || ((i2 = wja3o2vx622.OooOOoo) != -1 && i2 == wja3o2vx62.OooOOoo)) && (this.allowMixedMimeTypes || ((str = wja3o2vx622.OooO0o0) != null && TextUtils.equals(str, wja3o2vx62.OooO0o0)))) {
            OooO0O0 oooO0O0 = this.parameters;
            if ((oooO0O0.OooOoO || ((i = wja3o2vx622.OooOo00) != -1 && i == wja3o2vx62.OooOo00)) && (oooO0O0.OooOoo0 || (this.usesPrimaryDecoder == cwbn6pumkk.usesPrimaryDecoder && this.usesHardwareAcceleration == cwbn6pumkk.usesHardwareAcceleration))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: eyd3OXAZgV */
    public final int compareTo(C2142cWbN6pumKk cwbn6pumkk) {
        o0Oo0oo reverse = (!this.isWithinConstraints || !this.isWithinRendererCapabilities) ? OooO.FORMAT_VALUE_ORDERING.reverse() : OooO.FORMAT_VALUE_ORDERING;
        C5193Oooo00o R7N8DF4OVS = C5193Oooo00o.OooO00o().cWbN6pumKk(this.isWithinRendererCapabilities, cwbn6pumkk.isWithinRendererCapabilities).R7N8DF4OVS(Integer.valueOf(this.preferredLanguageIndex), Integer.valueOf(cwbn6pumkk.preferredLanguageIndex), o0Oo0oo.natural().reverse()).DxDJysLV5r(this.preferredLanguageScore, cwbn6pumkk.preferredLanguageScore).DxDJysLV5r(this.preferredRoleFlagsScore, cwbn6pumkk.preferredRoleFlagsScore).cWbN6pumKk(this.isDefaultSelectionFlag, cwbn6pumkk.isDefaultSelectionFlag).cWbN6pumKk(this.hasMainOrNoRoleFlag, cwbn6pumkk.hasMainOrNoRoleFlag).R7N8DF4OVS(Integer.valueOf(this.localeLanguageMatchIndex), Integer.valueOf(cwbn6pumkk.localeLanguageMatchIndex), o0Oo0oo.natural().reverse()).DxDJysLV5r(this.localeLanguageScore, cwbn6pumkk.localeLanguageScore).cWbN6pumKk(this.isWithinConstraints, cwbn6pumkk.isWithinConstraints).R7N8DF4OVS(Integer.valueOf(this.preferredMimeTypeMatchIndex), Integer.valueOf(cwbn6pumkk.preferredMimeTypeMatchIndex), o0Oo0oo.natural().reverse());
        if (this.parameters.OooOOOo) {
            R7N8DF4OVS = R7N8DF4OVS.R7N8DF4OVS(Integer.valueOf(this.bitrate), Integer.valueOf(cwbn6pumkk.bitrate), OooO.FORMAT_VALUE_ORDERING.reverse());
        }
        C5193Oooo00o R7N8DF4OVS2 = R7N8DF4OVS.cWbN6pumKk(this.usesPrimaryDecoder, cwbn6pumkk.usesPrimaryDecoder).cWbN6pumKk(this.usesHardwareAcceleration, cwbn6pumkk.usesHardwareAcceleration).R7N8DF4OVS(Integer.valueOf(this.channelCount), Integer.valueOf(cwbn6pumkk.channelCount), reverse).R7N8DF4OVS(Integer.valueOf(this.sampleRate), Integer.valueOf(cwbn6pumkk.sampleRate), reverse);
        if (C1919OooOo0o.HISPj7KHQ7(this.language, cwbn6pumkk.language)) {
            R7N8DF4OVS2 = R7N8DF4OVS2.R7N8DF4OVS(Integer.valueOf(this.bitrate), Integer.valueOf(cwbn6pumkk.bitrate), reverse);
        }
        return R7N8DF4OVS2.OyIbF7L6XB();
    }
}
