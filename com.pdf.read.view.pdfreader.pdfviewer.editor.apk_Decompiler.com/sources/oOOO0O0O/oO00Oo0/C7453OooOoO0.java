package oOOO0O0O.oO00oO0;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlinx.serialization.descriptors.SerialDescriptor;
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
/* renamed from: oOOO0O0O.oO00oO0.OooOoO0  reason: case insensitive filesystem */
public final class C7453OooOoO0 {
    @NotNull
    public static final OooOo Companion = new OooOo((C8263OyIbF7L6XB) null);
    @NotNull
    private final String appId;
    @NotNull
    private final String bundle;
    @NotNull
    private final String ver;

    @C8197BsUTWEAMAI
    public /* synthetic */ C7453OooOoO0(int i, String str, String str2, String str3, C8698Oooooo oooooo) {
        if (7 == (i & 7)) {
            this.bundle = str;
            this.ver = str2;
            this.appId = str3;
            return;
        }
        C8691OoooOoO.BsUTWEAMAI(i, 7, C7451OooOo0o.INSTANCE.getDescriptor());
        throw null;
    }

    public static /* synthetic */ C7453OooOoO0 copy$default(C7453OooOoO0 oooOoO0, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oooOoO0.bundle;
        }
        if ((i & 2) != 0) {
            str2 = oooOoO0.ver;
        }
        if ((i & 4) != 0) {
            str3 = oooOoO0.appId;
        }
        return oooOoO0.copy(str, str2, str3);
    }

    public static /* synthetic */ void getAppId$annotations() {
    }

    public static final void write$Self(@NotNull C7453OooOoO0 oooOoO0, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooOoO0, "self");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "output");
        C8255OooO0o0.OooOOO0(serialDescriptor, "serialDesc");
        wja3o2vx62.OooOOo0(serialDescriptor, 0, oooOoO0.bundle);
        wja3o2vx62.OooOOo0(serialDescriptor, 1, oooOoO0.ver);
        wja3o2vx62.OooOOo0(serialDescriptor, 2, oooOoO0.appId);
    }

    @NotNull
    public final String component1() {
        return this.bundle;
    }

    @NotNull
    public final String component2() {
        return this.ver;
    }

    @NotNull
    public final String component3() {
        return this.appId;
    }

    @NotNull
    public final C7453OooOoO0 copy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "bundle");
        C8255OooO0o0.OooOOO0(str2, "ver");
        C8255OooO0o0.OooOOO0(str3, RemoteConfigConstants.RequestFieldKey.APP_ID);
        return new C7453OooOoO0(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7453OooOoO0)) {
            return false;
        }
        C7453OooOoO0 oooOoO0 = (C7453OooOoO0) obj;
        return C8255OooO0o0.OooO0o(this.bundle, oooOoO0.bundle) && C8255OooO0o0.OooO0o(this.ver, oooOoO0.ver) && C8255OooO0o0.OooO0o(this.appId, oooOoO0.appId);
    }

    @NotNull
    public final String getAppId() {
        return this.appId;
    }

    @NotNull
    public final String getBundle() {
        return this.bundle;
    }

    @NotNull
    public final String getVer() {
        return this.ver;
    }

    public int hashCode() {
        return this.appId.hashCode() + OooOOO0.HISPj7KHQ7(this.bundle.hashCode() * 31, 31, this.ver);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AppNode(bundle=");
        sb.append(this.bundle);
        sb.append(", ver=");
        sb.append(this.ver);
        sb.append(", appId=");
        return OooOOO0.OooO0OO(sb, this.appId, ')');
    }

    public C7453OooOoO0(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "bundle");
        C8255OooO0o0.OooOOO0(str2, "ver");
        C8255OooO0o0.OooOOO0(str3, RemoteConfigConstants.RequestFieldKey.APP_ID);
        this.bundle = str;
        this.ver = str2;
        this.appId = str3;
    }
}
