package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.C4173Oooo0o0;
import oOOO0O0O.o0OOo0O.C4175Oooo0oo;
import oOOO0O0O.o0OOo0O.C4177OoooO0;
import oOOO0O0O.o0OOo0O.C4179OoooO0O;
import oOOO0O0O.o0OOo0O.C4180OoooOO0;
import oOOO0O0O.o0OOo0O.C4182OoooOOo;
import oOOO0O0O.o0OOo0O.C4184OoooOoO;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0o.C4282OooOO0O;
import oOOO0O0O.o0OOo0oO.C4315OooO0Oo;
import oOOO0O0O.o0OOoo0O.OooO;
import oOOO0O0O.o0Oo0OOo.C4588HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.C4666OooOo0O;
import oOOO0O0O.o0Oo0Oo0.OooO0OO;
import oOOO0O0O.o0ooO0O0.C4870eyd3OXAZgV;

public final class OooO0o implements C4514OooOOoo {
    private static final String TAG = "DMediaSourceFactory";
    @Nullable
    private C4588HISPj7KHQ7 adViewProvider;
    @Nullable
    private C4870eyd3OXAZgV adsLoaderProvider;
    private OooO0OO dataSourceFactory;
    private final C4506OooO0Oo delegateFactoryLoader;
    private long liveMaxOffsetMs = C.TIME_UNSET;
    private float liveMaxSpeed = -3.4028235E38f;
    private long liveMinOffsetMs = C.TIME_UNSET;
    private float liveMinSpeed = -3.4028235E38f;
    private long liveTargetOffsetMs = C.TIME_UNSET;
    @Nullable
    private C4666OooOo0O loadErrorHandlingPolicy;
    @Nullable
    private C4514OooOOoo serverSideAdInsertionMediaSourceFactory;
    private boolean useProgressiveMediaSourceForSubtitles;

    public OooO0o(OooO0OO oooO0OO, C4315OooO0Oo oooO0Oo) {
        this.dataSourceFactory = oooO0OO;
        C4506OooO0Oo oooO0Oo2 = new C4506OooO0Oo(oooO0Oo);
        this.delegateFactoryLoader = oooO0Oo2;
        oooO0Oo2.DxDJysLV5r(oooO0OO);
    }

