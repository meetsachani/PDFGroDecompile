package oOOO0O0O.oO0O0O;

import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0O.OooOo0o  reason: case insensitive filesystem */
public final class C7710OooOo0o {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static final C7710OooOo0o HTTP;
    @NotNull
    private static final C7710OooOo0o HTTPS;
    @NotNull
    private static final C7710OooOo0o SOCKS;
    /* access modifiers changed from: private */
    @NotNull
    public static final C7710OooOo0o WS;
    /* access modifiers changed from: private */
    @NotNull
    public static final C7710OooOo0o WSS;
    /* access modifiers changed from: private */
    @NotNull
    public static final Map<String, C7710OooOo0o> byName;
    private final int defaultPort;
    @NotNull
    private final String name;

    static {
        C7710OooOo0o oooOo0o = new C7710OooOo0o("http", 80);
        HTTP = oooOo0o;
        C7710OooOo0o oooOo0o2 = new C7710OooOo0o(TournamentShareDialogURIBuilder.scheme, 443);
        HTTPS = oooOo0o2;
        C7710OooOo0o oooOo0o3 = new C7710OooOo0o("ws", 80);
        WS = oooOo0o3;
        C7710OooOo0o oooOo0o4 = new C7710OooOo0o("wss", 443);
        WSS = oooOo0o4;
        C7710OooOo0o oooOo0o5 = new C7710OooOo0o("socks", 1080);
        SOCKS = oooOo0o5;
        Iterable o00Ooo = OooOO0O.o00Ooo(oooOo0o, oooOo0o2, oooOo0o3, oooOo0o4, oooOo0o5);
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(o00Ooo, 10));
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        for (Object next : o00Ooo) {
            linkedHashMap.put(((C7710OooOo0o) next).name, next);
        }
        byName = linkedHashMap;
    }

    public C7710OooOo0o(String str, int i) {
        this.name = str;
        this.defaultPort = i;
        int i2 = 0;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (Character.toLowerCase(charAt) == charAt) {
                i2++;
            } else {
                throw new IllegalArgumentException("All characters should be lower case".toString());
            }
        }
    }

    public final int BsUTWEAMAI() {
        return this.defaultPort;
    }

    public final String R7N8DF4OVS() {
        return this.name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7710OooOo0o)) {
            return false;
        }
        C7710OooOo0o oooOo0o = (C7710OooOo0o) obj;
        return C8255OooO0o0.OooO0o(this.name, oooOo0o.name) && this.defaultPort == oooOo0o.defaultPort;
    }

    public final int hashCode() {
        return Integer.hashCode(this.defaultPort) + (this.name.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("URLProtocol(name=");
        sb.append(this.name);
        sb.append(", defaultPort=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.defaultPort, ')');
    }
}
