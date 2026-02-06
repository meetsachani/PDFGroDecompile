package androidx.media3.common;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.common.collect.ImmutableList;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import oOOO0O0O.o00O000.OooO0OO;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O000.OooOOO0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class Wja3o2vx62 {
    private static final Wja3o2vx62 DEFAULT = new OooOO0O().OooOoo0();
    private static final String FIELD_ACCESSIBILITY_CHANNEL = Integer.toString(28, 36);
    private static final String FIELD_AVERAGE_BITRATE = Integer.toString(5, 36);
    private static final String FIELD_CHANNEL_COUNT = Integer.toString(23, 36);
    private static final String FIELD_CODECS = Integer.toString(7, 36);
    private static final String FIELD_COLOR_INFO = Integer.toString(22, 36);
    private static final String FIELD_CONTAINER_MIME_TYPE = Integer.toString(9, 36);
    private static final String FIELD_CRYPTO_TYPE = Integer.toString(29, 36);
    private static final String FIELD_DRM_INIT_DATA = Integer.toString(13, 36);
    private static final String FIELD_ENCODER_DELAY = Integer.toString(26, 36);
    private static final String FIELD_ENCODER_PADDING = Integer.toString(27, 36);
    private static final String FIELD_FRAME_RATE = Integer.toString(17, 36);
    private static final String FIELD_HEIGHT = Integer.toString(16, 36);
    private static final String FIELD_ID = Integer.toString(0, 36);
    private static final String FIELD_INITIALIZATION_DATA = Integer.toString(12, 36);
    private static final String FIELD_LABEL = Integer.toString(1, 36);
    private static final String FIELD_LABELS = Integer.toString(32, 36);
    private static final String FIELD_LANGUAGE = Integer.toString(2, 36);
    private static final String FIELD_MAX_INPUT_SIZE = Integer.toString(11, 36);
    private static final String FIELD_METADATA = Integer.toString(8, 36);
    private static final String FIELD_PCM_ENCODING = Integer.toString(25, 36);
    private static final String FIELD_PEAK_BITRATE = Integer.toString(6, 36);
    private static final String FIELD_PIXEL_WIDTH_HEIGHT_RATIO = Integer.toString(19, 36);
    private static final String FIELD_PROJECTION_DATA = Integer.toString(20, 36);
    private static final String FIELD_ROLE_FLAGS = Integer.toString(4, 36);
    private static final String FIELD_ROTATION_DEGREES = Integer.toString(18, 36);
    private static final String FIELD_SAMPLE_MIME_TYPE = Integer.toString(10, 36);
    private static final String FIELD_SAMPLE_RATE = Integer.toString(24, 36);
    private static final String FIELD_SELECTION_FLAGS = Integer.toString(3, 36);
    private static final String FIELD_STEREO_MODE = Integer.toString(21, 36);
    private static final String FIELD_SUBSAMPLE_OFFSET_US = Integer.toString(14, 36);
    private static final String FIELD_TILE_COUNT_HORIZONTAL = Integer.toString(30, 36);
    private static final String FIELD_TILE_COUNT_VERTICAL = Integer.toString(31, 36);
    private static final String FIELD_WIDTH = Integer.toString(15, 36);
    public final int BsUTWEAMAI;
    public final String DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final DrmInitData OooO;
    public final String OooO00o;
    public final Metadata OooO0O0;
    public final Object OooO0OO;
    public final String OooO0Oo;
    public final int OooO0o;
    public final String OooO0o0;
    public final int OooO0oO;
    public final List OooO0oo;
    public final long OooOO0;
    public final int OooOO0O;
    public final int OooOO0o;
    public final int OooOOO;
    public final float OooOOO0;
    public final float OooOOOO;
    public final byte[] OooOOOo;
    public final OooO0OO OooOOo;
    public final int OooOOo0;
    public final int OooOOoo;
    public final int OooOo;
    public final int OooOo0;
    public final int OooOo00;
    public final int OooOo0O;
    public final int OooOo0o;
    public final int OooOoO;
    public final int OooOoO0;
    public final int OooOoOO;
    public final int OooOoo0;
    public final int OyIbF7L6XB;
    public final int R7N8DF4OVS;
    public final int SJowARcXwM;
    public final String Wja3o2vx62;
    public final int cWbN6pumKk;
    public final List eyd3OXAZgV;
    private int hashCode;

    public Wja3o2vx62(OooOO0O oooOO0O) {
        boolean z;
        String str;
        this.HISPj7KHQ7 = oooOO0O.id;
        String OooOo0o2 = C1919OooOo0o.OooOo0o(oooOO0O.language);
        this.DxDJysLV5r = OooOo0o2;
        int i = 0;
        if (oooOO0O.labels.isEmpty() && oooOO0O.label != null) {
            this.eyd3OXAZgV = ImmutableList.of(new OooOOO0(OooOo0o2, oooOO0O.label));
            this.Wja3o2vx62 = oooOO0O.label;
        } else if (oooOO0O.labels.isEmpty() || oooOO0O.label != null) {
            if (!oooOO0O.labels.isEmpty() || oooOO0O.label != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= oooOO0O.labels.size()) {
                        z = false;
                        break;
                    } else if (((OooOOO0) oooOO0O.labels.get(i2)).Wja3o2vx62.equals(oooOO0O.label)) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            z = true;
            C8253OooO0Oo.OooOOO0(z);
            this.eyd3OXAZgV = oooOO0O.labels;
            this.Wja3o2vx62 = oooOO0O.label;
        } else {
            this.eyd3OXAZgV = oooOO0O.labels;
            List HISPj7KHQ72 = oooOO0O.labels;
            Iterator it2 = HISPj7KHQ72.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    str = ((OooOOO0) HISPj7KHQ72.get(0)).Wja3o2vx62;
                    break;
                }
                OooOOO0 oooOOO0 = (OooOOO0) it2.next();
                if (TextUtils.equals(oooOOO0.HISPj7KHQ7, OooOo0o2)) {
                    str = oooOOO0.Wja3o2vx62;
                    break;
                }
            }
            this.Wja3o2vx62 = str;
        }
        this.BsUTWEAMAI = oooOO0O.selectionFlags;
        this.R7N8DF4OVS = oooOO0O.roleFlags;
        int OooOoO02 = oooOO0O.averageBitrate;
        this.cWbN6pumKk = OooOoO02;
        int OooOoO2 = oooOO0O.peakBitrate;
        this.SJowARcXwM = OooOoO2;
        this.OyIbF7L6XB = OooOoO2 != -1 ? OooOoO2 : OooOoO02;
        this.OooO00o = oooOO0O.codecs;
        this.OooO0O0 = oooOO0O.metadata;
        this.OooO0OO = oooOO0O.customData;
        this.OooO0Oo = oooOO0O.containerMimeType;
        this.OooO0o0 = oooOO0O.sampleMimeType;
        this.OooO0o = oooOO0O.maxInputSize;
        this.OooO0oO = oooOO0O.maxNumReorderSamples;
        this.OooO0oo = oooOO0O.initializationData == null ? Collections.emptyList() : oooOO0O.initializationData;
        DrmInitData OyIbF7L6XB2 = oooOO0O.drmInitData;
        this.OooO = OyIbF7L6XB2;
        this.OooOO0 = oooOO0O.subsampleOffsetUs;
        this.OooOO0O = oooOO0O.width;
        this.OooOO0o = oooOO0O.height;
        this.OooOOO0 = oooOO0O.frameRate;
        this.OooOOO = oooOO0O.rotationDegrees == -1 ? 0 : oooOO0O.rotationDegrees;
        this.OooOOOO = oooOO0O.pixelWidthHeightRatio == -1.0f ? 1.0f : oooOO0O.pixelWidthHeightRatio;
        this.OooOOOo = oooOO0O.projectionData;
        this.OooOOo0 = oooOO0O.stereoMode;
        this.OooOOo = oooOO0O.colorInfo;
        this.OooOOoo = oooOO0O.channelCount;
        this.OooOo00 = oooOO0O.sampleRate;
        this.OooOo0 = oooOO0O.pcmEncoding;
        this.OooOo0O = oooOO0O.encoderDelay == -1 ? 0 : oooOO0O.encoderDelay;
        this.OooOo0o = oooOO0O.encoderPadding != -1 ? oooOO0O.encoderPadding : i;
        this.OooOo = oooOO0O.accessibilityChannel;
        this.OooOoO0 = oooOO0O.cueReplacementBehavior;
        this.OooOoO = oooOO0O.tileCountHorizontal;
        this.OooOoOO = oooOO0O.tileCountVertical;
        if (oooOO0O.cryptoType != 0 || OyIbF7L6XB2 == null) {
            this.OooOoo0 = oooOO0O.cryptoType;
        } else {
            this.OooOoo0 = 1;
        }
    }

    public static Wja3o2vx62 HISPj7KHQ7(Bundle bundle) {
        ImmutableList immutableList;
        OooOO0O oooOO0O = new OooOO0O();
        ClassLoader classLoader = HISPj7KHQ7.class.getClassLoader();
        int i = C1919OooOo0o.HISPj7KHQ7;
        bundle.setClassLoader(classLoader);
        String string = bundle.getString(FIELD_ID);
        Wja3o2vx62 wja3o2vx62 = DEFAULT;
        String str = wja3o2vx62.HISPj7KHQ7;
        if (string == null) {
            string = str;
        }
        oooOO0O.OoooO0(string);
        String string2 = bundle.getString(FIELD_LABEL);
        if (string2 == null) {
            string2 = wja3o2vx62.Wja3o2vx62;
        }
        oooOO0O.OoooO(string2);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_LABELS);
        int i2 = 0;
        if (parcelableArrayList == null) {
            immutableList = ImmutableList.of();
        } else {
            o00O0O builder = ImmutableList.builder();
            for (int i3 = 0; i3 < parcelableArrayList.size(); i3++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i3);
                bundle2.getClass();
                builder.Ooooo0o(OooOOO0.HISPj7KHQ7(bundle2));
            }
            immutableList = builder.OoooooO();
        }
        oooOO0O.OoooOO0(immutableList);
        String string3 = bundle.getString(FIELD_LANGUAGE);
        if (string3 == null) {
            string3 = wja3o2vx62.DxDJysLV5r;
        }
        oooOO0O.o000oOoO(string3);
        oooOO0O.Oooooo(bundle.getInt(FIELD_SELECTION_FLAGS, wja3o2vx62.BsUTWEAMAI));
        oooOO0O.OooooO0(bundle.getInt(FIELD_ROLE_FLAGS, wja3o2vx62.R7N8DF4OVS));
        oooOO0O.OooOooO(bundle.getInt(FIELD_AVERAGE_BITRATE, wja3o2vx62.cWbN6pumKk));
        oooOO0O.OoooOoo(bundle.getInt(FIELD_PEAK_BITRATE, wja3o2vx62.SJowARcXwM));
        String string4 = bundle.getString(FIELD_CODECS);
        if (string4 == null) {
            string4 = wja3o2vx62.OooO00o;
        }
        oooOO0O.Oooo000(string4);
        Metadata metadata = (Metadata) bundle.getParcelable(FIELD_METADATA);
        if (metadata == null) {
            metadata = wja3o2vx62.OooO0O0;
        }
        oooOO0O.OoooOo0(metadata);
        String string5 = bundle.getString(FIELD_CONTAINER_MIME_TYPE);
        if (string5 == null) {
            string5 = wja3o2vx62.OooO0Oo;
        }
        oooOO0O.Oooo00o(string5);
        String string6 = bundle.getString(FIELD_SAMPLE_MIME_TYPE);
        if (string6 == null) {
            string6 = wja3o2vx62.OooO0o0;
        }
        oooOO0O.OooooOo(string6);
        oooOO0O.OoooOOO(bundle.getInt(FIELD_MAX_INPUT_SIZE, wja3o2vx62.OooO0o));
        ArrayList arrayList = new ArrayList();
        while (true) {
            byte[] byteArray = bundle.getByteArray(FIELD_INITIALIZATION_DATA + "_" + Integer.toString(i2, 36));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i2++;
        }
        oooOO0O.OoooO0O(arrayList);
        oooOO0O.Oooo0o0((DrmInitData) bundle.getParcelable(FIELD_DRM_INIT_DATA));
        String str2 = FIELD_SUBSAMPLE_OFFSET_US;
        Wja3o2vx62 wja3o2vx622 = DEFAULT;
        oooOO0O.Ooooooo(bundle.getLong(str2, wja3o2vx622.OooOO0));
        oooOO0O.o00O0O(bundle.getInt(FIELD_WIDTH, wja3o2vx622.OooOO0O));
        oooOO0O.Oooo(bundle.getInt(FIELD_HEIGHT, wja3o2vx622.OooOO0o));
        oooOO0O.Oooo0oo(bundle.getFloat(FIELD_FRAME_RATE, wja3o2vx622.OooOOO0));
        oooOO0O.OooooOO(bundle.getInt(FIELD_ROTATION_DEGREES, wja3o2vx622.OooOOO));
        oooOO0O.Ooooo00(bundle.getFloat(FIELD_PIXEL_WIDTH_HEIGHT_RATIO, wja3o2vx622.OooOOOO));
        oooOO0O.Ooooo0o(bundle.getByteArray(FIELD_PROJECTION_DATA));
        oooOO0O.OoooooO(bundle.getInt(FIELD_STEREO_MODE, wja3o2vx622.OooOOo0));
        Bundle bundle3 = bundle.getBundle(FIELD_COLOR_INFO);
        if (bundle3 != null) {
            oooOO0O.Oooo00O(OooO0OO.DxDJysLV5r(bundle3));
        }
        oooOO0O.OooOooo(bundle.getInt(FIELD_CHANNEL_COUNT, wja3o2vx622.OooOOoo));
        oooOO0O.Oooooo0(bundle.getInt(FIELD_SAMPLE_RATE, wja3o2vx622.OooOo00));
        oooOO0O.OoooOoO(bundle.getInt(FIELD_PCM_ENCODING, wja3o2vx622.OooOo0));
        oooOO0O.Oooo0o(bundle.getInt(FIELD_ENCODER_DELAY, wja3o2vx622.OooOo0O));
        oooOO0O.Oooo0oO(bundle.getInt(FIELD_ENCODER_PADDING, wja3o2vx622.OooOo0o));
        oooOO0O.OooOoo(bundle.getInt(FIELD_ACCESSIBILITY_CHANNEL, wja3o2vx622.OooOo));
        oooOO0O.o0OoOo0(bundle.getInt(FIELD_TILE_COUNT_HORIZONTAL, wja3o2vx622.OooOoO));
        oooOO0O.ooOO(bundle.getInt(FIELD_TILE_COUNT_VERTICAL, wja3o2vx622.OooOoOO));
        oooOO0O.Oooo0(bundle.getInt(FIELD_CRYPTO_TYPE, wja3o2vx622.OooOoo0));
        return new Wja3o2vx62(oooOO0O);
    }

    public final Bundle DxDJysLV5r() {
        Bundle bundle = new Bundle();
        bundle.putString(FIELD_ID, this.HISPj7KHQ7);
        bundle.putString(FIELD_LABEL, this.Wja3o2vx62);
        String str = FIELD_LABELS;
        List<OooOOO0> list = this.eyd3OXAZgV;
        ArrayList arrayList = new ArrayList(list.size());
        for (OooOOO0 Wja3o2vx622 : list) {
            arrayList.add(Wja3o2vx622.Wja3o2vx62());
        }
        bundle.putParcelableArrayList(str, arrayList);
        bundle.putString(FIELD_LANGUAGE, this.DxDJysLV5r);
        bundle.putInt(FIELD_SELECTION_FLAGS, this.BsUTWEAMAI);
        bundle.putInt(FIELD_ROLE_FLAGS, this.R7N8DF4OVS);
        bundle.putInt(FIELD_AVERAGE_BITRATE, this.cWbN6pumKk);
        bundle.putInt(FIELD_PEAK_BITRATE, this.SJowARcXwM);
        bundle.putString(FIELD_CODECS, this.OooO00o);
        bundle.putParcelable(FIELD_METADATA, this.OooO0O0);
        bundle.putString(FIELD_CONTAINER_MIME_TYPE, this.OooO0Oo);
        bundle.putString(FIELD_SAMPLE_MIME_TYPE, this.OooO0o0);
        bundle.putInt(FIELD_MAX_INPUT_SIZE, this.OooO0o);
        int i = 0;
        while (true) {
            List list2 = this.OooO0oo;
            if (i >= list2.size()) {
                break;
            }
            bundle.putByteArray(FIELD_INITIALIZATION_DATA + "_" + Integer.toString(i, 36), (byte[]) list2.get(i));
            i++;
        }
        bundle.putParcelable(FIELD_DRM_INIT_DATA, this.OooO);
        bundle.putLong(FIELD_SUBSAMPLE_OFFSET_US, this.OooOO0);
        bundle.putInt(FIELD_WIDTH, this.OooOO0O);
        bundle.putInt(FIELD_HEIGHT, this.OooOO0o);
        bundle.putFloat(FIELD_FRAME_RATE, this.OooOOO0);
        bundle.putInt(FIELD_ROTATION_DEGREES, this.OooOOO);
        bundle.putFloat(FIELD_PIXEL_WIDTH_HEIGHT_RATIO, this.OooOOOO);
        bundle.putByteArray(FIELD_PROJECTION_DATA, this.OooOOOo);
        bundle.putInt(FIELD_STEREO_MODE, this.OooOOo0);
        OooO0OO oooO0OO = this.OooOOo;
        if (oooO0OO != null) {
            bundle.putBundle(FIELD_COLOR_INFO, oooO0OO.OyIbF7L6XB());
        }
        bundle.putInt(FIELD_CHANNEL_COUNT, this.OooOOoo);
        bundle.putInt(FIELD_SAMPLE_RATE, this.OooOo00);
        bundle.putInt(FIELD_PCM_ENCODING, this.OooOo0);
        bundle.putInt(FIELD_ENCODER_DELAY, this.OooOo0O);
        bundle.putInt(FIELD_ENCODER_PADDING, this.OooOo0o);
        bundle.putInt(FIELD_ACCESSIBILITY_CHANNEL, this.OooOo);
        bundle.putInt(FIELD_TILE_COUNT_HORIZONTAL, this.OooOoO);
        bundle.putInt(FIELD_TILE_COUNT_VERTICAL, this.OooOoOO);
        bundle.putInt(FIELD_CRYPTO_TYPE, this.OooOoo0);
        return bundle;
    }

    public final int Wja3o2vx62() {
        int i;
        int i2 = this.OooOO0O;
        if (i2 == -1 || (i = this.OooOO0o) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || Wja3o2vx62.class != obj.getClass()) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        int i2 = this.hashCode;
        if (i2 == 0 || (i = wja3o2vx62.hashCode) == 0 || i2 == i) {
            return this.BsUTWEAMAI == wja3o2vx62.BsUTWEAMAI && this.R7N8DF4OVS == wja3o2vx62.R7N8DF4OVS && this.cWbN6pumKk == wja3o2vx62.cWbN6pumKk && this.SJowARcXwM == wja3o2vx62.SJowARcXwM && this.OooO0o == wja3o2vx62.OooO0o && this.OooOO0 == wja3o2vx62.OooOO0 && this.OooOO0O == wja3o2vx62.OooOO0O && this.OooOO0o == wja3o2vx62.OooOO0o && this.OooOOO == wja3o2vx62.OooOOO && this.OooOOo0 == wja3o2vx62.OooOOo0 && this.OooOOoo == wja3o2vx62.OooOOoo && this.OooOo00 == wja3o2vx62.OooOo00 && this.OooOo0 == wja3o2vx62.OooOo0 && this.OooOo0O == wja3o2vx62.OooOo0O && this.OooOo0o == wja3o2vx62.OooOo0o && this.OooOo == wja3o2vx62.OooOo && this.OooOoO == wja3o2vx62.OooOoO && this.OooOoOO == wja3o2vx62.OooOoOO && this.OooOoo0 == wja3o2vx62.OooOoo0 && Float.compare(this.OooOOO0, wja3o2vx62.OooOOO0) == 0 && Float.compare(this.OooOOOO, wja3o2vx62.OooOOOO) == 0 && Objects.equals(this.HISPj7KHQ7, wja3o2vx62.HISPj7KHQ7) && Objects.equals(this.Wja3o2vx62, wja3o2vx62.Wja3o2vx62) && this.eyd3OXAZgV.equals(wja3o2vx62.eyd3OXAZgV) && Objects.equals(this.OooO00o, wja3o2vx62.OooO00o) && Objects.equals(this.OooO0Oo, wja3o2vx62.OooO0Oo) && Objects.equals(this.OooO0o0, wja3o2vx62.OooO0o0) && Objects.equals(this.DxDJysLV5r, wja3o2vx62.DxDJysLV5r) && Arrays.equals(this.OooOOOo, wja3o2vx62.OooOOOo) && Objects.equals(this.OooO0O0, wja3o2vx62.OooO0O0) && Objects.equals(this.OooOOo, wja3o2vx62.OooOOo) && Objects.equals(this.OooO, wja3o2vx62.OooO) && eyd3OXAZgV(wja3o2vx62) && Objects.equals(this.OooO0OO, wja3o2vx62.OooO0OO);
        }
        return false;
    }

    public final boolean eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        List list = this.OooO0oo;
        if (list.size() != wja3o2vx62.OooO0oo.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) wja3o2vx62.OooO0oo.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            int i = 0;
            String str = this.HISPj7KHQ7;
            int hashCode2 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.Wja3o2vx62;
            int hashCode3 = (this.eyd3OXAZgV.hashCode() + ((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.DxDJysLV5r;
            int hashCode4 = (((((((((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.BsUTWEAMAI) * 31) + this.R7N8DF4OVS) * 31) + this.cWbN6pumKk) * 31) + this.SJowARcXwM) * 31;
            String str4 = this.OooO00o;
            int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.OooO0O0;
            int hashCode6 = (hashCode5 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            Object obj = this.OooO0OO;
            int hashCode7 = (hashCode6 + (obj == null ? 0 : obj.hashCode())) * 31;
            String str5 = this.OooO0Oo;
            int hashCode8 = (hashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.OooO0o0;
            if (str6 != null) {
                i = str6.hashCode();
            }
            this.hashCode = ((((((((((((((((((((Float.floatToIntBits(this.OooOOOO) + ((((Float.floatToIntBits(this.OooOOO0) + ((((((((((hashCode8 + i) * 31) + this.OooO0o) * 31) + ((int) this.OooOO0)) * 31) + this.OooOO0O) * 31) + this.OooOO0o) * 31)) * 31) + this.OooOOO) * 31)) * 31) + this.OooOOo0) * 31) + this.OooOOoo) * 31) + this.OooOo00) * 31) + this.OooOo0) * 31) + this.OooOo0O) * 31) + this.OooOo0o) * 31) + this.OooOo) * 31) + this.OooOoO) * 31) + this.OooOoOO) * 31) + this.OooOoo0;
        }
        return this.hashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.HISPj7KHQ7);
        sb.append(", ");
        sb.append(this.Wja3o2vx62);
        sb.append(", ");
        sb.append(this.OooO0Oo);
        sb.append(", ");
        sb.append(this.OooO0o0);
        sb.append(", ");
        sb.append(this.OooO00o);
        sb.append(", ");
        sb.append(this.OyIbF7L6XB);
        sb.append(", ");
        sb.append(this.DxDJysLV5r);
        sb.append(", [");
        sb.append(this.OooOO0O);
        sb.append(", ");
        sb.append(this.OooOO0o);
        sb.append(", ");
        sb.append(this.OooOOO0);
        sb.append(", ");
        sb.append(this.OooOOo);
        sb.append("], [");
        sb.append(this.OooOOoo);
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.OooOo00, "])");
    }
}
