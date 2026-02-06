package io.ktor.http;

import com.ironsource.d9;
import java.util.ArrayList;
import java.util.List;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.oO0O0O.C7705OooOOo;
import oOOO0O0O.oO0O0O.C7710OooOo0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SJowARcXwM {
    @NotNull
    private final C8218SJowARcXwM encodedFragment$delegate;
    @NotNull
    private final C8218SJowARcXwM encodedPassword$delegate;
    @NotNull
    private final C8218SJowARcXwM encodedPath$delegate;
    @NotNull
    private final C8218SJowARcXwM encodedPathAndQuery$delegate;
    @NotNull
    private final C8218SJowARcXwM encodedQuery$delegate;
    @NotNull
    private final C8218SJowARcXwM encodedUser$delegate;
    @NotNull
    private final String fragment;
    @NotNull
    private final String host;
    @NotNull
    private final C7705OooOOo parameters;
    @Nullable
    private final String password;
    @NotNull
    private final List<String> pathSegments;
    @NotNull
    private final C7710OooOo0o protocol;
    private final int specifiedPort;
    private final boolean trailingQuery;
    /* access modifiers changed from: private */
    @NotNull
    public final String urlString;
    @Nullable
    private final String user;

    public SJowARcXwM(C7710OooOo0o oooOo0o, String str, int i, ArrayList arrayList, C7705OooOOo oooOOo, String str2, String str3, String str4, boolean z, String str5) {
        C8255OooO0o0.OooOOO0(oooOo0o, d9.i.C);
        C8255OooO0o0.OooOOO0(str, "host");
        C8255OooO0o0.OooOOO0(oooOOo, "parameters");
        this.protocol = oooOo0o;
        this.host = str;
        this.specifiedPort = i;
        this.pathSegments = arrayList;
        this.parameters = oooOOo;
        this.fragment = str2;
        this.user = str3;
        this.password = str4;
        this.trailingQuery = z;
        this.urlString = str5;
        if ((i < 0 || i >= 65536) && i != 0) {
            throw new IllegalArgumentException("port must be between 0 and 65535, or 0 if not set".toString());
        }
        this.encodedPath$delegate = HISPj7KHQ7.Wja3o2vx62(new Url$encodedPath$2(this));
        this.encodedQuery$delegate = HISPj7KHQ7.Wja3o2vx62(new Url$encodedQuery$2(this));
        this.encodedPathAndQuery$delegate = HISPj7KHQ7.Wja3o2vx62(new Url$encodedPathAndQuery$2(this));
        this.encodedUser$delegate = HISPj7KHQ7.Wja3o2vx62(new Url$encodedUser$2(this));
        this.encodedPassword$delegate = HISPj7KHQ7.Wja3o2vx62(new Url$encodedPassword$2(this));
        this.encodedFragment$delegate = HISPj7KHQ7.Wja3o2vx62(new Url$encodedFragment$2(this));
    }

    public final String BsUTWEAMAI() {
        return (String) this.encodedQuery$delegate.getValue();
    }

    public final String DxDJysLV5r() {
        return (String) this.encodedPath$delegate.getValue();
    }

    public final int OooO00o() {
        Integer valueOf = Integer.valueOf(this.specifiedPort);
        if (valueOf.intValue() == 0) {
            valueOf = null;
        }
        return valueOf != null ? valueOf.intValue() : this.protocol.BsUTWEAMAI();
    }

    public final C7710OooOo0o OooO0O0() {
        return this.protocol;
    }

    public final int OooO0OO() {
        return this.specifiedPort;
    }

    public final boolean OooO0Oo() {
        return this.trailingQuery;
    }

    public final String OooO0o0() {
        return this.user;
    }

    public final List OyIbF7L6XB() {
        return this.pathSegments;
    }

    public final String R7N8DF4OVS() {
        return (String) this.encodedUser$delegate.getValue();
    }

    public final String SJowARcXwM() {
        return this.password;
    }

    public final String Wja3o2vx62() {
        return (String) this.encodedFragment$delegate.getValue();
    }

    public final String cWbN6pumKk() {
        return this.host;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && SJowARcXwM.class == obj.getClass() && C8255OooO0o0.OooO0o(this.urlString, ((SJowARcXwM) obj).urlString);
    }

    public final String eyd3OXAZgV() {
        return (String) this.encodedPassword$delegate.getValue();
    }

    public final int hashCode() {
        return this.urlString.hashCode();
    }

    public final String toString() {
        return this.urlString;
    }
}
