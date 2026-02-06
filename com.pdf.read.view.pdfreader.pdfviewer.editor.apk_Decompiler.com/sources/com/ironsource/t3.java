package com.ironsource;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;
import oOOO0O0O.o0oo0OoO.C6597OooOOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class t3 implements m4 {

    public static final class a implements LifecycleEventObserver {
        @NotNull
        private final uk a;

        /* renamed from: com.ironsource.t3$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0150a {
            public static final /* synthetic */ int[] a;

            /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            static {
                /*
                    androidx.lifecycle.Lifecycle$Event[] r0 = androidx.lifecycle.Lifecycle.Event.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_START     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_RESUME     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_PAUSE     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_STOP     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.t3.a.C0150a.<clinit>():void");
            }
        }

        public a(@NotNull uk ukVar) {
            C8255OooO0o0.OooOOO0(ukVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.a = ukVar;
        }

        /* access modifiers changed from: private */
        public static final void a(Lifecycle.Event event, a aVar) {
            C8255OooO0o0.OooOOO0(event, "$event");
            C8255OooO0o0.OooOOO0(aVar, "this$0");
            int i = C0150a.a[event.ordinal()];
            if (i == 1) {
                aVar.a.c();
            } else if (i == 2) {
                aVar.a.a();
            } else if (i == 3) {
                aVar.a.d();
            } else if (i == 4) {
                aVar.a.b();
            }
        }

        public boolean equals(@Nullable Object obj) {
            uk ukVar = this.a;
            uk ukVar2 = null;
            a aVar = obj instanceof a ? (a) obj : null;
            if (aVar != null) {
                ukVar2 = aVar.a;
            }
            return C8255OooO0o0.OooO0o(ukVar, ukVar2);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public void onStateChanged(@NotNull LifecycleOwner lifecycleOwner, @NotNull Lifecycle.Event event) {
            C8255OooO0o0.OooOOO0(lifecycleOwner, "source");
            C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
            IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, new Wja3o2vx62(0, event, this), 0, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void c(uk ukVar) {
        C8255OooO0o0.OooOOO0(ukVar, "$observer");
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(new a(ukVar));
    }

    /* access modifiers changed from: private */
    public static final void d(uk ukVar) {
        C8255OooO0o0.OooOOO0(ukVar, "$observer");
        ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(new a(ukVar));
    }

    public void a(@NotNull uk ukVar) {
        C8255OooO0o0.OooOOO0(ukVar, "observer");
        IronLog.INTERNAL.verbose("Adding lifecycle event observer");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new C6597OooOOoo(ukVar, 0), 0, 2, (Object) null);
    }

    public void b(@NotNull uk ukVar) {
        C8255OooO0o0.OooOOO0(ukVar, "observer");
        IronLog.INTERNAL.verbose("Removing lifecycle event observer");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new C6597OooOOoo(ukVar, 1), 0, 2, (Object) null);
    }
}
