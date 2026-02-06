package io.grpc.internal;

import com.ironsource.d9;
import io.grpc.ChannelLogger$ChannelLogLevel;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.oO00ooOo.C7551HISPj7KHQ7;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;
import oOOO0O0O.oO00ooOo.C7594OoooO00;
import oOOO0O0O.oO00ooOo.C7595OoooO0O;
import oOOO0O0O.oO00ooOo.C7608Oooooo0;
import oOOO0O0O.oO00ooOo.C7614Wja3o2vx62;
import oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV;
import oOOO0O0O.oO00ooOo.C7617o000000o;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.C7629ooOO;
import oOOO0O0O.oO00ooOo.o00000OO;
import oOOO0O0O.oOo0000O.C9655o0000OOo;
import oOOO0O0O.oOo0000O.C9657o0000Oo0;
import oOOO0O0O.oOo0000O.C9671o000O0o;
import oOOO0O0O.oOo0000O.o00O000o;
import oOOO0O0O.oOo0000O.o00O00O;

public final class OyIbF7L6XB implements Runnable {
    public final /* synthetic */ C9657o0000Oo0 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ OyIbF7L6XB(C9657o0000Oo0 o0000oo0, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = o0000oo0;
        this.o0000OOO = obj;
    }

    public final void run() {
        C9671o000O0o o000o0o;
        switch (this.o0000OO0) {
            case 0:
                C9657o0000Oo0 o0000oo0 = this.o0000OO;
                o0000oo0.getClass();
                Logger logger = OooO00o.eyd3OXAZgV;
                Level level = Level.WARNING;
                OooO00o oooO00o = o0000oo0.eyd3OXAZgV;
                C7595OoooO0O Wja3o2vx62 = oooO00o.Wja3o2vx62();
                C7622o0000oO o0000oo = (C7622o0000oO) this.o0000OOO;
                logger.log(level, "[{0}] Failed to resolve name. status={1}", new Object[]{Wja3o2vx62, o0000oo});
                oooO00o.realChannel.OooO0Oo();
                ManagedChannelImpl$ResolutionState OoooO00 = oooO00o.lastResolutionState;
                ManagedChannelImpl$ResolutionState managedChannelImpl$ResolutionState = ManagedChannelImpl$ResolutionState.ERROR;
                if (OoooO00 != managedChannelImpl$ResolutionState) {
                    oooO00o.channelLogger.Wja3o2vx62(ChannelLogger$ChannelLogLevel.WARNING, "Failed to resolve name: {0}", o0000oo);
                    oooO00o.lastResolutionState = managedChannelImpl$ResolutionState;
                }
                C9655o0000OOo Ooooo0o = oooO00o.lbHelper;
                C9655o0000OOo o0000ooo = o0000oo0.HISPj7KHQ7;
                if (o0000ooo == Ooooo0o) {
                    o0000ooo.HISPj7KHQ7.HISPj7KHQ7(o0000oo);
                    return;
                }
                return;
            default:
                if (this.o0000OO.eyd3OXAZgV.nameResolver == this.o0000OO.Wja3o2vx62) {
                    List HISPj7KHQ7 = ((o00000OO) this.o0000OOO).HISPj7KHQ7();
                    C7555OooO0OO OooOO0o = this.o0000OO.eyd3OXAZgV.channelLogger;
                    ChannelLogger$ChannelLogLevel channelLogger$ChannelLogLevel = ChannelLogger$ChannelLogLevel.DEBUG;
                    OooOO0o.Wja3o2vx62(channelLogger$ChannelLogLevel, "Resolved address: {0}, config={1}", HISPj7KHQ7, ((o00000OO) this.o0000OOO).Wja3o2vx62());
                    ManagedChannelImpl$ResolutionState OoooO002 = this.o0000OO.eyd3OXAZgV.lastResolutionState;
                    ManagedChannelImpl$ResolutionState managedChannelImpl$ResolutionState2 = ManagedChannelImpl$ResolutionState.SUCCESS;
                    if (OoooO002 != managedChannelImpl$ResolutionState2) {
                        this.o0000OO.eyd3OXAZgV.channelLogger.Wja3o2vx62(ChannelLogger$ChannelLogLevel.INFO, "Address resolved: {0}", HISPj7KHQ7);
                        this.o0000OO.eyd3OXAZgV.lastResolutionState = managedChannelImpl$ResolutionState2;
                    }
                    C7617o000000o eyd3OXAZgV = ((o00000OO) this.o0000OOO).eyd3OXAZgV();
                    o00O000o o00o000o = (o00O000o) ((o00000OO) this.o0000OOO).Wja3o2vx62().Wja3o2vx62(o00O00O.HISPj7KHQ7);
                    C7616eyd3OXAZgV Wja3o2vx622 = ((o00000OO) this.o0000OOO).Wja3o2vx62();
                    C7614Wja3o2vx62 wja3o2vx62 = C7594OoooO00.HISPj7KHQ7;
                    C7594OoooO00 ooooO00 = (C7594OoooO00) Wja3o2vx622.Wja3o2vx62(wja3o2vx62);
                    C9671o000O0o o000o0o2 = (eyd3OXAZgV == null || eyd3OXAZgV.HISPj7KHQ7() == null) ? null : (C9671o000O0o) eyd3OXAZgV.HISPj7KHQ7();
                    C7622o0000oO Wja3o2vx623 = eyd3OXAZgV != null ? eyd3OXAZgV.Wja3o2vx62() : null;
                    if (!this.o0000OO.eyd3OXAZgV.lookUpServiceConfig) {
                        if (o000o0o2 != null) {
                            this.o0000OO.eyd3OXAZgV.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.INFO, "Service config from name resolver discarded by channel settings");
                        }
                        o000o0o = this.o0000OO.eyd3OXAZgV.defaultServiceConfig == null ? OooO00o.EMPTY_SERVICE_CONFIG : this.o0000OO.eyd3OXAZgV.defaultServiceConfig;
                        if (ooooO00 != null) {
                            this.o0000OO.eyd3OXAZgV.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.INFO, "Config selector from name resolver discarded by channel settings");
                        }
                        this.o0000OO.eyd3OXAZgV.realChannel.OooO0o0(o000o0o.Wja3o2vx62());
                    } else {
                        if (o000o0o2 != null) {
                            if (ooooO00 != null) {
                                this.o0000OO.eyd3OXAZgV.realChannel.OooO0o0(ooooO00);
                                if (o000o0o2.Wja3o2vx62() != null) {
                                    this.o0000OO.eyd3OXAZgV.channelLogger.HISPj7KHQ7(channelLogger$ChannelLogLevel, "Method configs in service config will be discarded due to presence ofconfig-selector");
                                }
                            } else {
                                this.o0000OO.eyd3OXAZgV.realChannel.OooO0o0(o000o0o2.Wja3o2vx62());
                            }
                        } else if (this.o0000OO.eyd3OXAZgV.defaultServiceConfig != null) {
                            o000o0o2 = this.o0000OO.eyd3OXAZgV.defaultServiceConfig;
                            this.o0000OO.eyd3OXAZgV.realChannel.OooO0o0(o000o0o2.Wja3o2vx62());
                            this.o0000OO.eyd3OXAZgV.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.INFO, "Received no service config, using default service config");
                        } else if (Wja3o2vx623 == null) {
                            o000o0o2 = OooO00o.EMPTY_SERVICE_CONFIG;
                            this.o0000OO.eyd3OXAZgV.realChannel.OooO0o0((C7594OoooO00) null);
                        } else if (!this.o0000OO.eyd3OXAZgV.serviceConfigUpdated) {
                            this.o0000OO.eyd3OXAZgV.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.INFO, "Fallback to error due to invalid first service config without default config");
                            this.o0000OO.HISPj7KHQ7(eyd3OXAZgV.Wja3o2vx62());
                            if (o00o000o != null) {
                                o00o000o.HISPj7KHQ7(eyd3OXAZgV.Wja3o2vx62());
                                return;
                            }
                            return;
                        } else {
                            o000o0o2 = this.o0000OO.eyd3OXAZgV.lastServiceConfig;
                        }
                        if (!o000o0o2.equals(this.o0000OO.eyd3OXAZgV.lastServiceConfig)) {
                            this.o0000OO.eyd3OXAZgV.channelLogger.Wja3o2vx62(ChannelLogger$ChannelLogLevel.INFO, "Service config changed{0}", o000o0o2 == OooO00o.EMPTY_SERVICE_CONFIG ? " to empty" : "");
                            this.o0000OO.eyd3OXAZgV.lastServiceConfig = o000o0o2;
                            this.o0000OO.eyd3OXAZgV.transportProvider.HISPj7KHQ7 = o000o0o2.R7N8DF4OVS();
                        }
                        try {
                            this.o0000OO.eyd3OXAZgV.serviceConfigUpdated = true;
                        } catch (RuntimeException e) {
                            Logger logger2 = OooO00o.eyd3OXAZgV;
                            Level level2 = Level.WARNING;
                            logger2.log(level2, d9.i.d + this.o0000OO.eyd3OXAZgV.Wja3o2vx62() + "] Unexpected exception from parsing service config", e);
                        }
                        o000o0o = o000o0o2;
                    }
                    C7616eyd3OXAZgV Wja3o2vx624 = ((o00000OO) this.o0000OOO).Wja3o2vx62();
                    C9657o0000Oo0 o0000oo02 = this.o0000OO;
                    if (o0000oo02.HISPj7KHQ7 == o0000oo02.eyd3OXAZgV.lbHelper) {
                        Wja3o2vx624.getClass();
                        C7551HISPj7KHQ7 hISPj7KHQ7 = new C7551HISPj7KHQ7(Wja3o2vx624);
                        hISPj7KHQ7.Wja3o2vx62(wja3o2vx62);
                        Map eyd3OXAZgV2 = o000o0o.eyd3OXAZgV();
                        if (eyd3OXAZgV2 != null) {
                            hISPj7KHQ7.eyd3OXAZgV(C7629ooOO.HISPj7KHQ7, eyd3OXAZgV2);
                            hISPj7KHQ7.HISPj7KHQ7();
                        }
                        C7616eyd3OXAZgV HISPj7KHQ72 = hISPj7KHQ7.HISPj7KHQ7();
                        HISPj7KHQ7 hISPj7KHQ72 = this.o0000OO.HISPj7KHQ7.HISPj7KHQ7;
                        C7608Oooooo0 oooooo0 = new C7608Oooooo0();
                        oooooo0.Wja3o2vx62(HISPj7KHQ7);
                        oooooo0.eyd3OXAZgV(HISPj7KHQ72);
                        oooooo0.DxDJysLV5r(o000o0o.DxDJysLV5r());
                        C7622o0000oO eyd3OXAZgV3 = hISPj7KHQ72.eyd3OXAZgV(oooooo0.HISPj7KHQ7());
                        if (o00o000o != null) {
                            o00o000o.HISPj7KHQ7(eyd3OXAZgV3);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
