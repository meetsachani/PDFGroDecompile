package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4168Oooo00O;
import oOOO0O0O.o0OOo0O.C4185OoooOoo;
import oOOO0O0O.o0OOo0O.C4186Ooooo00;
import oOOO0O0O.o0OOo0O.C4197SJowARcXwM;
import oOOO0O0O.o0OOo0O.OooOo00;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o000OOo;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0OOoo0o.C4485BsUTWEAMAI;
import oOOO0O0O.o0OOoo0o.C4486DxDJysLV5r;
import oOOO0O0O.o0OOoo0o.C4488Wja3o2vx62;
import oOOO0O0O.o0OOoo0o.C4489eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class HISPj7KHQ7 extends C4197SJowARcXwM implements Handler.Callback {
    private static final int MSG_INVOKE_RENDERER = 0;
    private static final String TAG = "MetadataRenderer";
    private final C4486DxDJysLV5r buffer;
    @Nullable
    private C4488Wja3o2vx62 decoder;
    private final C4489eyd3OXAZgV decoderFactory;
    private boolean inputStreamEnded;
    private final C4485BsUTWEAMAI output;
    @Nullable
    private final Handler outputHandler;
    private final boolean outputMetadataEarly;
    private boolean outputStreamEnded;
    private long outputStreamOffsetUs;
    @Nullable
    private Metadata pendingMetadata;
    private long subsampleOffsetUs;

    /* JADX WARNING: type inference failed for: r3v3, types: [oOOO0O0O.o0OOo0o0.cWbN6pumKk, oOOO0O0O.o0OOoo0o.DxDJysLV5r] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(OooOo00 oooOo00, Looper looper) {
        super(5);
        Handler handler;
        C4456OooO0O0 oooO0O0 = C4489eyd3OXAZgV.OooOOOo;
        this.output = oooOo00;
        if (looper == null) {
            handler = null;
        } else {
            int i = C4650Oooo0o0.HISPj7KHQ7;
            handler = new Handler(looper, this);
        }
        this.outputHandler = handler;
        this.decoderFactory = oooO0O0;
        this.outputMetadataEarly = false;
        this.buffer = new C4306cWbN6pumKk(1);
        this.outputStreamOffsetUs = C.TIME_UNSET;
    }

    public final int DxDJysLV5r(Oooo000 oooo000) {
        if (!((C4456OooO0O0) this.decoderFactory).OooOoo(oooo000)) {
            return o000OOo.BsUTWEAMAI(0, 0, 0);
        }
        return o000OOo.BsUTWEAMAI(oooo000.o000O0oO == 0 ? 4 : 2, 0, 0);
    }

    public final void OooOOOO() {
        this.pendingMetadata = null;
        this.decoder = null;
        this.outputStreamOffsetUs = C.TIME_UNSET;
    }

    public final void OooOOo0(long j, boolean z) {
        this.pendingMetadata = null;
        this.inputStreamEnded = false;
        this.outputStreamEnded = false;
    }

    public final void OooOo0(Oooo000[] oooo000Arr, long j, long j2) {
        this.decoder = ((C4456OooO0O0) this.decoderFactory).OooO0OO(oooo000Arr[0]);
        Metadata metadata = this.pendingMetadata;
        if (metadata != null) {
            this.pendingMetadata = metadata.BsUTWEAMAI((metadata.o0000OO0 + this.outputStreamOffsetUs) - j2);
        }
        this.outputStreamOffsetUs = j2;
    }

    public final void OooOooO(Metadata metadata, ArrayList arrayList) {
        for (int i = 0; i < metadata.cWbN6pumKk(); i++) {
            Oooo000 Wja3o2vx62 = metadata.R7N8DF4OVS(i).Wja3o2vx62();
            if (Wja3o2vx62 == null || !((C4456OooO0O0) this.decoderFactory).OooOoo(Wja3o2vx62)) {
                arrayList.add(metadata.R7N8DF4OVS(i));
            } else {
                DxDJysLV5r OooO0OO = ((C4456OooO0O0) this.decoderFactory).OooO0OO(Wja3o2vx62);
                byte[] DxDJysLV5r = metadata.R7N8DF4OVS(i).DxDJysLV5r();
                DxDJysLV5r.getClass();
                this.buffer.Wja3o2vx62();
                this.buffer.cWbN6pumKk(DxDJysLV5r.length);
                this.buffer.o0000OO.put(DxDJysLV5r);
                this.buffer.SJowARcXwM();
                Metadata OooO00o = OooO0OO.OooO00o(this.buffer);
                if (OooO00o != null) {
                    OooOooO(OooO00o, arrayList);
                }
            }
        }
    }

    public final long OooOooo(long j) {
        boolean z = false;
        C3607eyd3OXAZgV.OooO0Oo(j != C.TIME_UNSET);
        if (this.outputStreamOffsetUs != C.TIME_UNSET) {
            z = true;
        }
        C3607eyd3OXAZgV.OooO0Oo(z);
        return j - this.outputStreamOffsetUs;
    }

    public final void Oooo000(Metadata metadata) {
        OooOo00 oooOo00 = (OooOo00) this.output;
        C4159OooOo0o oooOo0o = oooOo00.o0000OO0;
        C4186Ooooo00 OooOoOO = oooOo0o.staticAndDynamicMediaMetadata;
        OooOoOO.getClass();
        C4185OoooOoo ooooOoo = new C4185OoooOoo(OooOoOO);
        for (int i = 0; i < metadata.cWbN6pumKk(); i++) {
            metadata.R7N8DF4OVS(i).OooOOOo(ooooOoo);
        }
        oooOo0o.staticAndDynamicMediaMetadata = new C4186Ooooo00(ooooOoo);
        C4186Ooooo00 OoooO0 = oooOo0o.OoooO0();
        if (!OoooO0.equals(oooOo0o.mediaMetadata)) {
            oooOo0o.mediaMetadata = OoooO0;
            oooOo0o.listeners.BsUTWEAMAI(14, new R7N8DF4OVS(oooOo00, 17));
        }
        oooOo0o.listeners.BsUTWEAMAI(28, new R7N8DF4OVS(metadata, 18));
        oooOo0o.listeners.DxDJysLV5r();
    }

    public final String getName() {
        return TAG;
    }

    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            Oooo000((Metadata) message.obj);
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
                C4168Oooo00O OooO0OO = OooO0OO();
                int OooOo0O = OooOo0O(OooO0OO, this.buffer, 0);
                if (OooOo0O == -4) {
                    if (this.buffer.DxDJysLV5r(4)) {
                        this.inputStreamEnded = true;
                    } else {
                        C4486DxDJysLV5r dxDJysLV5r = this.buffer;
                        dxDJysLV5r.o0000Oo = this.subsampleOffsetUs;
                        dxDJysLV5r.SJowARcXwM();
                        C4488Wja3o2vx62 wja3o2vx62 = this.decoder;
                        int i = C4650Oooo0o0.HISPj7KHQ7;
                        Metadata OooO00o = ((DxDJysLV5r) wja3o2vx62).OooO00o(this.buffer);
                        if (OooO00o != null) {
                            ArrayList arrayList = new ArrayList(OooO00o.cWbN6pumKk());
                            OooOooO(OooO00o, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.pendingMetadata = new Metadata(OooOooo(this.buffer.o0000OOo), (Metadata.Entry[]) arrayList.toArray(new Metadata.Entry[0]));
                            }
                        }
                    }
                } else if (OooOo0O == -5) {
                    Oooo000 oooo000 = OooO0OO.Wja3o2vx62;
                    oooo000.getClass();
                    this.subsampleOffsetUs = oooo000.o0000ooO;
                }
            }
            Metadata metadata = this.pendingMetadata;
            if (metadata == null || (!this.outputMetadataEarly && metadata.o0000OO0 > OooOooo(j))) {
                z = false;
            } else {
                Metadata metadata2 = this.pendingMetadata;
                Handler handler = this.outputHandler;
                if (handler != null) {
                    handler.obtainMessage(0, metadata2).sendToTarget();
                } else {
                    Oooo000(metadata2);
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
