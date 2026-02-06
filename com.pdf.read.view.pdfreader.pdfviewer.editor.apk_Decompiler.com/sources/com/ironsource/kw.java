package com.ironsource;

import com.ironsource.yu;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import oOOO0O0O.o0oo0OoO.C6584OooO0o;
import oOOO0O0O.o0oo0OoO.C6586OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class kw implements jq {
    @NotNull
    private final m1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Runnable f4880b;
    private final long c;
    @NotNull
    private final List<iq> d;
    @NotNull
    private final yu e;

    public kw(@NotNull m1 m1Var, @NotNull Runnable runnable, long j, @NotNull List<? extends iq> list) {
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(runnable, "task");
        C8255OooO0o0.OooOOO0(list, "pauseTriggers");
        this.a = m1Var;
        this.f4880b = runnable;
        this.c = j;
        this.d = list;
        this.e = new yu(m1Var.a(), new C6586OooO0oO(this, 1), j);
        for (iq iqVar : list) {
            iqVar.a((jq) this);
            if (iqVar.d()) {
                a(iqVar.b());
            }
        }
        if (a()) {
            yu.a b2 = this.e.b();
            List<iq> list2 = this.d;
            ArrayList arrayList = new ArrayList();
            for (T next : list2) {
                if (((iq) next).d()) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                Object next2 = it2.next();
                if (!it2.hasNext()) {
                    a(((iq) next2).b(), b2);
                } else {
                    long c2 = ((iq) next2).c();
                    do {
                        Object next3 = it2.next();
                        long c3 = ((iq) next3).c();
                        if (c2 > c3) {
                            next2 = next3;
                            c2 = c3;
                        }
                    } while (it2.hasNext());
                }
                a(((iq) next2).b(), b2);
                return;
            }
            throw new NoSuchElementException();
        }
    }

    private final void b() {
        c();
        this.f4880b.run();
    }

    public void a(@NotNull iq iqVar) {
        C8255OooO0o0.OooOOO0(iqVar, "pauseableTrigger");
        this.a.d(new C6584OooO0o(this, iqVar, 1));
    }

    public final void c() {
        this.a.d(new C6586OooO0oO(this, 0));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kw(m1 m1Var, Runnable runnable, long j, List list, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(m1Var, runnable, j, (i & 8) != 0 ? new ArrayList() : list);
    }

    /* access modifiers changed from: private */
    public static final void a(kw kwVar) {
        C8255OooO0o0.OooOOO0(kwVar, "this$0");
        for (iq a2 : kwVar.d) {
            a2.a((jq) null);
        }
        kwVar.e.b();
    }

    public void b(@NotNull iq iqVar) {
        C8255OooO0o0.OooOOO0(iqVar, "pauseableTrigger");
        this.a.d(new C6584OooO0o(this, iqVar, 0));
    }

    /* access modifiers changed from: private */
    public static final void a(kw kwVar, iq iqVar) {
        C8255OooO0o0.OooOOO0(kwVar, "this$0");
        C8255OooO0o0.OooOOO0(iqVar, "$pauseableTrigger");
        kwVar.a(iqVar.b());
        if (kwVar.a() && !kwVar.e.e()) {
            kwVar.a(iqVar.b(), kwVar.e.b());
        }
    }

    /* access modifiers changed from: private */
    public static final void b(kw kwVar) {
        C8255OooO0o0.OooOOO0(kwVar, "this$0");
        kwVar.b();
    }

    private final void a(String str) {
        this.a.e().h().d(str);
    }

    /* access modifiers changed from: private */
    public static final void b(kw kwVar, iq iqVar) {
        C8255OooO0o0.OooOOO0(kwVar, "this$0");
        C8255OooO0o0.OooOOO0(iqVar, "$pauseableTrigger");
        kwVar.b(iqVar.b());
        if (!kwVar.a() && kwVar.e.e()) {
            kwVar.b(iqVar.b(), kwVar.e.a());
        }
    }

    private final void a(String str, yu.a aVar) {
        this.a.e().h().a(str, this.c, aVar.c(), aVar.d());
    }

    private final void b(String str) {
        this.a.e().h().e(str);
    }

    private final boolean a() {
        List<iq> list = this.d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (iq d2 : list) {
                if (d2.d()) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void b(String str, yu.a aVar) {
        this.a.e().h().b(str, this.c, aVar.c(), aVar.d());
    }
}
