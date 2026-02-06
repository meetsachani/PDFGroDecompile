package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class NavGraphNavigator$navigate$missingRequiredArgs$1 extends Lambda implements Function1<String, Boolean> {
    final /* synthetic */ Ref$ObjectRef<Bundle> $args;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavGraphNavigator$navigate$missingRequiredArgs$1(Ref$ObjectRef<Bundle> ref$ObjectRef) {
        super(1);
        this.$args = ref$ObjectRef;
    }

    public final Boolean invoke(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        T t = this.$args.element;
        boolean z = true;
        if (t != null && ((Bundle) t).containsKey(str)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
