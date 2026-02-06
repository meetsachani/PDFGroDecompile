package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Oo0OoO.C4701Wja3o2vx62;

public final class Oooo000 implements C4143OooO0O0 {
    private static final Oooo000 DEFAULT = new Oooo000(new C4166OooOooo());
    private static final int FIELD_ACCESSIBILITY_CHANNEL = 28;
    private static final int FIELD_AVERAGE_BITRATE = 5;
    private static final int FIELD_CHANNEL_COUNT = 23;
    private static final int FIELD_CODECS = 7;
    private static final int FIELD_COLOR_INFO = 22;
    private static final int FIELD_CONTAINER_MIME_TYPE = 9;
    private static final int FIELD_CRYPTO_TYPE = 29;
    private static final int FIELD_DRM_INIT_DATA = 13;
    private static final int FIELD_ENCODER_DELAY = 26;
    private static final int FIELD_ENCODER_PADDING = 27;
    private static final int FIELD_FRAME_RATE = 17;
    private static final int FIELD_HEIGHT = 16;
    private static final int FIELD_ID = 0;
    private static final int FIELD_INITIALIZATION_DATA = 12;
    private static final int FIELD_LABEL = 1;
    private static final int FIELD_LANGUAGE = 2;
    private static final int FIELD_MAX_INPUT_SIZE = 11;
    private static final int FIELD_METADATA = 8;
    private static final int FIELD_PCM_ENCODING = 25;
    private static final int FIELD_PEAK_BITRATE = 6;
    private static final int FIELD_PIXEL_WIDTH_HEIGHT_RATIO = 19;
    private static final int FIELD_PROJECTION_DATA = 20;
    private static final int FIELD_ROLE_FLAGS = 4;
    private static final int FIELD_ROTATION_DEGREES = 18;
    private static final int FIELD_SAMPLE_MIME_TYPE = 10;
    private static final int FIELD_SAMPLE_RATE = 24;
    private static final int FIELD_SELECTION_FLAGS = 3;
    private static final int FIELD_STEREO_MODE = 21;
    private static final int FIELD_SUBSAMPLE_OFFSET_US = 14;
    private static final int FIELD_WIDTH = 15;
    public static final C3962HISPj7KHQ7 o000O0oo = new C3962HISPj7KHQ7(11);
    private int hashCode;
    public final int o000;
    public final String o0000OO;
    public final String o0000OO0;
    public final String o0000OOO;
    public final int o0000OOo;
    public final int o0000Oo;
    public final int o0000Oo0;
    public final int o0000OoO;
    public final String o0000o;
    public final int o0000o0;
    public final String o0000o0O;
    public final Metadata o0000o0o;
    public final String o0000oO0;
    public final int o0000oOO;
    public final List o0000oOo;
    public final DrmInitData o0000oo0;
    public final long o0000ooO;
    public final int o000O0;
    public final C4701Wja3o2vx62 o000O00;
    public final int o000O000;
    public final int o000O00O;
    public final byte[] o000O0O;
    public final int o000O0O0;
    public final int o000O0Oo;
    public final int o000O0o;
    public final int o000O0o0;
    public final int o000O0oO;
    public final int o000OO0O;
    public final int o000Oo0;
    public final float o000OoO;
    public final float o000Ooo;

    public Oooo000(C4166OooOooo oooOooo) {
        this.o0000OO0 = oooOooo.id;
        this.o0000OO = oooOooo.label;
        this.o0000OOO = C4650Oooo0o0.OooOo0(oooOooo.language);
        this.o0000OOo = oooOooo.selectionFlags;
        this.o0000Oo0 = oooOooo.roleFlags;
        int OooOOo = oooOooo.averageBitrate;
        this.o0000Oo = OooOOo;
        int OooOOoo = oooOooo.peakBitrate;
        this.o0000OoO = OooOOoo;
        this.o0000o0 = OooOOoo != -1 ? OooOOoo : OooOOo;
        this.o0000o0O = oooOooo.codecs;
        this.o0000o0o = oooOooo.metadata;
        this.o0000o = oooOooo.containerMimeType;
        this.o0000oO0 = oooOooo.sampleMimeType;
        this.o0000oOO = oooOooo.maxInputSize;
        this.o0000oOo = oooOooo.initializationData == null ? Collections.emptyList() : oooOooo.initializationData;
        DrmInitData R7N8DF4OVS = oooOooo.drmInitData;
        this.o0000oo0 = R7N8DF4OVS;
        this.o0000ooO = oooOooo.subsampleOffsetUs;
        this.o000 = oooOooo.width;
        this.o000O000 = oooOooo.height;
        this.o000OoO = oooOooo.frameRate;
        int i = 0;
        this.o000O0o = oooOooo.rotationDegrees == -1 ? 0 : oooOooo.rotationDegrees;
        this.o000Ooo = oooOooo.pixelWidthHeightRatio == -1.0f ? 1.0f : oooOooo.pixelWidthHeightRatio;
        this.o000O0O = oooOooo.projectionData;
        this.o000Oo0 = oooOooo.stereoMode;
        this.o000O00 = oooOooo.colorInfo;
        this.o000O00O = oooOooo.channelCount;
        this.o000O0 = oooOooo.sampleRate;
        this.o000O0Oo = oooOooo.pcmEncoding;
        this.o000OO0O = oooOooo.encoderDelay == -1 ? 0 : oooOooo.encoderDelay;
        this.o000O0O0 = oooOooo.encoderPadding != -1 ? oooOooo.encoderPadding : i;
        this.o000O0o0 = oooOooo.accessibilityChannel;
        if (oooOooo.cryptoType != 0 || R7N8DF4OVS == null) {
            this.o000O0oO = oooOooo.cryptoType;
        } else {
            this.o000O0oO = 1;
        }
    }

