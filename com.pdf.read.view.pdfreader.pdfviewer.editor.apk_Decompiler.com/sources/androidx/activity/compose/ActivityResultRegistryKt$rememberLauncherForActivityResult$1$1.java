package androidx.activity.compose;

import androidx.activity.result.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo00O.C0603HISPj7KHQ7;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.o00oO0o.o00000O;

final class ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ HISPj7KHQ7 $activityResultRegistry;
    final /* synthetic */ C0613Wja3o2vx62 $contract;
    final /* synthetic */ o00000O $currentOnResult;
    final /* synthetic */ String $key;
    final /* synthetic */ C0603HISPj7KHQ7 $realLauncher;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1(C0603HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, String str, C0613Wja3o2vx62 wja3o2vx62, o00000O o00000o) {
        super(1);
        this.$activityResultRegistry = hISPj7KHQ72;
        this.$key = str;
        this.$contract = wja3o2vx62;
        this.$currentOnResult = o00000o;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(o00000O o00000o, Object obj) {
        ((Function1) o00000o.getValue()).invoke(obj);
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        this.$activityResultRegistry.OooO00o(this.$key, this.$contract, new HISPj7KHQ7(this.$currentOnResult));
        throw null;
    }
}
