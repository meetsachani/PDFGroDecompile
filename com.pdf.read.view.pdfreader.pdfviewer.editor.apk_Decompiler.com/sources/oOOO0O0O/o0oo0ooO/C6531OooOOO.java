package oOOO0O0O.o0oo0OOO;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.media.P1;

/* renamed from: oOOO0O0O.o0oo0OOO.OooOOO  reason: case insensitive filesystem */
public final /* synthetic */ class C6531OooOOO implements Runnable {
    public final /* synthetic */ P1 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ AdMetaInfo o0000OOO;

    public /* synthetic */ C6531OooOOO(P1 p1, AdMetaInfo adMetaInfo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = p1;
        this.o0000OOO = adMetaInfo;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                P1.a(this.o0000OO, this.o0000OOO);
                return;
            default:
                P1.b(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
