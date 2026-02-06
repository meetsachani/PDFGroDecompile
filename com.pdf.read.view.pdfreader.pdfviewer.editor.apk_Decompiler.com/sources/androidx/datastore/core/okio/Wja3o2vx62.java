package androidx.datastore.core.okio;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0OO.OooO0o;
import oOOO0O0O.o000o0OO.OooOOO;
import oOOO0O0O.o000o0o0.C1631Wja3o2vx62;
import oOOO0O0O.o000o0o0.C1632eyd3OXAZgV;
import oOOO0O0O.o000o0oo.C1645R7N8DF4OVS;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8786OooOOoo;
import oOOO0O0O.oO0oooOO.C8787OooOo;

public final class Wja3o2vx62 implements OooOOO {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final Set<String> activeFiles = new LinkedHashSet();
    /* access modifiers changed from: private */
    public static final C1632eyd3OXAZgV activeFilesLock = new Object();
    private final C8218SJowARcXwM canonicalPath$delegate = HISPj7KHQ7.Wja3o2vx62(new OkioStorage$canonicalPath$2(this));
    private final Function2<C8787OooOo, C8768OooO, OooO0o> coordinatorProducer;
    private final C8768OooO fileSystem;
    /* access modifiers changed from: private */
    public final Function0<C8787OooOo> producePath;
    private final C1631Wja3o2vx62 serializer;

    public Wja3o2vx62(C8786OooOOoo oooOOoo, Function0 function0) {
        C1645R7N8DF4OVS r7n8df4ovs = C1645R7N8DF4OVS.HISPj7KHQ7;
        OkioStorage$1 okioStorage$1 = OkioStorage$1.INSTANCE;
        C8255OooO0o0.OooOOO0(oooOOoo, "fileSystem");
        C8255OooO0o0.OooOOO0(okioStorage$1, "coordinatorProducer");
        this.fileSystem = oooOOoo;
        this.serializer = r7n8df4ovs;
        this.coordinatorProducer = okioStorage$1;
        this.producePath = function0;
    }

    public final C8787OooOo BsUTWEAMAI() {
        return (C8787OooOo) this.canonicalPath$delegate.getValue();
    }

    public final eyd3OXAZgV DxDJysLV5r() {
        String oooOo = BsUTWEAMAI().toString();
        synchronized (activeFilesLock) {
            Set<String> set = activeFiles;
            if (!set.contains(oooOo)) {
                set.add(oooOo);
            } else {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + oooOo + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
        }
        return new eyd3OXAZgV(this.fileSystem, BsUTWEAMAI(), this.serializer, this.coordinatorProducer.invoke(BsUTWEAMAI(), this.fileSystem), new OkioStorage$createConnection$2(this));
    }
}
