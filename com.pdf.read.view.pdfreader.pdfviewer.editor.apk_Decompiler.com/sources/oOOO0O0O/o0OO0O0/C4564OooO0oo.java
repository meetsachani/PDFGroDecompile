package oOOO0O0O.o0Oo0O0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00o.C1955R7N8DF4OVS;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4168Oooo00O;
import oOOO0O0O.o0OOo0O.C4197SJowARcXwM;
import oOOO0O0O.o0OOo0O.OooOo00;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o000OOo;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0O0.OooO0oo  reason: case insensitive filesystem */
public final class C4564OooO0oo extends C4197SJowARcXwM implements Handler.Callback {
    private static final int MSG_UPDATE_OUTPUT = 0;
    private static final int REPLACEMENT_STATE_NONE = 0;
    private static final int REPLACEMENT_STATE_SIGNAL_END_OF_STREAM = 1;
    private static final int REPLACEMENT_STATE_WAIT_END_OF_STREAM = 2;
    private static final String TAG = "TextRenderer";
    @Nullable
    private OooO0O0 decoder;
    private final OooO0OO decoderFactory;
    private int decoderReplacementState;
    private long finalStreamEndPositionUs;
    private final C4168Oooo00O formatHolder;
    private boolean inputStreamEnded;
    private long lastRendererPositionUs;
    @Nullable
    private C4562OooO0o0 nextInputBuffer;
    @Nullable
    private OooO0o nextSubtitle;
    private int nextSubtitleEventIndex;
    private final C4563OooO0oO output;
    @Nullable
    private final Handler outputHandler;
    private boolean outputStreamEnded;
    private long outputStreamOffsetUs;
    @Nullable
    private Oooo000 streamFormat;
    @Nullable
    private OooO0o subtitle;
    private boolean waitingForKeyFrame;

