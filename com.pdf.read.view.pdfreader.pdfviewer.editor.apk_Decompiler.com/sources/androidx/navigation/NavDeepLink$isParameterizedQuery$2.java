package androidx.navigation;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class NavDeepLink$isParameterizedQuery$2 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavDeepLink$isParameterizedQuery$2(R7N8DF4OVS r7n8df4ovs) {
        super(0);
        this.this$0 = r7n8df4ovs;
    }

    public final Boolean invoke() {
        return Boolean.valueOf((this.this$0.OooO0oo() == null || Uri.parse(this.this$0.OooO0oo()).getQuery() == null) ? false : true);
    }
}
