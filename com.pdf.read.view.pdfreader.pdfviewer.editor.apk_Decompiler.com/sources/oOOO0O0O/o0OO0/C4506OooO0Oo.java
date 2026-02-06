package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00O0OO0.C2080OooO0oO;
import oOOO0O0O.o00O0OO0.OooO0o;
import oOOO0O0O.o0OOo0o.C4282OooOO0O;
import oOOO0O0O.o0OOo0oO.C4311OooO;
import oOOO0O0O.o0OOo0oO.C4315OooO0Oo;
import oOOO0O0O.o0Oo0Oo0.C4666OooOo0O;
import oOOO0O0O.o0Oo0Oo0.OooO0OO;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

/* renamed from: oOOO0O0O.o0Oo0.OooO0Oo  reason: case insensitive filesystem */
public final class C4506OooO0Oo {
    private OooO0OO dataSourceFactory;
    @Nullable
    private C4282OooOO0O drmSessionManagerProvider;
    private final C4311OooO extractorsFactory;
    @Nullable
    private C4666OooOo0O loadErrorHandlingPolicy;
    private final Map<Integer, C4514OooOOoo> mediaSourceFactories = new HashMap();
    private final Map<Integer, C5382OooOo> mediaSourceFactorySuppliers = new HashMap();
    private final Set<Integer> supportedTypes = new HashSet();

    public C4506OooO0Oo(C4315OooO0Oo oooO0Oo) {
        this.extractorsFactory = oooO0Oo;
    }

    public static /* synthetic */ C4536OoooO00 HISPj7KHQ7(C4506OooO0Oo oooO0Oo, OooO0OO oooO0OO) {
        return new C4536OoooO00(oooO0OO, oooO0Oo.extractorsFactory);
    }

    public final void BsUTWEAMAI(C4282OooOO0O oooOO0O) {
        this.drmSessionManagerProvider = oooOO0O;
        for (C4514OooOOoo Wja3o2vx62 : this.mediaSourceFactories.values()) {
            Wja3o2vx62.Wja3o2vx62(oooOO0O);
        }
    }

    public final void DxDJysLV5r(OooO0OO oooO0OO) {
        if (oooO0OO != this.dataSourceFactory) {
            this.dataSourceFactory = oooO0OO;
            this.mediaSourceFactorySuppliers.clear();
            this.mediaSourceFactories.clear();
        }
    }

    public final void R7N8DF4OVS(C4666OooOo0O oooOo0O) {
        this.loadErrorHandlingPolicy = oooOo0O;
        for (C4514OooOOoo eyd3OXAZgV : this.mediaSourceFactories.values()) {
            eyd3OXAZgV.eyd3OXAZgV(oooOo0O);
        }
    }

    public final C4514OooOOoo Wja3o2vx62(int i) {
        C4514OooOOoo oooOOoo = this.mediaSourceFactories.get(Integer.valueOf(i));
        if (oooOOoo != null) {
            return oooOOoo;
        }
        C5382OooOo eyd3OXAZgV = eyd3OXAZgV(i);
        if (eyd3OXAZgV == null) {
            return null;
        }
        C4514OooOOoo oooOOoo2 = (C4514OooOOoo) eyd3OXAZgV.get();
        C4282OooOO0O oooOO0O = this.drmSessionManagerProvider;
        if (oooOO0O != null) {
            oooOOoo2.Wja3o2vx62(oooOO0O);
        }
        C4666OooOo0O oooOo0O = this.loadErrorHandlingPolicy;
        if (oooOo0O != null) {
            oooOOoo2.eyd3OXAZgV(oooOo0O);
        }
        this.mediaSourceFactories.put(Integer.valueOf(i), oooOOoo2);
        return oooOOoo2;
    }

    public final C5382OooOo eyd3OXAZgV(int i) {
        OooO0OO oooO0OO;
        if (this.mediaSourceFactorySuppliers.containsKey(Integer.valueOf(i))) {
            return this.mediaSourceFactorySuppliers.get(Integer.valueOf(i));
        }
        OooO0OO oooO0OO2 = this.dataSourceFactory;
        oooO0OO2.getClass();
        Class<C4514OooOOoo> cls = C4514OooOOoo.class;
        C2080OooO0oO oooO0oO = null;
        if (i != 0) {
            if (i == 1) {
                oooO0OO = new OooO0OO(Class.forName("com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(cls), oooO0OO2, 1);
            } else if (i == 2) {
                oooO0OO = new OooO0OO(Class.forName("com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(cls), oooO0OO2, 2);
            } else if (i == 3) {
                oooO0oO = new OooO0o(Class.forName("com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory").asSubclass(cls), 1);
            } else if (i == 4) {
                try {
                    oooO0oO = new C2080OooO0oO(1, this, oooO0OO2);
                } catch (ClassNotFoundException unused) {
                }
            }
            oooO0oO = oooO0OO;
        } else {
            oooO0oO = new OooO0OO(Class.forName("com.google.android.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(cls), oooO0OO2, 0);
        }
        this.mediaSourceFactorySuppliers.put(Integer.valueOf(i), oooO0oO);
        if (oooO0oO != null) {
            this.supportedTypes.add(Integer.valueOf(i));
        }
        return oooO0oO;
    }
}
