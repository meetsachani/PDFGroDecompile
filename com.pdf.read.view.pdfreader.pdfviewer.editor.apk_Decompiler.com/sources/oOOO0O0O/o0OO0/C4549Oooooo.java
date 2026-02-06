package oOOO0O0O.o0Oo0;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.C4173Oooo0o0;
import oOOO0O0O.o0OOo0O.C4182OoooOOo;
import oOOO0O0O.o0OOo0O.C4184OoooOoO;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;
import oOOO0O0O.o0Oo0Oo0.C4666OooOo0O;
import oOOO0O0O.o0Oo0Oo0.C4670OooOoOO;
import oOOO0O0O.o0Oo0Oo0.C4676Oooo00o;
import oOOO0O0O.o0Oo0Oo0.C4678Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo0.OooO0OO;
import oOOO0O0O.o0Oo0Oo0.OooO0o;

/* renamed from: oOOO0O0O.o0Oo0.Oooooo  reason: case insensitive filesystem */
public final class C4549Oooooo extends C4505HISPj7KHQ7 {
    private final OooO0OO dataSourceFactory;
    private final C4658OooO0oO dataSpec;
    private final long durationUs = C.TIME_UNSET;
    private final Oooo000 format;
    private final C4666OooOo0O loadErrorHandlingPolicy;
    private final C4184OoooOoO mediaItem;
    private final C4204o00000oO timeline;
    @Nullable
    private C4676Oooo00o transferListener;
    private final boolean treatLoadErrorsAsEndOfStream;

    public C4549Oooooo(String str, C4182OoooOOo ooooOOo, OooO0OO oooO0OO, C4666OooOo0O oooOo0O, boolean z, Object obj) {
        this.dataSourceFactory = oooO0OO;
        this.loadErrorHandlingPolicy = oooOo0O;
        this.treatLoadErrorsAsEndOfStream = z;
        C4173Oooo0o0 oooo0o0 = new C4173Oooo0o0();
        oooo0o0.cWbN6pumKk(Uri.EMPTY);
        oooo0o0.DxDJysLV5r(ooooOOo.HISPj7KHQ7.toString());
        oooo0o0.BsUTWEAMAI(ImmutableList.of(ooooOOo));
        oooo0o0.R7N8DF4OVS(obj);
        C4184OoooOoO HISPj7KHQ7 = oooo0o0.HISPj7KHQ7();
        this.mediaItem = HISPj7KHQ7;
        C4166OooOooo oooOooo = new C4166OooOooo();
        oooOooo.OoooOO0((String) C3595DxDJysLV5r.OooOo(ooooOOo.Wja3o2vx62, "text/x-unknown"));
        oooOooo.Oooo0o0(ooooOOo.eyd3OXAZgV);
        oooOooo.OoooOOO(ooooOOo.DxDJysLV5r);
        oooOooo.OoooO0O(ooooOOo.BsUTWEAMAI);
        oooOooo.Oooo0OO(ooooOOo.R7N8DF4OVS);
        String str2 = ooooOOo.cWbN6pumKk;
        oooOooo.Oooo0(str2 != null ? str2 : str);
        this.format = new Oooo000(oooOooo);
        OooO0o oooO0o = new OooO0o();
        oooO0o.SJowARcXwM(ooooOOo.HISPj7KHQ7);
        oooO0o.Wja3o2vx62(1);
        this.dataSpec = oooO0o.HISPj7KHQ7();
        this.timeline = new C4545Ooooo0o(C.TIME_UNSET, true, false, HISPj7KHQ7);
    }

    public final C4513OooOOo0 BsUTWEAMAI(OooOo00 oooOo00, C4678Wja3o2vx62 wja3o2vx62, long j) {
        return new C4548OooooOo(this.dataSpec, this.dataSourceFactory, this.transferListener, this.format, this.durationUs, this.loadErrorHandlingPolicy, OooO0O0(oooOo00), this.treatLoadErrorsAsEndOfStream);
    }

    public final void DxDJysLV5r(C4513OooOOo0 oooOOo0) {
        ((C4548OooooOo) oooOOo0).o0000OO0.OooO00o((C4670OooOoOO) null);
    }

    public final C4184OoooOoO HISPj7KHQ7() {
        return this.mediaItem;
    }

    public final void OooOO0(C4676Oooo00o oooo00o) {
        this.transferListener = oooo00o;
        OooOO0O(this.timeline);
    }

    public final void OooOOO0() {
    }

    public final void maybeThrowSourceInfoRefreshError() {
    }
}
