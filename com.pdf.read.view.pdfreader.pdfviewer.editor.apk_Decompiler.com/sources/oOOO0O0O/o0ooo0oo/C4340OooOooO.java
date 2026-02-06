package oOOO0O0O.o0OOo0oO;

import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.flac.VorbisComment;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOooO  reason: case insensitive filesystem */
public abstract class C4340OooOooO {
    private static final String TAG = "VorbisUtil";

    public static boolean DxDJysLV5r(int i, C4643OooOoo0 oooOoo0, boolean z) {
        if (oooOoo0.HISPj7KHQ7() < 7) {
            if (z) {
                return false;
            }
            throw ParserException.createForMalformedContainer("too short header: " + oooOoo0.HISPj7KHQ7(), (Throwable) null);
        } else if (oooOoo0.OooOOOo() != i) {
            if (z) {
                return false;
            }
            throw ParserException.createForMalformedContainer("expected header type " + Integer.toHexString(i), (Throwable) null);
        } else if (oooOoo0.OooOOOo() == 118 && oooOoo0.OooOOOo() == 111 && oooOoo0.OooOOOo() == 114 && oooOoo0.OooOOOo() == 98 && oooOoo0.OooOOOo() == 105 && oooOoo0.OooOOOo() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw ParserException.createForMalformedContainer("expected characters 'vorbis'", (Throwable) null);
        }
    }

    public static int HISPj7KHQ7(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static Metadata Wja3o2vx62(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            int i2 = C4650Oooo0o0.HISPj7KHQ7;
            String[] split = str.split(d9.i.f4696b, 2);
            if (split.length != 2) {
                C4632OooOOOo.R7N8DF4OVS(TAG, "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.HISPj7KHQ7(new C4643OooOoo0(Base64.decode(split[1], 0))));
                } catch (RuntimeException e) {
                    C4632OooOOOo.cWbN6pumKk(TAG, "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new VorbisComment(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata((List) arrayList);
    }

    public static C4339OooOoo0 eyd3OXAZgV(C4643OooOoo0 oooOoo0, boolean z, boolean z2) {
        if (z) {
            DxDJysLV5r(3, oooOoo0, false);
        }
        oooOoo0.OooOOO((int) oooOoo0.OooO0oO(), C5391OyIbF7L6XB.eyd3OXAZgV);
        long OooO0oO = oooOoo0.OooO0oO();
        String[] strArr = new String[((int) OooO0oO)];
        for (int i = 0; ((long) i) < OooO0oO; i++) {
            strArr[i] = oooOoo0.OooOOO((int) oooOoo0.OooO0oO(), C5391OyIbF7L6XB.eyd3OXAZgV);
        }
        if (!z2 || (oooOoo0.OooOOOo() & 1) != 0) {
            return new C4339OooOoo0(strArr);
        }
        throw ParserException.createForMalformedContainer("framing bit expected to be set", (Throwable) null);
    }
}
