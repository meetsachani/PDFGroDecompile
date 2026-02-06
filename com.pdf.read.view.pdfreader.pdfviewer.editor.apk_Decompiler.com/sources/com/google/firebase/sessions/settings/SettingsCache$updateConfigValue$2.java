package com.google.firebase.sessions.settings;

import androidx.datastore.preferences.core.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0oo.C1646Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2", f = "SettingsCache.kt", l = {}, m = "invokeSuspend")
public final class SettingsCache$updateConfigValue$2 extends SuspendLambda implements Function2<HISPj7KHQ7, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C1646Wja3o2vx62 $key;
    final /* synthetic */ T $value;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SettingsCache this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SettingsCache$updateConfigValue$2(T t, C1646Wja3o2vx62 wja3o2vx62, SettingsCache settingsCache, C9872eyd3OXAZgV<? super SettingsCache$updateConfigValue$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$value = t;
        this.$key = wja3o2vx62;
        this.this$0 = settingsCache;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SettingsCache$updateConfigValue$2 settingsCache$updateConfigValue$2 = new SettingsCache$updateConfigValue$2(this.$value, this.$key, this.this$0, eyd3oxazgv);
        settingsCache$updateConfigValue$2.L$0 = obj;
        return settingsCache$updateConfigValue$2;
    }

    @Nullable
    public final Object invoke(@NotNull HISPj7KHQ7 hISPj7KHQ7, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SettingsCache$updateConfigValue$2) create(hISPj7KHQ7, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.L$0;
            T t = this.$value;
            if (t != null) {
                C1646Wja3o2vx62 wja3o2vx62 = this.$key;
                hISPj7KHQ7.getClass();
                C8255OooO0o0.OooOOO0(wja3o2vx62, "key");
                hISPj7KHQ7.cWbN6pumKk(wja3o2vx62, t);
            } else {
                hISPj7KHQ7.R7N8DF4OVS(this.$key);
            }
            this.this$0.updateSessionConfigs(hISPj7KHQ7);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
