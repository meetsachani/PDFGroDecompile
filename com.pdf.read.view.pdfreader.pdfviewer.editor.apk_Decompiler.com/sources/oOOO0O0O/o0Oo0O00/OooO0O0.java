package oOOO0O0O.o0OO0o00;

import com.five_corp.ad.FiveAdViewEventListener;
import com.five_corp.ad.internal.ad.beacon.e;
import com.five_corp.ad.internal.f;
import com.five_corp.ad.internal.l;
import com.five_corp.ad.internal.q;
import java.util.Map;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o0O.C3986HISPj7KHQ7;

public final /* synthetic */ class OooO0O0 implements Runnable {
    public final /* synthetic */ C3981OooO0Oo o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ long o0000OOO;
    public final /* synthetic */ double o0000OOo;

    public /* synthetic */ OooO0O0(C3981OooO0Oo oooO0Oo, long j, double d, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO0Oo;
        this.o0000OOO = j;
        this.o0000OOo = d;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C3981OooO0Oo oooO0Oo = this.o0000OO;
                oooO0Oo.Wja3o2vx62(6, this.o0000OOO, this.o0000OOo, (C3986HISPj7KHQ7) null, (Map) null);
                oooO0Oo.eyd3OXAZgV(e.CLOSE);
                C3982OooO0o0 oooO0o0 = oooO0Oo.Wja3o2vx62;
                FiveAdViewEventListener fiveAdViewEventListener = (FiveAdViewEventListener) oooO0o0.eyd3OXAZgV.get();
                if (fiveAdViewEventListener != null) {
                    fiveAdViewEventListener.onFiveAdClose(oooO0o0.HISPj7KHQ7);
                }
                l lVar = (l) oooO0o0.R7N8DF4OVS.get();
                if (lVar != null) {
                    lVar.a();
                    return;
                }
                return;
            case 1:
                C3981OooO0Oo oooO0Oo2 = this.o0000OO;
                oooO0Oo2.Wja3o2vx62(17, this.o0000OOO, this.o0000OOo, (C3986HISPj7KHQ7) null, (Map) null);
                if (!oooO0Oo2.OooO0Oo) {
                    C3982OooO0o0 oooO0o02 = oooO0Oo2.Wja3o2vx62;
                    FiveAdViewEventListener fiveAdViewEventListener2 = (FiveAdViewEventListener) oooO0o02.eyd3OXAZgV.get();
                    if (fiveAdViewEventListener2 != null) {
                        fiveAdViewEventListener2.onFiveAdStall(oooO0o02.HISPj7KHQ7);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                C3981OooO0Oo oooO0Oo3 = this.o0000OO;
                if (!oooO0Oo3.OooO00o) {
                    oooO0Oo3.OooO00o = true;
                    oooO0Oo3.Wja3o2vx62(2, this.o0000OOO, this.o0000OOo, (C3986HISPj7KHQ7) null, (Map) null);
                    oooO0Oo3.eyd3OXAZgV(e.VT_100);
                }
                if (!oooO0Oo3.OooO0Oo) {
                    C3982OooO0o0 oooO0o03 = oooO0Oo3.Wja3o2vx62;
                    FiveAdViewEventListener fiveAdViewEventListener3 = (FiveAdViewEventListener) oooO0o03.eyd3OXAZgV.get();
                    if (fiveAdViewEventListener3 != null) {
                        fiveAdViewEventListener3.onFiveAdViewThrough(oooO0o03.HISPj7KHQ7);
                    }
                    f fVar = (f) oooO0o03.DxDJysLV5r.get();
                    if (fVar != null) {
                        fVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                C3981OooO0Oo oooO0Oo4 = this.o0000OO;
                int HISPj7KHQ7 = C3968OooO0oO.HISPj7KHQ7(oooO0Oo4.OyIbF7L6XB);
                C3982OooO0o0 oooO0o04 = oooO0Oo4.Wja3o2vx62;
                if (HISPj7KHQ7 != 0) {
                    if (HISPj7KHQ7 == 1) {
                        oooO0Oo4.Wja3o2vx62(8, this.o0000OOO, this.o0000OOo, (C3986HISPj7KHQ7) null, (Map) null);
                        oooO0Oo4.eyd3OXAZgV(e.RESUME);
                        if (!oooO0Oo4.OooO0Oo) {
                            FiveAdViewEventListener fiveAdViewEventListener4 = (FiveAdViewEventListener) oooO0o04.eyd3OXAZgV.get();
                            if (fiveAdViewEventListener4 != null) {
                                fiveAdViewEventListener4.onFiveAdResume(oooO0o04.HISPj7KHQ7);
                            }
                            f fVar2 = (f) oooO0o04.DxDJysLV5r.get();
                            if (fVar2 != null) {
                                fVar2.a();
                            }
                        }
                    }
                } else if (!oooO0Oo4.OooO0Oo) {
                    FiveAdViewEventListener fiveAdViewEventListener5 = (FiveAdViewEventListener) oooO0o04.eyd3OXAZgV.get();
                    if (fiveAdViewEventListener5 != null) {
                        fiveAdViewEventListener5.onFiveAdStart(oooO0o04.HISPj7KHQ7);
                    }
                    f fVar3 = (f) oooO0o04.DxDJysLV5r.get();
                    if (fVar3 != null) {
                        fVar3.a();
                    }
                }
                oooO0Oo4.OyIbF7L6XB = 2;
                return;
            case 4:
                C3981OooO0Oo oooO0Oo5 = this.o0000OO;
                oooO0Oo5.Wja3o2vx62(18, this.o0000OOO, this.o0000OOo, (C3986HISPj7KHQ7) null, (Map) null);
                if (!oooO0Oo5.OooO0Oo) {
                    C3982OooO0o0 oooO0o05 = oooO0Oo5.Wja3o2vx62;
                    FiveAdViewEventListener fiveAdViewEventListener6 = (FiveAdViewEventListener) oooO0o05.eyd3OXAZgV.get();
                    if (fiveAdViewEventListener6 != null) {
                        fiveAdViewEventListener6.onFiveAdRecover(oooO0o05.HISPj7KHQ7);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                C3981OooO0Oo oooO0Oo6 = this.o0000OO;
                oooO0Oo6.Wja3o2vx62(7, this.o0000OOO, this.o0000OOo, (C3986HISPj7KHQ7) null, (Map) null);
                oooO0Oo6.eyd3OXAZgV(e.PAUSE);
                if (!oooO0Oo6.OooO0Oo) {
                    C3982OooO0o0 oooO0o06 = oooO0Oo6.Wja3o2vx62;
                    FiveAdViewEventListener fiveAdViewEventListener7 = (FiveAdViewEventListener) oooO0o06.eyd3OXAZgV.get();
                    if (fiveAdViewEventListener7 != null) {
                        fiveAdViewEventListener7.onFiveAdPause(oooO0o06.HISPj7KHQ7);
                    }
                    f fVar4 = (f) oooO0o06.DxDJysLV5r.get();
                    if (fVar4 != null) {
                        fVar4.c();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                C3981OooO0Oo oooO0Oo7 = this.o0000OO;
                oooO0Oo7.Wja3o2vx62(6, this.o0000OOO, this.o0000OOo, (C3986HISPj7KHQ7) null, (Map) null);
                oooO0Oo7.eyd3OXAZgV(e.CLOSE);
                return;
            case 7:
                C3981OooO0Oo oooO0Oo8 = this.o0000OO;
                oooO0Oo8.Wja3o2vx62(9, this.o0000OOO, this.o0000OOo, (C3986HISPj7KHQ7) null, (Map) null);
                oooO0Oo8.eyd3OXAZgV(e.REWIND);
                if (!oooO0Oo8.OooO0Oo) {
                    C3982OooO0o0 oooO0o07 = oooO0Oo8.Wja3o2vx62;
                    FiveAdViewEventListener fiveAdViewEventListener8 = (FiveAdViewEventListener) oooO0o07.eyd3OXAZgV.get();
                    if (fiveAdViewEventListener8 != null) {
                        fiveAdViewEventListener8.onFiveAdReplay(oooO0o07.HISPj7KHQ7);
                    }
                    f fVar5 = (f) oooO0o07.DxDJysLV5r.get();
                    if (fVar5 != null) {
                        fVar5.a();
                    }
                }
                oooO0Oo8.OyIbF7L6XB = 3;
                return;
            case 8:
                C3981OooO0Oo oooO0Oo9 = this.o0000OO;
                if (!oooO0Oo9.OooO0Oo && !oooO0Oo9.OooO0OO) {
                    oooO0Oo9.OooO0OO = true;
                    oooO0Oo9.Wja3o2vx62(19, this.o0000OOO, this.o0000OOo, (C3986HISPj7KHQ7) null, (Map) null);
                    q qVar = (q) oooO0Oo9.Wja3o2vx62.BsUTWEAMAI.get();
                    if (qVar != null) {
                        qVar.a();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                C3981OooO0Oo oooO0Oo10 = this.o0000OO;
                oooO0Oo10.Wja3o2vx62(6, this.o0000OOO, this.o0000OOo, (C3986HISPj7KHQ7) null, (Map) null);
                oooO0Oo10.eyd3OXAZgV(e.CLOSE);
                C3982OooO0o0 oooO0o08 = oooO0Oo10.Wja3o2vx62;
                FiveAdViewEventListener fiveAdViewEventListener9 = (FiveAdViewEventListener) oooO0o08.eyd3OXAZgV.get();
                if (fiveAdViewEventListener9 != null) {
                    fiveAdViewEventListener9.onFiveAdClose(oooO0o08.HISPj7KHQ7);
                    return;
                }
                return;
            default:
                C3981OooO0Oo oooO0Oo11 = this.o0000OO;
                long j = this.o0000OOO;
                double d = this.o0000OOo;
                DxDJysLV5r dxDJysLV5r = oooO0Oo11.R7N8DF4OVS;
                oooO0Oo11.BsUTWEAMAI.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                synchronized (dxDJysLV5r) {
                    dxDJysLV5r.OyIbF7L6XB = currentTimeMillis;
                }
                oooO0Oo11.Wja3o2vx62(1, j, d, oooO0Oo11.R7N8DF4OVS.HISPj7KHQ7.OooOOO.Wja3o2vx62, (Map) null);
                oooO0Oo11.eyd3OXAZgV(e.IMPRESSION);
                if (!oooO0Oo11.OooO0Oo) {
                    C3982OooO0o0 oooO0o09 = oooO0Oo11.Wja3o2vx62;
                    FiveAdViewEventListener fiveAdViewEventListener10 = (FiveAdViewEventListener) oooO0o09.eyd3OXAZgV.get();
                    if (fiveAdViewEventListener10 != null) {
                        fiveAdViewEventListener10.onFiveAdImpression(oooO0o09.HISPj7KHQ7);
                    }
                    f fVar6 = (f) oooO0o09.DxDJysLV5r.get();
                    if (fVar6 != null) {
                        fVar6.e();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
