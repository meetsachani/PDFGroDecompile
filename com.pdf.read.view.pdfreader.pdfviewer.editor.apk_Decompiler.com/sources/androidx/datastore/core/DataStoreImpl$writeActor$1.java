package androidx.datastore.core;

import androidx.datastore.core.okio.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000o0OO.C1612OooO0Oo;

final class DataStoreImpl$writeActor$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeActor$1(R7N8DF4OVS r7n8df4ovs) {
        super(1);
        this.this$0 = r7n8df4ovs;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        if (th != null) {
            this.this$0.inMemoryCache.eyd3OXAZgV(new C1612OooO0Oo(th));
        }
        if (this.this$0.storageConnectionDelegate.isInitialized()) {
            ((eyd3OXAZgV) this.this$0.OooO0o0()).close();
        }
    }
}
