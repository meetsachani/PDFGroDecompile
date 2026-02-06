package oOOO0O0O.o00O00oO;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O00oO.OooOo0o  reason: case insensitive filesystem */
public final class C2033OooOo0o implements C2038OooOoo0 {
    private static final String OFFLOAD_VARIABLE_RATE_SUPPORTED_KEY = "offloadVariableRateSupported";
    private final Context context;
    private Boolean isOffloadVariableRateSupported;

    public C2033OooOo0o(Context context2) {
        this.context = context2;
    }

    public final C2017OooO0Oo HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, SJowARcXwM sJowARcXwM) {
        int i;
        boolean z;
        wja3o2vx62.getClass();
        sJowARcXwM.getClass();
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        if (i2 < 29 || (i = wja3o2vx62.OooOo00) == -1) {
            return C2017OooO0Oo.DxDJysLV5r;
        }
        Context context2 = this.context;
        Boolean bool = this.isOffloadVariableRateSupported;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            if (context2 != null) {
                AudioManager audioManager = (AudioManager) context2.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                if (audioManager != null) {
                    String parameters = audioManager.getParameters(OFFLOAD_VARIABLE_RATE_SUPPORTED_KEY);
                    this.isOffloadVariableRateSupported = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                } else {
                    this.isOffloadVariableRateSupported = Boolean.FALSE;
                }
            } else {
                this.isOffloadVariableRateSupported = Boolean.FALSE;
            }
            z = this.isOffloadVariableRateSupported.booleanValue();
        }
        String str = wja3o2vx62.OooO0o0;
        str.getClass();
        int HISPj7KHQ7 = C1886Oooo00O.HISPj7KHQ7(str, wja3o2vx62.OooO00o);
        if (HISPj7KHQ7 == 0 || i2 < C1919OooOo0o.OooO0o(HISPj7KHQ7)) {
            return C2017OooO0Oo.DxDJysLV5r;
        }
        int OooO0oo = C1919OooOo0o.OooO0oo(wja3o2vx62.OooOOoo);
        if (OooO0oo == 0) {
            return C2017OooO0Oo.DxDJysLV5r;
        }
        try {
            AudioFormat OooO0oO = C1919OooOo0o.OooO0oO(i, OooO0oo, HISPj7KHQ7);
            return i2 >= 31 ? C2032OooOo0O.HISPj7KHQ7(OooO0oO, sJowARcXwM.HISPj7KHQ7().HISPj7KHQ7, z) : C2031OooOo0.HISPj7KHQ7(OooO0oO, sJowARcXwM.HISPj7KHQ7().HISPj7KHQ7, z);
        } catch (IllegalArgumentException unused) {
            return C2017OooO0Oo.DxDJysLV5r;
        }
    }
}
