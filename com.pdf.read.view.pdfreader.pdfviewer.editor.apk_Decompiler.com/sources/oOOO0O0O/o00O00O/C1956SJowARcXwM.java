package oOOO0O0O.o00O00o;

import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoTimeoutException;
import java.lang.reflect.Constructor;
import oOOO0O0O.o00O.HISPj7KHQ7;
import oOOO0O0O.o00O000.C1889Oooo0OO;
import oOOO0O0O.o00O00O.C1908OooO0Oo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.R7N8DF4OVS;
import oOOO0O0O.o00O0O00.C2075OooOo0;
import oOOO0O0O.o00O0O00.OooO0o;
import oOOO0O0O.o00O0O00.OooOOOO;
import oOOO0O0O.o00O0OO0.C2114OoooOoO;
import oOOO0O0O.o00O0OoO.C2170OooO;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2188OooOOoo;

/* renamed from: oOOO0O0O.o00O00o.SJowARcXwM  reason: case insensitive filesystem */
public final /* synthetic */ class C1956SJowARcXwM implements C1908OooO0Oo, OooOOOO, C2075OooOo0, R7N8DF4OVS, C2170OooO, C2188OooOOoo, HISPj7KHQ7 {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C1956SJowARcXwM(int i) {
        this.o0000OO0 = i;
    }

    public int BsUTWEAMAI(Object obj) {
        OooO0o oooO0o = (OooO0o) obj;
        switch (this.o0000OO0) {
            case 18:
                String str = oooO0o.HISPj7KHQ7;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (C1919OooOo0o.HISPj7KHQ7 >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            default:
                return oooO0o.HISPj7KHQ7.startsWith("OMX.google") ? 1 : 0;
        }
    }

    public Constructor HISPj7KHQ7() {
        Class<C2185OooOOOo> cls = C2185OooOOOo.class;
        switch (this.o0000OO0) {
            case 21:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", (Class[]) null).invoke((Object) null, (Object[]) null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(cls).getConstructor(new Class[]{Integer.TYPE});
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(cls).getConstructor((Class[]) null);
        }
    }

    public void accept(Object obj) {
        ((C2114OoooOoO) obj).Wja3o2vx62.release();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: oOOO0O0O.o00O0OoO.OooOOOo[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o00O0OoO.C2185OooOOOo[] createExtractors() {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            int r2 = r5.o0000OO0
            switch(r2) {
                case 23: goto L_0x003d;
                case 24: goto L_0x0033;
                case 25: goto L_0x0025;
                case 26: goto L_0x001b;
                case 27: goto L_0x0007;
                case 28: goto L_0x0011;
                default: goto L_0x0007;
            }
        L_0x0007:
            oOOO0O0O.o00OOO.HISPj7KHQ7 r2 = new oOOO0O0O.o00OOO.HISPj7KHQ7
            r2.<init>()
            oOOO0O0O.o00O0OoO.OooOOOo[] r0 = new oOOO0O0O.o00O0OoO.C2185OooOOOo[r0]
            r0[r1] = r2
            return r0
        L_0x0011:
            oOOO0O0O.o00OO0OO.BsUTWEAMAI r2 = new oOOO0O0O.o00OO0OO.BsUTWEAMAI
            r2.<init>()
            oOOO0O0O.o00O0OoO.OooOOOo[] r0 = new oOOO0O0O.o00O0OoO.C2185OooOOOo[r0]
            r0[r1] = r2
            return r0
        L_0x001b:
            oOOO0O0O.o00OO0O0.DxDJysLV5r r2 = new oOOO0O0O.o00OO0O0.DxDJysLV5r
            r2.<init>(r1)
            oOOO0O0O.o00O0OoO.OooOOOo[] r0 = new oOOO0O0O.o00O0OoO.C2185OooOOOo[r0]
            r0[r1] = r2
            return r0
        L_0x0025:
            oOOO0O0O.o00OO0O.OooOO0O r2 = new oOOO0O0O.o00OO0O.OooOO0O
            oOOO0O0O.o00OO0o.OooO0o0 r3 = oOOO0O0O.o00OO0o.C2263OooO0o.OooO0Oo
            r4 = 16
            r2.<init>(r4, r3)
            oOOO0O0O.o00O0OoO.OooOOOo[] r0 = new oOOO0O0O.o00O0OoO.C2185OooOOOo[r0]
            r0[r1] = r2
            return r0
        L_0x0033:
            oOOO0O0O.o00O0o0o.Wja3o2vx62 r2 = new oOOO0O0O.o00O0o0o.Wja3o2vx62
            r2.<init>()
            oOOO0O0O.o00O0OoO.OooOOOo[] r0 = new oOOO0O0O.o00O0OoO.C2185OooOOOo[r0]
            r0[r1] = r2
            return r0
        L_0x003d:
            oOOO0O0O.o00O0o0O.eyd3OXAZgV r2 = new oOOO0O0O.o00O0o0O.eyd3OXAZgV
            r2.<init>(r1)
            oOOO0O0O.o00O0OoO.OooOOOo[] r0 = new oOOO0O0O.o00O0OoO.C2185OooOOOo[r0]
            r0[r1] = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o.C1956SJowARcXwM.createExtractors():oOOO0O0O.o00O0OoO.OooOOOo[]");
    }

    public boolean evaluate(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    public void invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 1:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 2:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 3:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 4:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 5:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 6:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 7:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 8:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 9:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 10:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 11:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 12:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 13:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 14:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 15:
                ((C1889Oooo0OO) obj).OooOO0O(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(1), 1003));
                return;
            default:
                ((C1889Oooo0OO) obj).getClass();
                return;
        }
    }

    public /* synthetic */ C1956SJowARcXwM(C1957Wja3o2vx62 wja3o2vx62, String str) {
        this.o0000OO0 = 12;
    }

    public /* synthetic */ C1956SJowARcXwM(C1957Wja3o2vx62 wja3o2vx62, boolean z) {
        this.o0000OO0 = 11;
    }
}
