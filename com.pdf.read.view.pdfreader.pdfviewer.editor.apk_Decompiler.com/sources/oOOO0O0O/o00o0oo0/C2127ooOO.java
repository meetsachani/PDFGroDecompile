package oOOO0O0O.o00O0OO0;

import android.net.Uri;
import androidx.media3.common.Wja3o2vx62;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O000.C1882OooOoo0;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O000.OooOOOO;
import oOOO0O0O.o00O00OO.BsUTWEAMAI;
import oOOO0O0O.o00O00OO.OooOOO0;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;
import oOOO0O0O.o00O00OO.SJowARcXwM;
import oOOO0O0O.o00O0Oo0.C2148OooO;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;
import oOOO0O0O.o00O0Oo0.C2164Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;

/* renamed from: oOOO0O0O.o00O0OO0.ooOO  reason: case insensitive filesystem */
public final class C2127ooOO extends HISPj7KHQ7 {
    private final BsUTWEAMAI dataSourceFactory;
    private final OyIbF7L6XB dataSpec;
    private final long durationUs = C.TIME_UNSET;
    private final Wja3o2vx62 format;
    private final C2152OooO0Oo loadErrorHandlingPolicy;
    private final C1881OooOoo mediaItem;
    private final C1898OoooOO0 timeline;
    private OooOOO0 transferListener;
    private final boolean treatLoadErrorsAsEndOfStream;

    public C2127ooOO(String str, C1882OooOoo0 oooOoo0, BsUTWEAMAI bsUTWEAMAI, C2152OooO0Oo oooO0Oo, boolean z, Object obj) {
        this.dataSourceFactory = bsUTWEAMAI;
        this.loadErrorHandlingPolicy = oooO0Oo;
        this.treatLoadErrorsAsEndOfStream = z;
        OooOOOO oooOOOO = new OooOOOO();
        oooOOOO.R7N8DF4OVS(Uri.EMPTY);
        oooOOOO.eyd3OXAZgV(oooOoo0.HISPj7KHQ7.toString());
        oooOOOO.DxDJysLV5r(ImmutableList.of(oooOoo0));
        oooOOOO.BsUTWEAMAI(obj);
        C1881OooOoo HISPj7KHQ7 = oooOOOO.HISPj7KHQ7();
        this.mediaItem = HISPj7KHQ7;
        OooOO0O oooOO0O = new OooOO0O();
        oooOO0O.OooooOo((String) C3595DxDJysLV5r.OooOo(oooOoo0.Wja3o2vx62, "text/x-unknown"));
        oooOO0O.o000oOoO(oooOoo0.eyd3OXAZgV);
        oooOO0O.Oooooo(oooOoo0.DxDJysLV5r);
        oooOO0O.OooooO0(oooOoo0.BsUTWEAMAI);
        oooOO0O.OoooO(oooOoo0.R7N8DF4OVS);
        String str2 = oooOoo0.cWbN6pumKk;
        oooOO0O.OoooO0(str2 != null ? str2 : str);
        this.format = new Wja3o2vx62(oooOO0O);
        SJowARcXwM sJowARcXwM = new SJowARcXwM();
        sJowARcXwM.SJowARcXwM(oooOoo0.HISPj7KHQ7);
        sJowARcXwM.Wja3o2vx62(1);
        this.dataSpec = sJowARcXwM.HISPj7KHQ7();
        this.timeline = new C2122Oooooo0(C.TIME_UNSET, true, false, HISPj7KHQ7);
    }

    public final C2089OooOo0o BsUTWEAMAI(C2091OooOoO0 oooOoO0, C2164Wja3o2vx62 wja3o2vx62, long j) {
        return new C2124Ooooooo(this.dataSpec, this.dataSourceFactory, this.transferListener, this.format, this.durationUs, this.loadErrorHandlingPolicy, OooO0OO(oooOoO0), this.treatLoadErrorsAsEndOfStream);
    }

    public final void DxDJysLV5r(C2089OooOo0o oooOo0o) {
        ((C2124Ooooooo) oooOo0o).o0000OO0.OooO00o((C2148OooO) null);
    }

    public final C1881OooOoo HISPj7KHQ7() {
        return this.mediaItem;
    }

    public final void OooOO0O(OooOOO0 oooOOO0) {
        this.transferListener = oooOOO0;
        OooOO0o(this.timeline);
    }

    public final void OooOOO() {
    }

    public final void maybeThrowSourceInfoRefreshError() {
    }
}
