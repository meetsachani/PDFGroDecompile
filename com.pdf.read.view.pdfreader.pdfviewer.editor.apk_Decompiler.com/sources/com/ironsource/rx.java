package com.ironsource;

import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.s7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public abstract class rx<Smash extends s7<?>> {
    @NotNull
    public static final a g = new a((C8263OyIbF7L6XB) null);
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f5105b;
    @NotNull
    private final List<Smash> c;
    @NotNull
    private final List<Smash> d = new ArrayList();
    @NotNull
    private final List<Smash> e = new ArrayList();
    @NotNull
    private final List<Smash> f = new ArrayList();

    public static final class a {

        /* renamed from: com.ironsource.rx$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0139a {
            public static final /* synthetic */ int[] a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    com.ironsource.nx[] r0 = com.ironsource.nx.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.ironsource.nx r1 = com.ironsource.nx.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.ironsource.nx r1 = com.ironsource.nx.BIDDER_SENSITIVE     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.rx.a.C0139a.<clinit>():void");
            }
        }

        private a() {
        }

        @NotNull
        public final <Smash extends s7<?>> rx<Smash> a(@NotNull nx nxVar, int i, boolean z, @NotNull List<? extends Smash> list) {
            C8255OooO0o0.OooOOO0(nxVar, "loadingStrategy");
            C8255OooO0o0.OooOOO0(list, d.h);
            int i2 = C0139a.a[nxVar.ordinal()];
            if (i2 == 1) {
                return new ma(i, z, list);
            }
            if (i2 == 2) {
                return new x7(i, z, list, false, 8, (C8263OyIbF7L6XB) null);
            }
            throw new NoWhenBranchMatchedException();
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public rx(int i, boolean z, @NotNull List<? extends Smash> list) {
        C8255OooO0o0.OooOOO0(list, d.h);
        this.a = i;
        this.f5105b = z;
        this.c = list;
    }

    private final int a(Smash smash) {
        return smash.i().l();
    }

    private final int b() {
        Integer num;
        List<Smash> list = this.c;
        ArrayList arrayList = new ArrayList();
        for (T next : list) {
            if (((s7) next).y()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            num = null;
        } else {
            Integer valueOf = Integer.valueOf(a((s7) it2.next()));
            while (it2.hasNext()) {
                Integer valueOf2 = Integer.valueOf(a((s7) it2.next()));
                if (valueOf.compareTo(valueOf2) > 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }

    @NotNull
    public final List<Smash> c() {
        return this.d;
    }

    public abstract void c(@NotNull Smash smash);

    public final int d() {
        return this.f.size() + this.e.size() + this.d.size();
    }

    public boolean e() {
        return d() >= this.a;
    }

    private final boolean b(Smash smash) {
        return b() < a(smash);
    }

    @NotNull
    public final List<Smash> a() {
        return this.f;
    }

    public final void d(@NotNull Smash smash) {
        IronLog ironLog;
        String str;
        IronLog ironLog2;
        StringBuilder sb;
        String str2;
        List<Smash> list;
        C8255OooO0o0.OooOOO0(smash, "smash");
        if (smash.x()) {
            ironLog = IronLog.INTERNAL;
            str = smash.g().name() + " - smash " + smash.k() + " is failed to load";
        } else {
            if (smash.y()) {
                IronLog.INTERNAL.verbose(smash.g().name() + " - Smash " + smash.k() + " is already loaded");
                list = this.e;
            } else {
                if (smash.z()) {
                    ironLog2 = IronLog.INTERNAL;
                    sb = new StringBuilder();
                    sb.append(smash.g().name());
                    sb.append(" - Smash ");
                    sb.append(smash.k());
                    str2 = " still loading";
                } else if (smash.A().get()) {
                    ironLog2 = IronLog.INTERNAL;
                    sb = new StringBuilder();
                    sb.append(smash.g().name());
                    sb.append(" - Smash ");
                    sb.append(smash.k());
                    str2 = " marked as loading candidate";
                } else if (!this.f5105b || !b(smash)) {
                    c(smash);
                    return;
                } else {
                    ironLog = IronLog.INTERNAL;
                    str = smash.g().name() + " - Smash " + smash.k() + " is not better than already loaded smashes";
                }
                sb.append(str2);
                ironLog2.verbose(sb.toString());
                list = this.f;
            }
            list.add(smash);
            return;
        }
        ironLog.verbose(str);
    }
}
