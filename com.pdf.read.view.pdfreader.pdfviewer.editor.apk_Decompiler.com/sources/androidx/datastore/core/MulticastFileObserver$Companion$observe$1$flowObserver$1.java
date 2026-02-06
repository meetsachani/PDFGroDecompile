package androidx.datastore.core;

import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;

public final class MulticastFileObserver$Companion$observe$1$flowObserver$1 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ C8524OooO0o0 $$this$channelFlow;
    final /* synthetic */ File $file;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MulticastFileObserver$Companion$observe$1$flowObserver$1(File file, C8524OooO0o0 oooO0o0) {
        super(1);
        this.$file = file;
        this.$$this$channelFlow = oooO0o0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        if (C8255OooO0o0.OooO0o(str, this.$file.getName())) {
            Wja3o2vx62.cWbN6pumKk(this.$$this$channelFlow, Unit.INSTANCE);
        }
    }
}
