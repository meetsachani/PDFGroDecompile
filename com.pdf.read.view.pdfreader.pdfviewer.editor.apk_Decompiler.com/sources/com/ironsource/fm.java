package com.ironsource;

import com.ironsource.br;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.s;
import com.ironsource.vd;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class fm extends ns {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.unity3d.mediation.LevelPlay$AdFormat[] r0 = com.unity3d.mediation.LevelPlay.AdFormat.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.unity3d.mediation.LevelPlay$AdFormat r1 = com.unity3d.mediation.LevelPlay.AdFormat.REWARDED     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.unity3d.mediation.LevelPlay$AdFormat r1 = com.unity3d.mediation.LevelPlay.AdFormat.INTERSTITIAL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.unity3d.mediation.LevelPlay$AdFormat r1 = com.unity3d.mediation.LevelPlay.AdFormat.BANNER     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.unity3d.mediation.LevelPlay$AdFormat r1 = com.unity3d.mediation.LevelPlay.AdFormat.NATIVE_AD     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fm.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public fm(@NotNull ns nsVar) {
        super(nsVar);
        C8255OooO0o0.OooOOO0(nsVar, "sdkConfig");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008c  */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.ironsource.i7.b a(@org.jetbrains.annotations.NotNull java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "adUnitId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            com.ironsource.ws r0 = r7.g()
            com.ironsource.v8 r0 = r0.a()
            com.ironsource.t6 r0 = r0.c()
            java.util.Map r1 = r0.a()
            java.lang.Object r1 = r1.get(r8)
            com.ironsource.t6$b r1 = (com.ironsource.t6.b) r1
            if (r1 == 0) goto L_0x0022
        L_0x001d:
            int r1 = r1.b()
            goto L_0x0027
        L_0x0022:
            com.ironsource.t6$b r1 = r0.b()
            goto L_0x001d
        L_0x0027:
            java.util.Map r2 = r0.a()
            java.lang.Object r2 = r2.get(r8)
            com.ironsource.t6$b r2 = (com.ironsource.t6.b) r2
            if (r2 == 0) goto L_0x0038
        L_0x0033:
            boolean r2 = r2.d()
            goto L_0x003d
        L_0x0038:
            com.ironsource.t6$b r2 = r0.b()
            goto L_0x0033
        L_0x003d:
            java.util.Map r3 = r0.a()
            java.lang.Object r8 = r3.get(r8)
            com.ironsource.t6$b r8 = (com.ironsource.t6.b) r8
            if (r8 == 0) goto L_0x0050
            java.lang.Boolean r8 = r8.e()
            if (r8 == 0) goto L_0x0050
            goto L_0x005a
        L_0x0050:
            com.ironsource.t6$b r8 = r0.b()
            java.lang.Boolean r8 = r8.e()
            if (r8 == 0) goto L_0x005f
        L_0x005a:
            boolean r8 = r8.booleanValue()
            goto L_0x0087
        L_0x005f:
            com.ironsource.ws r8 = r7.g()
            com.ironsource.v8 r8 = r8.a()
            com.ironsource.y3 r8 = r8.b()
            com.ironsource.w3 r8 = r8.a()
            java.util.Map r8 = r8.a()
            com.unity3d.mediation.LevelPlay$AdFormat r0 = com.unity3d.mediation.LevelPlay.AdFormat.BANNER
            java.lang.Object r8 = r8.get(r0)
            com.ironsource.p r8 = (com.ironsource.p) r8
            if (r8 == 0) goto L_0x0082
            java.lang.Boolean r8 = r8.a()
            goto L_0x0083
        L_0x0082:
            r8 = 0
        L_0x0083:
            if (r8 == 0) goto L_0x0086
            goto L_0x005a
        L_0x0086:
            r8 = 0
        L_0x0087:
            if (r8 == 0) goto L_0x008c
            com.ironsource.i7$c r8 = com.ironsource.i7.c.TIMED_SHOW
            goto L_0x008e
        L_0x008c:
            com.ironsource.i7$c r8 = com.ironsource.i7.c.TIMED_LOAD
        L_0x008e:
            com.ironsource.i7$b r0 = new com.ironsource.i7$b
            long r3 = (long) r1
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r0.<init>(r8, r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fm.a(java.lang.String):com.ironsource.i7$b");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001f, code lost:
        r5 = (r5 = r5.b()).d();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long b(@org.jetbrains.annotations.NotNull com.unity3d.mediation.LevelPlay.AdFormat r5) {
        /*
            r4 = this;
            java.lang.String r0 = "adFormat"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            com.ironsource.ws r0 = r4.g()
            com.ironsource.v8 r0 = r0.a()
            java.util.Map r0 = r0.a()
            java.lang.Object r5 = r0.get(r5)
            com.ironsource.s r5 = (com.ironsource.s) r5
            if (r5 == 0) goto L_0x002a
            com.ironsource.s$d r5 = r5.b()
            if (r5 == 0) goto L_0x002a
            java.lang.Long r5 = r5.d()
            if (r5 == 0) goto L_0x002a
            long r0 = r5.longValue()
            goto L_0x002c
        L_0x002a:
            r0 = 60
        L_0x002c:
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto L_0x0038
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MINUTES
            long r0 = r5.toMillis(r0)
        L_0x0038:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fm.b(com.unity3d.mediation.LevelPlay$AdFormat):long");
    }

    @NotNull
    public final lr c(@NotNull xm xmVar) {
        C8255OooO0o0.OooOOO0(xmVar, EventKeys.tools);
        s sVar = g().a().a().get(LevelPlay.AdFormat.REWARDED);
        Map<String, s.d> map = null;
        Map<String, s.d> a2 = sVar != null ? sVar.a() : null;
        if (sVar != null) {
            map = sVar.c();
        }
        return new lr(xmVar, a2, map);
    }

    @NotNull
    public final List<bp> d(@NotNull LevelPlay.AdFormat adFormat, @NotNull String str) {
        Map<String, br.b> a2;
        br.b bVar;
        List<String> a3;
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        br.a aVar = g().d().a().get(adFormat);
        if (aVar == null || (a2 = aVar.a()) == null || (bVar = a2.get(str)) == null || (a3 = bVar.a()) == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : a3) {
            bp bpVar = g().e().a().get(str2);
            if (bpVar != null) {
                arrayList.add(bpVar);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<LevelPlayAdSize> h() {
        List<String> a2 = g().a().c().b().a();
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(a2, 10));
        for (String createAdSize$mediationsdk_release : a2) {
            arrayList.add(LevelPlayAdSize.Companion.createAdSize$mediationsdk_release(createAdSize$mediationsdk_release));
        }
        return arrayList;
    }

    public final float i() {
        return g().a().c().b().c();
    }

    public final boolean j() {
        com.ironsource.mediationsdk.adquality.a a2 = d().c().a();
        return a2 != null && a2.b();
    }

    public final boolean k() {
        return g().a().b().d();
    }

    @NotNull
    public final s1 a(@NotNull xm xmVar) {
        C8255OooO0o0.OooOOO0(xmVar, EventKeys.tools);
        return new s1(xmVar, g().a().a());
    }

    @NotNull
    public final pq b(@NotNull xm xmVar) {
        C8255OooO0o0.OooOOO0(xmVar, EventKeys.tools);
        return new pq(xmVar, g().a().a());
    }

    @Nullable
    public final Placement c(@NotNull LevelPlay.AdFormat adFormat, @Nullable String str) {
        Placement a2;
        InterstitialPlacement a3;
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        int i = a.a[adFormat.ordinal()];
        if (i == 1) {
            bs f = d().c().f();
            if (f == null || (a2 = f.a(str)) == null) {
                return null;
            }
            return new Placement(a2.getPlacementId(), a2.getPlacementName(), a2.isDefault(), a2.getRewardName(), a2.getRewardAmount(), a2.getPlacementAvailabilitySettings());
        } else if (i == 2) {
            uj d = d().c().d();
            if (d == null || (a3 = d.a(str)) == null) {
                return null;
            }
            return new Placement(a3);
        } else if (i == 3) {
            u6 c = d().c().c();
            if (c != null) {
                h7 a4 = c.a(str);
                if (a4 == null) {
                    a4 = c.i();
                    C8255OooO0o0.OooOO0o(a4, "config.defaultBannerPlacement");
                }
                return new Placement(a4);
            }
            throw new IllegalStateException("Error getting " + adFormat + " configurations");
        } else if (i == 4) {
            tn e = d().c().e();
            if (!(e == null || str == null)) {
                eo a5 = e.a(str);
                if (a5 == null) {
                    a5 = e.e();
                }
                if (a5 != null) {
                    return new Placement(a5);
                }
            }
            throw new IllegalStateException("Error getting " + adFormat + " configurations");
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    private final vd.c a(LevelPlay.AdFormat adFormat, String str) {
        s.d b2;
        yq g;
        Map<String, s.d> a2;
        s.d dVar;
        yq g2;
        boolean z = adFormat == LevelPlay.AdFormat.REWARDED;
        s sVar = g().a().a().get(adFormat);
        vd.c cVar = null;
        vd.c a3 = (sVar == null || (a2 = sVar.a()) == null || (dVar = a2.get(str)) == null || (g2 = dVar.g()) == null) ? null : g2.a();
        if (!(sVar == null || (b2 = sVar.b()) == null || (g = b2.g()) == null)) {
            cVar = g.a();
        }
        if (a3 == null) {
            a3 = cVar;
        }
        if (a3 != null) {
            return a3;
        }
        return z ? vd.c.PROGRESSIVE_ON_SHOW_SUCCESS : vd.c.SINGLE;
    }

    @NotNull
    public final vd.a b(@NotNull LevelPlay.AdFormat adFormat, @NotNull String str) {
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        return new vd.a(a(adFormat, str));
    }

    @NotNull
    public final List<bp> c(@NotNull LevelPlay.AdFormat adFormat) {
        Map<String, br.b> a2;
        Set<String> keySet;
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        br.a aVar = g().d().a().get(adFormat);
        if (!(aVar == null || (a2 = aVar.a()) == null || (keySet = a2.keySet()) == null)) {
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(keySet, 10));
            for (String d : keySet) {
                arrayList.add(d(adFormat, d));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C8182OooOOOo.o0OOO0o((Iterable) it2.next(), arrayList2);
            }
            List<bp> o00000O = OooOO0.o00000O(arrayList2);
            if (o00000O != null) {
                return o00000O;
            }
        }
        return EmptyList.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x001e, code lost:
        r3 = r3.a();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(@org.jetbrains.annotations.NotNull java.lang.String r2, @org.jetbrains.annotations.NotNull com.unity3d.mediation.LevelPlay.AdFormat r3) {
        /*
            r1 = this;
            java.lang.String r0 = "adUnitId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "adFormat"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            com.ironsource.ws r0 = r1.g()
            com.ironsource.br r0 = r0.d()
            java.util.Map r0 = r0.a()
            java.lang.Object r3 = r0.get(r3)
            com.ironsource.br$a r3 = (com.ironsource.br.a) r3
            if (r3 == 0) goto L_0x002c
            java.util.Map r3 = r3.a()
            if (r3 == 0) goto L_0x002c
            boolean r2 = r3.containsKey(r2)
            r3 = 1
            if (r2 != r3) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r3 = 0
        L_0x002d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fm.a(java.lang.String, com.unity3d.mediation.LevelPlay$AdFormat):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0025, code lost:
        r2 = oOOO0O0O.oO0oO0.OooOO0.o0000oo0((r2 = (r2 = r2.a()).keySet()));
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<java.lang.String> a(@org.jetbrains.annotations.NotNull com.unity3d.mediation.LevelPlay.AdFormat r2) {
        /*
            r1 = this;
            java.lang.String r0 = "adFormat"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            com.ironsource.ws r0 = r1.g()
            com.ironsource.br r0 = r0.d()
            java.util.Map r0 = r0.a()
            java.lang.Object r2 = r0.get(r2)
            com.ironsource.br$a r2 = (com.ironsource.br.a) r2
            if (r2 == 0) goto L_0x002b
            java.util.Map r2 = r2.a()
            if (r2 == 0) goto L_0x002b
            java.util.Set r2 = r2.keySet()
            if (r2 == 0) goto L_0x002b
            java.util.List r2 = oOOO0O0O.oO0oO0.OooOO0.o0000oo0(r2)
            if (r2 != 0) goto L_0x002d
        L_0x002b:
            kotlin.collections.EmptyList r2 = kotlin.collections.EmptyList.INSTANCE
        L_0x002d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fm.a(com.unity3d.mediation.LevelPlay$AdFormat):java.util.List");
    }
}
