package com.ironsource;

import com.ironsource.d9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public interface ta {

    public static final class a {
        @NotNull
        private final Map<String, Object> a;

        public a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "providerName");
            this.a = HISPj7KHQ7.OyIbF7L6XB(new Pair(IronSourceConstants.EVENTS_PROVIDER, str), new Pair(IronSourceConstants.EVENTS_DEMAND_ONLY, 1));
        }

        @NotNull
        public final Map<String, Object> a() {
            return HISPj7KHQ7.OooO0o(this.a);
        }

        public final void a(@NotNull String str, @NotNull Object obj) {
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            this.a.put(str, obj);
        }
    }

    public static final class b implements ta {
        @NotNull
        private final zf a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final a f5248b;

        public b(@NotNull zf zfVar, @NotNull a aVar) {
            C8255OooO0o0.OooOOO0(zfVar, "eventManager");
            C8255OooO0o0.OooOOO0(aVar, "eventBaseData");
            this.a = zfVar;
            this.f5248b = aVar;
        }

        public void a(@NotNull ac acVar, @Nullable dt dtVar) {
            C8255OooO0o0.OooOOO0(acVar, d9.h.j0);
            Map<String, Object> a2 = this.f5248b.a();
            if (dtVar != null) {
                a2.put(IronSourceConstants.EVENTS_EXT1, dtVar.toString());
            }
            this.a.a(new zb(acVar, new JSONObject(HISPj7KHQ7.OooO0Oo(a2))));
        }

        public void a(@NotNull ac acVar, @NotNull String str) {
            C8255OooO0o0.OooOOO0(acVar, d9.h.j0);
            C8255OooO0o0.OooOOO0(str, "instanceId");
            Map<String, Object> a2 = this.f5248b.a();
            a2.put("spId", str);
            this.a.a(new zb(acVar, new JSONObject(HISPj7KHQ7.OooO0Oo(a2))));
        }
    }

    void a(@NotNull ac acVar, @Nullable dt dtVar);

    void a(@NotNull ac acVar, @NotNull String str);
}