    public static String DxDJysLV5r(int i) {
        return Integer.toString(12, 36) + "_" + Integer.toString(i, 36);
    }

    public static Oooo000 HISPj7KHQ7(Bundle bundle) {
        C4166OooOooo oooOooo = new C4166OooOooo();
        if (bundle != null) {
            ClassLoader classLoader = C4651Wja3o2vx62.class.getClassLoader();
            int i = C4650Oooo0o0.HISPj7KHQ7;
            bundle.setClassLoader(classLoader);
        }
        String string = bundle.getString(Integer.toString(0, 36));
        Oooo000 oooo000 = DEFAULT;
        String str = oooo000.o0000OO0;
        if (string == null) {
            string = str;
        }
        oooOooo.Oooo0(string);
        String string2 = bundle.getString(Integer.toString(1, 36));
        if (string2 == null) {
            string2 = oooo000.o0000OO;
        }
        oooOooo.Oooo0OO(string2);
        String string3 = bundle.getString(Integer.toString(2, 36));
        if (string3 == null) {
            string3 = oooo000.o0000OOO;
        }
        oooOooo.Oooo0o0(string3);
        oooOooo.OoooOOO(bundle.getInt(Integer.toString(3, 36), oooo000.o0000OOo));
        oooOooo.OoooO0O(bundle.getInt(Integer.toString(4, 36), oooo000.o0000Oo0));
        oooOooo.OooOo0o(bundle.getInt(Integer.toString(5, 36), oooo000.o0000Oo));
        oooOooo.Oooo(bundle.getInt(Integer.toString(6, 36), oooo000.o0000OoO));
        String string4 = bundle.getString(Integer.toString(7, 36));
        if (string4 == null) {
            string4 = oooo000.o0000o0O;
        }
        oooOooo.OooOoO0(string4);
        Metadata metadata = (Metadata) bundle.getParcelable(Integer.toString(8, 36));
        if (metadata == null) {
            metadata = oooo000.o0000o0o;
        }
        oooOooo.Oooo0oO(metadata);
        String string5 = bundle.getString(Integer.toString(9, 36));
        if (string5 == null) {
            string5 = oooo000.o0000o;
        }
        oooOooo.OooOoOO(string5);
        String string6 = bundle.getString(Integer.toString(10, 36));
        if (string6 == null) {
            string6 = oooo000.o0000oO0;
        }
        oooOooo.OoooOO0(string6);
        oooOooo.Oooo0o(bundle.getInt(Integer.toString(11, 36), oooo000.o0000oOO));
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            byte[] byteArray = bundle.getByteArray(DxDJysLV5r(i2));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i2++;
        }
        oooOooo.Oooo0O0(arrayList);
        oooOooo.OooOoo((DrmInitData) bundle.getParcelable(Integer.toString(13, 36)));
        String num = Integer.toString(14, 36);
        Oooo000 oooo0002 = DEFAULT;
        oooOooo.OoooOo0(bundle.getLong(num, oooo0002.o0000ooO));
        oooOooo.OoooOoO(bundle.getInt(Integer.toString(15, 36), oooo0002.o000));
        oooOooo.Oooo00O(bundle.getInt(Integer.toString(16, 36), oooo0002.o000O000));
        oooOooo.Oooo000(bundle.getFloat(Integer.toString(17, 36), oooo0002.o000OoO));
        oooOooo.OoooO(bundle.getInt(Integer.toString(18, 36), oooo0002.o000O0o));
        oooOooo.OoooO00(bundle.getFloat(Integer.toString(19, 36), oooo0002.o000Ooo));
        oooOooo.OoooO0(bundle.getByteArray(Integer.toString(20, 36)));
        oooOooo.OoooOOo(bundle.getInt(Integer.toString(21, 36), oooo0002.o000Oo0));
        Bundle bundle2 = bundle.getBundle(Integer.toString(22, 36));
        if (bundle2 != null) {
            oooOooo.OooOoO(new C4701Wja3o2vx62(bundle2.getInt(Integer.toString(0, 36), -1), bundle2.getInt(Integer.toString(1, 36), -1), bundle2.getInt(Integer.toString(2, 36), -1), bundle2.getByteArray(Integer.toString(3, 36))));
        }
        oooOooo.OooOo(bundle.getInt(Integer.toString(23, 36), oooo0002.o000O00O));
        oooOooo.o000oOoO(bundle.getInt(Integer.toString(24, 36), oooo0002.o000O0));
        oooOooo.Oooo0oo(bundle.getInt(Integer.toString(25, 36), oooo0002.o000O0Oo));
        oooOooo.OooOooO(bundle.getInt(Integer.toString(26, 36), oooo0002.o000OO0O));
        oooOooo.OooOooo(bundle.getInt(Integer.toString(27, 36), oooo0002.o000O0O0));
        oooOooo.OooOo0O(bundle.getInt(Integer.toString(28, 36), oooo0002.o000O0o0));
        oooOooo.OooOoo0(bundle.getInt(Integer.toString(29, 36), oooo0002.o000O0oO));
        return new Oooo000(oooOooo);
    }

    public final Bundle BsUTWEAMAI(boolean z) {
        Bundle bundle = new Bundle();
        int i = 0;
        bundle.putString(Integer.toString(0, 36), this.o0000OO0);
        bundle.putString(Integer.toString(1, 36), this.o0000OO);
        bundle.putString(Integer.toString(2, 36), this.o0000OOO);
        bundle.putInt(Integer.toString(3, 36), this.o0000OOo);
        bundle.putInt(Integer.toString(4, 36), this.o0000Oo0);
        bundle.putInt(Integer.toString(5, 36), this.o0000Oo);
        bundle.putInt(Integer.toString(6, 36), this.o0000OoO);
        bundle.putString(Integer.toString(7, 36), this.o0000o0O);
        if (!z) {
            bundle.putParcelable(Integer.toString(8, 36), this.o0000o0o);
        }
        bundle.putString(Integer.toString(9, 36), this.o0000o);
        bundle.putString(Integer.toString(10, 36), this.o0000oO0);
        bundle.putInt(Integer.toString(11, 36), this.o0000oOO);
        while (true) {
            List list = this.o0000oOo;
            if (i >= list.size()) {
                break;
            }
            bundle.putByteArray(DxDJysLV5r(i), (byte[]) list.get(i));
            i++;
        }
        bundle.putParcelable(Integer.toString(13, 36), this.o0000oo0);
        bundle.putLong(Integer.toString(14, 36), this.o0000ooO);
        bundle.putInt(Integer.toString(15, 36), this.o000);
        bundle.putInt(Integer.toString(16, 36), this.o000O000);
        bundle.putFloat(Integer.toString(17, 36), this.o000OoO);
        bundle.putInt(Integer.toString(18, 36), this.o000O0o);
        bundle.putFloat(Integer.toString(19, 36), this.o000Ooo);
        bundle.putByteArray(Integer.toString(20, 36), this.o000O0O);
        bundle.putInt(Integer.toString(21, 36), this.o000Oo0);
        C4701Wja3o2vx62 wja3o2vx62 = this.o000O00;
        if (wja3o2vx62 != null) {
            bundle.putBundle(Integer.toString(22, 36), wja3o2vx62.toBundle());
        }
        bundle.putInt(Integer.toString(23, 36), this.o000O00O);
        bundle.putInt(Integer.toString(24, 36), this.o000O0);
        bundle.putInt(Integer.toString(25, 36), this.o000O0Oo);
        bundle.putInt(Integer.toString(26, 36), this.o000OO0O);
        bundle.putInt(Integer.toString(27, 36), this.o000O0O0);
        bundle.putInt(Integer.toString(28, 36), this.o000O0o0);
        bundle.putInt(Integer.toString(29, 36), this.o000O0oO);
        return bundle;
    }

    public final int Wja3o2vx62() {
        int i;
        int i2 = this.o000;
        if (i2 == -1 || (i = this.o000O000) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || Oooo000.class != obj.getClass()) {
            return false;
        }
        Oooo000 oooo000 = (Oooo000) obj;
        int i2 = this.hashCode;
        if (i2 == 0 || (i = oooo000.hashCode) == 0 || i2 == i) {
            return this.o0000OOo == oooo000.o0000OOo && this.o0000Oo0 == oooo000.o0000Oo0 && this.o0000Oo == oooo000.o0000Oo && this.o0000OoO == oooo000.o0000OoO && this.o0000oOO == oooo000.o0000oOO && this.o0000ooO == oooo000.o0000ooO && this.o000 == oooo000.o000 && this.o000O000 == oooo000.o000O000 && this.o000O0o == oooo000.o000O0o && this.o000Oo0 == oooo000.o000Oo0 && this.o000O00O == oooo000.o000O00O && this.o000O0 == oooo000.o000O0 && this.o000O0Oo == oooo000.o000O0Oo && this.o000OO0O == oooo000.o000OO0O && this.o000O0O0 == oooo000.o000O0O0 && this.o000O0o0 == oooo000.o000O0o0 && this.o000O0oO == oooo000.o000O0oO && Float.compare(this.o000OoO, oooo000.o000OoO) == 0 && Float.compare(this.o000Ooo, oooo000.o000Ooo) == 0 && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO0, oooo000.o0000OO0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, oooo000.o0000OO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000o0O, oooo000.o0000o0O) && C4650Oooo0o0.HISPj7KHQ7(this.o0000o, oooo000.o0000o) && C4650Oooo0o0.HISPj7KHQ7(this.o0000oO0, oooo000.o0000oO0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOO, oooo000.o0000OOO) && Arrays.equals(this.o000O0O, oooo000.o000O0O) && C4650Oooo0o0.HISPj7KHQ7(this.o0000o0o, oooo000.o0000o0o) && C4650Oooo0o0.HISPj7KHQ7(this.o000O00, oooo000.o000O00) && C4650Oooo0o0.HISPj7KHQ7(this.o0000oo0, oooo000.o0000oo0) && eyd3OXAZgV(oooo000);
        }
        return false;
    }

    public final boolean eyd3OXAZgV(Oooo000 oooo000) {
        List list = this.o0000oOo;
        if (list.size() != oooo000.o0000oOo.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) oooo000.o0000oOo.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            int i = 0;
            String str = this.o0000OO0;
            int hashCode2 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.o0000OO;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.o0000OOO;
            int hashCode4 = (((((((((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.o0000OOo) * 31) + this.o0000Oo0) * 31) + this.o0000Oo) * 31) + this.o0000OoO) * 31;
            String str4 = this.o0000o0O;
            int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.o0000o0o;
            int hashCode6 = (hashCode5 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str5 = this.o0000o;
            int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.o0000oO0;
            if (str6 != null) {
                i = str6.hashCode();
            }
            this.hashCode = ((((((((((((((((Float.floatToIntBits(this.o000Ooo) + ((((Float.floatToIntBits(this.o000OoO) + ((((((((((hashCode7 + i) * 31) + this.o0000oOO) * 31) + ((int) this.o0000ooO)) * 31) + this.o000) * 31) + this.o000O000) * 31)) * 31) + this.o000O0o) * 31)) * 31) + this.o000Oo0) * 31) + this.o000O00O) * 31) + this.o000O0) * 31) + this.o000O0Oo) * 31) + this.o000OO0O) * 31) + this.o000O0O0) * 31) + this.o000O0o0) * 31) + this.o000O0oO;
        }
        return this.hashCode;
    }

    public final Bundle toBundle() {
        return BsUTWEAMAI(false);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.o0000OO0);
        sb.append(", ");
        sb.append(this.o0000OO);
        sb.append(", ");
        sb.append(this.o0000o);
        sb.append(", ");
        sb.append(this.o0000oO0);
        sb.append(", ");
        sb.append(this.o0000o0O);
        sb.append(", ");
        sb.append(this.o0000o0);
        sb.append(", ");
        sb.append(this.o0000OOO);
        sb.append(", [");
        sb.append(this.o000);
        sb.append(", ");
        sb.append(this.o000O000);
        sb.append(", ");
        sb.append(this.o000OoO);
        sb.append("], [");
        sb.append(this.o000O00O);
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.o000O0, "])");
    }
}
