package com.ironsource;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.d9;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class zh {
    @Nullable
    private final String a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f5383b;
    @Nullable
    private final String c;
    @Nullable
    private final String d;
    @Nullable
    private final Drawable e;
    @Nullable
    private final WebView f;
    @NotNull
    private final View g;

    public static final class a {
        @NotNull
        private final qi a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final z2 f5384b;

        public a(@NotNull qi qiVar, @NotNull z2 z2Var) {
            C8255OooO0o0.OooOOO0(qiVar, "imageLoader");
            C8255OooO0o0.OooOOO0(z2Var, "adViewManagement");
            this.a = qiVar;
            this.f5384b = z2Var;
        }

        private final Result<Drawable> b(String str) {
            if (str == null) {
                return null;
            }
            return Result.m4390boximpl(this.a.a(str));
        }

        @NotNull
        public final b a(@NotNull Context context, @NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(context, "activityContext");
            C8255OooO0o0.OooOOO0(jSONObject, "json");
            JSONObject optJSONObject = jSONObject.optJSONObject("title");
            String str = null;
            String a2 = optJSONObject != null ? ai.b(optJSONObject, "text") : null;
            JSONObject optJSONObject2 = jSONObject.optJSONObject(d9.h.F0);
            String a3 = optJSONObject2 != null ? ai.b(optJSONObject2, "text") : null;
            JSONObject optJSONObject3 = jSONObject.optJSONObject("body");
            String a4 = optJSONObject3 != null ? ai.b(optJSONObject3, "text") : null;
            JSONObject optJSONObject4 = jSONObject.optJSONObject("cta");
            String a5 = optJSONObject4 != null ? ai.b(optJSONObject4, "text") : null;
            JSONObject optJSONObject5 = jSONObject.optJSONObject("icon");
            String a6 = optJSONObject5 != null ? ai.b(optJSONObject5, "url") : null;
            JSONObject optJSONObject6 = jSONObject.optJSONObject("media");
            String a7 = optJSONObject6 != null ? ai.b(optJSONObject6, "adViewId") : null;
            JSONObject optJSONObject7 = jSONObject.optJSONObject(d9.h.J0);
            if (optJSONObject7 != null) {
                str = ai.b(optJSONObject7, "url");
            }
            return new b(new b.a(a2, a3, a4, a5, b(a6), a(a7), wq.a.a(context, str, this.a)));
        }

        private final Result<WebView> a(String str) {
            WebView webView = null;
            if (str == null) {
                return null;
            }
            di a2 = this.f5384b.a(str);
            if (a2 != null) {
                webView = a2.getPresentingView();
            }
            return Result.m4390boximpl(webView == null ? Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new Exception(OooOOO0.eyd3OXAZgV('\'', "missing adview for id: '", str)))) : Result.m4391constructorimpl(webView));
        }
    }

    public static final class b {
        @NotNull
        private final a a;

        public static final class a {
            @Nullable
            private final String a;
            @Nullable

            /* renamed from: b  reason: collision with root package name */
            private final String f5385b;
            @Nullable
            private final String c;
            @Nullable
            private final String d;
            @Nullable
            private final Result<Drawable> e;
            @Nullable
            private final Result<WebView> f;
            @NotNull
            private final View g;

            public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Result<? extends Drawable> result, @Nullable Result<? extends WebView> result2, @NotNull View view) {
                C8255OooO0o0.OooOOO0(view, d9.h.J0);
                this.a = str;
                this.f5385b = str2;
                this.c = str3;
                this.d = str4;
                this.e = result;
                this.f = result2;
                this.g = view;
            }

            public static /* synthetic */ a a(a aVar, String str, String str2, String str3, String str4, Result<Drawable> result, Result<WebView> result2, View view, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = aVar.a;
                }
                if ((i & 2) != 0) {
                    str2 = aVar.f5385b;
                }
                String str5 = str2;
                if ((i & 4) != 0) {
                    str3 = aVar.c;
                }
                String str6 = str3;
                if ((i & 8) != 0) {
                    str4 = aVar.d;
                }
                String str7 = str4;
                if ((i & 16) != 0) {
                    result = aVar.e;
                }
                Result<Drawable> result3 = result;
                if ((i & 32) != 0) {
                    result2 = aVar.f;
                }
                Result<WebView> result4 = result2;
                if ((i & 64) != 0) {
                    view = aVar.g;
                }
                return aVar.a(str, str5, str6, str7, result3, result4, view);
            }

            @Nullable
            public final String b() {
                return this.f5385b;
            }

            @Nullable
            public final String c() {
                return this.c;
            }

            @Nullable
            public final String d() {
                return this.d;
            }

            @Nullable
            public final Result<Drawable> e() {
                return this.e;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return C8255OooO0o0.OooO0o(this.a, aVar.a) && C8255OooO0o0.OooO0o(this.f5385b, aVar.f5385b) && C8255OooO0o0.OooO0o(this.c, aVar.c) && C8255OooO0o0.OooO0o(this.d, aVar.d) && C8255OooO0o0.OooO0o(this.e, aVar.e) && C8255OooO0o0.OooO0o(this.f, aVar.f) && C8255OooO0o0.OooO0o(this.g, aVar.g);
            }

            @Nullable
            public final Result<WebView> f() {
                return this.f;
            }

            @NotNull
            public final View g() {
                return this.g;
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: android.webkit.WebView} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: android.webkit.WebView} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: android.webkit.WebView} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: android.webkit.WebView} */
            /* JADX WARNING: Multi-variable type inference failed */
            @org.jetbrains.annotations.NotNull
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final com.ironsource.zh h() {
                /*
                    r10 = this;
                    com.ironsource.zh r8 = new com.ironsource.zh
                    java.lang.String r1 = r10.a
                    java.lang.String r2 = r10.f5385b
                    java.lang.String r3 = r10.c
                    java.lang.String r4 = r10.d
                    kotlin.Result<android.graphics.drawable.Drawable> r0 = r10.e
                    r5 = 0
                    if (r0 == 0) goto L_0x001e
                    java.lang.Object r0 = r0.m4400unboximpl()
                    boolean r6 = kotlin.Result.m4397isFailureimpl(r0)
                    if (r6 == 0) goto L_0x001a
                    r0 = r5
                L_0x001a:
                    android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
                    r6 = r0
                    goto L_0x001f
                L_0x001e:
                    r6 = r5
                L_0x001f:
                    kotlin.Result<android.webkit.WebView> r0 = r10.f
                    if (r0 == 0) goto L_0x0031
                    java.lang.Object r0 = r0.m4400unboximpl()
                    boolean r7 = kotlin.Result.m4397isFailureimpl(r0)
                    if (r7 == 0) goto L_0x002e
                    goto L_0x002f
                L_0x002e:
                    r5 = r0
                L_0x002f:
                    android.webkit.WebView r5 = (android.webkit.WebView) r5
                L_0x0031:
                    r7 = r5
                    android.view.View r9 = r10.g
                    r0 = r8
                    r5 = r6
                    r6 = r7
                    r7 = r9
                    r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.zh.b.a.h():com.ironsource.zh");
            }

            public int hashCode() {
                String str = this.a;
                int i = 0;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f5385b;
                int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.c;
                int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.d;
                int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Result<Drawable> result = this.e;
                int r0 = (hashCode4 + (result == null ? 0 : Result.m4396hashCodeimpl(result.m4400unboximpl()))) * 31;
                Result<WebView> result2 = this.f;
                if (result2 != null) {
                    i = Result.m4396hashCodeimpl(result2.m4400unboximpl());
                }
                return this.g.hashCode() + ((r0 + i) * 31);
            }

            @Nullable
            public final String i() {
                return this.f5385b;
            }

            @Nullable
            public final String j() {
                return this.c;
            }

            @Nullable
            public final String k() {
                return this.d;
            }

            @Nullable
            public final Result<Drawable> l() {
                return this.e;
            }

            @Nullable
            public final Result<WebView> m() {
                return this.f;
            }

            @NotNull
            public final View n() {
                return this.g;
            }

            @Nullable
            public final String o() {
                return this.a;
            }

            @NotNull
            public String toString() {
                return "Data(title=" + this.a + ", advertiser=" + this.f5385b + ", body=" + this.c + ", cta=" + this.d + ", icon=" + this.e + ", media=" + this.f + ", privacyIcon=" + this.g + ')';
            }

            @NotNull
            public final a a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Result<? extends Drawable> result, @Nullable Result<? extends WebView> result2, @NotNull View view) {
                View view2 = view;
                C8255OooO0o0.OooOOO0(view2, d9.h.J0);
                return new a(str, str2, str3, str4, result, result2, view2);
            }

            @Nullable
            public final String a() {
                return this.a;
            }
        }

        public b(@NotNull a aVar) {
            C8255OooO0o0.OooOOO0(aVar, "data");
            this.a = aVar;
        }

        @NotNull
        public final a a() {
            return this.a;
        }

        @NotNull
        public final JSONObject b() {
            JSONObject jSONObject = new JSONObject();
            if (this.a.o() != null) {
                a(jSONObject, "title");
            }
            if (this.a.i() != null) {
                a(jSONObject, d9.h.F0);
            }
            if (this.a.j() != null) {
                a(jSONObject, "body");
            }
            if (this.a.k() != null) {
                a(jSONObject, "cta");
            }
            Result<Drawable> l = this.a.l();
            if (l != null) {
                a(jSONObject, "icon", l.m4400unboximpl());
            }
            Result<WebView> m = this.a.m();
            if (m != null) {
                a(jSONObject, "media", m.m4400unboximpl());
            }
            return jSONObject;
        }

        private static final void a(JSONObject jSONObject, String str) {
            jSONObject.put(str, new JSONObject().put("success", true));
        }

        private static final <T> void a(JSONObject jSONObject, String str, Object obj) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", Result.m4398isSuccessimpl(obj));
            Throwable r5 = Result.m4394exceptionOrNullimpl(obj);
            if (r5 != null) {
                String message = r5.getMessage();
                if (message == null) {
                    message = "unknown reason";
                }
                jSONObject2.put("reason", message);
            }
            Unit unit = Unit.INSTANCE;
            jSONObject.put(str, jSONObject2);
        }
    }

    public zh(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Drawable drawable, @Nullable WebView webView, @NotNull View view) {
        C8255OooO0o0.OooOOO0(view, d9.h.J0);
        this.a = str;
        this.f5383b = str2;
        this.c = str3;
        this.d = str4;
        this.e = drawable;
        this.f = webView;
        this.g = view;
    }

    public static /* synthetic */ zh a(zh zhVar, String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View view, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zhVar.a;
        }
        if ((i & 2) != 0) {
            str2 = zhVar.f5383b;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = zhVar.c;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = zhVar.d;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            drawable = zhVar.e;
        }
        Drawable drawable2 = drawable;
        if ((i & 32) != 0) {
            webView = zhVar.f;
        }
        WebView webView2 = webView;
        if ((i & 64) != 0) {
            view = zhVar.g;
        }
        return zhVar.a(str, str5, str6, str7, drawable2, webView2, view);
    }

    @Nullable
    public final String b() {
        return this.f5383b;
    }

    @Nullable
    public final String c() {
        return this.c;
    }

    @Nullable
    public final String d() {
        return this.d;
    }

    @Nullable
    public final Drawable e() {
        return this.e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zh)) {
            return false;
        }
        zh zhVar = (zh) obj;
        return C8255OooO0o0.OooO0o(this.a, zhVar.a) && C8255OooO0o0.OooO0o(this.f5383b, zhVar.f5383b) && C8255OooO0o0.OooO0o(this.c, zhVar.c) && C8255OooO0o0.OooO0o(this.d, zhVar.d) && C8255OooO0o0.OooO0o(this.e, zhVar.e) && C8255OooO0o0.OooO0o(this.f, zhVar.f) && C8255OooO0o0.OooO0o(this.g, zhVar.g);
    }

    @Nullable
    public final WebView f() {
        return this.f;
    }

    @NotNull
    public final View g() {
        return this.g;
    }

    @Nullable
    public final String h() {
        return this.f5383b;
    }

    public int hashCode() {
        String str = this.a;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f5383b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Drawable drawable = this.e;
        int hashCode5 = (hashCode4 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        WebView webView = this.f;
        if (webView != null) {
            i = webView.hashCode();
        }
        return this.g.hashCode() + ((hashCode5 + i) * 31);
    }

    @Nullable
    public final String i() {
        return this.c;
    }

    @Nullable
    public final String j() {
        return this.d;
    }

    @Nullable
    public final Drawable k() {
        return this.e;
    }

    @Nullable
    public final WebView l() {
        return this.f;
    }

    @NotNull
    public final View m() {
        return this.g;
    }

    @Nullable
    public final String n() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "ISNNativeAdData(title=" + this.a + ", advertiser=" + this.f5383b + ", body=" + this.c + ", cta=" + this.d + ", icon=" + this.e + ", mediaView=" + this.f + ", privacyIcon=" + this.g + ')';
    }

    @NotNull
    public final zh a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Drawable drawable, @Nullable WebView webView, @NotNull View view) {
        View view2 = view;
        C8255OooO0o0.OooOOO0(view2, d9.h.J0);
        return new zh(str, str2, str3, str4, drawable, webView, view2);
    }

    @Nullable
    public final String a() {
        return this.a;
    }
}