    public static C4514OooOOoo DxDJysLV5r(Class cls, OooO0OO oooO0OO) {
        try {
            return (C4514OooOOoo) cls.getConstructor(new Class[]{OooO0OO.class}).newInstance(new Object[]{oooO0OO});
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public final C4516OooOo0O HISPj7KHQ7(C4184OoooOoO ooooOoO) {
        ooooOoO.o0000OO.getClass();
        C4180OoooOO0 ooooOO0 = ooooOoO.o0000OO;
        String scheme = ooooOO0.HISPj7KHQ7.getScheme();
        if (scheme == null || !scheme.equals("ssai")) {
            int OooOOOo = C4650Oooo0o0.OooOOOo(ooooOO0.HISPj7KHQ7, ooooOO0.Wja3o2vx62);
            C4514OooOOoo Wja3o2vx62 = this.delegateFactoryLoader.Wja3o2vx62(OooOOOo);
            String cWbN6pumKk = C2371HISPj7KHQ7.cWbN6pumKk(OooOOOo, "No suitable media source factory found for content type: ");
            if (Wja3o2vx62 != null) {
                C4179OoooO0O ooooO0O = ooooOoO.o0000OOO;
                ooooO0O.getClass();
                C4177OoooO0 ooooO0 = new C4177OoooO0(ooooO0O);
                if (ooooO0O.o0000OO0 == C.TIME_UNSET) {
                    ooooO0.R7N8DF4OVS(this.liveTargetOffsetMs);
                }
                if (ooooO0O.o0000OOo == -3.4028235E38f) {
                    ooooO0.BsUTWEAMAI(this.liveMinSpeed);
                }
                if (ooooO0O.o0000Oo0 == -3.4028235E38f) {
                    ooooO0.eyd3OXAZgV(this.liveMaxSpeed);
                }
                if (ooooO0O.o0000OO == C.TIME_UNSET) {
                    ooooO0.DxDJysLV5r(this.liveMinOffsetMs);
                }
                if (ooooO0O.o0000OOO == C.TIME_UNSET) {
                    ooooO0.Wja3o2vx62(this.liveMaxOffsetMs);
                }
                C4179OoooO0O HISPj7KHQ7 = ooooO0.HISPj7KHQ7();
                if (!HISPj7KHQ7.equals(ooooO0O)) {
                    C4173Oooo0o0 oooo0o0 = new C4173Oooo0o0(ooooOoO);
                    oooo0o0.eyd3OXAZgV(HISPj7KHQ7);
                    ooooOoO = oooo0o0.HISPj7KHQ7();
                }
                C4516OooOo0O HISPj7KHQ72 = Wja3o2vx62.HISPj7KHQ7(ooooOoO);
                ImmutableList immutableList = ooooOoO.o0000OO.R7N8DF4OVS;
                if (!immutableList.isEmpty()) {
                    C4516OooOo0O[] oooOo0OArr = new C4516OooOo0O[(immutableList.size() + 1)];
                    oooOo0OArr[0] = HISPj7KHQ72;
                    for (int i = 0; i < immutableList.size(); i++) {
                        if (this.useProgressiveMediaSourceForSubtitles) {
                            C4166OooOooo oooOooo = new C4166OooOooo();
                            oooOooo.OoooOO0(((C4182OoooOOo) immutableList.get(i)).Wja3o2vx62);
                            oooOooo.Oooo0o0(((C4182OoooOOo) immutableList.get(i)).eyd3OXAZgV);
                            oooOooo.OoooOOO(((C4182OoooOOo) immutableList.get(i)).DxDJysLV5r);
                            oooOooo.OoooO0O(((C4182OoooOOo) immutableList.get(i)).BsUTWEAMAI);
                            oooOooo.Oooo0OO(((C4182OoooOOo) immutableList.get(i)).R7N8DF4OVS);
                            oooOooo.Oooo0(((C4182OoooOOo) immutableList.get(i)).cWbN6pumKk);
                            C4536OoooO00 ooooO00 = new C4536OoooO00(this.dataSourceFactory, new OooO(new Oooo000(oooOooo)));
                            C4666OooOo0O oooOo0O = this.loadErrorHandlingPolicy;
                            if (oooOo0O != null) {
                                ooooO00.BsUTWEAMAI(oooOo0O);
                            }
                            String uri = ((C4182OoooOOo) immutableList.get(i)).HISPj7KHQ7.toString();
                            C4173Oooo0o0 oooo0o02 = new C4173Oooo0o0();
                            oooo0o02.SJowARcXwM(uri);
                            oooOo0OArr[i + 1] = ooooO00.HISPj7KHQ7(oooo0o02.HISPj7KHQ7());
                        } else {
                            C4550Oooooo0 oooooo0 = new C4550Oooooo0(this.dataSourceFactory);
                            C4666OooOo0O oooOo0O2 = this.loadErrorHandlingPolicy;
                            if (oooOo0O2 != null) {
                                oooooo0.Wja3o2vx62(oooOo0O2);
                            }
                            oooOo0OArr[i + 1] = oooooo0.HISPj7KHQ7((C4182OoooOOo) immutableList.get(i));
                        }
                    }
                    HISPj7KHQ72 = new Oooo000(oooOo0OArr);
                }
                C4516OooOo0O oooOo0O3 = HISPj7KHQ72;
                C4175Oooo0oo oooo0oo = ooooOoO.o0000Oo0;
                long j = oooo0oo.o0000OO0;
                int i2 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
                long j2 = oooo0oo.o0000OO;
                if (i2 == 0 && j2 == Long.MIN_VALUE && !oooo0oo.o0000OOo) {
                    return oooOo0O3;
                }
                return new R7N8DF4OVS(oooOo0O3, C4650Oooo0o0.OooOo00(j), C4650Oooo0o0.OooOo00(j2), !oooo0oo.o0000Oo0, oooo0oo.o0000OOO, oooo0oo.o0000OOo);
            }
            throw new IllegalStateException(String.valueOf(cWbN6pumKk));
        }
        C4514OooOOoo oooOOoo = this.serverSideAdInsertionMediaSourceFactory;
        oooOOoo.getClass();
        return oooOOoo.HISPj7KHQ7(ooooOoO);
    }

    public final C4514OooOOoo Wja3o2vx62(C4282OooOO0O oooOO0O) {
        C4506OooO0Oo oooO0Oo = this.delegateFactoryLoader;
        if (oooOO0O != null) {
            oooO0Oo.BsUTWEAMAI(oooOO0O);
            return this;
        }
        throw new NullPointerException("MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
    }

    public final C4514OooOOoo eyd3OXAZgV(C4666OooOo0O oooOo0O) {
        if (oooOo0O != null) {
            this.loadErrorHandlingPolicy = oooOo0O;
            this.delegateFactoryLoader.R7N8DF4OVS(oooOo0O);
            return this;
        }
        throw new NullPointerException("MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
    }
}
