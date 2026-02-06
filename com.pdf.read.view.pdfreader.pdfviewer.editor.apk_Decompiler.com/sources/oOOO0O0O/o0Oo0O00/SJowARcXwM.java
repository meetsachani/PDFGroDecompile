package oOOO0O0O.o0OO0o00;

import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdInterstitialEventListener;
import com.five_corp.ad.FiveAdVideoRewardEventListener;
import com.five_corp.ad.internal.q;
import oOOO0O0O.o0OO0Ooo.C3966OooO0Oo;
import oOOO0O0O.o0OO0Ooo.OooO00o;

public final class SJowARcXwM implements q {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;
    public final /* synthetic */ FiveAdInterface eyd3OXAZgV;

    public /* synthetic */ SJowARcXwM(Object obj, FiveAdInterface fiveAdInterface, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
        this.eyd3OXAZgV = fiveAdInterface;
    }

    private final void HISPj7KHQ7() {
    }

    public final void a() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return;
            default:
                ((FiveAdVideoRewardEventListener) this.Wja3o2vx62).onReward((C3966OooO0Oo) this.eyd3OXAZgV);
                return;
        }
    }

    public final void b() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((FiveAdInterstitialEventListener) this.Wja3o2vx62).onFullScreenOpen((OooO00o) this.eyd3OXAZgV);
                return;
            default:
                ((FiveAdVideoRewardEventListener) this.Wja3o2vx62).onFullScreenOpen((C3966OooO0Oo) this.eyd3OXAZgV);
                return;
        }
    }

    public final void c() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((FiveAdInterstitialEventListener) this.Wja3o2vx62).onFullScreenClose((OooO00o) this.eyd3OXAZgV);
                return;
            default:
                ((FiveAdVideoRewardEventListener) this.Wja3o2vx62).onFullScreenClose((C3966OooO0Oo) this.eyd3OXAZgV);
                return;
        }
    }
}
