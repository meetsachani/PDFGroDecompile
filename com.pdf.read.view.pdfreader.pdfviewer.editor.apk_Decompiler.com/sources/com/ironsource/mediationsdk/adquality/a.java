package com.ironsource.mediationsdk.adquality;

import com.ironsource.ne;
import com.ironsource.us;
import com.ironsource.xi;
import java.util.LinkedHashSet;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

public final class a {
    @NotNull
    public static final b a = new b((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static C0135a f4922b = C0135a.DONT_INITIALIZE;

    /* renamed from: com.ironsource.mediationsdk.adquality.a$a  reason: collision with other inner class name */
    public enum C0135a {
        DONT_INITIALIZE(0),
        LEVELPLAY_ONLY(1),
        ALL_MEDIATIONS(2),
        OTHER_ONLY(3);
        
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final C0136a f4923b = null;
        private final int a;

        /* renamed from: com.ironsource.mediationsdk.adquality.a$a$a  reason: collision with other inner class name */
        public static final class C0136a {
            private C0136a() {
            }

            @NotNull
            public final C0135a a(int i) {
                C0135a aVar;
                C0135a[] values = C0135a.values();
                int length = values.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        aVar = null;
                        break;
                    }
                    aVar = values[i2];
                    if (aVar.b() == i) {
                        break;
                    }
                    i2++;
                }
                return aVar == null ? C0135a.DONT_INITIALIZE : aVar;
            }

            public /* synthetic */ C0136a(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }
        }

        static {
            f4923b = new C0136a((C8263OyIbF7L6XB) null);
        }

        private C0135a(int i) {
            this.a = i;
        }

        public final int b() {
            return this.a;
        }
    }

    public static final class b {
        private b() {
        }

        @NotNull
        public final C0135a a() {
            return a.f4922b;
        }

        public /* synthetic */ b(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        public final void a(@NotNull C0135a aVar) {
            C8255OooO0o0.OooOOO0(aVar, "<set-?>");
            a.f4922b = aVar;
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.ironsource.mediationsdk.adquality.a$a[] r0 = com.ironsource.mediationsdk.adquality.a.C0135a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ironsource.mediationsdk.adquality.a$a r1 = com.ironsource.mediationsdk.adquality.a.C0135a.LEVELPLAY_ONLY     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.mediationsdk.adquality.a$a r1 = com.ironsource.mediationsdk.adquality.a.C0135a.ALL_MEDIATIONS     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ironsource.mediationsdk.adquality.a$a r1 = com.ironsource.mediationsdk.adquality.a.C0135a.OTHER_ONLY     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.adquality.a.c.<clinit>():void");
        }
    }

    public final boolean b() {
        us usVar;
        us usVar2;
        JSONArray optJSONArray = new xi().a().optJSONArray(ne.f0);
        if (optJSONArray == null) {
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            int i2 = optJSONArray.getInt(i);
            us[] values = us.values();
            int length2 = values.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    usVar2 = null;
                    break;
                }
                usVar2 = values[i3];
                if (usVar2.b() == i2) {
                    break;
                }
                i3++;
            }
            if (usVar2 != null) {
                linkedHashSet.add(usVar2);
            }
        }
        int i4 = c.a[f4922b.ordinal()];
        if (i4 == 1) {
            usVar = us.LEVEL_PLAY_INIT;
        } else if (i4 == 2) {
            return linkedHashSet.contains(us.LEVEL_PLAY_INIT) || linkedHashSet.contains(us.EXTERNAL_MEDIATION_INIT);
        } else {
            if (i4 != 3) {
                return false;
            }
            usVar = us.EXTERNAL_MEDIATION_INIT;
        }
        return linkedHashSet.contains(usVar);
    }

    public final void a(int i) {
        f4922b = C0135a.f4923b.a(i);
    }
}
