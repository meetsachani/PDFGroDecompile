package oOOO0O0O.oO0000oO;

import android.os.Build;
import android.os.Environment;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType;
import java.util.Map;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0000oO.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C7193eyd3OXAZgV implements HISPj7KHQ7 {
    public final /* synthetic */ cWbN6pumKk o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Fragment o0000OOO;

    public /* synthetic */ C7193eyd3OXAZgV(cWbN6pumKk cwbn6pumkk, Fragment fragment, int i) {
        this.o0000OO0 = i;
        this.o0000OO = cwbn6pumkk;
        this.o0000OOO = fragment;
    }

    public final void HISPj7KHQ7(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                cWbN6pumKk.HISPj7KHQ7(this.o0000OO, this.o0000OOO, (Map) obj);
                return;
            case 1:
                C8255OooO0o0.OooOOO0((ActivityResult) obj, "result");
                if (Build.VERSION.SDK_INT >= 30) {
                    boolean OooOO0 = Environment.isExternalStorageManager();
                    FragmentActivity requireActivity = this.o0000OOO.requireActivity();
                    C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
                    this.o0000OO.R7N8DF4OVS(requireActivity, PermissionManager$PermissionsType.PERMISSION_FOR_DOCUMENTS, OooOO0);
                    return;
                }
                return;
            default:
                C8255OooO0o0.OooOOO0((ActivityResult) obj, "it");
                FragmentActivity requireActivity2 = this.o0000OOO.requireActivity();
                C8255OooO0o0.OooOO0o(requireActivity2, "requireActivity(...)");
                this.o0000OO.R7N8DF4OVS(requireActivity2, PermissionManager$PermissionsType.PERMISSION_FOR_INTERNET, true);
                return;
        }
    }
}
