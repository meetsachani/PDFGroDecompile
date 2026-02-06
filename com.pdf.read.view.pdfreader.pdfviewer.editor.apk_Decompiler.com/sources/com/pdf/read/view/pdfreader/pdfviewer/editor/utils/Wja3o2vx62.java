package com.pdf.read.view.pdfreader.pdfviewer.editor.utils;

import android.app.Activity;
import android.media.MediaScannerConnection;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7;
import java.io.File;
import java.util.Objects;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO000oOo.C7245R7N8DF4OVS;
import oOOO0O0O.oO0Ooo0O.C8005HISPj7KHQ7;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class Wja3o2vx62 implements C8005HISPj7KHQ7 {
    public final /* synthetic */ OooO0OO BsUTWEAMAI;
    public final /* synthetic */ int DxDJysLV5r;
    public final /* synthetic */ MasterDocsEntity HISPj7KHQ7;
    public final /* synthetic */ Activity Wja3o2vx62;
    public final /* synthetic */ C7245R7N8DF4OVS eyd3OXAZgV;

    public Wja3o2vx62(MasterDocsEntity masterDocsEntity, Activity activity, C7245R7N8DF4OVS r7n8df4ovs, int i, OooO0OO oooO0OO) {
        this.HISPj7KHQ7 = masterDocsEntity;
        this.Wja3o2vx62 = activity;
        this.eyd3OXAZgV = r7n8df4ovs;
        this.DxDJysLV5r = i;
        this.BsUTWEAMAI = oooO0OO;
    }

    public final void HISPj7KHQ7() {
        String filePath = this.HISPj7KHQ7.getFilePath();
        C8365OooOo0 BsUTWEAMAI2 = HISPj7KHQ7.BsUTWEAMAI();
        Activity activity = this.Wja3o2vx62;
        MasterDocsEntity masterDocsEntity = this.HISPj7KHQ7;
        C7245R7N8DF4OVS r7n8df4ovs = this.eyd3OXAZgV;
        int i = this.DxDJysLV5r;
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(BsUTWEAMAI2, (C9869SJowARcXwM) null, (CoroutineStart) null, new Utils$showOptionsDialog$bottomSheetDialogFragment$1$onDelete$1$1(activity, masterDocsEntity, r7n8df4ovs, i, (C9872eyd3OXAZgV<? super Utils$showOptionsDialog$bottomSheetDialogFragment$1$onDelete$1$1>) null), 3);
        File file = new File(filePath);
        if (file.exists() && file.delete()) {
            MediaScannerConnection.scanFile(activity, new String[]{filePath}, (String[]) null, (MediaScannerConnection.OnScanCompletedListener) null);
            this.BsUTWEAMAI.notifyItemRemoved(i);
        }
    }

    public final void Wja3o2vx62(String str) {
        String str2 = str;
        String filePath = this.HISPj7KHQ7.getFilePath();
        if (filePath != null) {
            File file = new File(filePath);
            boolean exists = file.exists();
            Activity activity = this.Wja3o2vx62;
            if (!exists) {
                C8255OooO0o0.OooooO0(activity, R.string.file_not_found, 0);
                return;
            }
            String property = System.getProperty("file.separator");
            Objects.requireNonNull(property);
            int o0000 = OooOO0.o0000(str2, property, 6);
            if (o0000 != -1) {
                str2 = str2.substring(o0000 + 1);
                C8255OooO0o0.OooOO0o(str2, "substring(...)");
            }
            int o00002 = OooOO0.o0000(str2, ".", 6);
            if (o00002 != -1) {
                str2 = str2.substring(0, o00002);
                C8255OooO0o0.OooOO0o(str2, "substring(...)");
            }
            File file2 = new File(file.getParent(), C0810OooO0o.OooO0oo(str2, ".", OyIbF7L6XB.Oooo0(file)));
            if (file.renameTo(file2)) {
                String name = file2.getName();
                String str3 = name;
                C8255OooO0o0.OooOO0o(name, "getName(...)");
                String absolutePath = file2.getAbsolutePath();
                C8255OooO0o0.OooOO0o(absolutePath, "getAbsolutePath(...)");
                long length = file2.length();
                long currentTimeMillis = System.currentTimeMillis();
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new Utils$showOptionsDialog$bottomSheetDialogFragment$1$onRename$1$1(activity, MasterDocsEntity.copy$default(this.HISPj7KHQ7, 0, str3, absolutePath, false, currentTimeMillis, length, (String) null, (String) null, false, false, 0, false, false, false, (MasterDocsEntity.AdContent) null, 32713, (Object) null), this.eyd3OXAZgV, this.DxDJysLV5r, (C9872eyd3OXAZgV<? super Utils$showOptionsDialog$bottomSheetDialogFragment$1$onRename$1$1>) null), 3);
                return;
            }
            C8255OooO0o0.OooooOO(activity, 0, "Failed to rename file");
        }
    }
}
