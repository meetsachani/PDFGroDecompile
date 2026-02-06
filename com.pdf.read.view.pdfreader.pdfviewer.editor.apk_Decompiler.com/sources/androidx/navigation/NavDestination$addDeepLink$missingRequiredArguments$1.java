package androidx.navigation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class NavDestination$addDeepLink$missingRequiredArguments$1 extends Lambda implements Function1<String, Boolean> {
    final /* synthetic */ R7N8DF4OVS $navDeepLink;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavDestination$addDeepLink$missingRequiredArguments$1(R7N8DF4OVS r7n8df4ovs) {
        super(1);
        this.$navDeepLink = r7n8df4ovs;
    }

    public final Boolean invoke(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        return Boolean.valueOf(!this.$navDeepLink.OooO00o().contains(str));
    }
}
