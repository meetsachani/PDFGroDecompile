package oOOO0O0O.oO0000oO;

import android.os.Build;
import android.os.Environment;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType;
import java.util.Map;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0000oO.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C7192Wja3o2vx62 implements HISPj7KHQ7 {
    public final /* synthetic */ cWbN6pumKk o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ ComponentActivity o0000OOO;

    public /* synthetic */ C7192Wja3o2vx62(cWbN6pumKk cwbn6pumkk, ComponentActivity componentActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = cwbn6pumkk;
        this.o0000OOO = componentActivity;
    }

    public final void HISPj7KHQ7(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                cWbN6pumKk.BsUTWEAMAI(this.o0000OO, this.o0000OOO, (Map) obj);
                return;
            case 1:
                C8255OooO0o0.OooOOO0((ActivityResult) obj, "result");
                if (Build.VERSION.SDK_INT >= 30) {
                    boolean OooOO0 = Environment.isExternalStorageManager();
                    this.o0000OO.R7N8DF4OVS(this.o0000OOO, PermissionManager$PermissionsType.PERMISSION_FOR_DOCUMENTS, OooOO0);
                    return;
                }
                return;
            default:
                C8255OooO0o0.OooOOO0((ActivityResult) obj, "it");
                this.o0000OO.R7N8DF4OVS(this.o0000OOO, PermissionManager$PermissionsType.PERMISSION_FOR_INTERNET, true);
                return;
        }
    }
}
