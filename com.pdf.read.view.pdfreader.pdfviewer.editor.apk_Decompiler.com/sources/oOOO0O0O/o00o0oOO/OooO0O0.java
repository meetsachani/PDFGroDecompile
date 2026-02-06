package oOOO0O0O.o00O0OOo;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ironsource.f9;
import java.util.Map;
import oOOO0O0O.o00O000.C1902OoooOoO;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OO0.C2126o00ooo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OooO0O0 extends C1902OoooOoO {
    private static final String FIELD_ALLOW_AUDIO_MIXED_CHANNEL_COUNT_ADAPTIVENESS = Integer.toString(1006, 36);
    private static final String FIELD_ALLOW_AUDIO_MIXED_DECODER_SUPPORT_ADAPTIVENESS = Integer.toString(1015, 36);
    private static final String FIELD_ALLOW_AUDIO_MIXED_MIME_TYPE_ADAPTIVENESS = Integer.toString(1004, 36);
    private static final String FIELD_ALLOW_AUDIO_MIXED_SAMPLE_RATE_ADAPTIVENESS = Integer.toString(1005, 36);
    private static final String FIELD_ALLOW_AUDIO_NON_SEAMLESS_ADAPTIVENESS = Integer.toString(1018, 36);
    private static final String FIELD_ALLOW_INVALIDATE_SELECTIONS_ON_RENDERER_CAPABILITIES_CHANGE = Integer.toString(1017, 36);
    private static final String FIELD_ALLOW_MULTIPLE_ADAPTIVE_SELECTIONS = Integer.toString(1009, 36);
    private static final String FIELD_ALLOW_VIDEO_MIXED_DECODER_SUPPORT_ADAPTIVENESS = Integer.toString(f9.j, 36);
    private static final String FIELD_ALLOW_VIDEO_MIXED_MIME_TYPE_ADAPTIVENESS = Integer.toString(1001, 36);
    private static final String FIELD_ALLOW_VIDEO_NON_SEAMLESS_ADAPTIVENESS = Integer.toString(1002, 36);
    private static final String FIELD_CONSTRAIN_AUDIO_CHANNEL_COUNT_TO_DEVICE_CAPABILITIES = Integer.toString(f9.l, 36);
    private static final String FIELD_EXCEED_AUDIO_CONSTRAINTS_IF_NECESSARY = Integer.toString(1003, 36);
    private static final String FIELD_EXCEED_RENDERER_CAPABILITIES_IF_NECESSARY = Integer.toString(1007, 36);
    private static final String FIELD_EXCEED_VIDEO_CONSTRAINTS_IF_NECESSARY = Integer.toString(1000, 36);
    private static final String FIELD_RENDERER_DISABLED_INDICES = Integer.toString(f9.i, 36);
    private static final String FIELD_SELECTION_OVERRIDES = Integer.toString(TTAdConstant.IMAGE_MODE_1012, 36);
    private static final String FIELD_SELECTION_OVERRIDES_RENDERER_INDICES = Integer.toString(1010, 36);
    private static final String FIELD_SELECTION_OVERRIDES_TRACK_GROUP_ARRAYS = Integer.toString(1011, 36);
    private static final String FIELD_TUNNELING_ENABLED = Integer.toString(1008, 36);
    public static final /* synthetic */ int Oooo0 = 0;
    public final boolean OooOo;
    public final boolean OooOo0;
    public final boolean OooOo00;
    public final boolean OooOo0O;
    public final boolean OooOo0o;
    public final boolean OooOoO;
    public final boolean OooOoO0;
    public final boolean OooOoOO;
    public final boolean OooOoo;
    public final boolean OooOoo0;
    public final boolean OooOooO;
    public final boolean OooOooo;
    public final boolean Oooo000;
    public final boolean Oooo00O;
    public final boolean Oooo00o;
    private final SparseBooleanArray rendererDisabledFlags;
    private final SparseArray<Map<C2126o00ooo, Object>> selectionOverrides;

    static {
        new OooO0O0(new OooO00o());
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public OooO0O0(OooO00o oooO00o) {
        super(oooO00o);
        this.OooOo00 = oooO00o.exceedVideoConstraintsIfNecessary;
        this.OooOo0 = oooO00o.allowVideoMixedMimeTypeAdaptiveness;
        this.OooOo0O = oooO00o.allowVideoNonSeamlessAdaptiveness;
        this.OooOo0o = oooO00o.allowVideoMixedDecoderSupportAdaptiveness;
        this.OooOo = oooO00o.exceedAudioConstraintsIfNecessary;
        this.OooOoO0 = oooO00o.allowAudioMixedMimeTypeAdaptiveness;
        this.OooOoO = oooO00o.allowAudioMixedSampleRateAdaptiveness;
        this.OooOoOO = oooO00o.allowAudioMixedChannelCountAdaptiveness;
        this.OooOoo0 = oooO00o.allowAudioMixedDecoderSupportAdaptiveness;
        this.OooOoo = oooO00o.allowAudioNonSeamlessAdaptiveness;
        this.OooOooO = oooO00o.constrainAudioChannelCountToDeviceCapabilities;
        this.OooOooo = oooO00o.exceedRendererCapabilitiesIfNecessary;
        this.Oooo000 = oooO00o.tunnelingEnabled;
        this.Oooo00O = oooO00o.allowMultipleAdaptiveSelections;
        this.Oooo00o = oooO00o.allowInvalidateSelectionsOnRendererCapabilitiesChange;
        this.selectionOverrides = oooO00o.selectionOverrides;
        this.rendererDisabledFlags = oooO00o.rendererDisabledFlags;
    }

    public final boolean HISPj7KHQ7(int i) {
        return this.rendererDisabledFlags.get(i);
    }

    public final void Wja3o2vx62(int i, C2126o00ooo o00ooo) {
        Map map = this.selectionOverrides.get(i);
        if (map != null) {
            C2371HISPj7KHQ7.OooOo00(map.get(o00ooo));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OooO0O0.class != obj.getClass()) {
            return false;
        }
        OooO0O0 oooO0O0 = (OooO0O0) obj;
        if (super.equals(oooO0O0) && this.OooOo00 == oooO0O0.OooOo00 && this.OooOo0 == oooO0O0.OooOo0 && this.OooOo0O == oooO0O0.OooOo0O && this.OooOo0o == oooO0O0.OooOo0o && this.OooOo == oooO0O0.OooOo && this.OooOoO0 == oooO0O0.OooOoO0 && this.OooOoO == oooO0O0.OooOoO && this.OooOoOO == oooO0O0.OooOoOO && this.OooOoo0 == oooO0O0.OooOoo0 && this.OooOoo == oooO0O0.OooOoo && this.OooOooO == oooO0O0.OooOooO && this.OooOooo == oooO0O0.OooOooo && this.Oooo000 == oooO0O0.Oooo000 && this.Oooo00O == oooO0O0.Oooo00O && this.Oooo00o == oooO0O0.Oooo00o) {
            SparseBooleanArray sparseBooleanArray = this.rendererDisabledFlags;
            SparseBooleanArray sparseBooleanArray2 = oooO0O0.rendererDisabledFlags;
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() == size) {
                int i = 0;
                while (true) {
                    if (i >= size) {
                        SparseArray<Map<C2126o00ooo, Object>> sparseArray = this.selectionOverrides;
                        SparseArray<Map<C2126o00ooo, Object>> sparseArray2 = oooO0O0.selectionOverrides;
                        int size2 = sparseArray.size();
                        if (sparseArray2.size() == size2) {
                            int i2 = 0;
                            while (i2 < size2) {
                                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                                if (indexOfKey >= 0) {
                                    Map valueAt = sparseArray.valueAt(i2);
                                    Map valueAt2 = sparseArray2.valueAt(indexOfKey);
                                    if (valueAt2.size() == valueAt.size()) {
                                        for (Map.Entry entry : valueAt.entrySet()) {
                                            C2126o00ooo o00ooo = (C2126o00ooo) entry.getKey();
                                            if (valueAt2.containsKey(o00ooo)) {
                                                if (!C1919OooOo0o.HISPj7KHQ7(entry.getValue(), valueAt2.get(o00ooo))) {
                                                }
                                            }
                                        }
                                        i2++;
                                    }
                                }
                            }
                            return true;
                        }
                    } else if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        return false;
    }

    public final boolean eyd3OXAZgV(int i, C2126o00ooo o00ooo) {
        Map map = this.selectionOverrides.get(i);
        return map != null && map.containsKey(o00ooo);
    }

    public final int hashCode() {
        return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.OooOo00 ? 1 : 0)) * 31) + (this.OooOo0 ? 1 : 0)) * 31) + (this.OooOo0O ? 1 : 0)) * 31) + (this.OooOo0o ? 1 : 0)) * 31) + (this.OooOo ? 1 : 0)) * 31) + (this.OooOoO0 ? 1 : 0)) * 31) + (this.OooOoO ? 1 : 0)) * 31) + (this.OooOoOO ? 1 : 0)) * 31) + (this.OooOoo0 ? 1 : 0)) * 31) + (this.OooOoo ? 1 : 0)) * 31) + (this.OooOooO ? 1 : 0)) * 31) + (this.OooOooo ? 1 : 0)) * 31) + (this.Oooo000 ? 1 : 0)) * 31) + (this.Oooo00O ? 1 : 0)) * 31) + (this.Oooo00o ? 1 : 0);
    }
}
