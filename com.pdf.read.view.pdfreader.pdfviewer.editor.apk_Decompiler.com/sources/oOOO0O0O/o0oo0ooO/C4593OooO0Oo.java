package oOOO0O0O.o0Oo0OOo;

import android.view.View;
import android.widget.PopupWindow;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4207o00oO0o;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0OOo0O.oo000o;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooO0Oo  reason: case insensitive filesystem */
public final class C4593OooO0Oo implements C4207o00oO0o, View.OnClickListener, PopupWindow.OnDismissListener {
    public final /* synthetic */ C4603OooOOOo o0000OO0;

    public C4593OooO0Oo(C4603OooOOOo oooOOOo) {
        this.o0000OO0 = oooOOOo;
    }

    public final void OooOoO(oo000o oo000o) {
        boolean Wja3o2vx62 = oo000o.Wja3o2vx62(4, 5);
        C4603OooOOOo oooOOOo = this.o0000OO0;
        if (Wja3o2vx62) {
            oooOOOo.Oooo0oO();
        }
        if (oo000o.Wja3o2vx62(4, 5, 7)) {
            oooOOOo.Oooo();
        }
        if (oo000o.HISPj7KHQ7(8)) {
            oooOOOo.OoooO00();
        }
        if (oo000o.HISPj7KHQ7(9)) {
            oooOOOo.OoooO0O();
        }
        if (oo000o.Wja3o2vx62(8, 9, 11, 0, 16, 17, 13)) {
            oooOOOo.Oooo0o();
        }
        if (oo000o.Wja3o2vx62(11, 0)) {
            oooOOOo.OoooO();
        }
        if (oo000o.HISPj7KHQ7(12)) {
            oooOOOo.Oooo0oo();
        }
        if (oo000o.HISPj7KHQ7(2)) {
            oooOOOo.OoooOO0();
        }
    }

    public final void onClick(View view) {
        int i;
        C4603OooOOOo oooOOOo = this.o0000OO0;
        C4209o0ooOO0 SJowARcXwM = oooOOOo.player;
        if (SJowARcXwM != null) {
            oooOOOo.controlViewLayoutManager.OooOo0o();
            if (oooOOOo.nextButton == view) {
                ((C0501eyd3OXAZgV) SJowARcXwM).OooOOOo();
            } else if (oooOOOo.previousButton == view) {
                ((C0501eyd3OXAZgV) SJowARcXwM).OooOOo();
            } else if (oooOOOo.fastForwardButton == view) {
                if (((C4159OooOo0o) SJowARcXwM).o00Ooo() != 4) {
                    C0501eyd3OXAZgV eyd3oxazgv = (C0501eyd3OXAZgV) SJowARcXwM;
                    eyd3oxazgv.OooOOo0(((C4159OooOo0o) eyd3oxazgv).o0ooOO0());
                }
            } else if (oooOOOo.rewindButton == view) {
                C0501eyd3OXAZgV eyd3oxazgv2 = (C0501eyd3OXAZgV) SJowARcXwM;
                eyd3oxazgv2.OooOOo0(-((C4159OooOo0o) eyd3oxazgv2).o00oO0O());
            } else if (oooOOOo.playPauseButton == view) {
                C4159OooOo0o oooOo0o = (C4159OooOo0o) SJowARcXwM;
                int o00Ooo = oooOo0o.o00Ooo();
                if (o00Ooo == 1 || o00Ooo == 4 || !oooOo0o.o00O0O()) {
                    int o00Ooo2 = oooOo0o.o00Ooo();
                    if (o00Ooo2 == 1) {
                        oooOo0o.o000000O();
                    } else if (o00Ooo2 == 4) {
                        int OooooO0 = oooOo0o.OooooO0();
                        oooOo0o.o0000Oo();
                        oooOo0o.o00000O(C.TIME_UNSET, OooooO0, false);
                    }
                    oooOo0o.o00000oo(true);
                    return;
                }
                oooOo0o.o00000oo(false);
            } else if (oooOOOo.repeatToggleButton == view) {
                C4159OooOo0o oooOo0o2 = (C4159OooOo0o) SJowARcXwM;
                int oo000o = oooOo0o2.oo000o();
                int OooO0oo = oooOOOo.repeatToggleModes;
                int i2 = 1;
                while (true) {
                    if (i2 > 2) {
                        break;
                    }
                    i = (oo000o + i2) % 3;
                    if (i == 0) {
                        break;
                    }
                    if (i != 1) {
                        if (i == 2 && (OooO0oo & 2) != 0) {
                            break;
                        }
                    } else if ((OooO0oo & 1) != 0) {
                        break;
                    }
                    i2++;
                }
                oo000o = i;
                oooOo0o2.o0000O00(oo000o);
            } else if (oooOOOo.shuffleButton == view) {
                C4159OooOo0o oooOo0o3 = (C4159OooOo0o) SJowARcXwM;
                oooOo0o3.o0000oo(!oooOo0o3.o0ooOOo());
            } else if (oooOOOo.settingsButton == view) {
                oooOOOo.controlViewLayoutManager.OooOo0O();
                oooOOOo.OooOoOO(oooOOOo.settingsAdapter, oooOOOo.settingsButton);
            } else if (oooOOOo.playbackSpeedButton == view) {
                oooOOOo.controlViewLayoutManager.OooOo0O();
                oooOOOo.OooOoOO(oooOOOo.playbackSpeedAdapter, oooOOOo.playbackSpeedButton);
            } else if (oooOOOo.audioTrackButton == view) {
                oooOOOo.controlViewLayoutManager.OooOo0O();
                oooOOOo.OooOoOO(oooOOOo.audioTrackSelectionAdapter, oooOOOo.audioTrackButton);
            } else if (oooOOOo.subtitleButton == view) {
                oooOOOo.controlViewLayoutManager.OooOo0O();
                oooOOOo.OooOoOO(oooOOOo.textTrackSelectionAdapter, oooOOOo.subtitleButton);
            }
        }
    }

    public final void onDismiss() {
        C4603OooOOOo oooOOOo = this.o0000OO0;
        if (oooOOOo.needToHideBars) {
            oooOOOo.controlViewLayoutManager.OooOo0o();
        }
    }
}