    /* JADX WARNING: type inference failed for: r3v2, types: [oOOO0O0O.o0OOo0O.Oooo00O, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4564OooO0oo(OooOo00 oooOo00, Looper looper) {
        super(3);
        Handler handler;
        C4456OooO0O0 oooO0O0 = OooO0OO.OooOOo0;
        this.output = oooOo00;
        if (looper == null) {
            handler = null;
        } else {
            int i = C4650Oooo0o0.HISPj7KHQ7;
            handler = new Handler(looper, this);
        }
        this.outputHandler = handler;
        this.decoderFactory = oooO0O0;
        this.formatHolder = new Object();
        this.finalStreamEndPositionUs = C.TIME_UNSET;
        this.outputStreamOffsetUs = C.TIME_UNSET;
        this.lastRendererPositionUs = C.TIME_UNSET;
    }

    public final int DxDJysLV5r(Oooo000 oooo000) {
        if (!((C4456OooO0O0) this.decoderFactory).OooOoo(oooo000)) {
            return oOOO0O0O.o0Oo0Oo.OooOo00.SJowARcXwM(oooo000.o0000oO0) ? o000OOo.BsUTWEAMAI(1, 0, 0) : o000OOo.BsUTWEAMAI(0, 0, 0);
        }
        return o000OOo.BsUTWEAMAI(oooo000.o000O0oO == 0 ? 4 : 2, 0, 0);
    }

    public final void OooOOOO() {
        this.streamFormat = null;
        this.finalStreamEndPositionUs = C.TIME_UNSET;
        OooOooO();
        this.outputStreamOffsetUs = C.TIME_UNSET;
        this.lastRendererPositionUs = C.TIME_UNSET;
        Oooo00o();
        OooO0O0 oooO0O0 = this.decoder;
        oooO0O0.getClass();
        oooO0O0.release();
        this.decoder = null;
        this.decoderReplacementState = 0;
    }

    public final void OooOOo0(long j, boolean z) {
        this.lastRendererPositionUs = j;
        OooOooO();
        this.inputStreamEnded = false;
        this.outputStreamEnded = false;
        this.finalStreamEndPositionUs = C.TIME_UNSET;
        if (this.decoderReplacementState != 0) {
            Oooo00o();
            OooO0O0 oooO0O0 = this.decoder;
            oooO0O0.getClass();
            oooO0O0.release();
            this.decoder = null;
            this.decoderReplacementState = 0;
            this.waitingForKeyFrame = true;
            OooO0OO oooO0OO = this.decoderFactory;
            Oooo000 oooo000 = this.streamFormat;
            oooo000.getClass();
            this.decoder = ((C4456OooO0O0) oooO0OO).OooO0Oo(oooo000);
            return;
        }
        Oooo00o();
        OooO0O0 oooO0O02 = this.decoder;
        oooO0O02.getClass();
        oooO0O02.flush();
    }

    public final void OooOo0(Oooo000[] oooo000Arr, long j, long j2) {
        this.outputStreamOffsetUs = j2;
        Oooo000 oooo000 = oooo000Arr[0];
        this.streamFormat = oooo000;
        if (this.decoder != null) {
            this.decoderReplacementState = 1;
            return;
        }
        this.waitingForKeyFrame = true;
        OooO0OO oooO0OO = this.decoderFactory;
        oooo000.getClass();
        this.decoder = ((C4456OooO0O0) oooO0OO).OooO0Oo(oooo000);
    }

    public final void OooOooO() {
        C4558BsUTWEAMAI bsUTWEAMAI = new C4558BsUTWEAMAI(ImmutableList.of(), Oooo000(this.lastRendererPositionUs));
        Handler handler = this.outputHandler;
        if (handler != null) {
            handler.obtainMessage(0, bsUTWEAMAI).sendToTarget();
        } else {
            Oooo00O(bsUTWEAMAI);
        }
    }

    public final long OooOooo() {
        if (this.nextSubtitleEventIndex == -1) {
            return Long.MAX_VALUE;
        }
        this.subtitle.getClass();
        if (this.nextSubtitleEventIndex >= this.subtitle.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.subtitle.getEventTime(this.nextSubtitleEventIndex);
    }

    public final void Oooo0(long j) {
        C3607eyd3OXAZgV.OooO0Oo(OooOO0o());
        this.finalStreamEndPositionUs = j;
    }

    public final long Oooo000(long j) {
        boolean z = false;
        C3607eyd3OXAZgV.OooO0Oo(j != C.TIME_UNSET);
        if (this.outputStreamOffsetUs != C.TIME_UNSET) {
            z = true;
        }
        C3607eyd3OXAZgV.OooO0Oo(z);
        return j - this.outputStreamOffsetUs;
    }

    public final void Oooo00O(C4558BsUTWEAMAI bsUTWEAMAI) {
        ((OooOo00) this.output).o0000OO0.listeners.SJowARcXwM(27, new C1955R7N8DF4OVS(bsUTWEAMAI.o0000OO0, 3));
        C4159OooOo0o oooOo0o = ((OooOo00) this.output).o0000OO0;
        oooOo0o.currentCueGroup = bsUTWEAMAI;
        oooOo0o.listeners.SJowARcXwM(27, new R7N8DF4OVS(bsUTWEAMAI, 16));
    }

    public final void Oooo00o() {
        this.nextInputBuffer = null;
        this.nextSubtitleEventIndex = -1;
        OooO0o oooO0o = this.subtitle;
        if (oooO0o != null) {
            oooO0o.R7N8DF4OVS();
            this.subtitle = null;
        }
        OooO0o oooO0o2 = this.nextSubtitle;
        if (oooO0o2 != null) {
            oooO0o2.R7N8DF4OVS();
            this.nextSubtitle = null;
        }
    }

    public final String getName() {
        return TAG;
    }

    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            Oooo00O((C4558BsUTWEAMAI) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    public final boolean isEnded() {
        return this.outputStreamEnded;
    }

    public final boolean isReady() {
        return true;
    }

    public final void render(long j, long j2) {
        boolean z;
        long j3;
        this.lastRendererPositionUs = j;
        if (OooOO0o()) {
            long j4 = this.finalStreamEndPositionUs;
            if (j4 != C.TIME_UNSET && j >= j4) {
                Oooo00o();
                this.outputStreamEnded = true;
            }
        }
        if (!this.outputStreamEnded) {
            if (this.nextSubtitle == null) {
                OooO0O0 oooO0O0 = this.decoder;
                oooO0O0.getClass();
                oooO0O0.setPositionUs(j);
                try {
                    OooO0O0 oooO0O02 = this.decoder;
                    oooO0O02.getClass();
                    this.nextSubtitle = (OooO0o) oooO0O02.dequeueOutputBuffer();
                } catch (SubtitleDecoderException e) {
                    C4632OooOOOo.DxDJysLV5r(TAG, "Subtitle decoding failed. streamFormat=" + this.streamFormat, e);
                    OooOooO();
                    Oooo00o();
                    OooO0O0 oooO0O03 = this.decoder;
                    oooO0O03.getClass();
                    oooO0O03.release();
                    this.decoder = null;
                    this.decoderReplacementState = 0;
                    this.waitingForKeyFrame = true;
                    OooO0OO oooO0OO = this.decoderFactory;
                    Oooo000 oooo000 = this.streamFormat;
                    oooo000.getClass();
                    this.decoder = ((C4456OooO0O0) oooO0OO).OooO0Oo(oooo000);
                    return;
                }
            }
            if (OooO0o() == 2) {
                if (this.subtitle != null) {
                    long OooOooo = OooOooo();
                    z = false;
                    while (OooOooo <= j) {
                        this.nextSubtitleEventIndex++;
                        OooOooo = OooOooo();
                        z = true;
                    }
                } else {
                    z = false;
                }
                OooO0o oooO0o = this.nextSubtitle;
                if (oooO0o != null) {
                    if (oooO0o.DxDJysLV5r(4)) {
                        if (!z && OooOooo() == Long.MAX_VALUE) {
                            if (this.decoderReplacementState == 2) {
                                Oooo00o();
                                OooO0O0 oooO0O04 = this.decoder;
                                oooO0O04.getClass();
                                oooO0O04.release();
                                this.decoder = null;
                                this.decoderReplacementState = 0;
                                this.waitingForKeyFrame = true;
                                OooO0OO oooO0OO2 = this.decoderFactory;
                                Oooo000 oooo0002 = this.streamFormat;
                                oooo0002.getClass();
                                this.decoder = ((C4456OooO0O0) oooO0OO2).OooO0Oo(oooo0002);
                            } else {
                                Oooo00o();
                                this.outputStreamEnded = true;
                            }
                        }
                    } else if (oooO0o.o0000OO0 <= j) {
                        OooO0o oooO0o2 = this.subtitle;
                        if (oooO0o2 != null) {
                            oooO0o2.R7N8DF4OVS();
                        }
                        this.nextSubtitleEventIndex = oooO0o.getNextEventTimeIndex(j);
                        this.subtitle = oooO0o;
                        this.nextSubtitle = null;
                        z = true;
                    }
                }
                if (z) {
                    this.subtitle.getClass();
                    int nextEventTimeIndex = this.subtitle.getNextEventTimeIndex(j);
                    if (nextEventTimeIndex == 0) {
                        j3 = this.subtitle.o0000OO0;
                    } else if (nextEventTimeIndex == -1) {
                        OooO0o oooO0o3 = this.subtitle;
                        j3 = oooO0o3.getEventTime(oooO0o3.getEventTimeCount() - 1);
                    } else {
                        j3 = this.subtitle.getEventTime(nextEventTimeIndex - 1);
                    }
                    C4558BsUTWEAMAI bsUTWEAMAI = new C4558BsUTWEAMAI(this.subtitle.getCues(j), Oooo000(j3));
                    Handler handler = this.outputHandler;
                    if (handler != null) {
                        handler.obtainMessage(0, bsUTWEAMAI).sendToTarget();
                    } else {
                        Oooo00O(bsUTWEAMAI);
                    }
                }
                if (this.decoderReplacementState != 2) {
                    while (!this.inputStreamEnded) {
                        try {
                            C4562OooO0o0 oooO0o0 = this.nextInputBuffer;
                            if (oooO0o0 == null) {
                                OooO0O0 oooO0O05 = this.decoder;
                                oooO0O05.getClass();
                                oooO0o0 = (C4562OooO0o0) oooO0O05.dequeueInputBuffer();
                                if (oooO0o0 != null) {
                                    this.nextInputBuffer = oooO0o0;
                                } else {
                                    return;
                                }
                            }
                            if (this.decoderReplacementState == 1) {
                                oooO0o0.BsUTWEAMAI(4);
                                OooO0O0 oooO0O06 = this.decoder;
                                oooO0O06.getClass();
                                oooO0O06.HISPj7KHQ7(oooO0o0);
                                this.nextInputBuffer = null;
                                this.decoderReplacementState = 2;
                                return;
                            }
                            int OooOo0O = OooOo0O(this.formatHolder, oooO0o0, 0);
                            if (OooOo0O == -4) {
                                if (oooO0o0.DxDJysLV5r(4)) {
                                    this.inputStreamEnded = true;
                                    this.waitingForKeyFrame = false;
                                } else {
                                    Oooo000 oooo0003 = this.formatHolder.Wja3o2vx62;
                                    if (oooo0003 != null) {
                                        oooO0o0.o0000Oo = oooo0003.o0000ooO;
                                        oooO0o0.SJowARcXwM();
                                        this.waitingForKeyFrame &= !oooO0o0.DxDJysLV5r(1);
                                    } else {
                                        return;
                                    }
                                }
                                if (!this.waitingForKeyFrame) {
                                    OooO0O0 oooO0O07 = this.decoder;
                                    oooO0O07.getClass();
                                    oooO0O07.HISPj7KHQ7(oooO0o0);
                                    this.nextInputBuffer = null;
                                }
                            } else if (OooOo0O == -3) {
                                return;
                            }
                        } catch (SubtitleDecoderException e2) {
                            C4632OooOOOo.DxDJysLV5r(TAG, "Subtitle decoding failed. streamFormat=" + this.streamFormat, e2);
                            OooOooO();
                            Oooo00o();
                            OooO0O0 oooO0O08 = this.decoder;
                            oooO0O08.getClass();
                            oooO0O08.release();
                            this.decoder = null;
                            this.decoderReplacementState = 0;
                            this.waitingForKeyFrame = true;
                            OooO0OO oooO0OO3 = this.decoderFactory;
                            Oooo000 oooo0004 = this.streamFormat;
                            oooo0004.getClass();
                            this.decoder = ((C4456OooO0O0) oooO0OO3).OooO0Oo(oooo0004);
                            return;
                        }
                    }
                }
            }
        }
    }
}
