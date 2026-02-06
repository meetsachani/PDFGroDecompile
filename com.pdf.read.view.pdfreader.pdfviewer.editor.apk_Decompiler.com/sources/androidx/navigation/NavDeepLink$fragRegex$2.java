package androidx.navigation;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class NavDeepLink$fragRegex$2 extends Lambda implements Function0<String> {
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavDeepLink$fragRegex$2(R7N8DF4OVS r7n8df4ovs) {
        super(0);
        this.this$0 = r7n8df4ovs;
    }

    public final String invoke() {
        Pair HISPj7KHQ7 = R7N8DF4OVS.HISPj7KHQ7(this.this$0);
        if (HISPj7KHQ7 != null) {
            return (String) HISPj7KHQ7.getSecond();
        }
        return null;
    }
}
