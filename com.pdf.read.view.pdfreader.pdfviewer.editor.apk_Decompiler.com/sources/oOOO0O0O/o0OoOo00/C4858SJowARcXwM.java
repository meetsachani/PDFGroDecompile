package oOOO0O0O.o0oOoo00;

import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.common.primitives.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.Map;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0Oo0.o0OoOo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oOoo00.SJowARcXwM  reason: case insensitive filesystem */
public final class C4858SJowARcXwM extends OooOOOO {
    private static final int FIELD_ALLOW_AUDIO_MIXED_CHANNEL_COUNT_ADAPTIVENESS = 1006;
    private static final int FIELD_ALLOW_AUDIO_MIXED_DECODER_SUPPORT_ADAPTIVENESS = 1015;
    private static final int FIELD_ALLOW_AUDIO_MIXED_MIME_TYPE_ADAPTIVENESS = 1004;
    private static final int FIELD_ALLOW_AUDIO_MIXED_SAMPLE_RATE_ADAPTIVENESS = 1005;
    private static final int FIELD_ALLOW_MULTIPLE_ADAPTIVE_SELECTIONS = 1009;
    private static final int FIELD_ALLOW_VIDEO_MIXED_DECODER_SUPPORT_ADAPTIVENESS = 1014;
    private static final int FIELD_ALLOW_VIDEO_MIXED_MIME_TYPE_ADAPTIVENESS = 1001;
    private static final int FIELD_ALLOW_VIDEO_NON_SEAMLESS_ADAPTIVENESS = 1002;
    private static final int FIELD_CONSTRAIN_AUDIO_CHANNEL_COUNT_TO_DEVICE_CAPABILITIES = 1016;
    private static final int FIELD_EXCEED_AUDIO_CONSTRAINTS_IF_NCESSARY = 1003;
    private static final int FIELD_EXCEED_RENDERER_CAPABILITIES_IF_NECESSARY = 1007;
    private static final int FIELD_EXCEED_VIDEO_CONSTRAINTS_IF_NECESSARY = 1000;
    private static final int FIELD_RENDERER_DISABLED_INDICES = 1013;
    private static final int FIELD_SELECTION_OVERRIDES = 1012;
    private static final int FIELD_SELECTION_OVERRIDES_RENDERER_INDICES = 1010;
    private static final int FIELD_SELECTION_OVERRIDES_TRACK_GROUP_ARRAYS = 1011;
    private static final int FIELD_TUNNELING_ENABLED = 1008;
    public static final /* synthetic */ int o000Oo00 = 0;
    public final boolean o000O;
    public final boolean o000O0O0;
    public final boolean o000O0Oo;
    public final boolean o000O0o0;
    public final boolean o000O0oO;
    public final boolean o000O0oo;
    public final boolean o000OO00;
    public final boolean o000OO0O;
    public final boolean o000OO0o;
    public final boolean o000OOO;
    public final boolean o000OOo0;
    public final boolean o000OOoO;
    public final boolean o0OoO0o;
    /* access modifiers changed from: private */
    public final SparseBooleanArray rendererDisabledFlags;
    /* access modifiers changed from: private */
    public final SparseArray<Map<o0OoOo0, C4856OyIbF7L6XB>> selectionOverrides;

    static {
        new C4858SJowARcXwM(new C4860cWbN6pumKk());
    }

    public C4858SJowARcXwM(C4860cWbN6pumKk cwbn6pumkk) {
        super(cwbn6pumkk);
        this.o000O0Oo = cwbn6pumkk.exceedVideoConstraintsIfNecessary;
        this.o000OO0O = cwbn6pumkk.allowVideoMixedMimeTypeAdaptiveness;
        this.o000O0O0 = cwbn6pumkk.allowVideoNonSeamlessAdaptiveness;
        this.o000O0o0 = cwbn6pumkk.allowVideoMixedDecoderSupportAdaptiveness;
        this.o000O0oO = cwbn6pumkk.exceedAudioConstraintsIfNecessary;
        this.o000O0oo = cwbn6pumkk.allowAudioMixedMimeTypeAdaptiveness;
        this.o000O = cwbn6pumkk.allowAudioMixedSampleRateAdaptiveness;
        this.o000OO00 = cwbn6pumkk.allowAudioMixedChannelCountAdaptiveness;
        this.o0OoO0o = cwbn6pumkk.allowAudioMixedDecoderSupportAdaptiveness;
        this.o000OO0o = cwbn6pumkk.constrainAudioChannelCountToDeviceCapabilities;
        this.o000OOO = cwbn6pumkk.exceedRendererCapabilitiesIfNecessary;
        this.o000OOo0 = cwbn6pumkk.tunnelingEnabled;
        this.o000OOoO = cwbn6pumkk.allowMultipleAdaptiveSelections;
        this.selectionOverrides = cwbn6pumkk.selectionOverrides;
        this.rendererDisabledFlags = cwbn6pumkk.rendererDisabledFlags;
    }

    public final boolean BsUTWEAMAI(int i, o0OoOo0 o0oooo0) {
        Map map = this.selectionOverrides.get(i);
        return map != null && map.containsKey(o0oooo0);
    }

