package oOOO0O0O.o00O0OoO;

import android.util.Base64;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import androidx.media3.extractor.metadata.flac.VorbisComment;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00O0OoO.OoooOOO  reason: case insensitive filesystem */
public abstract class C2213OoooOOO {
    private static final String TAG = "VorbisUtil";

    public static boolean DxDJysLV5r(int i, C1913OooOOOo oooOOOo, boolean z) {
        if (oooOOOo.HISPj7KHQ7() < 7) {
            if (z) {
                return false;
            }
            throw ParserException.createForMalformedContainer("too short header: " + oooOOOo.HISPj7KHQ7(), (Throwable) null);
        } else if (oooOOOo.OooOOo() != i) {
            if (z) {
                return false;
            }
            throw ParserException.createForMalformedContainer("expected header type " + Integer.toHexString(i), (Throwable) null);
        } else if (oooOOOo.OooOOo() == 118 && oooOOOo.OooOOo() == 111 && oooOOOo.OooOOo() == 114 && oooOOOo.OooOOo() == 98 && oooOOOo.OooOOo() == 105 && oooOOOo.OooOOo() == 115) {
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
            int i2 = C1919OooOo0o.HISPj7KHQ7;
            String[] split = str.split(d9.i.f4696b, 2);
            if (split.length != 2) {
                OooO.R7N8DF4OVS(TAG, "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.HISPj7KHQ7(new C1913OooOOOo(Base64.decode(split[1], 0))));
                } catch (RuntimeException e) {
                    OooO.cWbN6pumKk(TAG, "Failed to parse vorbis picture", e);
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

    public static C2208OoooO eyd3OXAZgV(C1913OooOOOo oooOOOo, boolean z, boolean z2) {
        if (z) {
            DxDJysLV5r(3, oooOOOo, false);
        }
        oooOOOo.OooOOOo((int) oooOOOo.OooO(), C5391OyIbF7L6XB.eyd3OXAZgV);
        long OooO = oooOOOo.OooO();
        String[] strArr = new String[((int) OooO)];
        for (int i = 0; ((long) i) < OooO; i++) {
            strArr[i] = oooOOOo.OooOOOo((int) oooOOOo.OooO(), C5391OyIbF7L6XB.eyd3OXAZgV);
        }
        if (!z2 || (oooOOOo.OooOOo() & 1) != 0) {
            return new C2208OoooO(strArr);
        }
        throw ParserException.createForMalformedContainer("framing bit expected to be set", (Throwable) null);
    }
}
