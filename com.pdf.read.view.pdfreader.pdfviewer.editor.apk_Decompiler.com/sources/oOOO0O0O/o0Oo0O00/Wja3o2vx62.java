package oOOO0O0O.o0OO0o00;

import com.five_corp.ad.FiveAdCustomLayoutEventListener;
import com.five_corp.ad.FiveAdErrorCode;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdInterstitialEventListener;
import com.five_corp.ad.FiveAdNativeEventListener;
import com.five_corp.ad.FiveAdVideoRewardEventListener;
import com.five_corp.ad.internal.f;
import oOOO0O0O.o0OO0Ooo.C3966OooO0Oo;
import oOOO0O0O.o0OO0Ooo.OooO00o;
import oOOO0O0O.o0OO0Ooo.OooO0OO;
import oOOO0O0O.o0OO0Ooo.OyIbF7L6XB;

public final class Wja3o2vx62 implements f {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;
    public final /* synthetic */ FiveAdInterface eyd3OXAZgV;

    public /* synthetic */ Wja3o2vx62(Object obj, FiveAdInterface fiveAdInterface, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
        this.eyd3OXAZgV = fiveAdInterface;
    }

    public final void a() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((FiveAdCustomLayoutEventListener) this.Wja3o2vx62).onPlay((OyIbF7L6XB) this.eyd3OXAZgV);
                return;
            case 1:
                ((FiveAdInterstitialEventListener) this.Wja3o2vx62).onPlay((OooO00o) this.eyd3OXAZgV);
                return;
            case 2:
                ((FiveAdVideoRewardEventListener) this.Wja3o2vx62).onPlay((C3966OooO0Oo) this.eyd3OXAZgV);
                return;
            default:
                ((FiveAdNativeEventListener) this.Wja3o2vx62).onPlay((OooO0OO) this.eyd3OXAZgV);
                return;
        }
    }

    public final void b() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((FiveAdCustomLayoutEventListener) this.Wja3o2vx62).onViewThrough((OyIbF7L6XB) this.eyd3OXAZgV);
                return;
            case 1:
                ((FiveAdInterstitialEventListener) this.Wja3o2vx62).onViewThrough((OooO00o) this.eyd3OXAZgV);
                return;
            case 2:
                ((FiveAdVideoRewardEventListener) this.Wja3o2vx62).onViewThrough((C3966OooO0Oo) this.eyd3OXAZgV);
                return;
            default:
                ((FiveAdNativeEventListener) this.Wja3o2vx62).onViewThrough((OooO0OO) this.eyd3OXAZgV);
                return;
        }
    }

    public final void c() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((FiveAdCustomLayoutEventListener) this.Wja3o2vx62).onPause((OyIbF7L6XB) this.eyd3OXAZgV);
                return;
            case 1:
                ((FiveAdInterstitialEventListener) this.Wja3o2vx62).onPause((OooO00o) this.eyd3OXAZgV);
                return;
            case 2:
                ((FiveAdVideoRewardEventListener) this.Wja3o2vx62).onPause((C3966OooO0Oo) this.eyd3OXAZgV);
                return;
            default:
                ((FiveAdNativeEventListener) this.Wja3o2vx62).onPause((OooO0OO) this.eyd3OXAZgV);
                return;
        }
    }

    public final void d() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((FiveAdCustomLayoutEventListener) this.Wja3o2vx62).onClick((OyIbF7L6XB) this.eyd3OXAZgV);
                return;
            case 1:
                ((FiveAdInterstitialEventListener) this.Wja3o2vx62).onClick((OooO00o) this.eyd3OXAZgV);
                return;
            case 2:
                ((FiveAdVideoRewardEventListener) this.Wja3o2vx62).onClick((C3966OooO0Oo) this.eyd3OXAZgV);
                return;
            default:
                ((FiveAdNativeEventListener) this.Wja3o2vx62).onClick((OooO0OO) this.eyd3OXAZgV);
                return;
        }
    }

    public final void e() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((FiveAdCustomLayoutEventListener) this.Wja3o2vx62).onImpression((OyIbF7L6XB) this.eyd3OXAZgV);
                return;
            case 1:
                ((FiveAdInterstitialEventListener) this.Wja3o2vx62).onImpression((OooO00o) this.eyd3OXAZgV);
                return;
            case 2:
                ((FiveAdVideoRewardEventListener) this.Wja3o2vx62).onImpression((C3966OooO0Oo) this.eyd3OXAZgV);
                return;
            default:
                ((FiveAdNativeEventListener) this.Wja3o2vx62).onImpression((OooO0OO) this.eyd3OXAZgV);
                return;
        }
    }

    public final void a(FiveAdErrorCode fiveAdErrorCode) {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((FiveAdCustomLayoutEventListener) this.Wja3o2vx62).onViewError((OyIbF7L6XB) this.eyd3OXAZgV, fiveAdErrorCode);
                return;
            case 1:
                ((FiveAdInterstitialEventListener) this.Wja3o2vx62).onViewError((OooO00o) this.eyd3OXAZgV, fiveAdErrorCode);
                return;
            case 2:
                ((FiveAdVideoRewardEventListener) this.Wja3o2vx62).onViewError((C3966OooO0Oo) this.eyd3OXAZgV, fiveAdErrorCode);
                return;
            default:
                ((FiveAdNativeEventListener) this.Wja3o2vx62).onViewError((OooO0OO) this.eyd3OXAZgV, fiveAdErrorCode);
                return;
        }
    }
}
