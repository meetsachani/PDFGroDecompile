package oOOO0O0O.o0o0Oo;

import android.text.TextUtils;
import androidx.media3.common.ParserException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.R7N8DF4OVS;
import oOOO0O0O.o00OO0o.C2265OooO0oO;
import oOOO0O0O.o00OO0o.C2266OooO0oo;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class OooO00o implements C2266OooO0oo {
    private static final String COMMENT_START = "NOTE";
    private static final int EVENT_COMMENT = 1;
    private static final int EVENT_CUE = 3;
    private static final int EVENT_END_OF_FILE = 0;
    private static final int EVENT_NONE = -1;
    private static final int EVENT_STYLE_BLOCK = 2;
    private static final String STYLE_START = "STYLE";
    private final Wja3o2vx62 cssParser = new Wja3o2vx62();
    private final C1913OooOOOo parsableWebvttData = new C1913OooOOOo();

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2, C2265OooO0oO oooO0oO, R7N8DF4OVS r7n8df4ovs) {
        C1913OooOOOo oooOOOo;
        this.parsableWebvttData.OooOoo0(bArr, i2 + i);
        this.parsableWebvttData.OooOooO(i);
        ArrayList arrayList = new ArrayList();
        try {
            OooO0O0.eyd3OXAZgV(this.parsableWebvttData);
            do {
                oooOOOo = this.parsableWebvttData;
                oooOOOo.getClass();
            } while (!TextUtils.isEmpty(oooOOOo.OooO0o0(C5391OyIbF7L6XB.eyd3OXAZgV)));
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                C1913OooOOOo oooOOOo2 = this.parsableWebvttData;
                boolean z = true;
                int i3 = 0;
                while (z) {
                    i3 = oooOOOo2.BsUTWEAMAI();
                    String OooO0o0 = oooOOOo2.OooO0o0(C5391OyIbF7L6XB.eyd3OXAZgV);
                    z = OooO0o0 == null ? false : STYLE_START.equals(OooO0o0) ? true : OooO0o0.startsWith(COMMENT_START) ? true : true;
                }
                oooOOOo2.OooOooO(i3);
                if (!z) {
                    C9591OooOO0o.Oooo0oO(new OooO0OO(arrayList2), oooO0oO, r7n8df4ovs);
                    return;
                } else if (z) {
                    C1913OooOOOo oooOOOo3 = this.parsableWebvttData;
                    do {
                        oooOOOo3.getClass();
                    } while (!TextUtils.isEmpty(oooOOOo3.OooO0o0(C5391OyIbF7L6XB.eyd3OXAZgV)));
                } else if (z) {
                    if (arrayList2.isEmpty()) {
                        C1913OooOOOo oooOOOo4 = this.parsableWebvttData;
                        oooOOOo4.getClass();
                        oooOOOo4.OooO0o0(C5391OyIbF7L6XB.eyd3OXAZgV);
                        arrayList.addAll(this.cssParser.HISPj7KHQ7(this.parsableWebvttData));
                    } else {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                } else if (z) {
                    C1913OooOOOo oooOOOo5 = this.parsableWebvttData;
                    Pattern pattern = OyIbF7L6XB.HISPj7KHQ7;
                    oooOOOo5.getClass();
                    Charset charset = C5391OyIbF7L6XB.eyd3OXAZgV;
                    String OooO0o02 = oooOOOo5.OooO0o0(charset);
                    DxDJysLV5r dxDJysLV5r = null;
                    if (OooO0o02 != null) {
                        Pattern pattern2 = OyIbF7L6XB.HISPj7KHQ7;
                        Matcher matcher = pattern2.matcher(OooO0o02);
                        if (matcher.matches()) {
                            dxDJysLV5r = OyIbF7L6XB.DxDJysLV5r((String) null, matcher, oooOOOo5, arrayList);
                        } else {
                            String OooO0o03 = oooOOOo5.OooO0o0(charset);
                            if (OooO0o03 != null) {
                                Matcher matcher2 = pattern2.matcher(OooO0o03);
                                if (matcher2.matches()) {
                                    dxDJysLV5r = OyIbF7L6XB.DxDJysLV5r(OooO0o02.trim(), matcher2, oooOOOo5, arrayList);
                                }
                            }
                        }
                    }
                    if (dxDJysLV5r != null) {
                        arrayList2.add(dxDJysLV5r);
                    }
                }
            }
        } catch (ParserException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final int eyd3OXAZgV() {
        return 1;
    }
}
