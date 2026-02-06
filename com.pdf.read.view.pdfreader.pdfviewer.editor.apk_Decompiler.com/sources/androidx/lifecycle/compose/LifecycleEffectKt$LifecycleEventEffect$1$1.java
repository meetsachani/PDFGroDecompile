package androidx.lifecycle.compose;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.o00oO0o.o00000O;

public final class LifecycleEffectKt$LifecycleEventEffect$1$1 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ o00000O $currentOnEvent$delegate;
    final /* synthetic */ Lifecycle.Event $event;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LifecycleEffectKt$LifecycleEventEffect$1$1(LifecycleOwner lifecycleOwner, Lifecycle.Event event, o00000O o00000o) {
        super(1);
        this.$lifecycleOwner = lifecycleOwner;
        this.$event = event;
        this.$currentOnEvent$delegate = o00000o;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(Lifecycle.Event event, o00000O o00000o, LifecycleOwner lifecycleOwner, Lifecycle.Event event2) {
        if (event2 == event) {
            LifecycleEffectKt.LifecycleEventEffect$lambda$0(o00000o).invoke();
        }
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(this.$event, this.$currentOnEvent$delegate);
        this.$lifecycleOwner.getLifecycle().addObserver(hISPj7KHQ7);
        return new LifecycleEffectKt$LifecycleEventEffect$1$1$invoke$$inlined$onDispose$1(this.$lifecycleOwner, hISPj7KHQ7);
    }
}
