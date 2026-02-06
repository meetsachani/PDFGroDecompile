package androidx.navigation;

import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class NavDeepLink$mimeTypePattern$2 extends Lambda implements Function0<Pattern> {
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavDeepLink$mimeTypePattern$2(R7N8DF4OVS r7n8df4ovs) {
        super(0);
        this.this$0 = r7n8df4ovs;
    }

    public final Pattern invoke() {
        String eyd3OXAZgV = this.this$0.mimeTypeRegex;
        if (eyd3OXAZgV != null) {
            return Pattern.compile(eyd3OXAZgV);
        }
        return null;
    }
}
