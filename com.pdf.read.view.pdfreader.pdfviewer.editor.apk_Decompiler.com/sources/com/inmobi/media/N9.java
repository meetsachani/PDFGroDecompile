package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.ListIterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class N9 extends Ic {
    public final C5834h d;
    public final C6067x0 e;
    public InMobiAdRequestStatus f;
    public final C5810f5 g;
    public final WeakReference h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public N9(Q0 q0, C5834h hVar, C6067x0 x0Var, InMobiAdRequestStatus inMobiAdRequestStatus, C5810f5 f5Var) {
        super(q0, (byte) 1);
        C8255OooO0o0.OooOOO0(q0, "adUnit");
        C8255OooO0o0.OooOOO0(hVar, "ad");
        C8255OooO0o0.OooOOO0(x0Var, "adSet");
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        this.d = hVar;
        this.e = x0Var;
        this.f = inMobiAdRequestStatus;
        this.g = f5Var;
        this.h = new WeakReference(q0);
    }

    public final /* bridge */ /* synthetic */ void a(Object obj) {
        a(((Boolean) obj).booleanValue());
    }

    public final void c() {
        super.c();
        this.f = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY);
        a(false);
    }

    public final void a(boolean z) {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("ParseAdResponseWorker", "onComplete result - " + z);
        }
        Q0 q0 = (Q0) this.h.get();
        if (q0 != null) {
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).c("ParseAdResponseWorker", "updating vitals in logger");
            }
            q0.a(z, this.f);
            return;
        }
        C5810f5 f5Var3 = this.g;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).b("ParseAdResponseWorker", "onComplete - adunit is null");
        }
    }

    public final void a() {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("ParseAdResponseWorker", "execute task");
        }
        Q0 q0 = (Q0) this.h.get();
        if (q0 == null) {
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("ParseAdResponseWorker", "adUnit is null. fail.");
            }
            b(Boolean.FALSE);
        } else if (this.e.n()) {
            C5810f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).c("ParseAdResponseWorker", "parsing for ad pods");
            }
            LinkedList<C5834h> f2 = this.e.f();
            C5834h first = f2.getFirst();
            C8255OooO0o0.OooOO0(first);
            if (q0.a(first, 0, true)) {
                C5810f5 f5Var4 = this.g;
                if (f5Var4 != null) {
                    ((C5825g5) f5Var4).c("ParseAdResponseWorker", "parse success for ad index 0");
                }
                ListIterator<C5834h> listIterator = f2.listIterator(1);
                C8255OooO0o0.OooOO0o(listIterator, "listIterator(...)");
                while (listIterator.hasNext()) {
                    C5834h next = listIterator.next();
                    if (!q0.a(next, f2.indexOf(next), false)) {
                        C5810f5 f5Var5 = this.g;
                        if (f5Var5 != null) {
                            ((C5825g5) f5Var5).b("ParseAdResponseWorker", "parseAdResponse fail for index - " + f2.indexOf(next));
                        }
                        listIterator.remove();
                    } else {
                        C5810f5 f5Var6 = this.g;
                        if (f5Var6 != null) {
                            ((C5825g5) f5Var6).c("ParseAdResponseWorker", "parseAdResponse success for index - " + f2.indexOf(next));
                        }
                    }
                }
                b(Boolean.TRUE);
                return;
            }
            C5810f5 f5Var7 = this.g;
            if (f5Var7 != null) {
                ((C5825g5) f5Var7).b("ParseAdResponseWorker", "didParseAdResponseAndExtractData failed");
            }
            b(Boolean.FALSE);
        } else {
            C5810f5 f5Var8 = this.g;
            if (f5Var8 != null) {
                ((C5825g5) f5Var8).c("ParseAdResponseWorker", "parsing for single ad");
            }
            b(Boolean.valueOf(q0.a(this.d, 0, true)));
        }
    }
}
