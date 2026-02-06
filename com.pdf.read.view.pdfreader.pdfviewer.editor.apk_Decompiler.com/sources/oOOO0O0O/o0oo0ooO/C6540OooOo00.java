package oOOO0O0O.o0oo0OOO;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.media.S5;

/* renamed from: oOOO0O0O.o0oo0OOO.OooOo00  reason: case insensitive filesystem */
public final /* synthetic */ class C6540OooOo00 implements Runnable {
    public final /* synthetic */ S5 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ AdMetaInfo o0000OOO;

    public /* synthetic */ C6540OooOo00(S5 s5, AdMetaInfo adMetaInfo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = s5;
        this.o0000OOO = adMetaInfo;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                S5.b(this.o0000OO, this.o0000OOO);
                return;
            default:
                S5.a(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
