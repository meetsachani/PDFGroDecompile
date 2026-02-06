package oOOO0O0O.OooOoO0;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.supportv1.v7.appcompat.R;
import android.util.TypedValue;
import android.view.View;
import oOOO0O0O.OooOoo.C0480DxDJysLV5r;
import oOOO0O0O.OooOooO.C0486BsUTWEAMAI;
import oOOO0O0O.OooOooO.C0494OooO0oO;
import oOOO0O0O.OooOooO.C0500cWbN6pumKk;

public final class OooO {
    public Bundle BsUTWEAMAI;
    public int DxDJysLV5r;
    public int HISPj7KHQ7;
    public C0486BsUTWEAMAI OooO00o;
    public C0480DxDJysLV5r OooO0O0;
    public C0500cWbN6pumKk OooO0OO;
    public boolean OooO0Oo;
    public View OooO0o;
    public boolean OooO0o0;
    public int OooO0oO;
    public boolean OyIbF7L6XB;
    public int R7N8DF4OVS;
    public boolean SJowARcXwM;
    public View Wja3o2vx62;
    public boolean cWbN6pumKk;
    public C0467OooO0oo eyd3OXAZgV;

    public final void HISPj7KHQ7(C0494OooO0oO oooO0oO) {
        if (this.OooO0OO != null) {
            if (this.OooO00o == null) {
                C0486BsUTWEAMAI bsUTWEAMAI = new C0486BsUTWEAMAI(this.OooO0O0, R.layout.abc_list_menu_item_layout);
                this.OooO00o = bsUTWEAMAI;
                bsUTWEAMAI.SJowARcXwM(oooO0oO);
                this.OooO0OO.Wja3o2vx62(this.OooO00o);
            }
            this.OooO00o.cWbN6pumKk(this.eyd3OXAZgV);
            throw null;
        }
    }

    public final void Wja3o2vx62(C0500cWbN6pumKk cwbn6pumkk) {
        C0486BsUTWEAMAI bsUTWEAMAI;
        C0500cWbN6pumKk cwbn6pumkk2 = this.OooO0OO;
        if (cwbn6pumkk != cwbn6pumkk2) {
            if (cwbn6pumkk2 != null) {
                cwbn6pumkk2.OooOOOo(this.OooO00o);
            }
            this.OooO0OO = cwbn6pumkk;
            if (cwbn6pumkk != null && (bsUTWEAMAI = this.OooO00o) != null) {
                cwbn6pumkk.Wja3o2vx62(bsUTWEAMAI);
            }
        }
    }

    public final void eyd3OXAZgV(Context context) {
        TypedValue typedValue = new TypedValue();
        Resources.Theme newTheme = context.getResources().newTheme();
        newTheme.setTo(context.getTheme());
        newTheme.resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true);
        int i = typedValue.resourceId;
        if (i != 0) {
            newTheme.applyStyle(i, true);
        }
        newTheme.resolveAttribute(R.attr.panelMenuListTheme, typedValue, true);
        int i2 = typedValue.resourceId;
        if (i2 == 0) {
            i2 = R.style.Theme_AppCompat_CompactMenu;
        }
        newTheme.applyStyle(i2, true);
        C0480DxDJysLV5r dxDJysLV5r = new C0480DxDJysLV5r(context, 0);
        dxDJysLV5r.getTheme().setTo(newTheme);
        this.OooO0O0 = dxDJysLV5r;
        TypedArray obtainStyledAttributes = dxDJysLV5r.obtainStyledAttributes(R.styleable.AppCompatTheme);
        this.HISPj7KHQ7 = obtainStyledAttributes.getResourceId(R.styleable.AppCompatTheme_panelBackground, 0);
        this.OooO0oO = obtainStyledAttributes.getResourceId(R.styleable.AppCompatTheme_android_windowAnimationStyle, 0);
        obtainStyledAttributes.recycle();
    }
}
