package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.g;
import com.mbridge.msdk.video.signal.j;
import com.mbridge.msdk.videocommon.download.a;
import com.mbridge.msdk.videocommon.entity.c;

public class n extends o {
    private boolean A = false;
    private int B;
    private boolean C = false;
    private MBridgeVideoView.u D;
    private IJSFactory x;
    private int y;
    private boolean z = false;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(IJSFactory iJSFactory, CampaignEx campaignEx, c cVar, a aVar, String str, String str2, int i, int i2, com.mbridge.msdk.video.module.listener.a aVar2, int i3, boolean z2, int i4) {
        super(campaignEx, cVar, aVar, str, str2, aVar2, i3, z2);
        IJSFactory iJSFactory2 = iJSFactory;
        this.x = iJSFactory2;
        this.y = i;
        this.z = i2 == 0;
        this.B = i4;
        if (iJSFactory2 == null) {
            this.a = false;
        }
    }

    public void a(int i, Object obj) {
        int i2;
        int i3 = i;
        Object obj2 = obj;
        if (this.a) {
            String str = "";
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 5) {
                        int i4 = 6;
                        if (i3 != 6) {
                            if (i3 != 8) {
                                if (i3 != 20) {
                                    if (i3 != 114) {
                                        if (i3 != 116) {
                                            switch (i3) {
                                                case 10:
                                                    this.C = true;
                                                    this.x.getJSNotifyProxy().a(0);
                                                    break;
                                                case 11:
                                                case 12:
                                                    this.x.getJSVideoModule().videoOperate(3);
                                                    if (this.f6136b.getVideo_end_type() == 3) {
                                                        this.x.getJSVideoModule().setVisible(0);
                                                    } else if (this.f6136b.getAdSpaceT() != 2) {
                                                        this.x.getJSVideoModule().setVisible(8);
                                                    }
                                                    if (i3 == 12) {
                                                        k();
                                                        i2 = 2;
                                                    } else {
                                                        i2 = 1;
                                                    }
                                                    this.x.getJSNotifyProxy().a(i2);
                                                    if (this.x.getJSCommon().i() == 2) {
                                                        this.x.getJSVideoModule().setVisible(0);
                                                        j jSVideoModule = this.x.getJSVideoModule();
                                                        this.x.getJSContainerModule().showMiniCard(jSVideoModule.getBorderViewTop(), jSVideoModule.getBorderViewLeft(), jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                                                    } else if (i3 == 12) {
                                                        if (this.B == 1) {
                                                            if (this.f6136b.getAdSpaceT() != 2) {
                                                                this.x.getJSContainerModule().showEndcard(this.f6136b.getVideo_end_type());
                                                            } else {
                                                                this.x.getJSContainerModule().showVideoEndCover();
                                                            }
                                                        }
                                                    } else if (this.f6136b.getAdSpaceT() != 2) {
                                                        this.x.getJSContainerModule().showEndcard(this.f6136b.getVideo_end_type());
                                                    } else {
                                                        this.x.getJSContainerModule().showVideoEndCover();
                                                    }
                                                    this.x.getJSVideoModule().dismissAllAlert();
                                                    if (i3 == 12 && !this.C && this.B == 1) {
                                                        k();
                                                        j();
                                                        h();
                                                        i();
                                                        if (q0.a().a("i_l_s_t_r_i", false) && !this.A) {
                                                            this.A = true;
                                                            MBridgeVideoView.u uVar = this.D;
                                                            if (uVar != null) {
                                                                uVar.a();
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                case 13:
                                                    if (!this.x.getJSVideoModule().isH5Canvas()) {
                                                        this.x.getJSVideoModule().closeVideoOperate(0, 2);
                                                    }
                                                    this.x.getJSNotifyProxy().a(-1);
                                                    break;
                                                case 14:
                                                    if (!this.z) {
                                                        this.x.getJSVideoModule().closeVideoOperate(0, 1);
                                                        break;
                                                    }
                                                    break;
                                                case 15:
                                                    if (obj2 != null && (obj2 instanceof MBridgeVideoView.v)) {
                                                        this.z = true;
                                                        this.x.getJSNotifyProxy().a((MBridgeVideoView.v) obj2);
                                                        break;
                                                    }
                                                default:
                                                    switch (i3) {
                                                        case INVALID_RI_ENDPOINT_VALUE:
                                                        case INVALID_LOG_ERROR_ENDPOINT_VALUE:
                                                            g jSNotifyProxy = this.x.getJSNotifyProxy();
                                                            if (i3 == 123) {
                                                                i4 = 7;
                                                            }
                                                            jSNotifyProxy.a(i4, str);
                                                            break;
                                                        case INVALID_METRICS_ENDPOINT_VALUE:
                                                            this.x.getJSContainerModule().hideAlertWebview();
                                                            break;
                                                    }
                                            }
                                        } else {
                                            j jSVideoModule2 = this.x.getJSVideoModule();
                                            this.x.getJSContainerModule().configurationChanged(jSVideoModule2.getBorderViewWidth(), jSVideoModule2.getBorderViewHeight(), jSVideoModule2.getBorderViewRadius());
                                        }
                                    } else if (this.x.getJSCommon().i() == 2) {
                                        j jSVideoModule3 = this.x.getJSVideoModule();
                                        this.x.getJSContainerModule().showMiniCard(jSVideoModule3.getBorderViewTop(), jSVideoModule3.getBorderViewLeft(), jSVideoModule3.getBorderViewWidth(), jSVideoModule3.getBorderViewHeight(), jSVideoModule3.getBorderViewRadius());
                                    }
                                } else if (q0.a().a("i_l_s_t_r_i", false) && (obj2 instanceof MBridgeVideoView.u)) {
                                    this.D = (MBridgeVideoView.u) obj2;
                                }
                            } else if (!this.x.getJSContainerModule().showAlertWebView()) {
                                this.x.getJSVideoModule().showAlertView();
                            } else {
                                this.x.getJSVideoModule().alertWebViewShowed();
                            }
                        }
                    } else if (obj2 != null && (obj2 instanceof Integer)) {
                        Integer num = ((Integer) obj2).intValue() == 1 ? 2 : 1;
                        this.x.getJSVideoModule().soundOperate(num.intValue(), -1);
                        this.x.getJSNotifyProxy().a(5, num + str);
                    }
                }
                this.x.getJSVideoModule().dismissAllAlert();
                if (i3 == 2) {
                    this.x.getJSNotifyProxy().a(2, str);
                }
                this.x.getJSVideoModule().videoOperate(3);
                if (this.x.getJSCommon().i() != 2) {
                    if (this.f6136b.getVideo_end_type() != 3) {
                        this.x.getJSVideoModule().setVisible(8);
                    } else {
                        this.x.getJSVideoModule().setVisible(0);
                    }
                    if (this.y == 2 && !this.x.getJSContainerModule().endCardShowing() && this.f6136b.getAdSpaceT() != 2) {
                        this.x.getJSContainerModule().showEndcard(this.f6136b.getVideo_end_type());
                        this.x.getJSNotifyProxy().a(1);
                    }
                }
                i3 = 16;
                this.x.getJSNotifyProxy().a(1);
            } else if (!this.x.getJSContainerModule().endCardShowing()) {
                g jSNotifyProxy2 = this.x.getJSNotifyProxy();
                if (obj2 != null) {
                    str = obj.toString();
                }
                jSNotifyProxy2.a(1, str);
            }
        }
        super.a(i3, obj2);
    }
}
