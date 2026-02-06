package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class o0000O00 {
    @NotNull
    public static final o0000 Companion = new o0000((C8263OyIbF7L6XB) null);
    private final boolean headerBidding;
    @NotNull
    private final String referenceId;
    @Nullable
    private final String type;
    @Nullable
    private Long wakeupTime;

    @C8197BsUTWEAMAI
    public /* synthetic */ o0000O00(int i, String str, boolean z, String str2, C8698Oooooo oooooo) {
        if (1 == (i & 1)) {
            this.referenceId = str;
            if ((i & 2) == 0) {
                this.headerBidding = false;
            } else {
                this.headerBidding = z;
            }
            if ((i & 4) == 0) {
                this.type = null;
            } else {
                this.type = str2;
            }
            this.wakeupTime = null;
            return;
        }
        C8691OoooOoO.BsUTWEAMAI(i, 1, C7493o00000oo.INSTANCE.getDescriptor());
        throw null;
    }

    public static /* synthetic */ o0000O00 copy$default(o0000O00 o0000o00, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = o0000o00.referenceId;
        }
        if ((i & 2) != 0) {
            z = o0000o00.headerBidding;
        }
        if ((i & 4) != 0) {
            str2 = o0000o00.type;
        }
        return o0000o00.copy(str, z, str2);
    }

    public static /* synthetic */ void getHeaderBidding$annotations() {
    }

    public static /* synthetic */ void getReferenceId$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static /* synthetic */ void getWakeupTime$annotations() {
    }

    public static final void write$Self(@NotNull o0000O00 o0000o00, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o0000o00, "self");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "output");
        C8255OooO0o0.OooOOO0(serialDescriptor, "serialDesc");
        wja3o2vx62.OooOOo0(serialDescriptor, 0, o0000o00.referenceId);
        if (wja3o2vx62.OooO0o(serialDescriptor) || o0000o00.headerBidding) {
            wja3o2vx62.OooOOOo(serialDescriptor, 1, o0000o00.headerBidding);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o0000o00.type != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, o00O0O.HISPj7KHQ7, o0000o00.type);
        }
    }

    @NotNull
    public final String component1() {
        return this.referenceId;
    }

    public final boolean component2() {
        return this.headerBidding;
    }

    @Nullable
    public final String component3() {
        return this.type;
    }

    @NotNull
    public final o0000O00 copy(@NotNull String str, boolean z, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "referenceId");
        return new o0000O00(str, z, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0000O00)) {
            return false;
        }
        o0000O00 o0000o00 = (o0000O00) obj;
        return C8255OooO0o0.OooO0o(this.referenceId, o0000o00.referenceId) && this.headerBidding == o0000o00.headerBidding && C8255OooO0o0.OooO0o(this.type, o0000o00.type);
    }

    public final boolean getHeaderBidding() {
        return this.headerBidding;
    }

    @NotNull
    public final String getReferenceId() {
        return this.referenceId;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final Long getWakeupTime() {
        return this.wakeupTime;
    }

    public int hashCode() {
        int hashCode = this.referenceId.hashCode() * 31;
        boolean z = this.headerBidding;
        if (z) {
            z = true;
        }
        int i = (hashCode + (z ? 1 : 0)) * 31;
        String str = this.type;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final boolean isAppOpen() {
        return C8255OooO0o0.OooO0o(this.type, C7804OooO0Oo.PLACEMENT_TYPE_APP_OPEN);
    }

    public final boolean isBanner() {
        return C8255OooO0o0.OooO0o(this.type, "banner");
    }

    public final boolean isInline() {
        return C8255OooO0o0.OooO0o(this.type, "in_line");
    }

    public final boolean isInterstitial() {
        return C8255OooO0o0.OooO0o(this.type, "interstitial");
    }

    public final boolean isMREC() {
        return C8255OooO0o0.OooO0o(this.type, "mrec");
    }

    public final boolean isNative() {
        return C8255OooO0o0.OooO0o(this.type, "native");
    }

    public final boolean isRewardedVideo() {
        return C8255OooO0o0.OooO0o(this.type, "rewarded");
    }

    public final void setWakeupTime(@Nullable Long l) {
        this.wakeupTime = l;
    }

    public final void snooze(long j) {
        this.wakeupTime = Long.valueOf((j * ((long) 1000)) + System.currentTimeMillis());
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("Placement(referenceId=");
        sb.append(this.referenceId);
        sb.append(", headerBidding=");
        sb.append(this.headerBidding);
        sb.append(", type=");
        return OooOOO0.OooO0OO(sb, this.type, ')');
    }

    public o0000O00(@NotNull String str, boolean z, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "referenceId");
        this.referenceId = str;
        this.headerBidding = z;
        this.type = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0000O00(String str, boolean z, String str2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str2);
    }
}
