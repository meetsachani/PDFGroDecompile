package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode$Flag;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;
import oOOO0O0O.o000ooOO.C1821HISPj7KHQ7;
import oOOO0O0O.o000ooo.C1823Wja3o2vx62;
import oOOO0O0O.o000ooo.C1824eyd3OXAZgV;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class OooO implements LayoutInflater.Factory2 {
    private static final String TAG = "FragmentManager";
    public final OooOO0O o0000OO0;

    public OooO(OooOO0O oooOO0O) {
        this.o0000OO0 = oooOO0O;
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }

    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        OooOOO oooOOO;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        OooOO0O oooOO0O = this.o0000OO0;
        if (equals) {
            return new FragmentContainerView(context, attributeSet, oooOO0O);
        }
        Fragment fragment = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue((String) null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1821HISPj7KHQ7.HISPj7KHQ7);
        int i = 0;
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                z = Fragment.class.isAssignableFrom(C0362OooO0oO.eyd3OXAZgV(context.getClassLoader(), attributeValue));
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            if (z) {
                if (view != null) {
                    i = view.getId();
                }
                if (i == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                if (resourceId != -1) {
                    fragment = oooOO0O.Oooo000(resourceId);
                }
                if (fragment == null && string != null) {
                    fragment = oooOO0O.Oooo00O(string);
                }
                if (fragment == null && i != -1) {
                    fragment = oooOO0O.Oooo000(i);
                }
                if (fragment == null) {
                    fragment = oooOO0O.Oooo0o0().Wja3o2vx62(context.getClassLoader(), attributeValue);
                    fragment.mFromLayout = true;
                    fragment.mFragmentId = resourceId != 0 ? resourceId : i;
                    fragment.mContainerId = i;
                    fragment.mTag = string;
                    fragment.mInLayout = true;
                    fragment.mFragmentManager = oooOO0O;
                    fragment.mHost = oooOO0O.Oooo0oO();
                    fragment.onInflate(oooOO0O.Oooo0oO().BsUTWEAMAI(), attributeSet, fragment.mSavedFragmentState);
                    oooOOO = oooOO0O.Wja3o2vx62(fragment);
                    if (OooOO0O.OoooOo0(2)) {
                        Log.v(TAG, "Fragment " + fragment + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else if (!fragment.mInLayout) {
                    fragment.mInLayout = true;
                    fragment.mFragmentManager = oooOO0O;
                    fragment.mHost = oooOO0O.Oooo0oO();
                    fragment.onInflate(oooOO0O.Oooo0oO().BsUTWEAMAI(), attributeSet, fragment.mSavedFragmentState);
                    oooOOO = oooOO0O.OooO0O0(fragment);
                    if (OooOO0O.OoooOo0(2)) {
                        Log.v(TAG, "Retained Fragment " + fragment + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i) + " with another fragment for " + attributeValue);
                }
                ViewGroup viewGroup = (ViewGroup) view;
                int i2 = C1824eyd3OXAZgV.HISPj7KHQ7;
                FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragment, viewGroup);
                C1824eyd3OXAZgV.eyd3OXAZgV(fragmentTagUsageViolation);
                C1823Wja3o2vx62 HISPj7KHQ7 = C1824eyd3OXAZgV.HISPj7KHQ7(fragment);
                if (HISPj7KHQ7.HISPj7KHQ7().contains(FragmentStrictMode$Flag.DETECT_FRAGMENT_TAG_USAGE) && C1824eyd3OXAZgV.BsUTWEAMAI(HISPj7KHQ7, fragment.getClass(), FragmentTagUsageViolation.class)) {
                    C1824eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7, fragmentTagUsageViolation);
                }
                fragment.mContainer = viewGroup;
                oooOOO.OooO0OO();
                oooOOO.OooO00o();
                View view2 = fragment.mView;
                if (view2 != null) {
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragment.mView.getTag() == null) {
                        fragment.mView.setTag(string);
                    }
                    fragment.mView.addOnAttachStateChangeListener(new C0363OooO0oo(this, oooOOO));
                    return fragment.mView;
                }
                throw new IllegalStateException(OooOOO0.OooO00o("Fragment ", attributeValue, " did not create a view."));
            }
        }
        return null;
    }
}
