package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.List;
import oOOO0O0O.OooOoO0.C0463HISPj7KHQ7;
import oOOO0O0O.o000OOoO.C1448OooO0oo;
import oOOO0O0O.o00OOoo.C2326BsUTWEAMAI;
import oOOO0O0O.o00OOoo.C2329OooO00o;
import oOOO0O0O.o00OOoo.C2331OooO0OO;
import oOOO0O0O.o00OOoo.C2332OooO0Oo;
import oOOO0O0O.o00OOoo.C2336OyIbF7L6XB;
import oOOO0O0O.o00OOoo.C2337R7N8DF4OVS;
import oOOO0O0O.o00OOoo.C2338SJowARcXwM;
import oOOO0O0O.o00OOoo.C2340cWbN6pumKk;

public class Preference implements Comparable<Preference> {
    private static final String CLIPBOARD_ID = "Preference";
    private boolean mAllowDividerAbove;
    private boolean mAllowDividerBelow;
    private boolean mBaseMethodCalled;
    private final View.OnClickListener mClickListener;
    private final Context mContext;
    private boolean mCopyingEnabled;
    private Object mDefaultValue;
    private String mDependencyKey;
    private boolean mDependencyMet;
    private List<Preference> mDependents;
    private boolean mEnabled;
    private Bundle mExtras;
    private String mFragment;
    private boolean mHasId;
    private boolean mHasSingleLineTitleAttr;
    private Drawable mIcon;
    private int mIconResId;
    private boolean mIconSpaceReserved;
    private long mId;
    private Intent mIntent;
    private String mKey;
    private int mLayoutResId;
    private C2326BsUTWEAMAI mListener;
    private C2337R7N8DF4OVS mOnChangeListener;
    private C2340cWbN6pumKk mOnClickListener;
    private C2338SJowARcXwM mOnCopyListener;
    private int mOrder;
    private boolean mParentDependencyMet;
    private PreferenceGroup mParentGroup;
    private boolean mPersistent;
    private C2329OooO00o mPreferenceDataStore;
    private C2331OooO0OO mPreferenceManager;
    private boolean mRequiresKey;
    private boolean mSelectable;
    private boolean mShouldDisableView;
    private boolean mSingleLineTitle;
    private CharSequence mSummary;
    private C2336OyIbF7L6XB mSummaryProvider;
    private CharSequence mTitle;
    private int mViewId;
    private boolean mVisible;
    private boolean mWasDetached;
    private int mWidgetLayoutResId;

    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new Object();

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i) {
        this.mOrder = Integer.MAX_VALUE;
        this.mViewId = 0;
        this.mEnabled = true;
        this.mSelectable = true;
        this.mPersistent = true;
        this.mDependencyMet = true;
        this.mParentDependencyMet = true;
        this.mVisible = true;
        this.mAllowDividerAbove = true;
        this.mAllowDividerBelow = true;
        this.mSingleLineTitle = true;
        this.mShouldDisableView = true;
        this.mLayoutResId = R.layout.preference;
        this.mClickListener = new C0463HISPj7KHQ7(this, 5);
        this.mContext = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2332OooO0Oo.R7N8DF4OVS, i, 0);
        this.mIconResId = obtainStyledAttributes.getResourceId(23, obtainStyledAttributes.getResourceId(0, 0));
        String string = obtainStyledAttributes.getString(26);
        this.mKey = string == null ? obtainStyledAttributes.getString(6) : string;
        CharSequence text = obtainStyledAttributes.getText(34);
        this.mTitle = text == null ? obtainStyledAttributes.getText(4) : text;
        CharSequence text2 = obtainStyledAttributes.getText(33);
        this.mSummary = text2 == null ? obtainStyledAttributes.getText(7) : text2;
        this.mOrder = obtainStyledAttributes.getInt(28, obtainStyledAttributes.getInt(8, Integer.MAX_VALUE));
        String string2 = obtainStyledAttributes.getString(22);
        this.mFragment = string2 == null ? obtainStyledAttributes.getString(13) : string2;
        this.mLayoutResId = obtainStyledAttributes.getResourceId(27, obtainStyledAttributes.getResourceId(3, R.layout.preference));
        this.mWidgetLayoutResId = obtainStyledAttributes.getResourceId(35, obtainStyledAttributes.getResourceId(9, 0));
        this.mEnabled = obtainStyledAttributes.getBoolean(21, obtainStyledAttributes.getBoolean(2, true));
        this.mSelectable = obtainStyledAttributes.getBoolean(30, obtainStyledAttributes.getBoolean(5, true));
        this.mPersistent = obtainStyledAttributes.getBoolean(29, obtainStyledAttributes.getBoolean(1, true));
        String string3 = obtainStyledAttributes.getString(19);
        this.mDependencyKey = string3 == null ? obtainStyledAttributes.getString(10) : string3;
        this.mAllowDividerAbove = obtainStyledAttributes.getBoolean(16, obtainStyledAttributes.getBoolean(16, this.mSelectable));
        this.mAllowDividerBelow = obtainStyledAttributes.getBoolean(17, obtainStyledAttributes.getBoolean(17, this.mSelectable));
        if (obtainStyledAttributes.hasValue(18)) {
            this.mDefaultValue = OooO0OO(obtainStyledAttributes, 18);
        } else if (obtainStyledAttributes.hasValue(11)) {
            this.mDefaultValue = OooO0OO(obtainStyledAttributes, 11);
        }
        this.mShouldDisableView = obtainStyledAttributes.getBoolean(31, obtainStyledAttributes.getBoolean(12, true));
        boolean hasValue = obtainStyledAttributes.hasValue(32);
        this.mHasSingleLineTitleAttr = hasValue;
        if (hasValue) {
            this.mSingleLineTitle = obtainStyledAttributes.getBoolean(32, obtainStyledAttributes.getBoolean(14, true));
        }
        this.mIconSpaceReserved = obtainStyledAttributes.getBoolean(24, obtainStyledAttributes.getBoolean(15, false));
        this.mVisible = obtainStyledAttributes.getBoolean(25, obtainStyledAttributes.getBoolean(25, true));
        this.mCopyingEnabled = obtainStyledAttributes.getBoolean(20, obtainStyledAttributes.getBoolean(20, false));
        obtainStyledAttributes.recycle();
    }

    public final C2336OyIbF7L6XB BsUTWEAMAI() {
        return this.mSummaryProvider;
    }

    public CharSequence DxDJysLV5r() {
        C2336OyIbF7L6XB oyIbF7L6XB = this.mSummaryProvider;
        return oyIbF7L6XB != null ? oyIbF7L6XB.HISPj7KHQ7(this) : this.mSummary;
    }

    public final Context HISPj7KHQ7() {
        return this.mContext;
    }

    public void OooO00o(boolean z) {
        List<Preference> list = this.mDependents;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Preference preference = list.get(i);
                if (preference.mDependencyMet == z) {
                    preference.mDependencyMet = !z;
                    preference.OooO00o(preference.OooO0oO());
                    preference.OyIbF7L6XB();
                }
            }
        }
    }

    public void OooO0O0() {
    }

    public Object OooO0OO(TypedArray typedArray, int i) {
        return null;
    }

    public final void OooO0Oo(boolean z) {
        if (this.mParentDependencyMet == z) {
            this.mParentDependencyMet = !z;
            OooO00o(OooO0oO());
            OyIbF7L6XB();
        }
    }

    public final void OooO0o(C2336OyIbF7L6XB oyIbF7L6XB) {
        this.mSummaryProvider = oyIbF7L6XB;
        OyIbF7L6XB();
    }

    public void OooO0o0(View view) {
        if (SJowARcXwM() && this.mSelectable) {
            OooO0O0();
            Intent intent = this.mIntent;
            if (intent != null) {
                this.mContext.startActivity(intent);
            }
        }
    }

    public boolean OooO0oO() {
        return !SJowARcXwM();
    }

    public void OyIbF7L6XB() {
    }

    public final CharSequence R7N8DF4OVS() {
        return this.mTitle;
    }

    public boolean SJowARcXwM() {
        return this.mEnabled && this.mDependencyMet && this.mParentDependencyMet;
    }

    public final String Wja3o2vx62() {
        return this.mFragment;
    }

    public final boolean cWbN6pumKk() {
        return !TextUtils.isEmpty(this.mKey);
    }

    public final int compareTo(Object obj) {
        Preference preference = (Preference) obj;
        int i = this.mOrder;
        int i2 = preference.mOrder;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.mTitle;
        CharSequence charSequence2 = preference.mTitle;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.mTitle.toString());
    }

    public final Intent eyd3OXAZgV() {
        return this.mIntent;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.mTitle;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence DxDJysLV5r = DxDJysLV5r();
        if (!TextUtils.isEmpty(DxDJysLV5r)) {
            sb.append(DxDJysLV5r);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1448OooO0oo.HISPj7KHQ7(context, R.attr.preferenceStyle, 16842894));
    }
}
