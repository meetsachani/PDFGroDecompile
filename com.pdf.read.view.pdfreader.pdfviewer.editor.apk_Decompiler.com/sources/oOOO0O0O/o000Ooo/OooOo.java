package oOOO0O0O.o000OOO;

import android.os.Bundle;
import java.util.HashSet;
import java.util.Set;

public final class OooOo {
    private static final String EXTRA_DATA_TYPE_RESULTS_DATA = "android.remoteinput.dataTypeResultsData";
    private static final String EXTRA_RESULTS_SOURCE = "android.remoteinput.resultsSource";
    private final boolean mAllowFreeFormTextInput;
    private final Set<String> mAllowedDataTypes;
    private final CharSequence[] mChoices;
    private final int mEditChoicesBeforeSending;
    private final Bundle mExtras;
    private final CharSequence mLabel;
    private final String mResultKey;

    public OooOo(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, int i, Bundle bundle, HashSet hashSet) {
        this.mResultKey = str;
        this.mLabel = charSequence;
        this.mChoices = charSequenceArr;
        this.mAllowFreeFormTextInput = z;
        this.mEditChoicesBeforeSending = i;
        this.mExtras = bundle;
        this.mAllowedDataTypes = hashSet;
        if (i == 2 && !z) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public final Bundle BsUTWEAMAI() {
        return this.mExtras;
    }

    public final int DxDJysLV5r() {
        return this.mEditChoicesBeforeSending;
    }

    public final boolean HISPj7KHQ7() {
        return this.mAllowFreeFormTextInput;
    }

    public final CharSequence R7N8DF4OVS() {
        return this.mLabel;
    }

    public final Set Wja3o2vx62() {
        return this.mAllowedDataTypes;
    }

    public final String cWbN6pumKk() {
        return this.mResultKey;
    }

    public final CharSequence[] eyd3OXAZgV() {
        return this.mChoices;
    }
}
