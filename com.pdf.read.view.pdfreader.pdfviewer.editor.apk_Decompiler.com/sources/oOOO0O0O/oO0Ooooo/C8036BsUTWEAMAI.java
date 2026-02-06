package oOOO0O0O.oO0OoooO;

import com.vungle.ads.internal.network.HttpMethod;
import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.Oooo0;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO0OoooO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8036BsUTWEAMAI {
    @NotNull
    public static final C8037DxDJysLV5r Companion = new C8037DxDJysLV5r((C8263OyIbF7L6XB) null);
    @Nullable
    private final String body;
    @Nullable
    private final Map<String, String> headers;
    @NotNull
    private final HttpMethod method;
    private int retryAttempt;
    private int retryCount;
    @Nullable
    private String tpatKey;

    @C8197BsUTWEAMAI
    public /* synthetic */ C8036BsUTWEAMAI(int i, HttpMethod httpMethod, Map map, String str, int i2, int i3, String str2, C8698Oooooo oooooo) {
        if (16 == (i & 16)) {
            this.method = (i & 1) == 0 ? HttpMethod.GET : httpMethod;
            if ((i & 2) == 0) {
                this.headers = null;
            } else {
                this.headers = map;
            }
            if ((i & 4) == 0) {
                this.body = null;
            } else {
                this.body = str;
            }
            if ((i & 8) == 0) {
                this.retryAttempt = 0;
            } else {
                this.retryAttempt = i2;
            }
            this.retryCount = i3;
            if ((i & 32) == 0) {
                this.tpatKey = null;
            } else {
                this.tpatKey = str2;
            }
        } else {
            C8691OoooOoO.BsUTWEAMAI(i, 16, C8059eyd3OXAZgV.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static /* synthetic */ C8036BsUTWEAMAI copy$default(C8036BsUTWEAMAI bsUTWEAMAI, HttpMethod httpMethod, Map<String, String> map, String str, int i, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            httpMethod = bsUTWEAMAI.method;
        }
        if ((i3 & 2) != 0) {
            map = bsUTWEAMAI.headers;
        }
        Map<String, String> map2 = map;
        if ((i3 & 4) != 0) {
            str = bsUTWEAMAI.body;
        }
        String str3 = str;
        if ((i3 & 8) != 0) {
            i = bsUTWEAMAI.retryAttempt;
        }
        int i4 = i;
        if ((i3 & 16) != 0) {
            i2 = bsUTWEAMAI.retryCount;
        }
        int i5 = i2;
        if ((i3 & 32) != 0) {
            str2 = bsUTWEAMAI.tpatKey;
        }
        return bsUTWEAMAI.copy(httpMethod, map2, str3, i4, i5, str2);
    }

    public static final void write$Self(@NotNull C8036BsUTWEAMAI bsUTWEAMAI, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || bsUTWEAMAI.method != HttpMethod.GET) {
            wja3o2vx62.cWbN6pumKk(serialDescriptor, 0, C8055R7N8DF4OVS.INSTANCE, bsUTWEAMAI.method);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || bsUTWEAMAI.headers != null) {
            o00O0O o00o0o = o00O0O.HISPj7KHQ7;
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, new Oooo0(o00o0o, o00o0o), bsUTWEAMAI.headers);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || bsUTWEAMAI.body != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, o00O0O.HISPj7KHQ7, bsUTWEAMAI.body);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || bsUTWEAMAI.retryAttempt != 0) {
            wja3o2vx62.OooOOO0(3, bsUTWEAMAI.retryAttempt, serialDescriptor);
        }
        wja3o2vx62.OooOOO0(4, bsUTWEAMAI.retryCount, serialDescriptor);
        if (wja3o2vx62.OooO0o(serialDescriptor) || bsUTWEAMAI.tpatKey != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 5, o00O0O.HISPj7KHQ7, bsUTWEAMAI.tpatKey);
        }
    }

    @NotNull
    public final HttpMethod component1() {
        return this.method;
    }

    @Nullable
    public final Map<String, String> component2() {
        return this.headers;
    }

    @Nullable
    public final String component3() {
        return this.body;
    }

    public final int component4() {
        return this.retryAttempt;
    }

    public final int component5() {
        return this.retryCount;
    }

    @Nullable
    public final String component6() {
        return this.tpatKey;
    }

    @NotNull
    public final C8036BsUTWEAMAI copy(@NotNull HttpMethod httpMethod, @Nullable Map<String, String> map, @Nullable String str, int i, int i2, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(httpMethod, "method");
        return new C8036BsUTWEAMAI(httpMethod, map, str, i, i2, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8036BsUTWEAMAI)) {
            return false;
        }
        C8036BsUTWEAMAI bsUTWEAMAI = (C8036BsUTWEAMAI) obj;
        return this.method == bsUTWEAMAI.method && C8255OooO0o0.OooO0o(this.headers, bsUTWEAMAI.headers) && C8255OooO0o0.OooO0o(this.body, bsUTWEAMAI.body) && this.retryAttempt == bsUTWEAMAI.retryAttempt && this.retryCount == bsUTWEAMAI.retryCount && C8255OooO0o0.OooO0o(this.tpatKey, bsUTWEAMAI.tpatKey);
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @Nullable
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    @NotNull
    public final HttpMethod getMethod() {
        return this.method;
    }

    public final int getRetryAttempt() {
        return this.retryAttempt;
    }

    public final int getRetryCount() {
        return this.retryCount;
    }

    @Nullable
    public final String getTpatKey() {
        return this.tpatKey;
    }

    public int hashCode() {
        int hashCode = this.method.hashCode() * 31;
        Map<String, String> map = this.headers;
        int i = 0;
        int hashCode2 = (hashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.body;
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.retryCount, C0810OooO0o.Wja3o2vx62(this.retryAttempt, (hashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.tpatKey;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return Wja3o2vx62 + i;
    }

    public final void setRetryAttempt(int i) {
        this.retryAttempt = i;
    }

    public final void setRetryCount(int i) {
        this.retryCount = i;
    }

    public final void setTpatKey(@Nullable String str) {
        this.tpatKey = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("FailedTpat(method=");
        sb.append(this.method);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(", retryAttempt=");
        sb.append(this.retryAttempt);
        sb.append(", retryCount=");
        sb.append(this.retryCount);
        sb.append(", tpatKey=");
        return OooOOO0.OooO0OO(sb, this.tpatKey, ')');
    }

    public C8036BsUTWEAMAI(@NotNull HttpMethod httpMethod, @Nullable Map<String, String> map, @Nullable String str, int i, int i2, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(httpMethod, "method");
        this.method = httpMethod;
        this.headers = map;
        this.body = str;
        this.retryAttempt = i;
        this.retryCount = i2;
        this.tpatKey = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8036BsUTWEAMAI(HttpMethod httpMethod, Map map, String str, int i, int i2, String str2, int i3, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i3 & 1) != 0 ? HttpMethod.GET : httpMethod, (i3 & 2) != 0 ? null : map, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? 0 : i, i2, (i3 & 32) != 0 ? null : str2);
    }
}
