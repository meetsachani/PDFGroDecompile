package androidx.navigation;

import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class NavDeepLink$fragPattern$2 extends Lambda implements Function0<Pattern> {
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavDeepLink$fragPattern$2(R7N8DF4OVS r7n8df4ovs) {
        super(0);
        this.this$0 = r7n8df4ovs;
    }

    public final Pattern invoke() {
        String Wja3o2vx62 = R7N8DF4OVS.Wja3o2vx62(this.this$0);
        if (Wja3o2vx62 != null) {
            return Pattern.compile(Wja3o2vx62, 2);
        }
        return null;
    }
}
