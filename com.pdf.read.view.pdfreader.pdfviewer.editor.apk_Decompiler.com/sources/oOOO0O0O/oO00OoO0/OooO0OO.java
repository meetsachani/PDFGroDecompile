package oOOO0O0O.oO00ooo0;

import io.grpc.MethodDescriptor$MethodType;
import io.grpc.okhttp.HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oOo0000O.C9724o00O0o00;
import oOOO0O0O.oOo0000O.eyd3OXAZgV;
import oOOO0O0O.oOo0000O.o00O0OOO;

public final class OooO0OO extends eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final C8803OyIbF7L6XB EMPTY_BUFFER = new Object();
    private final C7616eyd3OXAZgV attributes;
    /* access modifiers changed from: private */
    public String authority;
    /* access modifiers changed from: private */
    public final o000OOo method;
    private final C7646OooO00o sink;
    /* access modifiers changed from: private */
    public final OooO0O0 state;
    /* access modifiers changed from: private */
    public final o00O0OOO statsTraceCtx;
    /* access modifiers changed from: private */
    public boolean useGet;
    /* access modifiers changed from: private */
    public final String userAgent;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oO00ooo0.OooOOO0, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0OO(o000OOo o000ooo, o0OO00O o0oo00o, HISPj7KHQ7 hISPj7KHQ7, OooO0o oooO0o, C7654OooOOo0 oooOOo0, Object obj, int i, int i2, String str, String str2, o00O0OOO o00o0ooo, C9724o00O0o00 o00o0o00, C7611OyIbF7L6XB oyIbF7L6XB, boolean z) {
        super(new Object(), o00o0ooo, o00o0o00, o0oo00o, oyIbF7L6XB, z && o000ooo.BsUTWEAMAI());
        this.sink = new C7646OooO00o(this);
        this.useGet = false;
        o00O0OOO o00o0ooo2 = o00o0ooo;
        this.statsTraceCtx = o00o0ooo2;
        this.method = o000ooo;
        this.authority = str;
        this.userAgent = str2;
        this.attributes = oooO0o.eyd3OXAZgV();
        o000ooo.getClass();
        this.state = new OooO0O0(this, i, o00o0ooo2, obj, hISPj7KHQ7, oooOOo0, oooO0o, i2);
    }

    public final void OooO(String str) {
        C5505OooOOO0.OoooO0O(str, "authority");
        this.authority = str;
    }

    public final OooO0O0 OooO0o0() {
        return this.state;
    }

    public final C7646OooO00o OooO0oO() {
        return this.sink;
    }

    public final OooO0O0 OooOOo0() {
        return this.state;
    }

    public final C7616eyd3OXAZgV OooOoO() {
        return this.attributes;
    }

    public final MethodDescriptor$MethodType OooOoOO() {
        return this.method.DxDJysLV5r();
    }

    public final boolean OooOoo() {
        return this.useGet;
    }

    public final OooO0O0 OooOoo0() {
        return this.state;
    }
}
