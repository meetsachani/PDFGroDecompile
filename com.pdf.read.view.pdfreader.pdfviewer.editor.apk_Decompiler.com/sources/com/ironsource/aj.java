package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.qt;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public class aj {
    @NotNull
    public static final a a = new a((C8263OyIbF7L6XB) null);

    public static final class a {
        private a() {
        }

        private final JSONObject a(Context context) {
            try {
                return new JSONObject(IronSourceUtils.getLastResponse(context));
            } catch (JSONException unused) {
                return new JSONObject();
            }
        }

        public final boolean b(@NotNull Context context) {
            C8255OooO0o0.OooOOO0(context, "context");
            f8 d = d(context);
            return d.d().length() > 0 && d.e().length() > 0;
        }

        @Nullable
        public final qt c(@NotNull Context context) {
            C8255OooO0o0.OooOOO0(context, "context");
            f8 d = d(context);
            if (d.d().length() <= 0 || d.e().length() <= 0) {
                d = null;
            }
            if (d == null) {
                return null;
            }
            qt qtVar = new qt(context, d.d(), d.f(), d.e());
            qtVar.a(qt.a.CACHE);
            return qtVar;
        }

        @NotNull
        public final f8 d(@NotNull Context context) {
            C8255OooO0o0.OooOOO0(context, "context");
            JSONObject a = a(context);
            String optString = a.optString("appKey");
            String optString2 = a.optString("userId");
            String optString3 = a.optString(qt.n);
            C8255OooO0o0.OooOO0o(optString, "cachedAppKey");
            C8255OooO0o0.OooOO0o(optString2, "cachedUserId");
            C8255OooO0o0.OooOO0o(optString3, "cachedSettings");
            return new f8(optString, optString2, optString3);
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final boolean a(@NotNull Context context) {
        return a.b(context);
    }

    @Nullable
    public static final qt b(@NotNull Context context) {
        return a.c(context);
    }

    @NotNull
    public static final f8 c(@NotNull Context context) {
        return a.d(context);
    }
}
