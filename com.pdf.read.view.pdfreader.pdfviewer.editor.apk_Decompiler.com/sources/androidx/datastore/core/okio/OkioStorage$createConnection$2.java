package androidx.datastore.core.okio;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000o0o0.C1632eyd3OXAZgV;

final class OkioStorage$createConnection$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OkioStorage$createConnection$2(Wja3o2vx62 wja3o2vx62) {
        super(0);
        this.this$0 = wja3o2vx62;
    }

    public final void invoke() {
        int i = Wja3o2vx62.HISPj7KHQ7;
        C1632eyd3OXAZgV Wja3o2vx62 = Wja3o2vx62.activeFilesLock;
        Wja3o2vx62 wja3o2vx62 = this.this$0;
        synchronized (Wja3o2vx62) {
            Wja3o2vx62.activeFiles.remove(wja3o2vx62.BsUTWEAMAI().toString());
            Unit unit = Unit.INSTANCE;
        }
    }
}
