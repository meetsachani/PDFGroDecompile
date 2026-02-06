package oOOO0O0O.o0oo0OOO;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.media.C6047v8;

/* renamed from: oOOO0O0O.o0oo0OOO.OoooOOO  reason: case insensitive filesystem */
public final /* synthetic */ class C6565OoooOOO implements Runnable {
    public final /* synthetic */ C6047v8 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ AdMetaInfo o0000OOO;

    public /* synthetic */ C6565OoooOOO(C6047v8 v8Var, AdMetaInfo adMetaInfo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = v8Var;
        this.o0000OOO = adMetaInfo;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C6047v8.b(this.o0000OO, this.o0000OOO);
                return;
            default:
                C6047v8.a(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
