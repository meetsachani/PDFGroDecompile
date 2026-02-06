package oOOO0O0O.o00O0OOO;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.extractor.text.SubtitleDecoderException;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.foundation.controller.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import oOOO0O0O.o00O00.eyd3OXAZgV;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o.C1955R7N8DF4OVS;
import oOOO0O0O.o00O00o0.C1974OooOoOO;
import oOOO0O0O.o00O00o0.OooOo;
import oOOO0O0O.o00O00o0.Oooo0;
import oOOO0O0O.o00O00o0.o00O0O;
import oOOO0O0O.o00OO0o.C2257HISPj7KHQ7;
import oOOO0O0O.o00OO0o.C2261OooO0OO;
import oOOO0O0O.o00OO0o.C2262OooO0Oo;
import oOOO0O0O.o00OO0o.C2269OyIbF7L6XB;
import oOOO0O0O.o00OO0o.C2274eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class SJowARcXwM extends oOOO0O0O.o00O00o0.SJowARcXwM implements Handler.Callback {
    private static final int MSG_UPDATE_OUTPUT = 1;
    private static final int REPLACEMENT_STATE_NONE = 0;
    private static final int REPLACEMENT_STATE_SIGNAL_END_OF_STREAM = 1;
    private static final int REPLACEMENT_STATE_WAIT_END_OF_STREAM = 2;
    private static final String TAG = "TextRenderer";
    private final C2257HISPj7KHQ7 cueDecoder;
    private final C1930R7N8DF4OVS cueDecoderInputBuffer;
    private HISPj7KHQ7 cuesResolver;
    private int decoderReplacementState;
    private long finalStreamEndPositionUs;
    private final Oooo0 formatHolder;
    private boolean inputStreamEnded;
    private long lastRendererPositionUs;
    private boolean legacyDecodingEnabled;
    private C2262OooO0Oo nextSubtitle;
    private int nextSubtitleEventIndex;
    private C2261OooO0OO nextSubtitleInputBuffer;
    private final cWbN6pumKk output;
    private final Handler outputHandler;
    private boolean outputStreamEnded;
    private long outputStreamOffsetUs;
    private Wja3o2vx62 streamFormat;
    private C2262OooO0Oo subtitle;
    private C2269OyIbF7L6XB subtitleDecoder;
    private final R7N8DF4OVS subtitleDecoderFactory;
    private boolean waitingForKeyFrame;

    /* JADX WARNING: type inference failed for: r3v2, types: [oOOO0O0O.o00OO0o.HISPj7KHQ7, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v4, types: [java.lang.Object, oOOO0O0O.o00O00o0.Oooo0] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SJowARcXwM(OooOo oooOo, Looper looper) {
        super(3);
        Handler handler;
        BsUTWEAMAI bsUTWEAMAI = R7N8DF4OVS.HISPj7KHQ7;
        this.output = oooOo;
        if (looper == null) {
            handler = null;
        } else {
            int i = C1919OooOo0o.HISPj7KHQ7;
            handler = new Handler(looper, this);
        }
        this.outputHandler = handler;
        this.subtitleDecoderFactory = bsUTWEAMAI;
        this.cueDecoder = new Object();
        this.cueDecoderInputBuffer = new C1930R7N8DF4OVS(1);
        this.formatHolder = new Object();
        this.finalStreamEndPositionUs = C.TIME_UNSET;
        this.outputStreamOffsetUs = C.TIME_UNSET;
        this.lastRendererPositionUs = C.TIME_UNSET;
        this.legacyDecodingEnabled = false;
    }

    public final int BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        if (!Objects.equals(wja3o2vx62.OooO0o0, "application/x-media3-cues") && !((BsUTWEAMAI) this.subtitleDecoderFactory).Wja3o2vx62(wja3o2vx62)) {
            return C1886Oooo00O.cWbN6pumKk(wja3o2vx62.OooO0o0) ? o00O0O.SJowARcXwM(1, 0, 0, 0) : o00O0O.SJowARcXwM(0, 0, 0, 0);
        }
        return o00O0O.SJowARcXwM(wja3o2vx62.OooOoo0 == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void OooOo(long j, boolean z) {
        this.lastRendererPositionUs = j;
        HISPj7KHQ7 hISPj7KHQ7 = this.cuesResolver;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.clear();
        }
        OoooO00();
        this.inputStreamEnded = false;
        this.outputStreamEnded = false;
        this.finalStreamEndPositionUs = C.TIME_UNSET;
        Wja3o2vx62 wja3o2vx62 = this.streamFormat;
        if (wja3o2vx62 != null && !Objects.equals(wja3o2vx62.OooO0o0, "application/x-media3-cues")) {
            if (this.decoderReplacementState != 0) {
                OoooOO0();
                C2269OyIbF7L6XB oyIbF7L6XB = this.subtitleDecoder;
                oyIbF7L6XB.getClass();
                oyIbF7L6XB.release();
                this.subtitleDecoder = null;
                this.decoderReplacementState = 0;
                this.waitingForKeyFrame = true;
                R7N8DF4OVS r7n8df4ovs = this.subtitleDecoderFactory;
                Wja3o2vx62 wja3o2vx622 = this.streamFormat;
                wja3o2vx622.getClass();
                C2269OyIbF7L6XB HISPj7KHQ7 = ((BsUTWEAMAI) r7n8df4ovs).HISPj7KHQ7(wja3o2vx622);
                this.subtitleDecoder = HISPj7KHQ7;
                HISPj7KHQ7.HISPj7KHQ7(OooOO0());
                return;
            }
            OoooOO0();
            C2269OyIbF7L6XB oyIbF7L6XB2 = this.subtitleDecoder;
            oyIbF7L6XB2.getClass();
            oyIbF7L6XB2.flush();
            oyIbF7L6XB2.HISPj7KHQ7(OooOO0());
        }
    }

    public final void OooOo0O() {
        this.streamFormat = null;
        this.finalStreamEndPositionUs = C.TIME_UNSET;
        OoooO00();
        this.outputStreamOffsetUs = C.TIME_UNSET;
        this.lastRendererPositionUs = C.TIME_UNSET;
        if (this.subtitleDecoder != null) {
            OoooOO0();
            C2269OyIbF7L6XB oyIbF7L6XB = this.subtitleDecoder;
            oyIbF7L6XB.getClass();
            oyIbF7L6XB.release();
            this.subtitleDecoder = null;
            this.decoderReplacementState = 0;
        }
    }

    public final void OooOooO(Wja3o2vx62[] wja3o2vx62Arr, long j, long j2) {
        this.outputStreamOffsetUs = j2;
        Wja3o2vx62 wja3o2vx62 = wja3o2vx62Arr[0];
        this.streamFormat = wja3o2vx62;
        if (!Objects.equals(wja3o2vx62.OooO0o0, "application/x-media3-cues")) {
            Oooo();
            if (this.subtitleDecoder != null) {
                this.decoderReplacementState = 1;
                return;
            }
            this.waitingForKeyFrame = true;
            R7N8DF4OVS r7n8df4ovs = this.subtitleDecoderFactory;
            Wja3o2vx62 wja3o2vx622 = this.streamFormat;
            wja3o2vx622.getClass();
            C2269OyIbF7L6XB HISPj7KHQ7 = ((BsUTWEAMAI) r7n8df4ovs).HISPj7KHQ7(wja3o2vx622);
            this.subtitleDecoder = HISPj7KHQ7;
            HISPj7KHQ7.HISPj7KHQ7(OooOO0());
            return;
        }
        this.cuesResolver = this.streamFormat.OooOoO0 == 1 ? new eyd3OXAZgV() : new DxDJysLV5r();
    }

    public final void Oooo() {
        boolean z = this.legacyDecodingEnabled || Objects.equals(this.streamFormat.OooO0o0, MimeTypes.APPLICATION_CEA608) || Objects.equals(this.streamFormat.OooO0o0, MimeTypes.APPLICATION_MP4CEA608) || Objects.equals(this.streamFormat.OooO0o0, MimeTypes.APPLICATION_CEA708);
        C8253OooO0Oo.OooOOO(z, "Legacy decoding is disabled, can't handle " + this.streamFormat.OooO0o0 + " samples (expected application/x-media3-cues).");
    }

    public final void OoooO(eyd3OXAZgV eyd3oxazgv) {
        ((OooOo) this.output).o0000OO0.listeners.cWbN6pumKk(27, new C1955R7N8DF4OVS(eyd3oxazgv.HISPj7KHQ7, 1));
        C1974OooOoOO oooOoOO = ((OooOo) this.output).o0000OO0;
        oooOoOO.currentCueGroup = eyd3oxazgv;
        oooOoOO.listeners.cWbN6pumKk(27, new com.facebook.gamingservices.Wja3o2vx62(eyd3oxazgv, 10));
    }

    public final long OoooO0() {
        if (this.nextSubtitleEventIndex == -1) {
            return Long.MAX_VALUE;
        }
        this.subtitle.getClass();
        if (this.nextSubtitleEventIndex >= this.subtitle.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.subtitle.getEventTime(this.nextSubtitleEventIndex);
    }

    public final void OoooO00() {
        ImmutableList of = ImmutableList.of();
        OoooO0O(this.lastRendererPositionUs);
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(of);
        Handler handler = this.outputHandler;
        if (handler != null) {
            handler.obtainMessage(1, eyd3oxazgv).sendToTarget();
        } else {
            OoooO(eyd3oxazgv);
        }
    }

    public final long OoooO0O(long j) {
        boolean z = false;
        C8253OooO0Oo.OooOOO0(j != C.TIME_UNSET);
        if (this.outputStreamOffsetUs != C.TIME_UNSET) {
            z = true;
        }
        C8253OooO0Oo.OooOOO0(z);
        return j - this.outputStreamOffsetUs;
    }

    public final void OoooOO0() {
        this.nextSubtitleInputBuffer = null;
        this.nextSubtitleEventIndex = -1;
        C2262OooO0Oo oooO0Oo = this.subtitle;
        if (oooO0Oo != null) {
            oooO0Oo.BsUTWEAMAI();
            this.subtitle = null;
        }
        C2262OooO0Oo oooO0Oo2 = this.nextSubtitle;
        if (oooO0Oo2 != null) {
            oooO0Oo2.BsUTWEAMAI();
            this.nextSubtitle = null;
        }
    }

    public final String getName() {
        return TAG;
    }

    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            OoooO((eyd3OXAZgV) message.obj);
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

    public final void o000oOoO(long j) {
        C8253OooO0Oo.OooOOO0(OooOOoo());
        this.finalStreamEndPositionUs = j;
    }

    public final void render(long j, long j2) {
        boolean z;
        long j3;
        if (OooOOoo()) {
            long j4 = this.finalStreamEndPositionUs;
            if (j4 != C.TIME_UNSET && j >= j4) {
                OoooOO0();
                this.outputStreamEnded = true;
            }
        }
        if (!this.outputStreamEnded) {
            Wja3o2vx62 wja3o2vx62 = this.streamFormat;
            wja3o2vx62.getClass();
            int i = 0;
            if (Objects.equals(wja3o2vx62.OooO0o0, "application/x-media3-cues")) {
                this.cuesResolver.getClass();
                if (!this.inputStreamEnded && OooOooo(this.formatHolder, this.cueDecoderInputBuffer, 0) == -4) {
                    if (this.cueDecoderInputBuffer.eyd3OXAZgV(4)) {
                        this.inputStreamEnded = true;
                    } else {
                        this.cueDecoderInputBuffer.cWbN6pumKk();
                        ByteBuffer byteBuffer = this.cueDecoderInputBuffer.o0000OOO;
                        byteBuffer.getClass();
                        C2257HISPj7KHQ7 hISPj7KHQ7 = this.cueDecoder;
                        long j5 = this.cueDecoderInputBuffer.o0000Oo0;
                        byte[] array = byteBuffer.array();
                        int arrayOffset = byteBuffer.arrayOffset();
                        int limit = byteBuffer.limit();
                        hISPj7KHQ7.getClass();
                        Parcel obtain = Parcel.obtain();
                        obtain.unmarshall(array, arrayOffset, limit);
                        obtain.setDataPosition(0);
                        Bundle readBundle = obtain.readBundle(Bundle.class.getClassLoader());
                        obtain.recycle();
                        ArrayList parcelableArrayList = readBundle.getParcelableArrayList(a.q);
                        parcelableArrayList.getClass();
                        oOOO0O0O.o0Ooo.o00O0O builder = ImmutableList.builder();
                        while (i < parcelableArrayList.size()) {
                            Bundle bundle = (Bundle) parcelableArrayList.get(i);
                            bundle.getClass();
                            builder.Ooooo0o(oOOO0O0O.o00O00.Wja3o2vx62.HISPj7KHQ7(bundle));
                            i++;
                        }
                        C2274eyd3OXAZgV eyd3oxazgv = new C2274eyd3OXAZgV(builder.OoooooO(), j5, readBundle.getLong("d"));
                        this.cueDecoderInputBuffer.Wja3o2vx62();
                        i = this.cuesResolver.DxDJysLV5r(eyd3oxazgv, j);
                    }
                }
                long eyd3OXAZgV = this.cuesResolver.eyd3OXAZgV(this.lastRendererPositionUs);
                int i2 = (eyd3OXAZgV > Long.MIN_VALUE ? 1 : (eyd3OXAZgV == Long.MIN_VALUE ? 0 : -1));
                if (i2 == 0 && this.inputStreamEnded && i == 0) {
                    this.outputStreamEnded = true;
                }
                if (i2 != 0 && eyd3OXAZgV <= j) {
                    i = 1;
                }
                if (i != 0) {
                    ImmutableList HISPj7KHQ7 = this.cuesResolver.HISPj7KHQ7(j);
                    long Wja3o2vx62 = this.cuesResolver.Wja3o2vx62(j);
                    OoooO0O(Wja3o2vx62);
                    eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV(HISPj7KHQ7);
                    Handler handler = this.outputHandler;
                    if (handler != null) {
                        handler.obtainMessage(1, eyd3oxazgv2).sendToTarget();
                    } else {
                        OoooO(eyd3oxazgv2);
                    }
                    this.cuesResolver.BsUTWEAMAI(Wja3o2vx62);
                }
                this.lastRendererPositionUs = j;
                return;
            }
            Oooo();
            this.lastRendererPositionUs = j;
            if (this.nextSubtitle == null) {
                C2269OyIbF7L6XB oyIbF7L6XB = this.subtitleDecoder;
                oyIbF7L6XB.getClass();
                oyIbF7L6XB.setPositionUs(j);
                try {
                    C2269OyIbF7L6XB oyIbF7L6XB2 = this.subtitleDecoder;
                    oyIbF7L6XB2.getClass();
                    this.nextSubtitle = (C2262OooO0Oo) oyIbF7L6XB2.dequeueOutputBuffer();
                } catch (SubtitleDecoderException e) {
                    OooO.DxDJysLV5r(TAG, "Subtitle decoding failed. streamFormat=" + this.streamFormat, e);
                    OoooO00();
                    OoooOO0();
                    C2269OyIbF7L6XB oyIbF7L6XB3 = this.subtitleDecoder;
                    oyIbF7L6XB3.getClass();
                    oyIbF7L6XB3.release();
                    this.subtitleDecoder = null;
                    this.decoderReplacementState = 0;
                    this.waitingForKeyFrame = true;
                    R7N8DF4OVS r7n8df4ovs = this.subtitleDecoderFactory;
                    Wja3o2vx62 wja3o2vx622 = this.streamFormat;
                    wja3o2vx622.getClass();
                    C2269OyIbF7L6XB HISPj7KHQ72 = ((BsUTWEAMAI) r7n8df4ovs).HISPj7KHQ7(wja3o2vx622);
                    this.subtitleDecoder = HISPj7KHQ72;
                    HISPj7KHQ72.HISPj7KHQ7(OooOO0());
                    return;
                }
            }
            if (OooOOO0() == 2) {
                if (this.subtitle != null) {
                    long OoooO0 = OoooO0();
                    z = false;
                    while (OoooO0 <= j) {
                        this.nextSubtitleEventIndex++;
                        OoooO0 = OoooO0();
                        z = true;
                    }
                } else {
                    z = false;
                }
                C2262OooO0Oo oooO0Oo = this.nextSubtitle;
                if (oooO0Oo != null) {
                    if (oooO0Oo.eyd3OXAZgV(4)) {
                        if (!z && OoooO0() == Long.MAX_VALUE) {
                            if (this.decoderReplacementState == 2) {
                                OoooOO0();
                                C2269OyIbF7L6XB oyIbF7L6XB4 = this.subtitleDecoder;
                                oyIbF7L6XB4.getClass();
                                oyIbF7L6XB4.release();
                                this.subtitleDecoder = null;
                                this.decoderReplacementState = 0;
                                this.waitingForKeyFrame = true;
                                R7N8DF4OVS r7n8df4ovs2 = this.subtitleDecoderFactory;
                                Wja3o2vx62 wja3o2vx623 = this.streamFormat;
                                wja3o2vx623.getClass();
                                C2269OyIbF7L6XB HISPj7KHQ73 = ((BsUTWEAMAI) r7n8df4ovs2).HISPj7KHQ7(wja3o2vx623);
                                this.subtitleDecoder = HISPj7KHQ73;
                                HISPj7KHQ73.HISPj7KHQ7(OooOO0());
                            } else {
                                OoooOO0();
                                this.outputStreamEnded = true;
                            }
                        }
                    } else if (oooO0Oo.o0000OO0 <= j) {
                        C2262OooO0Oo oooO0Oo2 = this.subtitle;
                        if (oooO0Oo2 != null) {
                            oooO0Oo2.BsUTWEAMAI();
                        }
                        this.nextSubtitleEventIndex = oooO0Oo.getNextEventTimeIndex(j);
                        this.subtitle = oooO0Oo;
                        this.nextSubtitle = null;
                        z = true;
                    }
                }
                if (z) {
                    this.subtitle.getClass();
                    int nextEventTimeIndex = this.subtitle.getNextEventTimeIndex(j);
                    if (nextEventTimeIndex == 0 || this.subtitle.getEventTimeCount() == 0) {
                        j3 = this.subtitle.o0000OO0;
                    } else if (nextEventTimeIndex == -1) {
                        C2262OooO0Oo oooO0Oo3 = this.subtitle;
                        j3 = oooO0Oo3.getEventTime(oooO0Oo3.getEventTimeCount() - 1);
                    } else {
                        j3 = this.subtitle.getEventTime(nextEventTimeIndex - 1);
                    }
                    OoooO0O(j3);
                    eyd3OXAZgV eyd3oxazgv3 = new eyd3OXAZgV(this.subtitle.getCues(j));
                    Handler handler2 = this.outputHandler;
                    if (handler2 != null) {
                        handler2.obtainMessage(1, eyd3oxazgv3).sendToTarget();
                    } else {
                        OoooO(eyd3oxazgv3);
                    }
                }
                if (this.decoderReplacementState != 2) {
                    while (!this.inputStreamEnded) {
                        try {
                            C2261OooO0OO oooO0OO = this.nextSubtitleInputBuffer;
                            if (oooO0OO == null) {
                                C2269OyIbF7L6XB oyIbF7L6XB5 = this.subtitleDecoder;
                                oyIbF7L6XB5.getClass();
                                oooO0OO = (C2261OooO0OO) oyIbF7L6XB5.dequeueInputBuffer();
                                if (oooO0OO != null) {
                                    this.nextSubtitleInputBuffer = oooO0OO;
                                } else {
                                    return;
                                }
                            }
                            if (this.decoderReplacementState == 1) {
                                oooO0OO.DxDJysLV5r(4);
                                C2269OyIbF7L6XB oyIbF7L6XB6 = this.subtitleDecoder;
                                oyIbF7L6XB6.getClass();
                                oyIbF7L6XB6.Wja3o2vx62(oooO0OO);
                                this.nextSubtitleInputBuffer = null;
                                this.decoderReplacementState = 2;
                                return;
                            }
                            int OooOooo = OooOooo(this.formatHolder, oooO0OO, 0);
                            if (OooOooo == -4) {
                                if (oooO0OO.eyd3OXAZgV(4)) {
                                    this.inputStreamEnded = true;
                                    this.waitingForKeyFrame = false;
                                } else {
                                    Wja3o2vx62 wja3o2vx624 = this.formatHolder.Wja3o2vx62;
                                    if (wja3o2vx624 != null) {
                                        oooO0OO.o0000OoO = wja3o2vx624.OooOO0;
                                        oooO0OO.cWbN6pumKk();
                                        this.waitingForKeyFrame &= !oooO0OO.eyd3OXAZgV(1);
                                    } else {
                                        return;
                                    }
                                }
                                if (!this.waitingForKeyFrame) {
                                    C2269OyIbF7L6XB oyIbF7L6XB7 = this.subtitleDecoder;
                                    oyIbF7L6XB7.getClass();
                                    oyIbF7L6XB7.Wja3o2vx62(oooO0OO);
                                    this.nextSubtitleInputBuffer = null;
                                }
                            } else if (OooOooo == -3) {
                                return;
                            }
                        } catch (SubtitleDecoderException e2) {
                            OooO.DxDJysLV5r(TAG, "Subtitle decoding failed. streamFormat=" + this.streamFormat, e2);
                            OoooO00();
                            OoooOO0();
                            C2269OyIbF7L6XB oyIbF7L6XB8 = this.subtitleDecoder;
                            oyIbF7L6XB8.getClass();
                            oyIbF7L6XB8.release();
                            this.subtitleDecoder = null;
                            this.decoderReplacementState = 0;
                            this.waitingForKeyFrame = true;
                            R7N8DF4OVS r7n8df4ovs3 = this.subtitleDecoderFactory;
                            Wja3o2vx62 wja3o2vx625 = this.streamFormat;
                            wja3o2vx625.getClass();
                            C2269OyIbF7L6XB HISPj7KHQ74 = ((BsUTWEAMAI) r7n8df4ovs3).HISPj7KHQ7(wja3o2vx625);
                            this.subtitleDecoder = HISPj7KHQ74;
                            HISPj7KHQ74.HISPj7KHQ7(OooOO0());
                            return;
                        }
                    }
                }
            }
        }
    }
}
