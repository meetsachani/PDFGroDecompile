package com.ironsource;

import com.ironsource.vd;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class yq {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f5365b = new a((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String c = "type";
    @NotNull
    public static final String d = "single";
    @NotNull
    public static final String e = "onShowSuccess";
    @NotNull
    public static final String f = "onLoadSuccess";
    @Nullable
    private final vd.c a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public yq(@NotNull JSONObject jSONObject) {
        vd.c cVar;
        C8255OooO0o0.OooOOO0(jSONObject, "features");
        String optString = jSONObject.optString("type");
        if (optString != null) {
            int hashCode = optString.hashCode();
            if (hashCode != -1900843810) {
                if (hashCode != -999907609) {
                    if (hashCode == -902265784 && optString.equals(d)) {
                        cVar = vd.c.SINGLE;
                        this.a = cVar;
                    }
                } else if (optString.equals(e)) {
                    cVar = vd.c.PROGRESSIVE_ON_SHOW_SUCCESS;
                    this.a = cVar;
                }
            } else if (optString.equals(f)) {
                cVar = vd.c.PROGRESSIVE_ON_LOAD_SUCCESS;
                this.a = cVar;
            }
        }
        cVar = null;
        this.a = cVar;
    }

    @Nullable
    public final vd.c a() {
        return this.a;
    }
}
