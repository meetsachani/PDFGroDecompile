package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.signals.SignalManager;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import oOOO0O0O.oO0OoooO.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class Oooo0 extends C7830OooOoo {
    final /* synthetic */ C7846OoooO0O this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Oooo0(C7846OoooO0O ooooO0O) {
        super(ooooO0O, false, 1, (C8263OyIbF7L6XB) null);
        this.this$0 = ooooO0O;
    }

    @NotNull
    public OooOO0O create() {
        Class<C7768HISPj7KHQ7> cls = C7768HISPj7KHQ7.class;
        return new OooOO0O((VungleApiClient) this.this$0.getOrBuild(VungleApiClient.class), ((R7N8DF4OVS) ((C7768HISPj7KHQ7) this.this$0.getOrBuild(cls))).getIoExecutor(), ((R7N8DF4OVS) ((C7768HISPj7KHQ7) this.this$0.getOrBuild(cls))).getJobExecutor(), (oOOO0O0O.oO0OO00O.OooOO0O) this.this$0.getOrBuild(oOOO0O0O.oO0OO00O.OooOO0O.class), (SignalManager) this.this$0.getOrBuild(SignalManager.class));
    }
}
