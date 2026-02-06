package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.d9;
import com.ironsource.g;
import com.ironsource.h;
import com.ironsource.q9;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.ironsource.sdk.controller.k;
import com.ironsource.vp;
import com.ironsource.wp;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface p {

    public static final class a implements p {
        @NotNull
        private b a;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public a(@NotNull String str, @NotNull wp wpVar) {
            this(str, wpVar, new k.b(), new k.a());
            C8255OooO0o0.OooOOO0(str, "method");
            C8255OooO0o0.OooOOO0(wpVar, "openUrlConfigurations");
        }

        @NotNull
        public c a(@NotNull Context context, @NotNull vp vpVar) {
            C8255OooO0o0.OooOOO0(context, "context");
            C8255OooO0o0.OooOOO0(vpVar, "openUrl");
            try {
                return this.a.a(context, vpVar);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                String message = e.getMessage();
                String message2 = (message == null || message.length() == 0) ? "" : e.getMessage();
                C8255OooO0o0.OooOO0(message2);
                return new c.a(message2);
            }
        }

        public a(@NotNull String str, @NotNull wp wpVar, @NotNull h hVar, @NotNull g gVar) {
            b bVar;
            C8255OooO0o0.OooOOO0(str, "method");
            C8255OooO0o0.OooOOO0(wpVar, "openUrlConfigurations");
            C8255OooO0o0.OooOOO0(hVar, "activityIntentFactory");
            C8255OooO0o0.OooOOO0(gVar, "actionIntentFactory");
            int hashCode = str.hashCode();
            if (hashCode != -1455867212) {
                if (hashCode != 109770977) {
                    if (hashCode == 1224424441 && str.equals(d9.h.K)) {
                        bVar = new b.d(wpVar, hVar);
                        this.a = bVar;
                    }
                } else if (str.equals(d9.h.U)) {
                    bVar = new b.c(wpVar, hVar);
                    this.a = bVar;
                }
            } else if (str.equals(d9.h.J)) {
                bVar = new b.a(wpVar, gVar);
                this.a = bVar;
            }
            bVar = new b.C0146b(str);
            this.a = bVar;
        }
    }

    public interface b {

        public static final class a implements b {
            @NotNull
            private final wp a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final g f5178b;

            public a(@NotNull wp wpVar, @NotNull g gVar) {
                C8255OooO0o0.OooOOO0(wpVar, "configurations");
                C8255OooO0o0.OooOOO0(gVar, "intentFactory");
                this.a = wpVar;
                this.f5178b = gVar;
            }

            @NotNull
            public c a(@NotNull Context context, @NotNull vp vpVar) {
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(vpVar, "openUrl");
                if (TextUtils.isEmpty(vpVar.d())) {
                    return new c.a("url is empty");
                }
                Intent a2 = this.f5178b.a();
                a2.setData(Uri.parse(vpVar.d()));
                String c = vpVar.c();
                if (!(c == null || c.length() == 0)) {
                    a2 = a2.setPackage(vpVar.c());
                    C8255OooO0o0.OooOO0o(a2, "this.setPackage(openUrl.packageName)");
                }
                if (!(context instanceof Activity)) {
                    a2 = a2.addFlags(this.a.c());
                }
                C8255OooO0o0.OooOO0o(a2, "intentFactory\n          …ations.flags) else this }");
                context.startActivity(a2);
                return c.b.a;
            }
        }

        /* renamed from: com.ironsource.sdk.controller.p$b$b  reason: collision with other inner class name */
        public static final class C0146b implements b {
            @NotNull
            private final String a;

            public C0146b(@NotNull String str) {
                C8255OooO0o0.OooOOO0(str, "method");
                this.a = str;
            }

            @NotNull
            public c a(@NotNull Context context, @NotNull vp vpVar) {
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(vpVar, "openUrl");
                return new c.a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder("method "), this.a, " is unsupported"));
            }
        }

        public static final class c implements b {
            @NotNull
            private final wp a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final h f5179b;

            public c(@NotNull wp wpVar, @NotNull h hVar) {
                C8255OooO0o0.OooOOO0(wpVar, "configurations");
                C8255OooO0o0.OooOOO0(hVar, "intentFactory");
                this.a = wpVar;
                this.f5179b = hVar;
            }

            @NotNull
            public c a(@NotNull Context context, @NotNull vp vpVar) {
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(vpVar, "openUrl");
                context.startActivity(new OpenUrlActivity.e(this.f5179b).a(this.a.c()).a(vpVar.d()).b(true).c(true).a(context));
                return c.b.a;
            }
        }

        public static final class d implements b {
            @NotNull
            private final wp a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final h f5180b;

            public d(@NotNull wp wpVar, @NotNull h hVar) {
                C8255OooO0o0.OooOOO0(wpVar, "configurations");
                C8255OooO0o0.OooOOO0(hVar, "intentFactory");
                this.a = wpVar;
                this.f5180b = hVar;
            }

            @NotNull
            public c a(@NotNull Context context, @NotNull vp vpVar) {
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(vpVar, "openUrl");
                context.startActivity(new OpenUrlActivity.e(this.f5180b).a(this.a.c()).a(vpVar.d()).a(this.a.d()).b(true).a(context));
                return c.b.a;
            }
        }

        @NotNull
        c a(@NotNull Context context, @NotNull vp vpVar);
    }

    public static abstract class c {

        public static final class a extends c {
            @NotNull
            private final String a;

            public a() {
                this((String) null, 1, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ a a(a aVar, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = aVar.a;
                }
                return aVar.a(str);
            }

            @NotNull
            public final String b() {
                return this.a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && C8255OooO0o0.OooO0o(this.a, ((a) obj).a);
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            @NotNull
            public String toString() {
                return OooOOO0.OooO0OO(new StringBuilder("Error(errorMessage="), this.a, ')');
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(@NotNull String str) {
                super((C8263OyIbF7L6XB) null);
                C8255OooO0o0.OooOOO0(str, "errorMessage");
                this.a = str;
            }

            @NotNull
            public final a a(@NotNull String str) {
                C8255OooO0o0.OooOOO0(str, "errorMessage");
                return new a(str);
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ a(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? "" : str);
            }

            @NotNull
            public final String a() {
                return this.a;
            }
        }

        public static final class b extends c {
            @NotNull
            public static final b a = new b();

            private b() {
                super((C8263OyIbF7L6XB) null);
            }
        }

        private c() {
        }

        public /* synthetic */ c(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    @NotNull
    c a(@NotNull Context context, @NotNull vp vpVar);
}
