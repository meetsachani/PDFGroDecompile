package io.ktor.http;

import com.ironsource.d9;
import com.ironsource.dc;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0O0O.C7705OooOOo;
import oOOO0O0O.oO0O0O.C7706OooOOo0;
import oOOO0O0O.oO0O0O.C7707OooOOoo;
import oOOO0O0O.oO0O0O.C7710OooOo0o;
import oOOO0O0O.oO0O0O.OooOo;
import oOOO0O0O.oO0O0O.OooOo00;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class R7N8DF4OVS {
    @NotNull
    private static final SJowARcXwM originUrl;
    @NotNull
    private String encodedFragment;
    @NotNull
    private C7707OooOOoo encodedParameters;
    @Nullable
    private String encodedPassword = null;
    @NotNull
    private List<String> encodedPathSegments;
    @Nullable
    private String encodedUser = null;
    @NotNull
    private String host = "";
    @NotNull
    private C7707OooOOoo parameters;
    private int port = 0;
    @NotNull
    private C7710OooOo0o protocol;
    private boolean trailingQuery = false;

    static {
        C8255OooO0o0.OooOOO0("http://localhost", "urlString");
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS();
        cWbN6pumKk.eyd3OXAZgV(r7n8df4ovs, "http://localhost");
        originUrl = r7n8df4ovs.Wja3o2vx62();
    }

    public R7N8DF4OVS() {
        C7710OooOo0o Wja3o2vx62 = C7710OooOo0o.HTTP;
        EmptyList<String> emptyList = EmptyList.INSTANCE;
        C7705OooOOo.Wja3o2vx62.getClass();
        C7705OooOOo HISPj7KHQ7 = C7706OooOOo0.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(Wja3o2vx62, d9.i.C);
        C8255OooO0o0.OooOOO0(emptyList, "pathSegments");
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "parameters");
        this.protocol = Wja3o2vx62;
        int i = HISPj7KHQ7.HISPj7KHQ7;
        Charset charset = eyd3OXAZgV.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(charset, dc.M);
        StringBuilder sb = new StringBuilder();
        CharsetEncoder newEncoder = charset.newEncoder();
        C8255OooO0o0.OooOO0o(newEncoder, "charset.newEncoder()");
        HISPj7KHQ7.OooO0O0(C8258OooOO0.OooOOO(newEncoder, "", 0, "".length()), new CodecsKt$encodeURLQueryComponent$1$1(false, sb, false));
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        this.encodedFragment = sb2;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(emptyList, 10));
        for (String OooO00o : emptyList) {
            arrayList.add(HISPj7KHQ7.OooO00o(OooO00o));
        }
        this.encodedPathSegments = arrayList;
        OooOo00 DxDJysLV5r = C8252OooO0OO.DxDJysLV5r();
        for (String str : HISPj7KHQ7.names()) {
            Iterable Wja3o2vx622 = HISPj7KHQ7.Wja3o2vx62(str);
            Wja3o2vx622 = Wja3o2vx622 == null ? EmptyList.INSTANCE : Wja3o2vx622;
            String OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(str, false);
            Iterable<String> iterable = Wja3o2vx622;
            ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
            for (String str2 : iterable) {
                C8255OooO0o0.OooOOO0(str2, "<this>");
                arrayList2.add(HISPj7KHQ7.OyIbF7L6XB(str2, true));
            }
            DxDJysLV5r.eyd3OXAZgV(arrayList2, OyIbF7L6XB);
        }
        this.encodedParameters = DxDJysLV5r;
        this.parameters = new OooOo(DxDJysLV5r);
    }

    public final String BsUTWEAMAI() {
        return this.encodedPassword;
    }

    public final C7707OooOOoo DxDJysLV5r() {
        return this.encodedParameters;
    }

    public final void HISPj7KHQ7() {
        if (this.host.length() <= 0 && !C8255OooO0o0.OooO0o(this.protocol.R7N8DF4OVS(), "file")) {
            SJowARcXwM sJowARcXwM = originUrl;
            this.host = sJowARcXwM.cWbN6pumKk();
            C7710OooOo0o oooOo0o = this.protocol;
            int i = C7710OooOo0o.HISPj7KHQ7;
            if (C8255OooO0o0.OooO0o(oooOo0o, C7710OooOo0o.HTTP)) {
                this.protocol = sJowARcXwM.OooO0O0();
            }
            if (this.port == 0) {
                this.port = sJowARcXwM.OooO0OO();
            }
        }
    }

    public final void OooO(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.host = str;
    }

    public final int OooO00o() {
        return this.port;
    }

    public final C7710OooOo0o OooO0O0() {
        return this.protocol;
    }

    public final boolean OooO0OO() {
        return this.trailingQuery;
    }

    public final void OooO0Oo(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.encodedFragment = str;
    }

    public final void OooO0o(String str) {
        this.encodedPassword = str;
    }

    public final void OooO0o0(C7707OooOOoo oooOOoo) {
        C8255OooO0o0.OooOOO0(oooOOoo, "value");
        this.encodedParameters = oooOOoo;
        this.parameters = new OooOo(oooOOoo);
    }

    public final void OooO0oO(List list) {
        C8255OooO0o0.OooOOO0(list, "<set-?>");
        this.encodedPathSegments = list;
    }

    public final void OooO0oo(String str) {
        this.encodedUser = str;
    }

    public final void OooOO0(int i) {
        this.port = i;
    }

    public final void OooOO0O(C7710OooOo0o oooOo0o) {
        C8255OooO0o0.OooOOO0(oooOo0o, "<set-?>");
        this.protocol = oooOo0o;
    }

    public final void OooOO0o(boolean z) {
        this.trailingQuery = z;
    }

    public final void OooOOO0(String str) {
        this.encodedUser = HISPj7KHQ7.OyIbF7L6XB(str, false);
    }

    public final C7707OooOOoo OyIbF7L6XB() {
        return this.parameters;
    }

    public final List R7N8DF4OVS() {
        return this.encodedPathSegments;
    }

    public final String SJowARcXwM() {
        return this.host;
    }

    public final SJowARcXwM Wja3o2vx62() {
        HISPj7KHQ7();
        C7710OooOo0o oooOo0o = this.protocol;
        String str = this.host;
        int i = this.port;
        Iterable<String> iterable = this.encodedPathSegments;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        for (String cWbN6pumKk : iterable) {
            arrayList.add(HISPj7KHQ7.cWbN6pumKk(cWbN6pumKk));
        }
        C7705OooOOo build = this.parameters.build();
        String SJowARcXwM = HISPj7KHQ7.SJowARcXwM(this.encodedFragment, 0, 0, false, 15);
        String str2 = this.encodedUser;
        String cWbN6pumKk2 = str2 != null ? HISPj7KHQ7.cWbN6pumKk(str2) : null;
        String str3 = this.encodedPassword;
        String cWbN6pumKk3 = str3 != null ? HISPj7KHQ7.cWbN6pumKk(str3) : null;
        boolean z = this.trailingQuery;
        HISPj7KHQ7();
        StringBuilder sb = new StringBuilder(256);
        Wja3o2vx62.HISPj7KHQ7(this, sb);
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "appendTo(StringBuilder(256)).toString()");
        return new SJowARcXwM(oooOo0o, str, i, arrayList, build, SJowARcXwM, cWbN6pumKk2, cWbN6pumKk3, z, sb2);
    }

    public final String cWbN6pumKk() {
        return this.encodedUser;
    }

    public final String eyd3OXAZgV() {
        return this.encodedFragment;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(256);
        Wja3o2vx62.HISPj7KHQ7(this, sb);
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "appendTo(StringBuilder(256)).toString()");
        return sb2;
    }
}
