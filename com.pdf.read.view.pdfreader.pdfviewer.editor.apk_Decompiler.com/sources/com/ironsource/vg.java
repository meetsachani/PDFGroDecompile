package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface vg<T> {

    public static class a<ListenerType> implements vg<ListenerType> {
        @Nullable
        private ListenerType a;

        /* renamed from: com.ironsource.vg$a$a  reason: collision with other inner class name */
        public static final class C0151a extends ks {
            final /* synthetic */ Runnable a;

            public C0151a(Runnable runnable) {
                this.a = runnable;
            }

            public void a() {
                this.a.run();
            }
        }

        @Nullable
        public final ListenerType a() {
            return this.a;
        }

        public final void b(@Nullable ListenerType listenertype) {
            this.a = listenertype;
        }

        public static /* synthetic */ void a(a aVar, Runnable runnable, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = true;
                }
                aVar.a(runnable, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeOnUIThreadIfConditionMet");
        }

        public void a(ListenerType listenertype) {
            this.a = listenertype;
        }

        public final void a(@NotNull Runnable runnable, boolean z) {
            C8255OooO0o0.OooOOO0(runnable, "runnable");
            if (z) {
                IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new C0151a(runnable), 0, 2, (Object) null);
            }
        }

        public final void a(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "instanceId");
            C8255OooO0o0.OooOOO0(str2, "message");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info(str2 + " instanceId=" + str);
        }
    }

    void a(T t);
}
