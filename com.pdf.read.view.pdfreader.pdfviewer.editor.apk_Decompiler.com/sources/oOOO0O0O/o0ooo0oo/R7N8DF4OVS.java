package oOOO0O0O.o0OOo0OO;

import java.lang.reflect.Constructor;
import oOOO0O0O.o0OOo0o.C4272OooO;
import oOOO0O0O.o0OOo0o.C4289OooOOo0;
import oOOO0O0O.o0OOo0oO.C4311OooO;
import oOOO0O0O.o0OOo0oO.C4313OooO0O0;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOoO0.C4358eyd3OXAZgV;
import oOOO0O0O.o0OOoO0O.C4369Wja3o2vx62;
import oOOO0O0O.o0OOoOO.C4376DxDJysLV5r;
import oOOO0O0O.o0OOoOOO.C4393OooO0oO;
import oOOO0O0O.o0OOoOo.C4407BsUTWEAMAI;
import oOOO0O0O.o0OOoOo.C4409HISPj7KHQ7;
import oOOO0O0O.o0OOoOo.C4451eyd3OXAZgV;
import oOOO0O0O.o0OOooo0.C4498HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.OooOO0O;

public final /* synthetic */ class R7N8DF4OVS implements OooOO0O, C4272OooO, C4289OooOOo0, C4313OooO0O0, C4311OooO, C4498HISPj7KHQ7 {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ R7N8DF4OVS(int i) {
        this.o0000OO0 = i;
    }

    public Constructor HISPj7KHQ7() {
        Class<C4316OooO0o> cls = C4316OooO0o.class;
        switch (this.o0000OO0) {
            case 20:
                if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", (Class[]) null).invoke((Object) null, (Object[]) null))) {
                    return Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(cls).getConstructor(new Class[]{Integer.TYPE});
                }
                return null;
            default:
                return Class.forName("com.google.android.exoplayer2.decoder.midi.MidiExtractor").asSubclass(cls).getConstructor((Class[]) null);
        }
    }

    public C4316OooO0o[] createExtractors() {
        switch (this.o0000OO0) {
            case 22:
                return new C4316OooO0o[]{new C4358eyd3OXAZgV(0)};
            case 23:
                return new C4316OooO0o[]{new C4369Wja3o2vx62()};
            case 24:
                return new C4316OooO0o[]{new C4376DxDJysLV5r(0)};
            case 26:
                return new C4316OooO0o[]{new C4393OooO0oO(0)};
            case 27:
                return new C4316OooO0o[]{new C4409HISPj7KHQ7()};
            case 28:
                return new C4316OooO0o[]{new C4451eyd3OXAZgV()};
            default:
                return new C4316OooO0o[]{new C4407BsUTWEAMAI(0)};
        }
    }

    public boolean evaluate(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    public void invoke(Object obj) {
        C4218DxDJysLV5r dxDJysLV5r = (C4218DxDJysLV5r) obj;
        switch (this.o0000OO0) {
            case 0:
                dxDJysLV5r.getClass();
                return;
            case 1:
                dxDJysLV5r.getClass();
                return;
            case 2:
                dxDJysLV5r.getClass();
                return;
            case 3:
                dxDJysLV5r.getClass();
                return;
            case 4:
                dxDJysLV5r.getClass();
                return;
            case 5:
                dxDJysLV5r.getClass();
                return;
            case 6:
                dxDJysLV5r.getClass();
                return;
            case 7:
                dxDJysLV5r.getClass();
                return;
            case 8:
                dxDJysLV5r.getClass();
                return;
            case 9:
                dxDJysLV5r.getClass();
                return;
            case 10:
                dxDJysLV5r.getClass();
                return;
            case 11:
                dxDJysLV5r.getClass();
                return;
            case 12:
                dxDJysLV5r.getClass();
                return;
            case 13:
                dxDJysLV5r.getClass();
                return;
            case 14:
                dxDJysLV5r.getClass();
                return;
            case 15:
                dxDJysLV5r.getClass();
                return;
            case 16:
                dxDJysLV5r.getClass();
                return;
            default:
                dxDJysLV5r.getClass();
                return;
        }
    }

    public void release() {
    }

    public /* synthetic */ R7N8DF4OVS(C4224Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = 4;
    }

    public /* synthetic */ R7N8DF4OVS(C4224Wja3o2vx62 wja3o2vx62, int i) {
        this.o0000OO0 = 9;
    }

    public /* synthetic */ R7N8DF4OVS(C4224Wja3o2vx62 wja3o2vx62, int i, long j, long j2) {
        this.o0000OO0 = 1;
    }
}
