package io.ktor.client.plugins;

import com.ironsource.ne;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0O00o0.C7679OooO0Oo;
import oOOO0O0O.oO0O00o0.C7680OooO0o0;
import oOOO0O0O.oO0O00o0.C7686OooOOo0;
import oOOO0O0O.oO0O00o0.C7687OooOOoo;
import oOOO0O0O.oO0O00o0.C7688OooOo0;
import oOOO0O0O.oO0O00o0.C7691OooOoO;
import oOOO0O0O.oO0O00o0.C7693OooOoOO;
import oOOO0O0O.oO0O00o0.OooO0OO;
import oOOO0O0O.oO0O00o0.OooO0o;
import oOOO0O0O.oO0O00o0.OooOO0O;
import oOOO0O0O.oO0O00o0.OyIbF7L6XB;
import oOOO0O0O.oO0O0O0.DxDJysLV5r;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0O0oOo.BsUTWEAMAI;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9968BsUTWEAMAI;
import oOOO0O0O.ooOOOoo0.C9971Wja3o2vx62;

public final class HISPj7KHQ7 implements OooO0OO {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final void HISPj7KHQ7(Object obj, io.ktor.client.HISPj7KHQ7 hISPj7KHQ7) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0((oOOO0O0O.oO0O00o0.HISPj7KHQ7) obj, ne.K);
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
                BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI("ObservableContent");
                hISPj7KHQ7.OooOOOo().R7N8DF4OVS(DxDJysLV5r.Render, bsUTWEAMAI);
                hISPj7KHQ7.OooOOOo().SJowARcXwM(bsUTWEAMAI, new BodyProgress$handle$1((C9872eyd3OXAZgV<? super BodyProgress$handle$1>) null));
                hISPj7KHQ7.OooOOO().SJowARcXwM(C9971Wja3o2vx62.After, new BodyProgress$handle$2((C9872eyd3OXAZgV<? super BodyProgress$handle$2>) null));
                return;
            case 1:
                oOOO0O0O.oO0O00o0.DxDJysLV5r dxDJysLV5r = (oOOO0O0O.oO0O00o0.DxDJysLV5r) obj;
                C8255OooO0o0.OooOOO0(dxDJysLV5r, ne.K);
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
                hISPj7KHQ7.OooOOOo().SJowARcXwM(DxDJysLV5r.Before, new DefaultRequest$Plugin$install$1(dxDJysLV5r, (C9872eyd3OXAZgV<? super DefaultRequest$Plugin$install$1>) null));
                return;
            case 2:
                BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) obj;
                C8255OooO0o0.OooOOO0(bsUTWEAMAI2, ne.K);
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
                hISPj7KHQ7.OooOOOo().SJowARcXwM(DxDJysLV5r.Before, new HttpCallValidator$Companion$install$1(bsUTWEAMAI2, (C9872eyd3OXAZgV<? super HttpCallValidator$Companion$install$1>) null));
                BsUTWEAMAI bsUTWEAMAI3 = new BsUTWEAMAI("BeforeReceive");
                hISPj7KHQ7.OooOOoo().cWbN6pumKk(C9968BsUTWEAMAI.Receive, bsUTWEAMAI3);
                hISPj7KHQ7.OooOOoo().SJowARcXwM(bsUTWEAMAI3, new HttpCallValidator$Companion$install$2(bsUTWEAMAI2, (C9872eyd3OXAZgV<? super HttpCallValidator$Companion$install$2>) null));
                ((C7688OooOo0) C7679OooO0Oo.Wja3o2vx62(hISPj7KHQ7, C7688OooOo0.HISPj7KHQ7)).DxDJysLV5r(new HttpCallValidator$Companion$install$3(bsUTWEAMAI2, (C9872eyd3OXAZgV<? super HttpCallValidator$Companion$install$3>) null));
                return;
            case 3:
                OooO0o oooO0o = (OooO0o) obj;
                C8255OooO0o0.OooOOO0(oooO0o, ne.K);
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
                hISPj7KHQ7.OooOOOo().SJowARcXwM(DxDJysLV5r.Render, new HttpPlainText$Plugin$install$1(oooO0o, (C9872eyd3OXAZgV<? super HttpPlainText$Plugin$install$1>) null));
                hISPj7KHQ7.OooOOoo().SJowARcXwM(C9968BsUTWEAMAI.Transform, new HttpPlainText$Plugin$install$2(oooO0o, (C9872eyd3OXAZgV<? super HttpPlainText$Plugin$install$2>) null));
                return;
            case 4:
                C8255OooO0o0.OooOOO0((OooOO0O) obj, ne.K);
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
                hISPj7KHQ7.OooOOOo().SJowARcXwM(DxDJysLV5r.Before, new HttpRequestLifecycle$Plugin$install$1(hISPj7KHQ7, (C9872eyd3OXAZgV<? super HttpRequestLifecycle$Plugin$install$1>) null));
                return;
            case 5:
                C7686OooOOo0 oooOOo0 = (C7686OooOOo0) obj;
                C8255OooO0o0.OooOOO0(oooOOo0, ne.K);
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
                ((C7688OooOo0) C7679OooO0Oo.Wja3o2vx62(hISPj7KHQ7, C7688OooOo0.HISPj7KHQ7)).DxDJysLV5r(new HttpRequestRetry$intercept$1(oooOOo0, hISPj7KHQ7, (C9872eyd3OXAZgV<? super HttpRequestRetry$intercept$1>) null));
                return;
            case 6:
                C7688OooOo0 oooOo0 = (C7688OooOo0) obj;
                C8255OooO0o0.OooOOO0(oooOo0, ne.K);
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
                hISPj7KHQ7.OooOOOo().SJowARcXwM(DxDJysLV5r.Send, new HttpSend$Plugin$install$1(oooOo0, hISPj7KHQ7, (C9872eyd3OXAZgV<? super HttpSend$Plugin$install$1>) null));
                return;
            default:
                C7693OooOoOO oooOoOO = (C7693OooOoOO) obj;
                C8255OooO0o0.OooOOO0(oooOoOO, ne.K);
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
                hISPj7KHQ7.OooOOOo().SJowARcXwM(DxDJysLV5r.State, new UserAgent$Plugin$install$1(oooOoOO, (C9872eyd3OXAZgV<? super UserAgent$Plugin$install$1>) null));
                return;
        }
    }

    public final Object Wja3o2vx62(Function1 function1) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new Object();
            case 1:
                return new oOOO0O0O.oO0O00o0.DxDJysLV5r(function1);
            case 2:
                OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB();
                function1.invoke(oyIbF7L6XB);
                return new BsUTWEAMAI(OooOO0.o0000OoO(oyIbF7L6XB.eyd3OXAZgV()), OooOO0.o0000OoO(oyIbF7L6XB.Wja3o2vx62()), oyIbF7L6XB.HISPj7KHQ7());
            case 3:
                C7680OooO0o0 oooO0o0 = new C7680OooO0o0();
                function1.invoke(oooO0o0);
                return new OooO0o(oooO0o0.Wja3o2vx62(), oooO0o0.HISPj7KHQ7(), oooO0o0.DxDJysLV5r(), oooO0o0.eyd3OXAZgV());
            case 4:
                return new Object();
            case 5:
                cWbN6pumKk cwbn6pumkk = new cWbN6pumKk();
                function1.invoke(cwbn6pumkk);
                return new C7686OooOOo0(cwbn6pumkk);
            case 6:
                C7687OooOOoo oooOOoo = new C7687OooOOoo();
                function1.invoke(oooOOoo);
                return new C7688OooOo0(oooOOoo.HISPj7KHQ7());
            default:
                C7691OooOoO oooOoO = new C7691OooOoO();
                function1.invoke(oooOoO);
                return new C7693OooOoOO(oooOoO.HISPj7KHQ7());
        }
    }

    public final C7721HISPj7KHQ7 getKey() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return oOOO0O0O.oO0O00o0.HISPj7KHQ7.key;
            case 1:
                return oOOO0O0O.oO0O00o0.DxDJysLV5r.key;
            case 2:
                return BsUTWEAMAI.key;
            case 3:
                return OooO0o.key;
            case 4:
                return OooOO0O.key;
            case 5:
                return C7686OooOOo0.key;
            case 6:
                return C7688OooOo0.key;
            default:
                return C7693OooOoOO.key;
        }
    }
}
