package oOOO0O0O.o00o0O00;

import android.content.ComponentName;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0O00.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2785HISPj7KHQ7 {
    private final String className;
    private final String packageName;

    public C2785HISPj7KHQ7(ComponentName componentName) {
        String packageName2 = componentName.getPackageName();
        C8255OooO0o0.OooOO0o(packageName2, "componentName.packageName");
        String className2 = componentName.getClassName();
        C8255OooO0o0.OooOO0o(className2, "componentName.className");
        this.packageName = packageName2;
        this.className = className2;
    }

    public final String HISPj7KHQ7() {
        return this.className;
    }

    public final String Wja3o2vx62() {
        return this.packageName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C2785HISPj7KHQ7.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type androidx.window.core.ActivityComponentInfo");
        C2785HISPj7KHQ7 hISPj7KHQ7 = (C2785HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.packageName, hISPj7KHQ7.packageName) && C8255OooO0o0.OooO0o(this.className, hISPj7KHQ7.className);
    }

    public final int hashCode() {
        return this.className.hashCode() + (this.packageName.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ClassInfo { packageName: ");
        sb.append(this.packageName);
        sb.append(", className: ");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.className, " }");
    }
}
