package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class NavDestination$hasRequiredArguments$missingRequiredArguments$1 extends Lambda implements Function1<String, Boolean> {
    final /* synthetic */ Bundle $matchingArgs;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavDestination$hasRequiredArguments$missingRequiredArguments$1(Bundle bundle) {
        super(1);
        this.$matchingArgs = bundle;
    }

    public final Boolean invoke(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        return Boolean.valueOf(!this.$matchingArgs.containsKey(str));
    }
}
