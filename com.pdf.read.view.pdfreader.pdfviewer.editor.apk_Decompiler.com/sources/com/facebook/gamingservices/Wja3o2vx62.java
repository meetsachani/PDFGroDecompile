package com.facebook.gamingservices;

import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import com.applovin.impl.b7;
import com.applovin.impl.g4;
import com.applovin.impl.h3;
import com.applovin.impl.j3;
import com.applovin.impl.mediation.f;
import com.applovin.impl.p0;
import com.applovin.impl.q2;
import com.applovin.impl.sdk.c;
import com.applovin.impl.sdk.d;
import com.applovin.impl.v4;
import com.applovin.mediation.adapter.MaxAdapter;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.cloudgaming.DaemonRequest;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginFragment;
import com.five_corp.ad.internal.context.e;
import com.five_corp.ad.internal.context.l;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.o000OoOO.C1462Wja3o2vx62;
import oOOO0O0O.o000ooo0.Oooo0;
import oOOO0O0O.o00O00.eyd3OXAZgV;
import oOOO0O0O.o00O000.C1884OooOooo;
import oOOO0O0O.o00O000.C1889Oooo0OO;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O00O.C1908OooO0Oo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.R7N8DF4OVS;
import oOOO0O0O.o00O00Oo.C1933cWbN6pumKk;
import oOOO0O0O.o00O00o.C1936DxDJysLV5r;
import oOOO0O0O.o00O00o.C1949OooOO0o;
import oOOO0O0O.o00O00o.C1957Wja3o2vx62;
import oOOO0O0O.o00O00o0.C1979Oooo;
import oOOO0O0O.o00O00o0.OyIbF7L6XB;
import oOOO0O0O.o00O00oO.C2055OyIbF7L6XB;
import oOOO0O0O.o00O0O00.C2075OooOo0;
import oOOO0O0O.o00O0O00.C2076OooOo0O;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o00O0OO0.C2100Oooo0O0;
import oOOO0O0O.o00O0OO0.OooOOOO;
import oOOO0O0O.o00O0OOo.C2140SJowARcXwM;
import oOOO0O0O.o00O0OOo.OooO0O0;
import oOOO0O0O.o00O0OOo.OooO0o;
import oOOO0O0O.o00O0OoO.C2171OooO00o;
import oOOO0O0O.o00O0OoO.OooOo;
import oOOO0O0O.o00OO0o.C2260OooO0O0;
import oOOO0O0O.o00OO0o.C2274eyd3OXAZgV;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class Wja3o2vx62 implements DaemonRequest.Callback, LoginClient.OnCompletedListener, C1462Wja3o2vx62, C1908OooO0Oo, C1979Oooo, C2055OyIbF7L6XB, C2075OooOo0, C2100Oooo0O0, OooO0o, C2171OooO00o, R7N8DF4OVS, C1933cWbN6pumKk, C0761HISPj7KHQ7, g4.b, h3.a, p0.c, MaxAdapter.OnCompletionListener, c.b, l {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Wja3o2vx62(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public int BsUTWEAMAI(Object obj) {
        oOOO0O0O.o00O0O00.OooO0o oooO0o = (oOOO0O0O.o00O0O00.OooO0o) obj;
        oooO0o.getClass();
        androidx.media3.common.Wja3o2vx62 wja3o2vx62 = (androidx.media3.common.Wja3o2vx62) this.o0000OO;
        String str = wja3o2vx62.OooO0o0;
        String str2 = oooO0o.Wja3o2vx62;
        return (!(str2.equals(str) || str2.equals(C2076OooOo0O.Wja3o2vx62(wja3o2vx62))) || !oooO0o.eyd3OXAZgV(wja3o2vx62, false)) ? 0 : 1;
    }

    public long DxDJysLV5r(long j) {
        OooOo oooOo = (OooOo) this.o0000OO;
        return C1919OooOo0o.OyIbF7L6XB((j * ((long) oooOo.BsUTWEAMAI)) / 1000000, 0, oooOo.OooO00o - 1);
    }

    public Object a(Object obj) {
        return j3.a((Long) this.o0000OO, (Long) obj);
    }

    public void accept(Object obj) {
        switch (this.o0000OO0) {
            case 19:
                C2260OooO0O0.HISPj7KHQ7((C2260OooO0O0) this.o0000OO, (C2274eyd3OXAZgV) obj);
                return;
            default:
                ((o00O0O) this.o0000OO).Ooooo0o((C2274eyd3OXAZgV) obj);
                return;
        }
    }

    public Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 22:
                return ((b7) this.o0000OO).t((v4) obj);
            default:
                return ((q2) this.o0000OO).c((v4) obj);
        }
    }

    public ImmutableList cWbN6pumKk(int i, o000oOoO o000oooo, int[] iArr) {
        o00O0O builder = ImmutableList.builder();
        for (int i2 = 0; i2 < o000oooo.HISPj7KHQ7; i2++) {
            int i3 = i;
            o000oOoO o000oooo2 = o000oooo;
            int i4 = i2;
            builder.Ooooo0o(new C2140SJowARcXwM(i3, o000oooo2, i4, (OooO0O0) this.o0000OO, iArr[i2]));
        }
        return builder.OoooooO();
    }

    public void invoke(Object obj) {
        switch (this.o0000OO0) {
            case 6:
                ((C1949OooOO0o) ((C1936DxDJysLV5r) obj)).OyIbF7L6XB((PlaybackException) this.o0000OO);
                return;
            case 7:
                ((C1949OooOO0o) ((C1936DxDJysLV5r) obj)).OooO0Oo((OyIbF7L6XB) this.o0000OO);
                return;
            case 8:
                ((C1949OooOO0o) ((C1936DxDJysLV5r) obj)).SJowARcXwM((C2087OooOo0) this.o0000OO);
                return;
            case 9:
                ((C1889Oooo0OO) obj).OooO0O0((C1884OooOooo) this.o0000OO);
                return;
            case 10:
                ((C1889Oooo0OO) obj).OooO0oo((eyd3OXAZgV) this.o0000OO);
                return;
            case 11:
                ((C1889Oooo0OO) obj).OooO0O0(((oOOO0O0O.o00O00o0.OooOo) this.o0000OO).o0000OO0.mediaMetadata);
                return;
            default:
                ((C1889Oooo0OO) obj).OooOo00((Metadata) this.o0000OO);
                return;
        }
    }

    public void onCancel() {
        Oooo0 oooo0 = (Oooo0) this.o0000OO;
        C8255OooO0o0.OooOOO0(oooo0, "this$0");
        oooo0.Wja3o2vx62();
    }

    public void onCompleted(GraphResponse graphResponse) {
        switch (this.o0000OO0) {
            case 0:
                ContextChooseDialog.SJowARcXwM((ContextChooseDialog) this.o0000OO, graphResponse);
                return;
            case 1:
                ContextCreateDialog.SJowARcXwM((ContextCreateDialog) this.o0000OO, graphResponse);
                return;
            default:
                ContextSwitchDialog.SJowARcXwM((ContextSwitchDialog) this.o0000OO, graphResponse);
                return;
        }
    }

    public void onCompletion(MaxAdapter.InitializationStatus initializationStatus, String str) {
        f.a((g4) this.o0000OO, initializationStatus, str);
    }

    public /* synthetic */ Wja3o2vx62(C1957Wja3o2vx62 wja3o2vx62, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public void a(p0.b bVar) {
        ((p0) this.o0000OO).a(bVar);
    }

    public void onCompleted(LoginClient.Result result) {
        LoginFragment.eyd3OXAZgV((LoginFragment) this.o0000OO, result);
    }

    public /* synthetic */ Wja3o2vx62(C1957Wja3o2vx62 wja3o2vx62, OooOOOO oooOOOO, C2087OooOo0 oooOo0, IOException iOException, boolean z) {
        this.o0000OO0 = 8;
        this.o0000OO = oooOo0;
    }

    public void a(c.a aVar) {
        ((d) this.o0000OO).c(aVar);
    }

    public void a(cWbN6pumKk cwbn6pumkk) {
        ((e) this.o0000OO).a(cwbn6pumkk);
    }

    public void a(boolean z, Object obj, Object obj2) {
        g4.a((g4.a) this.o0000OO, z, obj, obj2);
    }
}
