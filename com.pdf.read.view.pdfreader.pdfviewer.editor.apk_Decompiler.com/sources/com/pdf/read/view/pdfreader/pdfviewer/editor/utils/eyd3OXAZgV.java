package com.pdf.read.view.pdfreader.pdfviewer.editor.utils;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaScannerConnection;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.OooO0OO;
import com.grow.pdfpro.ui.OpeningDocumentActivity;
import com.ironsource.ne;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes;
import com.pdf.read.view.pdfreader.pdfviewer.editor.dialog.Wja3o2vx62;
import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000O0O.OooO00o;
import oOOO0O0O.oO000oOo.C7242DxDJysLV5r;
import oOOO0O0O.oO000oOo.C7245R7N8DF4OVS;
import oOOO0O0O.oO000oOo.C7246SJowARcXwM;
import oOOO0O0O.oO000oOo.C7248cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class eyd3OXAZgV {
    private static int Whare_;
    private static int crefrshshcolor;
    private static int currentSortIndex;
    private static boolean dummyEnable;

    public static boolean BsUTWEAMAI() {
        return dummyEnable;
    }

    public static void DxDJysLV5r(FragmentActivity fragmentActivity, Function1 function1) {
        HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new Utils$getDocumentsFromDevices$1(fragmentActivity, function1, (C9872eyd3OXAZgV<? super Utils$getDocumentsFromDevices$1>) null), 3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x005d A[SYNTHETIC, Splitter:B:40:0x005d] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0067 A[SYNTHETIC, Splitter:B:45:0x0067] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0072 A[SYNTHETIC, Splitter:B:51:0x0072] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x007c A[SYNTHETIC, Splitter:B:56:0x007c] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0082 A[SYNTHETIC, Splitter:B:59:0x0082] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x008c A[SYNTHETIC, Splitter:B:64:0x008c] */
    /* JADX WARNING: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:37:0x0058=Splitter:B:37:0x0058, B:48:0x006d=Splitter:B:48:0x006d} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(android.content.Context r2, android.net.Uri r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "mContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "source"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            r0 = 0
            android.content.ContentResolver r2 = r2.getContentResolver()     // Catch:{ IOException -> 0x0055, SecurityException -> 0x0052, all -> 0x004f }
            java.io.InputStream r2 = r2.openInputStream(r3)     // Catch:{ IOException -> 0x0055, SecurityException -> 0x0052, all -> 0x004f }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x004c, SecurityException -> 0x0049, all -> 0x0046 }
            r3.<init>(r4)     // Catch:{ IOException -> 0x004c, SecurityException -> 0x0049, all -> 0x0046 }
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch:{ IOException -> 0x0032, SecurityException -> 0x002f, all -> 0x002b }
        L_0x001c:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)     // Catch:{ IOException -> 0x0032, SecurityException -> 0x002f, all -> 0x002b }
            int r0 = r2.read(r4)     // Catch:{ IOException -> 0x0032, SecurityException -> 0x002f, all -> 0x002b }
            r1 = -1
            if (r0 == r1) goto L_0x0035
            r1 = 0
            r3.write(r4, r1, r0)     // Catch:{ IOException -> 0x0032, SecurityException -> 0x002f, all -> 0x002b }
            goto L_0x001c
        L_0x002b:
            r4 = move-exception
        L_0x002c:
            r0 = r2
            goto L_0x0080
        L_0x002f:
            r4 = move-exception
        L_0x0030:
            r0 = r2
            goto L_0x0058
        L_0x0032:
            r4 = move-exception
        L_0x0033:
            r0 = r2
            goto L_0x006d
        L_0x0035:
            r2.close()     // Catch:{ IOException -> 0x0039 }
            goto L_0x003d
        L_0x0039:
            r2 = move-exception
            r2.printStackTrace()
        L_0x003d:
            r3.close()     // Catch:{ IOException -> 0x0041 }
            goto L_0x007f
        L_0x0041:
            r2 = move-exception
            r2.printStackTrace()
            goto L_0x007f
        L_0x0046:
            r4 = move-exception
            r3 = r0
            goto L_0x002c
        L_0x0049:
            r4 = move-exception
            r3 = r0
            goto L_0x0030
        L_0x004c:
            r4 = move-exception
            r3 = r0
            goto L_0x0033
        L_0x004f:
            r4 = move-exception
            r3 = r0
            goto L_0x0080
        L_0x0052:
            r4 = move-exception
            r3 = r0
            goto L_0x0058
        L_0x0055:
            r4 = move-exception
            r3 = r0
            goto L_0x006d
        L_0x0058:
            r4.printStackTrace()     // Catch:{ all -> 0x006b }
            if (r0 == 0) goto L_0x0065
            r0.close()     // Catch:{ IOException -> 0x0061 }
            goto L_0x0065
        L_0x0061:
            r2 = move-exception
            r2.printStackTrace()
        L_0x0065:
            if (r3 == 0) goto L_0x007f
            r3.close()     // Catch:{ IOException -> 0x0041 }
            goto L_0x007f
        L_0x006b:
            r4 = move-exception
            goto L_0x0080
        L_0x006d:
            r4.printStackTrace()     // Catch:{ all -> 0x006b }
            if (r0 == 0) goto L_0x007a
            r0.close()     // Catch:{ IOException -> 0x0076 }
            goto L_0x007a
        L_0x0076:
            r2 = move-exception
            r2.printStackTrace()
        L_0x007a:
            if (r3 == 0) goto L_0x007f
            r3.close()     // Catch:{ IOException -> 0x0041 }
        L_0x007f:
            return
        L_0x0080:
            if (r0 == 0) goto L_0x008a
            r0.close()     // Catch:{ IOException -> 0x0086 }
            goto L_0x008a
        L_0x0086:
            r2 = move-exception
            r2.printStackTrace()
        L_0x008a:
            if (r3 == 0) goto L_0x0094
            r3.close()     // Catch:{ IOException -> 0x0090 }
            goto L_0x0094
        L_0x0090:
            r2 = move-exception
            r2.printStackTrace()
        L_0x0094:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.HISPj7KHQ7(android.content.Context, android.net.Uri, java.lang.String):void");
    }

    public static void OooO00o(int i) {
        currentSortIndex = i;
    }

    public static void OooO0O0() {
        dummyEnable = true;
    }

    public static void OooO0OO() {
        Whare_ = 0;
    }

    public static void OooO0Oo(Context context, File file) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        try {
            MediaScannerConnection.scanFile(context, new String[]{file.getPath()}, (String[]) null, new C7242DxDJysLV5r(0, context, C2371HISPj7KHQ7.OyIbF7L6XB(context.getString(R.string.sharecontent), C0810OooO0o.OooO0o("https://play.google.com/store/apps/details?id=", context.getPackageName()))));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void OooO0o(Activity activity, cWbN6pumKk cwbn6pumkk, MasterDocsEntity masterDocsEntity, int i, OooO0OO oooO0OO, C7245R7N8DF4OVS r7n8df4ovs, int i2) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "permissionManager");
        C8255OooO0o0.OooOOO0(oooO0OO, ne.E1);
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "dataUpdater");
        cWbN6pumKk(activity);
        Activity activity2 = activity;
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(i2, activity2, cwbn6pumkk, masterDocsEntity, new Wja3o2vx62(masterDocsEntity, activity2, r7n8df4ovs, i, oooO0OO));
        Window window = wja3o2vx62.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -2);
        }
        wja3o2vx62.show();
    }

    public static final void OooO0o0(Context context, View view, boolean z, int i) {
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
        ValueAnimator valueAnimator;
        C8255OooO0o0.OooOOO0(context, "context");
        if (view != null) {
            if (view.getVisibility() == 8 && z) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = 0;
                view.setLayoutParams(layoutParams);
                valueAnimator = ValueAnimator.ofInt(new int[]{0, dimensionPixelSize});
                valueAnimator.setDuration(350);
                animatorUpdateListener = new C7246SJowARcXwM(view);
            } else if (view.getVisibility() == 0 && !z) {
                valueAnimator = ValueAnimator.ofInt(new int[]{view.getHeight(), 0});
                valueAnimator.setDuration(350);
                animatorUpdateListener = new C7248cWbN6pumKk(view);
            } else {
                return;
            }
            valueAnimator.addUpdateListener(animatorUpdateListener);
            valueAnimator.start();
        }
    }

    public static void OyIbF7L6XB(int i) {
        crefrshshcolor = i;
    }

    public static int R7N8DF4OVS() {
        return Whare_;
    }

    public static void SJowARcXwM(Activity activity, MasterDocsEntity masterDocsEntity, DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(masterDocsEntity, "documentEntity");
        cWbN6pumKk(activity);
        File file = new File(masterDocsEntity.getFilePath());
        if (C8259OooOO0O.Oooo0oo(file)) {
            new OooO00o(activity, file.getName()).show();
            return;
        }
        if (masterDocsEntity.getId() != -1) {
            HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new Utils$openDocumentFile$1(activity, masterDocsEntity, (C9872eyd3OXAZgV<? super Utils$openDocumentFile$1>) null), 3);
        }
        if (C8259OooOO0O.OoooOO0(file)) {
            int i = C6378HISPj7KHQ7.HISPj7KHQ7;
            String file2 = file.toString();
            C8255OooO0o0.OooOO0o(file2, "toString(...)");
            if (C6378HISPj7KHQ7.OooOOoo(activity, file2)) {
                C5505OooOOO0.o0000O0(0, activity, masterDocsEntity, new BsUTWEAMAI(activity, file, masterDocsEntity, dxDJysLV5r, 15));
                return;
            }
            C5505OooOOO0.o00000O0(activity, file, "", masterDocsEntity.getId(), dxDJysLV5r);
            return;
        }
        int i2 = OpeningDocumentActivity.o0000OO;
        C8275HISPj7KHQ7.Oooo0o(activity, new R7N8DF4OVS((Object) masterDocsEntity, 18, (Object) activity, (Object) dxDJysLV5r));
    }

    public static int Wja3o2vx62() {
        return currentSortIndex;
    }

    public static void cWbN6pumKk(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            Object systemService = activity.getSystemService("input_method");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public static void eyd3OXAZgV(Activity activity, String str, OperationTypes operationTypes, com.pdf.read.view.pdfreader.pdfviewer.editor.di.vm.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(operationTypes, "operationTypes");
        HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new Utils$getDocumentsFromDatabase$1(operationTypes, activity, str, hISPj7KHQ7, (C9872eyd3OXAZgV<? super Utils$getDocumentsFromDatabase$1>) null), 3);
    }
}
