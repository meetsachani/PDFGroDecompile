package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.Oooo0oo  reason: case insensitive filesystem */
public final class C7467Oooo0oo {
    @NotNull
    public static final C7466Oooo0oO Companion = new C7466Oooo0oO((C8263OyIbF7L6XB) null);
    @NotNull
    private final String consentMessageVersion;
    @NotNull
    private final String consentSource;
    @NotNull
    private final String consentStatus;
    private final long consentTimestamp;

    @C8197BsUTWEAMAI
    public /* synthetic */ C7467Oooo0oo(int i, String str, String str2, long j, String str3, C8698Oooooo oooooo) {
        if (15 == (i & 15)) {
            this.consentStatus = str;
            this.consentSource = str2;
            this.consentTimestamp = j;
            this.consentMessageVersion = str3;
            return;
        }
        C8691OoooOoO.BsUTWEAMAI(i, 15, C7464Oooo0o.INSTANCE.getDescriptor());
        throw null;
    }

    public static /* synthetic */ C7467Oooo0oo copy$default(C7467Oooo0oo oooo0oo, String str, String str2, long j, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oooo0oo.consentStatus;
        }
        if ((i & 2) != 0) {
            str2 = oooo0oo.consentSource;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            j = oooo0oo.consentTimestamp;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            str3 = oooo0oo.consentMessageVersion;
        }
        return oooo0oo.copy(str, str4, j2, str3);
    }

    public static /* synthetic */ void getConsentMessageVersion$annotations() {
    }

    public static /* synthetic */ void getConsentSource$annotations() {
    }

    public static /* synthetic */ void getConsentStatus$annotations() {
    }

    public static /* synthetic */ void getConsentTimestamp$annotations() {
    }

    public static final void write$Self(@NotNull C7467Oooo0oo oooo0oo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooo0oo, "self");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "output");
        C8255OooO0o0.OooOOO0(serialDescriptor, "serialDesc");
        wja3o2vx62.OooOOo0(serialDescriptor, 0, oooo0oo.consentStatus);
        wja3o2vx62.OooOOo0(serialDescriptor, 1, oooo0oo.consentSource);
        wja3o2vx62.OooOo0O(serialDescriptor, 2, oooo0oo.consentTimestamp);
        wja3o2vx62.OooOOo0(serialDescriptor, 3, oooo0oo.consentMessageVersion);
    }

    @NotNull
    public final String component1() {
        return this.consentStatus;
    }

    @NotNull
    public final String component2() {
        return this.consentSource;
    }

    public final long component3() {
        return this.consentTimestamp;
    }

    @NotNull
    public final String component4() {
        return this.consentMessageVersion;
    }

    @NotNull
    public final C7467Oooo0oo copy(@NotNull String str, @NotNull String str2, long j, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "consentStatus");
        C8255OooO0o0.OooOOO0(str2, "consentSource");
        C8255OooO0o0.OooOOO0(str3, "consentMessageVersion");
        return new C7467Oooo0oo(str, str2, j, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7467Oooo0oo)) {
            return false;
        }
        C7467Oooo0oo oooo0oo = (C7467Oooo0oo) obj;
        return C8255OooO0o0.OooO0o(this.consentStatus, oooo0oo.consentStatus) && C8255OooO0o0.OooO0o(this.consentSource, oooo0oo.consentSource) && this.consentTimestamp == oooo0oo.consentTimestamp && C8255OooO0o0.OooO0o(this.consentMessageVersion, oooo0oo.consentMessageVersion);
    }

    @NotNull
    public final String getConsentMessageVersion() {
        return this.consentMessageVersion;
    }

    @NotNull
    public final String getConsentSource() {
        return this.consentSource;
    }

    @NotNull
    public final String getConsentStatus() {
        return this.consentStatus;
    }

    public final long getConsentTimestamp() {
        return this.consentTimestamp;
    }

    public int hashCode() {
        return this.consentMessageVersion.hashCode() + C0810OooO0o.DxDJysLV5r(OooOOO0.HISPj7KHQ7(this.consentStatus.hashCode() * 31, 31, this.consentSource), 31, this.consentTimestamp);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("GDPR(consentStatus=");
        sb.append(this.consentStatus);
        sb.append(", consentSource=");
        sb.append(this.consentSource);
        sb.append(", consentTimestamp=");
        sb.append(this.consentTimestamp);
        sb.append(", consentMessageVersion=");
        return OooOOO0.OooO0OO(sb, this.consentMessageVersion, ')');
    }

    public C7467Oooo0oo(@NotNull String str, @NotNull String str2, long j, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "consentStatus");
        C8255OooO0o0.OooOOO0(str2, "consentSource");
        C8255OooO0o0.OooOOO0(str3, "consentMessageVersion");
        this.consentStatus = str;
        this.consentSource = str2;
        this.consentTimestamp = j;
        this.consentMessageVersion = str3;
    }
}
