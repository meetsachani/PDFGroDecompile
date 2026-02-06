package com.ironsource;

import com.facebook.internal.ServerProtocol;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ironsourceads.AdSize;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class k3 {
    @NotNull
    public static final k3 a = new k3();

    public static final class a implements l3 {
        @NotNull
        private final IronSource.AD_UNIT a;

        public a(@NotNull IronSource.AD_UNIT ad_unit) {
            C8255OooO0o0.OooOOO0(ad_unit, "value");
            this.a = ad_unit;
        }

        public static /* synthetic */ a a(a aVar, IronSource.AD_UNIT ad_unit, int i, Object obj) {
            if ((i & 1) != 0) {
                ad_unit = aVar.a;
            }
            return aVar.a(ad_unit);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.a == ((a) obj).a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdFormatEntity(value=" + this.a + ')';
        }

        @NotNull
        public final a a(@NotNull IronSource.AD_UNIT ad_unit) {
            C8255OooO0o0.OooOOO0(ad_unit, "value");
            return new a(ad_unit);
        }

        private final IronSource.AD_UNIT a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put("adUnit", Integer.valueOf(av.b(this.a)));
        }
    }

    public static final class b implements l3 {
        @NotNull
        private final String a;

        public b(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "value");
            this.a = str;
        }

        public static /* synthetic */ b a(b bVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.a;
            }
            return bVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C8255OooO0o0.OooO0o(this.a, ((b) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("AdIdentifier(value="), this.a, ')');
        }

        @NotNull
        public final b a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "value");
            return new b(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put(IronSourceConstants.EVENTS_IRONSOURCE_AD_OBJECT_ID, this.a);
        }
    }

    public static final class c implements l3 {
        @NotNull
        private final AdSize a;

        public c(@NotNull AdSize adSize) {
            C8255OooO0o0.OooOOO0(adSize, "size");
            this.a = adSize;
        }

        public void a(@NotNull Map<String, Object> map) {
            int i;
            C8255OooO0o0.OooOOO0(map, "bundle");
            String sizeDescription = this.a.getSizeDescription();
            int hashCode = sizeDescription.hashCode();
            if (hashCode != -96588539) {
                if (hashCode != 72205083) {
                    if (hashCode != 446888797) {
                        if (hashCode == 1951953708 && sizeDescription.equals(com.ironsource.mediationsdk.l.a)) {
                            i = 1;
                            map.put(com.ironsource.mediationsdk.l.h, Integer.valueOf(i));
                        }
                    } else if (sizeDescription.equals(com.ironsource.mediationsdk.l.d)) {
                        i = 4;
                        map.put(com.ironsource.mediationsdk.l.h, Integer.valueOf(i));
                    }
                } else if (sizeDescription.equals(com.ironsource.mediationsdk.l.f4958b)) {
                    i = 2;
                    map.put(com.ironsource.mediationsdk.l.h, Integer.valueOf(i));
                }
            } else if (sizeDescription.equals(com.ironsource.mediationsdk.l.g)) {
                i = 3;
                map.put(com.ironsource.mediationsdk.l.h, Integer.valueOf(i));
            }
            i = 0;
            map.put(com.ironsource.mediationsdk.l.h, Integer.valueOf(i));
        }
    }

    public static final class d implements l3 {
        @NotNull
        private final String a;

        public d(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "auctionId");
            this.a = str;
        }

        public static /* synthetic */ d a(d dVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dVar.a;
            }
            return dVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && C8255OooO0o0.OooO0o(this.a, ((d) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("AuctionId(auctionId="), this.a, ')');
        }

        @NotNull
        public final d a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "auctionId");
            return new d(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put("auctionId", this.a);
        }
    }

    public static final class e implements l3 {
        private final int a;

        public e(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && this.a == ((e) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        @NotNull
        public String toString() {
            return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("DemandOnly(value="), this.a, ')');
        }

        @NotNull
        public final e a(int i) {
            return new e(i);
        }

        public static /* synthetic */ e a(e eVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = eVar.a;
            }
            return eVar.a(i);
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put(IronSourceConstants.EVENTS_DEMAND_ONLY, Integer.valueOf(this.a));
        }
    }

    public static final class f implements l3 {
        private final long a;

        public f(long j) {
            this.a = j;
        }

        private final long a() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && this.a == ((f) obj).a;
        }

        public int hashCode() {
            return Long.hashCode(this.a);
        }

        @NotNull
        public String toString() {
            return C0810OooO0o.OooO(new StringBuilder("Duration(duration="), this.a, ')');
        }

        @NotNull
        public final f a(long j) {
            return new f(j);
        }

        public static /* synthetic */ f a(f fVar, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = fVar.a;
            }
            return fVar.a(j);
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.a));
        }
    }

    public static final class g implements l3 {
        @NotNull
        private final String a;

        public g(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "dynamicSourceId");
            this.a = str;
        }

        public static /* synthetic */ g a(g gVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gVar.a;
            }
            return gVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && C8255OooO0o0.OooO0o(this.a, ((g) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("DynamicDemandSourceId(dynamicSourceId="), this.a, ')');
        }

        @NotNull
        public final g a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "dynamicSourceId");
            return new g(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put("dynamicDemandSource", this.a);
        }
    }

    public static final class h implements l3 {
        @NotNull
        private final String a;

        public h(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "sourceId");
            this.a = str;
        }

        public static /* synthetic */ h a(h hVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hVar.a;
            }
            return hVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && C8255OooO0o0.OooO0o(this.a, ((h) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("DynamicSourceId(sourceId="), this.a, ')');
        }

        @NotNull
        public final h a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "sourceId");
            return new h(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put("dynamicDemandSource", this.a);
        }
    }

    public static final class i implements l3 {
        @NotNull
        public static final i a = new i();

        private i() {
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
        }
    }

    public static final class j implements l3 {
        private final int a;

        public j(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && this.a == ((j) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        @NotNull
        public String toString() {
            return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("ErrorCode(code="), this.a, ')');
        }

        @NotNull
        public final j a(int i) {
            return new j(i);
        }

        public static /* synthetic */ j a(j jVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = jVar.a;
            }
            return jVar.a(i);
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(this.a));
        }
    }

    public static final class k implements l3 {
        @Nullable
        private final String a;

        public k(@Nullable String str) {
            this.a = str;
        }

        public static /* synthetic */ k a(k kVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = kVar.a;
            }
            return kVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && C8255OooO0o0.OooO0o(this.a, ((k) obj).a);
        }

        public int hashCode() {
            String str = this.a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("ErrorReason(reason="), this.a, ')');
        }

        @NotNull
        public final k a(@Nullable String str) {
            return new k(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            String str = this.a;
            if (str != null && str.length() != 0) {
                map.put("reason", this.a);
            }
        }
    }

    public static final class l implements l3 {
        @NotNull
        private final String a;

        public l(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "value");
            this.a = str;
        }

        public static /* synthetic */ l a(l lVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lVar.a;
            }
            return lVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && C8255OooO0o0.OooO0o(this.a, ((l) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("Ext1(value="), this.a, ')');
        }

        @NotNull
        public final l a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "value");
            return new l(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put(IronSourceConstants.EVENTS_EXT1, this.a);
        }
    }

    public static final class m implements l3 {
        @Nullable
        private final JSONObject a;

        public m(@Nullable JSONObject jSONObject) {
            this.a = jSONObject;
        }

        public static /* synthetic */ m a(m mVar, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                jSONObject = mVar.a;
            }
            return mVar.a(jSONObject);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof m) && C8255OooO0o0.OooO0o(this.a, ((m) obj).a);
        }

        public int hashCode() {
            JSONObject jSONObject = this.a;
            if (jSONObject == null) {
                return 0;
            }
            return jSONObject.hashCode();
        }

        @NotNull
        public String toString() {
            return "GenericParams(genericParams=" + this.a + ')';
        }

        @NotNull
        public final m a(@Nullable JSONObject jSONObject) {
            return new m(jSONObject);
        }

        private final JSONObject a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            JSONObject jSONObject = this.a;
            if (jSONObject != null) {
                map.put("genericParams", jSONObject);
            }
        }
    }

    public static final class n implements l3 {
        private final int a;

        public n(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof n) && this.a == ((n) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        @NotNull
        public String toString() {
            return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("InstanceType(instanceType="), this.a, ')');
        }

        @NotNull
        public final n a(int i) {
            return new n(i);
        }

        public static /* synthetic */ n a(n nVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = nVar.a;
            }
            return nVar.a(i);
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put("instanceType", Integer.valueOf(this.a));
        }
    }

    public static final class o implements l3 {
        private final int a;

        public o(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof o) && this.a == ((o) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        @NotNull
        public String toString() {
            return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("MultipleAdObjects(value="), this.a, ')');
        }

        @NotNull
        public final o a(int i) {
            return new o(i);
        }

        public static /* synthetic */ o a(o oVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = oVar.a;
            }
            return oVar.a(i);
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put("isMultipleAdObjects", Integer.valueOf(this.a));
        }
    }

    public static final class p implements l3 {
        private final int a;

        public p(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof p) && this.a == ((p) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        @NotNull
        public String toString() {
            return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("OneFlow(value="), this.a, ')');
        }

        @NotNull
        public final p a(int i) {
            return new p(i);
        }

        public static /* synthetic */ p a(p pVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = pVar.a;
            }
            return pVar.a(i);
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put("isOneFlow", Integer.valueOf(this.a));
        }
    }

    public static final class q implements l3 {
        @NotNull
        private final String a;

        public q(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "value");
            this.a = str;
        }

        public static /* synthetic */ q a(q qVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = qVar.a;
            }
            return qVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof q) && C8255OooO0o0.OooO0o(this.a, ((q) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("Placement(value="), this.a, ')');
        }

        @NotNull
        public final q a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "value");
            return new q(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put("placement", this.a);
        }
    }

    public static final class r implements l3 {
        private final int a;

        public r(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && this.a == ((r) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        @NotNull
        public String toString() {
            return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("Programmatic(programmatic="), this.a, ')');
        }

        @NotNull
        public final r a(int i) {
            return new r(i);
        }

        public static /* synthetic */ r a(r rVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = rVar.a;
            }
            return rVar.a(i);
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(this.a));
        }
    }

    public static final class s implements l3 {
        @NotNull
        private final String a;

        public s(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "sourceName");
            this.a = str;
        }

        public static /* synthetic */ s a(s sVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sVar.a;
            }
            return sVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && C8255OooO0o0.OooO0o(this.a, ((s) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("Provider(sourceName="), this.a, ')');
        }

        @NotNull
        public final s a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "sourceName");
            return new s(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put(IronSourceConstants.EVENTS_PROVIDER, this.a);
        }
    }

    public static final class t implements l3 {
        private final int a;

        public t(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof t) && this.a == ((t) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        @NotNull
        public String toString() {
            return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("RewardAmount(value="), this.a, ')');
        }

        @NotNull
        public final t a(int i) {
            return new t(i);
        }

        public static /* synthetic */ t a(t tVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = tVar.a;
            }
            return tVar.a(i);
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(this.a));
        }
    }

    public static final class u implements l3 {
        @NotNull
        private final String a;

        public u(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "value");
            this.a = str;
        }

        public static /* synthetic */ u a(u uVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = uVar.a;
            }
            return uVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof u) && C8255OooO0o0.OooO0o(this.a, ((u) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("RewardName(value="), this.a, ')');
        }

        @NotNull
        public final u a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "value");
            return new u(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put(IronSourceConstants.EVENTS_REWARD_NAME, this.a);
        }
    }

    public static final class v implements l3 {
        @NotNull
        private final String a;

        public v(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
            this.a = str;
        }

        public static /* synthetic */ v a(v vVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = vVar.a;
            }
            return vVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof v) && C8255OooO0o0.OooO0o(this.a, ((v) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("SdkVersion(version="), this.a, ')');
        }

        @NotNull
        public final v a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
            return new v(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, this.a);
        }
    }

    public static final class w implements l3 {
        private final int a;

        public w(int i) {
            this.a = i;
        }

        private final int a() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof w) && this.a == ((w) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        @NotNull
        public String toString() {
            return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("SessionDepth(sessionDepth="), this.a, ')');
        }

        @NotNull
        public final w a(int i) {
            return new w(i);
        }

        public static /* synthetic */ w a(w wVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = wVar.a;
            }
            return wVar.a(i);
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put("sessionDepth", Integer.valueOf(this.a));
        }
    }

    public static final class x implements l3 {
        @NotNull
        private final String a;

        public x(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "subProviderId");
            this.a = str;
        }

        public static /* synthetic */ x a(x xVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = xVar.a;
            }
            return xVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof x) && C8255OooO0o0.OooO0o(this.a, ((x) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("SubProviderId(subProviderId="), this.a, ')');
        }

        @NotNull
        public final x a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "subProviderId");
            return new x(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put("spId", this.a);
        }
    }

    public static final class y implements l3 {
        @NotNull
        private final String a;

        public y(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "value");
            this.a = str;
        }

        public static /* synthetic */ y a(y yVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = yVar.a;
            }
            return yVar.a(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof y) && C8255OooO0o0.OooO0o(this.a, ((y) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return OooOOO0.OooO0OO(new StringBuilder("TransId(value="), this.a, ')');
        }

        @NotNull
        public final y a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "value");
            return new y(str);
        }

        private final String a() {
            return this.a;
        }

        public void a(@NotNull Map<String, Object> map) {
            C8255OooO0o0.OooOOO0(map, "bundle");
            map.put(IronSourceConstants.EVENTS_TRANS_ID, this.a);
        }
    }

    private k3() {
    }
}
