package oOOO0O0O.oOo0000O;

import java.io.InputStream;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o00oO0O;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62;
import oOOO0O0O.oO0OO0Oo.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOo0000O.OooOo0o  reason: case insensitive filesystem */
public final class C9613OooOo0o extends C9628Oooo0oO {
    public final /* synthetic */ C9615OooOoO0 o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final /* synthetic */ Object o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C9613OooOo0o(C9615OooOoO0 oooOoO0, o0OO00O o0oo00o) {
        super(oooOoO0.o0000OO0.context);
        this.o0000OO = oooOoO0;
        this.o0000OOO = o0oo00o;
    }

    public final void HISPj7KHQ7() {
        switch (this.o0000OO0) {
            case 0:
                C9615OooOoO0 oooOoO0 = this.o0000OO;
                C7767Wja3o2vx62.SJowARcXwM();
                try {
                    eyd3OXAZgV unused = oooOoO0.o0000OO0.tag;
                    C7767Wja3o2vx62.HISPj7KHQ7();
                    C7767Wja3o2vx62.BsUTWEAMAI();
                    if (oooOoO0.exceptionStatus == null) {
                        oooOoO0.observer.Wja3o2vx62((o0OO00O) this.o0000OOO);
                    }
                } catch (Throwable th) {
                    try {
                        C7767Wja3o2vx62.cWbN6pumKk();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                C7767Wja3o2vx62.cWbN6pumKk();
                return;
            default:
                C7767Wja3o2vx62.SJowARcXwM();
                try {
                    eyd3OXAZgV unused2 = this.o0000OO.o0000OO0.tag;
                    C7767Wja3o2vx62.HISPj7KHQ7();
                    C7767Wja3o2vx62.BsUTWEAMAI();
                    Wja3o2vx62();
                    C7767Wja3o2vx62.cWbN6pumKk();
                    return;
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                    break;
                }
        }
        throw th;
    }

    public void Wja3o2vx62() {
        InputStream next;
        C9615OooOoO0 oooOoO0 = this.o0000OO;
        C7622o0000oO eyd3OXAZgV = oooOoO0.exceptionStatus;
        C9720o00O0Oo0 o00o0oo0 = (C9720o00O0Oo0) this.o0000OOO;
        if (eyd3OXAZgV != null) {
            o00oO0O o00oo0o = oo000o.HISPj7KHQ7;
            while (true) {
                InputStream next2 = o00o0oo0.next();
                if (next2 != null) {
                    oo000o.eyd3OXAZgV(next2);
                } else {
                    return;
                }
            }
        } else {
            while (true) {
                try {
                    next = o00o0oo0.next();
                    if (next != null) {
                        oooOoO0.observer.eyd3OXAZgV(oooOoO0.o0000OO0.method.R7N8DF4OVS(next));
                        next.close();
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    o00oO0O o00oo0o2 = oo000o.HISPj7KHQ7;
                    while (true) {
                        next = o00o0oo0.next();
                        if (next == null) {
                            C9615OooOoO0.BsUTWEAMAI(oooOoO0, C7622o0000oO.Wja3o2vx62.OooO0O0(th).OooO0OO("Failed to read message."));
                            return;
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C9613OooOo0o(C9615OooOoO0 oooOoO0, C9720o00O0Oo0 o00o0oo0) {
        super(oooOoO0.o0000OO0.context);
        this.o0000OO = oooOoO0;
        this.o0000OOO = o00o0oo0;
    }
}
