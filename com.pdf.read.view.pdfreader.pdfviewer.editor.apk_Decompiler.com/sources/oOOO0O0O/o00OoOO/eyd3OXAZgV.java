package oOOO0O0O.o00OOOo;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.navigation.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOooo0o.C3519eyd3OXAZgV;

public final class eyd3OXAZgV extends cWbN6pumKk implements C3519eyd3OXAZgV {
    private String _className;

    public final void OooO(Context context, AttributeSet attributeSet) {
        C8255OooO0o0.OooOOO0(context, "context");
        super.OooO(context, attributeSet);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, OooO0OO.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(obtainAttributes, "context.resources.obtain….DialogFragmentNavigator)");
        String string = obtainAttributes.getString(0);
        if (string != null) {
            this._className = string;
        }
        obtainAttributes.recycle();
    }

    public final String OooOO0o() {
        String str = this._className;
        if (str != null) {
            C8255OooO0o0.OooOO0O(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }
        throw new IllegalStateException("DialogFragment class was not set".toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        return super.equals(obj) && C8255OooO0o0.OooO0o(this._className, ((eyd3OXAZgV) obj)._className);
    }

    public final int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this._className;
        return hashCode + (str != null ? str.hashCode() : 0);
    }
}
