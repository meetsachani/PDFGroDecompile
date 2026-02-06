package oOOO0O0O.oO0O0ooO;

import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0ooO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7737BsUTWEAMAI extends C7745cWbN6pumKk {
    /* access modifiers changed from: private */
    @NotNull
    public static final C7737BsUTWEAMAI Empty = new C7737BsUTWEAMAI(C7750eyd3OXAZgV.Empty, 0, C7750eyd3OXAZgV.EmptyPool);
    public static final /* synthetic */ int o0000OO0 = 0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7737BsUTWEAMAI(C7750eyd3OXAZgV eyd3oxazgv, long j, BsUTWEAMAI bsUTWEAMAI) {
        super(eyd3oxazgv, j, bsUTWEAMAI);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, TtmlNode.TAG_HEAD);
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "pool");
        o000oOoO();
    }

    public final C7737BsUTWEAMAI o0000O() {
        C7750eyd3OXAZgV OooOo0o = OooOo0o();
        C7750eyd3OXAZgV OooOOOo = OooOo0o.OooOOOo();
        C7750eyd3OXAZgV OooOOo0 = OooOo0o.OooOOo0();
        if (OooOOo0 != null) {
            C7750eyd3OXAZgV eyd3oxazgv = OooOOOo;
            while (true) {
                C7750eyd3OXAZgV OooOOOo2 = OooOOo0.OooOOOo();
                eyd3oxazgv.OooOo0(OooOOOo2);
                OooOOo0 = OooOOo0.OooOOo0();
                if (OooOOo0 == null) {
                    break;
                }
                eyd3oxazgv = OooOOOo2;
            }
        }
        return new C7737BsUTWEAMAI(OooOOOo, Oooo0o(), Oooo0o0());
    }

    public final String toString() {
        return "ByteReadPacket[" + hashCode() + ']';
    }
}
