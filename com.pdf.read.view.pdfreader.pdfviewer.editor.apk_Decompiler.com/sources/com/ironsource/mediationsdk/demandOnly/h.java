package com.ironsource.mediationsdk.demandOnly;

import android.app.Activity;
import com.ironsource.j;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.q;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface h extends q {

    public static abstract class a implements h {
        @Nullable
        private final String a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f4943b;
        private final boolean c;

        public a(@Nullable String str, @Nullable String str2, boolean z) {
            this.a = str;
            this.f4943b = str2;
            this.c = z;
        }

        @Nullable
        public abstract IronSourceError a();

        @Nullable
        public String b() {
            return this.f4943b;
        }

        @Nullable
        public String c() {
            return this.a;
        }

        public boolean d() {
            return this.c;
        }
    }

    public static final class b extends a {
        @NotNull
        private final String d;
        @Nullable
        private final Activity e;
        @Nullable
        private final ISDemandOnlyBannerLayout f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull String str, @Nullable Activity activity, @Nullable String str2, @Nullable ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, @Nullable String str3, boolean z) {
            super(str2, str3, z);
            C8255OooO0o0.OooOOO0(str, "adFormat");
            this.d = str;
            this.e = activity;
            this.f = iSDemandOnlyBannerLayout;
        }

        @Nullable
        public IronSourceError a() {
            IronSourceError a = new q.a(this.d).a(this);
            if (a != null) {
                return a;
            }
            return null;
        }

        @Nullable
        public final Activity f() {
            return this.e;
        }

        @Nullable
        public final ISDemandOnlyBannerLayout g() {
            return this.f;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(String str, Activity activity, String str2, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str3, boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this(str, activity, str2, iSDemandOnlyBannerLayout, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? false : z);
        }
    }

    public static final class c {
        @NotNull
        private String a = "";
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private Activity f4944b;
        @Nullable
        private String c;
        private boolean d;
        @Nullable
        private String e;
        @Nullable
        private ISDemandOnlyBannerLayout f;

        @NotNull
        public final b a() {
            return new b(this.a, this.f4944b, this.c, this.f, this.e, this.d);
        }

        @NotNull
        public final c b(@Nullable String str) {
            this.c = str;
            return this;
        }

        @NotNull
        public final c a(@Nullable Activity activity) {
            this.f4944b = activity;
            return this;
        }

        @NotNull
        public final d b() {
            return new d(this.a, this.f4944b, this.c, this.e, this.d);
        }

        @NotNull
        public final c a(@Nullable Activity activity, @Nullable Activity activity2) {
            if (activity == null) {
                activity = activity2;
            }
            this.f4944b = activity;
            return this;
        }

        @NotNull
        public final c a(@NotNull IronSource.AD_UNIT ad_unit) {
            C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
            String ad_unit2 = ad_unit.toString();
            C8255OooO0o0.OooOO0o(ad_unit2, "adFormat.toString()");
            this.a = ad_unit2;
            return this;
        }

        @NotNull
        public final c a(@Nullable ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout) {
            this.f = iSDemandOnlyBannerLayout;
            return this;
        }

        @NotNull
        public final c a(@Nullable String str) {
            this.e = str;
            return this;
        }

        @NotNull
        public final c a(boolean z) {
            this.d = z;
            return this;
        }
    }

    public static final class d extends a implements j {
        @NotNull
        private final String d;
        @Nullable
        private final Activity e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(@NotNull String str, @Nullable Activity activity, @Nullable String str2, @Nullable String str3, boolean z) {
            super(str2, str3, z);
            C8255OooO0o0.OooOOO0(str, "adFormat");
            this.d = str;
            this.e = activity;
        }

        @Nullable
        public IronSourceError a() {
            IronSourceError a = new q.b(this.d).a(this);
            if (a != null) {
                return a;
            }
            return null;
        }

        @Nullable
        public Activity e() {
            return this.e;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ d(String str, Activity activity, String str2, String str3, boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this(str, activity, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z);
        }
    }

    @Nullable
    String b();

    @Nullable
    String c();

    boolean d();
}