    public final C4856OyIbF7L6XB DxDJysLV5r(int i, o0OoOo0 o0oooo0) {
        Map map = this.selectionOverrides.get(i);
        if (map != null) {
            return (C4856OyIbF7L6XB) map.get(o0oooo0);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4858SJowARcXwM.class != obj.getClass()) {
            return false;
        }
        C4858SJowARcXwM sJowARcXwM = (C4858SJowARcXwM) obj;
        if (super.equals(sJowARcXwM) && this.o000O0Oo == sJowARcXwM.o000O0Oo && this.o000OO0O == sJowARcXwM.o000OO0O && this.o000O0O0 == sJowARcXwM.o000O0O0 && this.o000O0o0 == sJowARcXwM.o000O0o0 && this.o000O0oO == sJowARcXwM.o000O0oO && this.o000O0oo == sJowARcXwM.o000O0oo && this.o000O == sJowARcXwM.o000O && this.o000OO00 == sJowARcXwM.o000OO00 && this.o0OoO0o == sJowARcXwM.o0OoO0o && this.o000OO0o == sJowARcXwM.o000OO0o && this.o000OOO == sJowARcXwM.o000OOO && this.o000OOo0 == sJowARcXwM.o000OOo0 && this.o000OOoO == sJowARcXwM.o000OOoO) {
            SparseBooleanArray sparseBooleanArray = this.rendererDisabledFlags;
            SparseBooleanArray sparseBooleanArray2 = sJowARcXwM.rendererDisabledFlags;
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() == size) {
                int i = 0;
                while (true) {
                    if (i >= size) {
                        SparseArray<Map<o0OoOo0, C4856OyIbF7L6XB>> sparseArray = this.selectionOverrides;
                        SparseArray<Map<o0OoOo0, C4856OyIbF7L6XB>> sparseArray2 = sJowARcXwM.selectionOverrides;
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
                                            o0OoOo0 o0oooo0 = (o0OoOo0) entry.getKey();
                                            if (valueAt2.containsKey(o0oooo0)) {
                                                if (!C4650Oooo0o0.HISPj7KHQ7(entry.getValue(), valueAt2.get(o0oooo0))) {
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

    public final boolean eyd3OXAZgV(int i) {
        return this.rendererDisabledFlags.get(i);
    }

    public final int hashCode() {
        return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.o000O0Oo ? 1 : 0)) * 31) + (this.o000OO0O ? 1 : 0)) * 31) + (this.o000O0O0 ? 1 : 0)) * 31) + (this.o000O0o0 ? 1 : 0)) * 31) + (this.o000O0oO ? 1 : 0)) * 31) + (this.o000O0oo ? 1 : 0)) * 31) + (this.o000O ? 1 : 0)) * 31) + (this.o000OO00 ? 1 : 0)) * 31) + (this.o0OoO0o ? 1 : 0)) * 31) + (this.o000OO0o ? 1 : 0)) * 31) + (this.o000OOO ? 1 : 0)) * 31) + (this.o000OOo0 ? 1 : 0)) * 31) + (this.o000OOoO ? 1 : 0);
    }

    public final Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putBoolean(Integer.toString(1000, 36), this.o000O0Oo);
        bundle.putBoolean(Integer.toString(1001, 36), this.o000OO0O);
        bundle.putBoolean(Integer.toString(1002, 36), this.o000O0O0);
        bundle.putBoolean(Integer.toString(1014, 36), this.o000O0o0);
        bundle.putBoolean(Integer.toString(1003, 36), this.o000O0oO);
        bundle.putBoolean(Integer.toString(1004, 36), this.o000O0oo);
        bundle.putBoolean(Integer.toString(1005, 36), this.o000O);
        bundle.putBoolean(Integer.toString(1006, 36), this.o000OO00);
        bundle.putBoolean(Integer.toString(1015, 36), this.o0OoO0o);
        bundle.putBoolean(Integer.toString(1016, 36), this.o000OO0o);
        bundle.putBoolean(Integer.toString(1007, 36), this.o000OOO);
        bundle.putBoolean(Integer.toString(1008, 36), this.o000OOo0);
        bundle.putBoolean(Integer.toString(1009, 36), this.o000OOoO);
        SparseArray<Map<o0OoOo0, C4856OyIbF7L6XB>> sparseArray = this.selectionOverrides;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            int keyAt = sparseArray.keyAt(i);
            for (Map.Entry entry : sparseArray.valueAt(i).entrySet()) {
                C4856OyIbF7L6XB oyIbF7L6XB = (C4856OyIbF7L6XB) entry.getValue();
                if (oyIbF7L6XB != null) {
                    sparseArray2.put(arrayList2.size(), oyIbF7L6XB);
                }
                arrayList2.add((o0OoOo0) entry.getKey());
                arrayList.add(Integer.valueOf(keyAt));
            }
            bundle.putIntArray(Integer.toString(1010, 36), HISPj7KHQ7.BsUTWEAMAI(arrayList));
            bundle.putParcelableArrayList(Integer.toString(1011, 36), C4651Wja3o2vx62.OoooOoO(arrayList2));
            String num = Integer.toString(1012, 36);
            SparseArray sparseArray3 = new SparseArray(sparseArray2.size());
            for (int i2 = 0; i2 < sparseArray2.size(); i2++) {
                sparseArray3.put(sparseArray2.keyAt(i2), ((C4143OooO0O0) sparseArray2.valueAt(i2)).toBundle());
            }
            bundle.putSparseParcelableArray(num, sparseArray3);
        }
        String num2 = Integer.toString(1013, 36);
        SparseBooleanArray sparseBooleanArray = this.rendererDisabledFlags;
        int[] iArr = new int[sparseBooleanArray.size()];
        for (int i3 = 0; i3 < sparseBooleanArray.size(); i3++) {
            iArr[i3] = sparseBooleanArray.keyAt(i3);
        }
        bundle.putIntArray(num2, iArr);
        return bundle;
    }
}
