package com.ironsource;

import com.ironsource.d9;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class w implements ku<JSONObject>, iu<u> {
    @NotNull
    private final Map<String, f2> a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    private int f5306b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.ironsource.hu[] r0 = com.ironsource.hu.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ironsource.hu r1 = com.ironsource.hu.LoadRequest     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.hu r1 = com.ironsource.hu.LoadSuccess     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ironsource.hu r1 = com.ironsource.hu.ShowSuccess     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.ironsource.hu r1 = com.ironsource.hu.ShowFailed     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.ironsource.hu r1 = com.ironsource.hu.Destroyed     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.w.a.<clinit>():void");
        }
    }

    public final int a() {
        return this.f5306b;
    }

    @NotNull
    /* renamed from: b */
    public JSONObject a(@NotNull ju juVar) {
        C8255OooO0o0.OooOOO0(juVar, d9.a.t);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry next : this.a.entrySet()) {
            String str = (String) next.getKey();
            JSONObject b2 = ((f2) next.getValue()).a(juVar);
            if (b2.length() > 0) {
                jSONObject.put(str, b2);
            }
        }
        return jSONObject;
    }

    private final void b(u uVar) {
        int i;
        int i2;
        int i3 = a.a[uVar.f().ordinal()];
        if (i3 == 2) {
            i = this.f5306b + 1;
        } else if ((i3 == 3 || i3 == 4 || i3 == 5) && (i2 = this.f5306b) > 0) {
            i = i2 - 1;
        } else {
            return;
        }
        this.f5306b = i;
    }

    public void a(@NotNull u uVar) {
        C8255OooO0o0.OooOOO0(uVar, "record");
        String c = uVar.c();
        Map<String, f2> map = this.a;
        f2 f2Var = map.get(c);
        if (f2Var == null) {
            f2Var = new f2();
            map.put(c, f2Var);
        }
        f2Var.a(uVar.a(new v()));
        b(uVar);
    }

    public final boolean b() {
        return !this.a.isEmpty();
    }
}
