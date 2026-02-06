package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.internal.downloader.AssetDownloader;
import oOOO0O0O.oO00o.C7406OooO0o0;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public final class Oooo000 extends C7830OooOoo {
    final /* synthetic */ C7846OoooO0O this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Oooo000(C7846OoooO0O ooooO0O) {
        super(ooooO0O, false);
        this.this$0 = ooooO0O;
    }

    @NotNull
    public C7406OooO0o0 create() {
        return new AssetDownloader(((R7N8DF4OVS) ((C7768HISPj7KHQ7) this.this$0.getOrBuild(C7768HISPj7KHQ7.class))).getDownloaderExecutor(), (OooOO0O) this.this$0.getOrBuild(OooOO0O.class));
    }
}
