package oOOO0O0O.oOooo0o;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import androidx.navigation.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

/* renamed from: oOOO0O0O.oOooo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3485HISPj7KHQ7 extends cWbN6pumKk {
    private String action;
    private ComponentName component;
    private Uri data;
    private String dataPattern;
    private Intent intent;
    private String targetPackage;

    public static String OooOOO(Context context, String str) {
        if (str == null) {
            return null;
        }
        String packageName = context.getPackageName();
        C8255OooO0o0.OooOO0o(packageName, "context.packageName");
        return C8337OooOOo0.o00oO0o(str, "${applicationId}", packageName, false);
    }

    public final void OooO(Context context, AttributeSet attributeSet) {
        C8255OooO0o0.OooOOO0(context, "context");
        super.OooO(context, attributeSet);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, C3512OooOoo.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(obtainAttributes, "context.resources.obtain…leable.ActivityNavigator)");
        String OooOOO = OooOOO(context, obtainAttributes.getString(4));
        if (this.intent == null) {
            this.intent = new Intent();
        }
        Intent intent2 = this.intent;
        C8255OooO0o0.OooOO0(intent2);
        intent2.setPackage(OooOOO);
        String string = obtainAttributes.getString(0);
        if (string != null) {
            if (string.charAt(0) == '.') {
                string = context.getPackageName() + string;
            }
            ComponentName componentName = new ComponentName(context, string);
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent3 = this.intent;
            C8255OooO0o0.OooOO0(intent3);
            intent3.setComponent(componentName);
        }
        String string2 = obtainAttributes.getString(1);
        if (this.intent == null) {
            this.intent = new Intent();
        }
        Intent intent4 = this.intent;
        C8255OooO0o0.OooOO0(intent4);
        intent4.setAction(string2);
        String OooOOO2 = OooOOO(context, obtainAttributes.getString(2));
        if (OooOOO2 != null) {
            Uri parse = Uri.parse(OooOOO2);
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent5 = this.intent;
            C8255OooO0o0.OooOO0(intent5);
            intent5.setData(parse);
        }
        this.dataPattern = OooOOO(context, obtainAttributes.getString(3));
        obtainAttributes.recycle();
    }

    public final String OooOO0o() {
        return this.dataPattern;
    }

    public final Intent OooOOO0() {
        return this.intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3485HISPj7KHQ7)) {
            return false;
        }
        if (super.equals(obj)) {
            Intent intent2 = this.intent;
            if ((intent2 != null ? intent2.filterEquals(((C3485HISPj7KHQ7) obj).intent) : ((C3485HISPj7KHQ7) obj).intent == null) && C8255OooO0o0.OooO0o(this.dataPattern, ((C3485HISPj7KHQ7) obj).dataPattern)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = super.hashCode() * 31;
        Intent intent2 = this.intent;
        int i = 0;
        int filterHashCode = (hashCode + (intent2 != null ? intent2.filterHashCode() : 0)) * 31;
        String str = this.dataPattern;
        if (str != null) {
            i = str.hashCode();
        }
        return filterHashCode + i;
    }

    public final String toString() {
        Intent intent2 = this.intent;
        String str = null;
        ComponentName component2 = intent2 != null ? intent2.getComponent() : null;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (component2 != null) {
            sb.append(" class=");
            sb.append(component2.getClassName());
        } else {
            Intent intent3 = this.intent;
            if (intent3 != null) {
                str = intent3.getAction();
            }
            if (str != null) {
                sb.append(" action=");
                sb.append(str);
            }
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }
}
