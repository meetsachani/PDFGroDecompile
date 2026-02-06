package oOOO0O0O.o00O0O0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.Metadata;
import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o00O000.C1884OooOooo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o0.C1974OooOoOO;
import oOOO0O0O.o00O00o0.OooOo;
import oOOO0O0O.o00O00o0.Oooo0;
import oOOO0O0O.o00O00o0.SJowARcXwM;
import oOOO0O0O.o00O00o0.o00O0O;
import oOOO0O0O.o00O0oOO.C2239HISPj7KHQ7;
import oOOO0O0O.o00O0oOO.C2240Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class eyd3OXAZgV extends SJowARcXwM implements Handler.Callback {
    private static final int MSG_INVOKE_RENDERER = 1;
    private static final String TAG = "MetadataRenderer";
    private final C2240Wja3o2vx62 buffer;
    private C2239HISPj7KHQ7 decoder;
    private final HISPj7KHQ7 decoderFactory;
    private boolean inputStreamEnded;
    private final Wja3o2vx62 output;
    private final Handler outputHandler;
    private final boolean outputMetadataEarly;
    private boolean outputStreamEnded;
    private long outputStreamOffsetUs;
    private Metadata pendingMetadata;
    private long subsampleOffsetUs;

    /* JADX WARNING: type inference failed for: r3v3, types: [oOOO0O0O.o00O00Oo.R7N8DF4OVS, oOOO0O0O.o00O0oOO.Wja3o2vx62] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(OooOo oooOo, Looper looper) {
        super(5);
        Handler handler;
        C1303OooOO0o oooOO0o = HISPj7KHQ7.OooO00o;
        this.output = oooOo;
        if (looper == null) {
            handler = null;
        } else {
            int i = C1919OooOo0o.HISPj7KHQ7;
            handler = new Handler(looper, this);
        }
        this.outputHandler = handler;
        this.decoderFactory = oooOO0o;
        this.outputMetadataEarly = false;
        this.buffer = new C1930R7N8DF4OVS(1);
        this.outputStreamOffsetUs = C.TIME_UNSET;
    }

    public final int BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        if (!((C1303OooOO0o) this.decoderFactory).OooOO0O(wja3o2vx62)) {
            return o00O0O.SJowARcXwM(0, 0, 0, 0);
        }
        return o00O0O.SJowARcXwM(wja3o2vx62.OooOoo0 == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void OooOo(long j, boolean z) {
        this.pendingMetadata = null;
        this.inputStreamEnded = false;
        this.outputStreamEnded = false;
    }

    public final void OooOo0O() {
        this.pendingMetadata = null;
        this.decoder = null;
        this.outputStreamOffsetUs = C.TIME_UNSET;
    }

    public final void OooOooO(Wja3o2vx62[] wja3o2vx62Arr, long j, long j2) {
        this.decoder = ((C1303OooOO0o) this.decoderFactory).OooO0o(wja3o2vx62Arr[0]);
        Metadata metadata = this.pendingMetadata;
        if (metadata != null) {
            this.pendingMetadata = metadata.BsUTWEAMAI((metadata.o0000OO0 + this.outputStreamOffsetUs) - j2);
        }
        this.outputStreamOffsetUs = j2;
    }

    public final void Oooo(Metadata metadata, ArrayList arrayList) {
        for (int i = 0; i < metadata.cWbN6pumKk(); i++) {
            Wja3o2vx62 Wja3o2vx62 = metadata.R7N8DF4OVS(i).Wja3o2vx62();
            if (Wja3o2vx62 == null || !((C1303OooOO0o) this.decoderFactory).OooOO0O(Wja3o2vx62)) {
                arrayList.add(metadata.R7N8DF4OVS(i));
            } else {
                oOOO0O0O.oOOO0OO0.Wja3o2vx62 OooO0o = ((C1303OooOO0o) this.decoderFactory).OooO0o(Wja3o2vx62);
                byte[] DxDJysLV5r = metadata.R7N8DF4OVS(i).DxDJysLV5r();
                DxDJysLV5r.getClass();
                this.buffer.Wja3o2vx62();
                this.buffer.R7N8DF4OVS(DxDJysLV5r.length);
                this.buffer.o0000OOO.put(DxDJysLV5r);
                this.buffer.cWbN6pumKk();
                Metadata OooOOOO = OooO0o.OooOOOO(this.buffer);
                if (OooOOOO != null) {
                    Oooo(OooOOOO, arrayList);
                }
            }
        }
    }

    public final void OoooO0(Metadata metadata) {
        OooOo oooOo = (OooOo) this.output;
        C1974OooOoOO oooOoOO = oooOo.o0000OO0;
        C1884OooOooo OooOoo0 = oooOoOO.staticAndDynamicMediaMetadata;
        OooOoo0.getClass();
        androidx.media3.common.eyd3OXAZgV eyd3oxazgv = new androidx.media3.common.eyd3OXAZgV(OooOoo0);
        for (int i = 0; i < metadata.cWbN6pumKk(); i++) {
            metadata.R7N8DF4OVS(i).Oooo0o0(eyd3oxazgv);
        }
        oooOoOO.staticAndDynamicMediaMetadata = new C1884OooOooo(eyd3oxazgv);
        C1884OooOooo Oooo0oo = oooOoOO.Oooo0oo();
        if (!Oooo0oo.equals(oooOoOO.mediaMetadata)) {
            oooOoOO.mediaMetadata = Oooo0oo;
            oooOoOO.listeners.BsUTWEAMAI(14, new com.facebook.gamingservices.Wja3o2vx62(oooOo, 11));
        }
        oooOoOO.listeners.BsUTWEAMAI(28, new com.facebook.gamingservices.Wja3o2vx62(metadata, 12));
        oooOoOO.listeners.DxDJysLV5r();
    }

    public final long OoooO00(long j) {
        boolean z = false;
        C8253OooO0Oo.OooOOO0(j != C.TIME_UNSET);
        if (this.outputStreamOffsetUs != C.TIME_UNSET) {
            z = true;
        }
        C8253OooO0Oo.OooOOO0(z);
        return j - this.outputStreamOffsetUs;
    }

    public final String getName() {
        return TAG;
    }

    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            OoooO0((Metadata) message.obj);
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
        boolean z = true;
        while (z) {
            if (!this.inputStreamEnded && this.pendingMetadata == null) {
                this.buffer.Wja3o2vx62();
                Oooo0 OooO = OooO();
                int OooOooo = OooOooo(OooO, this.buffer, 0);
                if (OooOooo == -4) {
                    if (this.buffer.eyd3OXAZgV(4)) {
                        this.inputStreamEnded = true;
                    } else if (this.buffer.o0000Oo0 >= OooOO0()) {
                        C2240Wja3o2vx62 wja3o2vx62 = this.buffer;
                        wja3o2vx62.o0000OoO = this.subsampleOffsetUs;
                        wja3o2vx62.cWbN6pumKk();
                        C2239HISPj7KHQ7 hISPj7KHQ7 = this.decoder;
                        int i = C1919OooOo0o.HISPj7KHQ7;
                        Metadata OooOOOO = ((oOOO0O0O.oOOO0OO0.Wja3o2vx62) hISPj7KHQ7).OooOOOO(this.buffer);
                        if (OooOOOO != null) {
                            ArrayList arrayList = new ArrayList(OooOOOO.cWbN6pumKk());
                            Oooo(OooOOOO, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.pendingMetadata = new Metadata(OoooO00(this.buffer.o0000Oo0), (Metadata.Entry[]) arrayList.toArray(new Metadata.Entry[0]));
                            }
                        }
                    }
                } else if (OooOooo == -5) {
                    Wja3o2vx62 wja3o2vx622 = OooO.Wja3o2vx62;
                    wja3o2vx622.getClass();
                    this.subsampleOffsetUs = wja3o2vx622.OooOO0;
                }
            }
            Metadata metadata = this.pendingMetadata;
            if (metadata == null || (!this.outputMetadataEarly && metadata.o0000OO0 > OoooO00(j))) {
                z = false;
            } else {
                Metadata metadata2 = this.pendingMetadata;
                Handler handler = this.outputHandler;
                if (handler != null) {
                    handler.obtainMessage(1, metadata2).sendToTarget();
                } else {
                    OoooO0(metadata2);
                }
                this.pendingMetadata = null;
                z = true;
            }
            if (this.inputStreamEnded && this.pendingMetadata == null) {
                this.outputStreamEnded = true;
            }
        }
    }
}
