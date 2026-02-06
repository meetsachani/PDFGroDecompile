package oOOO0O0O.o00O0OO0;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00O00OO.BsUTWEAMAI;
import oOOO0O0O.o00O00OO.OooO00o;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;
import oOOO0O0O.o00O0Oo0.C2165cWbN6pumKk;
import oOOO0O0O.o00O0OoO.C2180OooOO0O;
import oOOO0O0O.o00O0OoO.C2188OooOOoo;
import oOOO0O0O.o00OO0o.C2255BsUTWEAMAI;
import oOOO0O0O.o00OO0o.C2263OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.oo00o.OooOOO0;

/* renamed from: oOOO0O0O.o00O0OO0.OooO0oo  reason: case insensitive filesystem */
public final class C2081OooO0oo {
    private C2165cWbN6pumKk cmcdConfigurationFactory;
    private BsUTWEAMAI dataSourceFactory;
    private OooOOO0 drmSessionManagerProvider;
    private final C2188OooOOoo extractorsFactory;
    private C2152OooO0Oo loadErrorHandlingPolicy;
    private final Map<Integer, OooOo> mediaSourceFactories = new HashMap();
    private final Map<Integer, C5382OooOo> mediaSourceFactorySuppliers = new HashMap();
    private boolean parseSubtitlesDuringExtraction = true;
    private C2263OooO0o subtitleParserFactory;

    public C2081OooO0oo(C2180OooOO0O oooOO0O, C2255BsUTWEAMAI bsUTWEAMAI) {
        this.extractorsFactory = oooOO0O;
        this.subtitleParserFactory = bsUTWEAMAI;
    }

    public static /* synthetic */ C2110OoooOO0 HISPj7KHQ7(C2081OooO0oo oooO0oo, BsUTWEAMAI bsUTWEAMAI) {
        return new C2110OoooOO0(bsUTWEAMAI, oooO0oo.extractorsFactory);
    }

    public final void BsUTWEAMAI(OooOOO0 oooOOO0) {
        this.drmSessionManagerProvider = oooOOO0;
        for (OooOo BsUTWEAMAI : this.mediaSourceFactories.values()) {
            BsUTWEAMAI.BsUTWEAMAI(oooOOO0);
        }
    }

    public final void DxDJysLV5r(OooO00o oooO00o) {
        if (oooO00o != this.dataSourceFactory) {
            this.dataSourceFactory = oooO00o;
            this.mediaSourceFactorySuppliers.clear();
            this.mediaSourceFactories.clear();
        }
    }

    public final void OyIbF7L6XB(C2263OooO0o oooO0o) {
        this.subtitleParserFactory = oooO0o;
        this.extractorsFactory.eyd3OXAZgV(oooO0o);
        for (OooOo eyd3OXAZgV : this.mediaSourceFactories.values()) {
            eyd3OXAZgV.eyd3OXAZgV(oooO0o);
        }
    }

    public final void R7N8DF4OVS() {
        C2188OooOOoo oooOOoo = this.extractorsFactory;
        if (oooOOoo instanceof C2180OooOO0O) {
            ((C2180OooOO0O) oooOOoo).BsUTWEAMAI();
        }
    }

    public final void SJowARcXwM(boolean z) {
        this.parseSubtitlesDuringExtraction = z;
        this.extractorsFactory.DxDJysLV5r(z);
        for (OooOo cWbN6pumKk : this.mediaSourceFactories.values()) {
            cWbN6pumKk.cWbN6pumKk(z);
        }
    }

    public final OooOo Wja3o2vx62(int i) {
        OooOo oooOo = this.mediaSourceFactories.get(Integer.valueOf(i));
        if (oooOo != null) {
            return oooOo;
        }
        OooOo oooOo2 = (OooOo) eyd3OXAZgV(i).get();
        OooOOO0 oooOOO0 = this.drmSessionManagerProvider;
        if (oooOOO0 != null) {
            oooOo2.BsUTWEAMAI(oooOOO0);
        }
        C2152OooO0Oo oooO0Oo = this.loadErrorHandlingPolicy;
        if (oooO0Oo != null) {
            oooOo2.DxDJysLV5r(oooO0Oo);
        }
        oooOo2.eyd3OXAZgV(this.subtitleParserFactory);
        oooOo2.cWbN6pumKk(this.parseSubtitlesDuringExtraction);
        this.mediaSourceFactories.put(Integer.valueOf(i), oooOo2);
        return oooOo2;
    }

    public final void cWbN6pumKk(C2152OooO0Oo oooO0Oo) {
        this.loadErrorHandlingPolicy = oooO0Oo;
        for (OooOo DxDJysLV5r : this.mediaSourceFactories.values()) {
            DxDJysLV5r.DxDJysLV5r(oooO0Oo);
        }
    }

    public final C5382OooOo eyd3OXAZgV(int i) {
        C5382OooOo oooOo;
        C5382OooOo oooO0o0;
        C2079OooO0o0 oooO0o02;
        C5382OooOo oooOo2 = this.mediaSourceFactorySuppliers.get(Integer.valueOf(i));
        if (oooOo2 != null) {
            return oooOo2;
        }
        BsUTWEAMAI bsUTWEAMAI = this.dataSourceFactory;
        bsUTWEAMAI.getClass();
        Class<OooOo> cls = OooOo.class;
        if (i != 0) {
            if (i == 1) {
                oooO0o02 = new C2079OooO0o0(Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(cls), bsUTWEAMAI, 1);
            } else if (i == 2) {
                oooO0o02 = new C2079OooO0o0(Class.forName("androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(cls), bsUTWEAMAI, 2);
            } else if (i == 3) {
                oooO0o0 = new OooO0o(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(cls), 0);
            } else if (i == 4) {
                oooOo = new C2080OooO0oO(0, this, bsUTWEAMAI);
                this.mediaSourceFactorySuppliers.put(Integer.valueOf(i), oooOo);
                return oooOo;
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Unrecognized contentType: "));
            }
            oooOo = oooO0o02;
            this.mediaSourceFactorySuppliers.put(Integer.valueOf(i), oooOo);
            return oooOo;
        }
        oooO0o0 = new C2079OooO0o0(Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(cls), bsUTWEAMAI, 0);
        oooOo = oooO0o0;
        this.mediaSourceFactorySuppliers.put(Integer.valueOf(i), oooOo);
        return oooOo;
    }
}
