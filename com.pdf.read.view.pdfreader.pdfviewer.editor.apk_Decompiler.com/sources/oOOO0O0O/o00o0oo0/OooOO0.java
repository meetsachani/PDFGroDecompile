package oOOO0O0O.o00O0OO0;

import androidx.media3.common.Wja3o2vx62;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Objects;
import oOOO0O0O.o00O000.C1872OooOOo;
import oOOO0O0O.o00O000.C1875OooOo0;
import oOOO0O0O.o00O000.C1876OooOo0O;
import oOOO0O0O.o00O000.C1877OooOo0o;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O000.C1882OooOoo0;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O000.OooOOOO;
import oOOO0O0O.o00O000.eyd3OXAZgV;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00OO.BsUTWEAMAI;
import oOOO0O0O.o00O00OO.OooO00o;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;
import oOOO0O0O.o00O0OoO.C2180OooOO0O;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00OO0o.C2260OooO0O0;
import oOOO0O0O.o00OO0o.C2263OooO0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oo00o.OooOOO0;
import oOOO0O0O.oo0o0O0.HISPj7KHQ7;

public final class OooOO0 implements OooOo {
    private static final String TAG = "DMediaSourceFactory";
    private eyd3OXAZgV adViewProvider;
    private HISPj7KHQ7 adsLoaderProvider;
    private BsUTWEAMAI dataSourceFactory;
    private final C2081OooO0oo delegateFactoryLoader;
    private OooOO0O externalImageLoader;
    private long liveMaxOffsetMs = C.TIME_UNSET;
    private float liveMaxSpeed = -3.4028235E38f;
    private long liveMinOffsetMs = C.TIME_UNSET;
    private float liveMinSpeed = -3.4028235E38f;
    private long liveTargetOffsetMs = C.TIME_UNSET;
    private C2152OooO0Oo loadErrorHandlingPolicy;
    private boolean parseSubtitlesDuringExtraction = true;
    private OooOo serverSideAdInsertionMediaSourceFactory;
    private C2263OooO0o subtitleParserFactory;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o00OO0o.BsUTWEAMAI, oOOO0O0O.o00OO0o.OooO0o, java.lang.Object] */
    public OooOO0(OooO00o oooO00o, C2180OooOO0O oooOO0O) {
        this.dataSourceFactory = oooO00o;
        ? obj = new Object();
        this.subtitleParserFactory = obj;
        C2081OooO0oo oooO0oo = new C2081OooO0oo(oooOO0O, obj);
        this.delegateFactoryLoader = oooO0oo;
        oooO0oo.DxDJysLV5r(oooO00o);
    }

    public static /* synthetic */ C2185OooOOOo[] HISPj7KHQ7(OooOO0 oooOO0, Wja3o2vx62 wja3o2vx62) {
        return new C2185OooOOOo[]{oooOO0.subtitleParserFactory.BsUTWEAMAI(wja3o2vx62) ? new C2260OooO0O0(oooOO0.subtitleParserFactory.OooOO0O(wja3o2vx62), wja3o2vx62) : new OooO(wja3o2vx62)};
    }

    public static OooOo Wja3o2vx62(Class cls, BsUTWEAMAI bsUTWEAMAI) {
        try {
            return (OooOo) cls.getConstructor(new Class[]{BsUTWEAMAI.class}).newInstance(new Object[]{bsUTWEAMAI});
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public final OooOo BsUTWEAMAI(OooOOO0 oooOOO0) {
        C2081OooO0oo oooO0oo = this.delegateFactoryLoader;
        C8253OooO0Oo.OooOO0O(oooOOO0, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        oooO0oo.BsUTWEAMAI(oooOOO0);
        return this;
    }

    public final OooOo DxDJysLV5r(C2152OooO0Oo oooO0Oo) {
        C8253OooO0Oo.OooOO0O(oooO0Oo, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.loadErrorHandlingPolicy = oooO0Oo;
        this.delegateFactoryLoader.cWbN6pumKk(oooO0Oo);
        return this;
    }

    public final C2092OooOoOO R7N8DF4OVS(C1881OooOoo oooOoo) {
        oooOoo.Wja3o2vx62.getClass();
        C1877OooOo0o oooOo0o = oooOoo.Wja3o2vx62;
        String scheme = oooOo0o.HISPj7KHQ7.getScheme();
        if (scheme == null || !scheme.equals("ssai")) {
            String str = oooOo0o.Wja3o2vx62;
            if (!Objects.equals(str, "application/x-image-uri")) {
                int OooOOo0 = C1919OooOo0o.OooOOo0(oooOo0o.HISPj7KHQ7, str);
                if (oooOo0o.SJowARcXwM != C.TIME_UNSET) {
                    this.delegateFactoryLoader.R7N8DF4OVS();
                }
                try {
                    OooOo Wja3o2vx62 = this.delegateFactoryLoader.Wja3o2vx62(OooOOo0);
                    C1876OooOo0O oooOo0O = oooOoo.eyd3OXAZgV;
                    oooOo0O.getClass();
                    C1875OooOo0 oooOo0 = new C1875OooOo0(oooOo0O);
                    if (oooOo0O.HISPj7KHQ7 == C.TIME_UNSET) {
                        oooOo0.OooO00o(this.liveTargetOffsetMs);
                    }
                    if (oooOo0O.DxDJysLV5r == -3.4028235E38f) {
                        oooOo0.OyIbF7L6XB(this.liveMinSpeed);
                    }
                    if (oooOo0O.BsUTWEAMAI == -3.4028235E38f) {
                        oooOo0.cWbN6pumKk(this.liveMaxSpeed);
                    }
                    if (oooOo0O.Wja3o2vx62 == C.TIME_UNSET) {
                        oooOo0.SJowARcXwM(this.liveMinOffsetMs);
                    }
                    if (oooOo0O.eyd3OXAZgV == C.TIME_UNSET) {
                        oooOo0.R7N8DF4OVS(this.liveMaxOffsetMs);
                    }
                    C1876OooOo0O oooOo0O2 = new C1876OooOo0O(oooOo0);
                    if (!oooOo0O2.equals(oooOo0O)) {
                        OooOOOO oooOOOO = new OooOOOO(oooOoo);
                        oooOOOO.Wja3o2vx62(oooOo0O2);
                        oooOoo = oooOOOO.HISPj7KHQ7();
                    }
                    C2092OooOoOO R7N8DF4OVS = Wja3o2vx62.R7N8DF4OVS(oooOoo);
                    ImmutableList immutableList = oooOoo.Wja3o2vx62.R7N8DF4OVS;
                    if (!immutableList.isEmpty()) {
                        C2092OooOoOO[] oooOoOOArr = new C2092OooOoOO[(immutableList.size() + 1)];
                        oooOoOOArr[0] = R7N8DF4OVS;
                        for (int i = 0; i < immutableList.size(); i++) {
                            if (this.parseSubtitlesDuringExtraction) {
                                OooOO0O oooOO0O = new OooOO0O();
                                oooOO0O.OooooOo(((C1882OooOoo0) immutableList.get(i)).Wja3o2vx62);
                                oooOO0O.o000oOoO(((C1882OooOoo0) immutableList.get(i)).eyd3OXAZgV);
                                oooOO0O.Oooooo(((C1882OooOoo0) immutableList.get(i)).DxDJysLV5r);
                                oooOO0O.OooooO0(((C1882OooOoo0) immutableList.get(i)).BsUTWEAMAI);
                                oooOO0O.OoooO(((C1882OooOoo0) immutableList.get(i)).R7N8DF4OVS);
                                oooOO0O.OoooO0(((C1882OooOoo0) immutableList.get(i)).cWbN6pumKk);
                                C2110OoooOO0 ooooOO0 = new C2110OoooOO0(this.dataSourceFactory, new com.facebook.login.BsUTWEAMAI(6, this, new Wja3o2vx62(oooOO0O)));
                                C2152OooO0Oo oooO0Oo = this.loadErrorHandlingPolicy;
                                if (oooO0Oo != null) {
                                    ooooOO0.Wja3o2vx62(oooO0Oo);
                                }
                                String uri = ((C1882OooOoo0) immutableList.get(i)).HISPj7KHQ7.toString();
                                OooOOOO oooOOOO2 = new OooOOOO();
                                oooOOOO2.cWbN6pumKk(uri);
                                oooOoOOArr[i + 1] = ooooOO0.R7N8DF4OVS(oooOOOO2.HISPj7KHQ7());
                            } else {
                                o0OoOo0 o0oooo0 = new o0OoOo0(this.dataSourceFactory);
                                C2152OooO0Oo oooO0Oo2 = this.loadErrorHandlingPolicy;
                                if (oooO0Oo2 != null) {
                                    o0oooo0.Wja3o2vx62(oooO0Oo2);
                                }
                                oooOoOOArr[i + 1] = o0oooo0.HISPj7KHQ7((C1882OooOoo0) immutableList.get(i));
                            }
                        }
                        R7N8DF4OVS = new Oooo0(oooOoOOArr);
                    }
                    C2092OooOoOO oooOoOO = R7N8DF4OVS;
                    C1872OooOOo oooOOo = oooOoo.BsUTWEAMAI;
                    long j = oooOOo.HISPj7KHQ7;
                    if (j == 0 && oooOOo.Wja3o2vx62 == Long.MIN_VALUE && !oooOOo.DxDJysLV5r) {
                        return oooOoOO;
                    }
                    boolean z = oooOOo.DxDJysLV5r;
                    return new R7N8DF4OVS(oooOoOO, j, oooOOo.Wja3o2vx62, !oooOOo.BsUTWEAMAI, oooOOo.eyd3OXAZgV, z);
                } catch (ClassNotFoundException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                int i2 = C1919OooOo0o.HISPj7KHQ7;
                throw null;
            }
        } else {
            OooOo oooOo = this.serverSideAdInsertionMediaSourceFactory;
            oooOo.getClass();
            return oooOo.R7N8DF4OVS(oooOoo);
        }
    }

    public final void cWbN6pumKk(boolean z) {
        this.parseSubtitlesDuringExtraction = z;
        this.delegateFactoryLoader.SJowARcXwM(z);
    }

    public final void eyd3OXAZgV(C2263OooO0o oooO0o) {
        oooO0o.getClass();
        this.subtitleParserFactory = oooO0o;
        this.delegateFactoryLoader.OyIbF7L6XB(oooO0o);
    }
}
