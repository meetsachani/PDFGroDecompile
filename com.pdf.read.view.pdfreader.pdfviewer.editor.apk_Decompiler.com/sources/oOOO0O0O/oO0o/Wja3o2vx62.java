package oOOO0O0O.oo0O;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.R7N8DF4OVS;
import oOOO0O0O.o00OO0o.C2265OooO0oO;
import oOOO0O0O.o00OO0o.C2266OooO0oo;
import oOOO0O0O.o00OO0o.C2274eyd3OXAZgV;

public final class Wja3o2vx62 implements C2266OooO0oo {
    private static final byte INFLATE_HEADER = 120;
    private static final int SECTION_TYPE_BITMAP_PICTURE = 21;
    private static final int SECTION_TYPE_END = 128;
    private static final int SECTION_TYPE_IDENTIFIER = 22;
    private static final int SECTION_TYPE_PALETTE = 20;
    private final C1913OooOOOo buffer = new C1913OooOOOo();
    private final HISPj7KHQ7 cueBuilder = new HISPj7KHQ7();
    private final C1913OooOOOo inflatedBuffer = new C1913OooOOOo();
    private Inflater inflater;

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2, C2265OooO0oO oooO0oO, R7N8DF4OVS r7n8df4ovs) {
        this.buffer.OooOoo0(bArr, i2 + i);
        this.buffer.OooOooO(i);
        C1913OooOOOo oooOOOo = this.buffer;
        if (oooOOOo.HISPj7KHQ7() > 0 && oooOOOo.OyIbF7L6XB() == 120) {
            if (this.inflater == null) {
                this.inflater = new Inflater();
            }
            C1913OooOOOo oooOOOo2 = this.inflatedBuffer;
            Inflater inflater2 = this.inflater;
            int i3 = C1919OooOo0o.HISPj7KHQ7;
            if (oooOOOo.HISPj7KHQ7() > 0) {
                if (oooOOOo2.Wja3o2vx62() < oooOOOo.HISPj7KHQ7()) {
                    oooOOOo2.eyd3OXAZgV(oooOOOo.HISPj7KHQ7() * 2);
                }
                if (inflater2 == null) {
                    inflater2 = new Inflater();
                }
                inflater2.setInput(oooOOOo.DxDJysLV5r(), oooOOOo.BsUTWEAMAI(), oooOOOo.HISPj7KHQ7());
                int i4 = 0;
                while (true) {
                    try {
                        i4 += inflater2.inflate(oooOOOo2.DxDJysLV5r(), i4, oooOOOo2.Wja3o2vx62() - i4);
                        if (inflater2.finished()) {
                            oooOOOo2.OooOoo(i4);
                            inflater2.reset();
                            oooOOOo.OooOoo0(this.inflatedBuffer.DxDJysLV5r(), this.inflatedBuffer.R7N8DF4OVS());
                            break;
                        } else if (inflater2.needsDictionary()) {
                            break;
                        } else if (inflater2.needsInput()) {
                            break;
                        } else if (i4 == oooOOOo2.Wja3o2vx62()) {
                            oooOOOo2.eyd3OXAZgV(oooOOOo2.Wja3o2vx62() * 2);
                        }
                    } catch (DataFormatException unused) {
                    } catch (Throwable th) {
                        inflater2.reset();
                        throw th;
                    }
                }
                inflater2.reset();
            }
        }
        this.cueBuilder.BsUTWEAMAI();
        ArrayList arrayList = new ArrayList();
        while (this.buffer.HISPj7KHQ7() >= 3) {
            C1913OooOOOo oooOOOo3 = this.buffer;
            HISPj7KHQ7 hISPj7KHQ7 = this.cueBuilder;
            int R7N8DF4OVS = oooOOOo3.R7N8DF4OVS();
            int OooOOo = oooOOOo3.OooOOo();
            int OooOo = oooOOOo3.OooOo();
            int BsUTWEAMAI = oooOOOo3.BsUTWEAMAI() + OooOo;
            oOOO0O0O.o00O00.Wja3o2vx62 wja3o2vx62 = null;
            if (BsUTWEAMAI > R7N8DF4OVS) {
                oooOOOo3.OooOooO(R7N8DF4OVS);
            } else {
                if (OooOOo != 128) {
                    switch (OooOOo) {
                        case 20:
                            HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, oooOOOo3, OooOo);
                            break;
                        case 21:
                            HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOOOo3, OooOo);
                            break;
                        case 22:
                            HISPj7KHQ7.eyd3OXAZgV(hISPj7KHQ7, oooOOOo3, OooOo);
                            break;
                    }
                } else {
                    wja3o2vx62 = hISPj7KHQ7.DxDJysLV5r();
                    hISPj7KHQ7.BsUTWEAMAI();
                }
                oooOOOo3.OooOooO(BsUTWEAMAI);
            }
            if (wja3o2vx62 != null) {
                arrayList.add(wja3o2vx62);
            }
        }
        r7n8df4ovs.accept(new C2274eyd3OXAZgV(arrayList, C.TIME_UNSET, C.TIME_UNSET));
    }

    public final int eyd3OXAZgV() {
        return 2;
    }
}
