package androidx.datastore.core;

import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class MultiProcessCoordinator$lockFile$2 extends Lambda implements Function0<File> {
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MultiProcessCoordinator$lockFile$2(SJowARcXwM sJowARcXwM) {
        super(0);
        this.this$0 = sJowARcXwM;
    }

    public final File invoke() {
        SJowARcXwM sJowARcXwM = this.this$0;
        File cWbN6pumKk = SJowARcXwM.cWbN6pumKk(sJowARcXwM, sJowARcXwM.LOCK_SUFFIX);
        SJowARcXwM.R7N8DF4OVS(this.this$0, cWbN6pumKk);
        return cWbN6pumKk;
    }
}
