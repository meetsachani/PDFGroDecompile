package com.ironsource;

import android.os.Handler;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class dv {
    @NotNull
    private final c a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d f4714b;
    @NotNull
    private final b c;

    public static final class a {

        /* renamed from: com.ironsource.dv$a$a  reason: collision with other inner class name */
        public static final class C0126a extends Lambda implements Function0<mv> {
            final /* synthetic */ TestSuiteActivity a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Handler f4715b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0126a(TestSuiteActivity testSuiteActivity, Handler handler) {
                super(0);
                this.a = testSuiteActivity;
                this.f4715b = handler;
            }

            @NotNull
            /* renamed from: a */
            public final mv invoke() {
                return new mv(this.a, this.f4715b);
            }
        }

        public static final class b extends Lambda implements Function0<tv> {
            final /* synthetic */ TestSuiteActivity a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Handler f4716b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(TestSuiteActivity testSuiteActivity, Handler handler) {
                super(0);
                this.a = testSuiteActivity;
                this.f4716b = handler;
            }

            @NotNull
            /* renamed from: a */
            public final tv invoke() {
                return new tv(this.a, this.f4716b);
            }
        }

        private static final tv b(C8218SJowARcXwM sJowARcXwM) {
            return (tv) sJowARcXwM.getValue();
        }

        @NotNull
        public final dv a(@NotNull List<? extends IronSource.AD_UNIT> list, @NotNull TestSuiteActivity testSuiteActivity, @NotNull Handler handler) {
            C8255OooO0o0.OooOOO0(list, "maduEnabledAdUnits");
            C8255OooO0o0.OooOOO0(testSuiteActivity, "activity");
            C8255OooO0o0.OooOOO0(handler, "handler");
            C8218SJowARcXwM Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(new C0126a(testSuiteActivity, handler));
            C8218SJowARcXwM Wja3o2vx622 = HISPj7KHQ7.Wja3o2vx62(new b(testSuiteActivity, handler));
            return new dv(list.contains(IronSource.AD_UNIT.INTERSTITIAL) ? a(Wja3o2vx62) : b(Wja3o2vx622), list.contains(IronSource.AD_UNIT.REWARDED_VIDEO) ? a(Wja3o2vx62) : b(Wja3o2vx622), list.contains(IronSource.AD_UNIT.BANNER) ? a(Wja3o2vx62) : b(Wja3o2vx622), (C8263OyIbF7L6XB) null);
        }

        private static final mv a(C8218SJowARcXwM sJowARcXwM) {
            return (mv) sJowARcXwM.getValue();
        }
    }

    public interface b {
        void a(double d);

        void a(@NotNull jv jvVar, @NotNull String str, int i, int i2);

        void b();
    }

    public interface c {
        void a(@NotNull jv jvVar);

        void c();

        boolean e();
    }

    public interface d {
        boolean a();

        void b(@NotNull jv jvVar);

        void d();
    }

    private dv(c cVar, d dVar, b bVar) {
        this.a = cVar;
        this.f4714b = dVar;
        this.c = bVar;
    }

    @NotNull
    public final b a() {
        return this.c;
    }

    @NotNull
    public final c b() {
        return this.a;
    }

    @NotNull
    public final d c() {
        return this.f4714b;
    }

    public /* synthetic */ dv(c cVar, d dVar, b bVar, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(cVar, dVar, bVar);
    }
}
