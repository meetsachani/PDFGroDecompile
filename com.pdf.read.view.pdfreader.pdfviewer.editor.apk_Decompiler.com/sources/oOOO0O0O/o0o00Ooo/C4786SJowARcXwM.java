package oOOO0O0O.o0o00OOO;

import com.google.firebase.inappmessaging.internal.ImpressionStorageClient;
import oOOO0O0O.o0o00oOO.C5572R7N8DF4OVS;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;

/* renamed from: oOOO0O0O.o0o00OOO.SJowARcXwM  reason: case insensitive filesystem */
public final /* synthetic */ class C4786SJowARcXwM implements C7869cWbN6pumKk {
    public final /* synthetic */ ImpressionStorageClient o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4786SJowARcXwM(ImpressionStorageClient impressionStorageClient, int i) {
        this.o0000OO0 = i;
        this.o0000OO = impressionStorageClient;
    }

    public final void accept(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$storeImpression$0((C5572R7N8DF4OVS) obj);
                return;
            default:
                this.o0000OO.lambda$getAllImpressions$2((Throwable) obj);
                return;
        }
    }
}
