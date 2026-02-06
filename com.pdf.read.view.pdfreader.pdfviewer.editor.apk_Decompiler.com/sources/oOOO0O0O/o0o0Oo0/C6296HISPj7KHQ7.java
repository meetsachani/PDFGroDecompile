package oOOO0O0O.o0o0Oo0;

import android.content.Context;
import android.content.SharedPreferences;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0o0Oo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6296HISPj7KHQ7 {
    @NotNull
    private final Context context;

    public C6296HISPj7KHQ7(Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
    }

    public final void BsUTWEAMAI(int i) {
        Context context2 = this.context;
        C8255OooO0o0.OooOO0(context2);
        SharedPreferences sharedPreferences = context2.getSharedPreferences("AppRedirectorPrefs", 0);
        C8255OooO0o0.OooOO0(sharedPreferences);
        sharedPreferences.edit().putInt("appButtonTextColor", i).apply();
    }

    public final void DxDJysLV5r(int i) {
        Context context2 = this.context;
        C8255OooO0o0.OooOO0(context2);
        SharedPreferences sharedPreferences = context2.getSharedPreferences("AppRedirectorPrefs", 0);
        C8255OooO0o0.OooOO0(sharedPreferences);
        sharedPreferences.edit().putInt("appDescriptionTextColor", i).apply();
    }

    public final void HISPj7KHQ7(int i) {
        Context context2 = this.context;
        C8255OooO0o0.OooOO0(context2);
        SharedPreferences sharedPreferences = context2.getSharedPreferences("AppRedirectorPrefs", 0);
        C8255OooO0o0.OooOO0(sharedPreferences);
        sharedPreferences.edit().putInt("appDialogBg", i).apply();
    }

    public final void R7N8DF4OVS(int i) {
        Context context2 = this.context;
        C8255OooO0o0.OooOO0(context2);
        SharedPreferences sharedPreferences = context2.getSharedPreferences("AppRedirectorPrefs", 0);
        C8255OooO0o0.OooOO0(sharedPreferences);
        sharedPreferences.edit().putInt("appNotNowButtonTextColor", i).apply();
    }

    public final void Wja3o2vx62() {
        Context context2 = this.context;
        C8255OooO0o0.OooOO0(context2);
        SharedPreferences sharedPreferences = context2.getSharedPreferences("AppRedirectorPrefs", 0);
        C8255OooO0o0.OooOO0(sharedPreferences);
        sharedPreferences.edit().putInt("appLauncherIcon", R.drawable.ic_app_launcher).apply();
    }

    public final void cWbN6pumKk(int i) {
        Context context2 = this.context;
        C8255OooO0o0.OooOO0(context2);
        SharedPreferences sharedPreferences = context2.getSharedPreferences("AppRedirectorPrefs", 0);
        C8255OooO0o0.OooOO0(sharedPreferences);
        sharedPreferences.edit().putInt("appTitleTextColor", i).apply();
    }

    public final void eyd3OXAZgV(int i) {
        Context context2 = this.context;
        C8255OooO0o0.OooOO0(context2);
        SharedPreferences sharedPreferences = context2.getSharedPreferences("AppRedirectorPrefs", 0);
        C8255OooO0o0.OooOO0(sharedPreferences);
        sharedPreferences.edit().putInt("appMainColor", i).apply();
    }
}
