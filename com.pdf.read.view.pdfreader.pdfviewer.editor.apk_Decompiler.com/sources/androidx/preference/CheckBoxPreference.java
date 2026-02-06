package androidx.preference;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import oOOO0O0O.o00OOoo.C2328HISPj7KHQ7;

public class CheckBoxPreference extends TwoStatePreference {
    private final C2328HISPj7KHQ7 mListener = new C2328HISPj7KHQ7(this);

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public CheckBoxPreference(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            r0 = 2130968809(0x7f0400e9, float:1.7546282E38)
            r1 = 16842895(0x101008f, float:2.369396E-38)
            int r0 = oOOO0O0O.o000OOoO.C1448OooO0oo.HISPj7KHQ7(r4, r0, r1)
            r3.<init>(r4, r5, r0)
            oOOO0O0O.o00OOoo.HISPj7KHQ7 r1 = new oOOO0O0O.o00OOoo.HISPj7KHQ7
            r1.<init>(r3)
            r3.mListener = r1
            int[] r1 = oOOO0O0O.o00OOoo.C2332OooO0Oo.HISPj7KHQ7
            r2 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1, r0, r2)
            r5 = 5
            java.lang.String r5 = r4.getString(r5)
            if (r5 != 0) goto L_0x0026
            java.lang.String r5 = r4.getString(r2)
        L_0x0026:
            r3.OooOO0O(r5)
            r5 = 4
            java.lang.String r5 = r4.getString(r5)
            if (r5 != 0) goto L_0x0035
            r5 = 1
            java.lang.String r5 = r4.getString(r5)
        L_0x0035:
            r3.OooOO0(r5)
            r5 = 2
            boolean r5 = r4.getBoolean(r5, r2)
            r0 = 3
            boolean r5 = r4.getBoolean(r0, r5)
            r3.OooO(r5)
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.CheckBoxPreference.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void OooO0o0(View view) {
        super.OooO0o0(view);
        if (((AccessibilityManager) HISPj7KHQ7().getSystemService("accessibility")).isEnabled()) {
            View findViewById = view.findViewById(16908289);
            boolean z = findViewById instanceof CompoundButton;
            if (z) {
                ((CompoundButton) findViewById).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            }
            if (findViewById instanceof Checkable) {
                ((Checkable) findViewById).setChecked(this.o0000OO0);
            }
            if (z) {
                ((CompoundButton) findViewById).setOnCheckedChangeListener(this.mListener);
            }
            OooOO0o(view.findViewById(16908304));
        }
    }
}
