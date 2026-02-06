package oOOO0O0O.o00OOOo;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.navigation.cWbN6pumKk;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB extends cWbN6pumKk {
    private String _className;

    public final void OooO(Context context, AttributeSet attributeSet) {
        C8255OooO0o0.OooOOO0(context, "context");
        super.OooO(context, attributeSet);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, OooO0OO.Wja3o2vx62);
        C8255OooO0o0.OooOO0o(obtainAttributes, "context.resources.obtain…leable.FragmentNavigator)");
        String string = obtainAttributes.getString(0);
        if (string != null) {
            this._className = string;
        }
        Unit unit = Unit.INSTANCE;
        obtainAttributes.recycle();
    }

    public final String OooOO0o() {
        String str = this._className;
        if (str != null) {
            C8255OooO0o0.OooOO0O(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }
        throw new IllegalStateException("Fragment class was not set".toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof OyIbF7L6XB)) {
            return false;
        }
        return super.equals(obj) && C8255OooO0o0.OooO0o(this._className, ((OyIbF7L6XB) obj)._className);
    }

    public final int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this._className;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" class=");
        String str = this._className;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }
}
