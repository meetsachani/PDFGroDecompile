package oOOO0O0O.o0Oo0OO0;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.zip.Inflater;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0O0.OooO00o;
import oOOO0O0O.o0Oo0O0.OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0OO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4582Wja3o2vx62 extends OyIbF7L6XB {
    private static final byte INFLATE_HEADER = 120;
    private static final int SECTION_TYPE_BITMAP_PICTURE = 21;
    private static final int SECTION_TYPE_END = 128;
    private static final int SECTION_TYPE_IDENTIFIER = 22;
    private static final int SECTION_TYPE_PALETTE = 20;
    private final C4643OooOoo0 buffer = new C4643OooOoo0();
    private final C4581HISPj7KHQ7 cueBuilder = new C4581HISPj7KHQ7();
    private final C4643OooOoo0 inflatedBuffer = new C4643OooOoo0();
    @Nullable
    private Inflater inflater;

    public C4582Wja3o2vx62() {
        super("PgsDecoder");
    }

    public final OooO00o R7N8DF4OVS(byte[] bArr, int i, boolean z) {
        this.buffer.OooOoO0(bArr, i);
        C4643OooOoo0 oooOoo0 = this.buffer;
        if (oooOoo0.HISPj7KHQ7() > 0 && oooOoo0.SJowARcXwM() == 120) {
            if (this.inflater == null) {
                this.inflater = new Inflater();
            }
            if (C4650Oooo0o0.OooOOo0(oooOoo0, this.inflatedBuffer, this.inflater)) {
                oooOoo0.OooOoO0(this.inflatedBuffer.DxDJysLV5r(), this.inflatedBuffer.R7N8DF4OVS());
            }
        }
        this.cueBuilder.BsUTWEAMAI();
        ArrayList arrayList = new ArrayList();
        while (this.buffer.HISPj7KHQ7() >= 3) {
            C4643OooOoo0 oooOoo02 = this.buffer;
            C4581HISPj7KHQ7 hISPj7KHQ7 = this.cueBuilder;
            int R7N8DF4OVS = oooOoo02.R7N8DF4OVS();
            int OooOOOo = oooOoo02.OooOOOo();
            int OooOo0O = oooOoo02.OooOo0O();
            int BsUTWEAMAI = oooOoo02.BsUTWEAMAI() + OooOo0O;
            C4567Wja3o2vx62 wja3o2vx62 = null;
            if (BsUTWEAMAI > R7N8DF4OVS) {
                oooOoo02.OooOoOO(R7N8DF4OVS);
            } else {
                if (OooOOOo != 128) {
                    switch (OooOOOo) {
                        case 20:
                            C4581HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, oooOoo02, OooOo0O);
                            break;
                        case 21:
                            C4581HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOoo02, OooOo0O);
                            break;
                        case 22:
                            C4581HISPj7KHQ7.eyd3OXAZgV(hISPj7KHQ7, oooOoo02, OooOo0O);
                            break;
                    }
                } else {
                    wja3o2vx62 = hISPj7KHQ7.DxDJysLV5r();
                    hISPj7KHQ7.BsUTWEAMAI();
                }
                oooOoo02.OooOoOO(BsUTWEAMAI);
            }
            if (wja3o2vx62 != null) {
                arrayList.add(wja3o2vx62);
            }
        }
        return new C4583eyd3OXAZgV(Collections.unmodifiableList(arrayList));
    }
}
