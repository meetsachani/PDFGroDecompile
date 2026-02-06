package oOOO0O0O.oO000o0;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.oO000Ooo.C7218OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooO0OO extends C7134Wja3o2vx62 implements View.OnClickListener {
    private final int actName;
    @NotNull
    private final MasterDocsEntity documentModel;
    @NotNull
    private final Activity mContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0OO(Activity activity, int i, MasterDocsEntity masterDocsEntity) {
        super(activity);
        C8255OooO0o0.OooOOO0(activity, "mContext");
        C8255OooO0o0.OooOOO0(masterDocsEntity, "documentModel");
        this.mContext = activity;
        this.actName = i;
        this.documentModel = masterDocsEntity;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0055, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.ic_excel_bold;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x005f, code lost:
        if (r1.equals("ppt") == false) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0062, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.ic_ppt_bold;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0079, code lost:
        if (r1.equals("doc") == false) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007b, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.ic_all_bold;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007f, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.ic_word_bold;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0082, code lost:
        r2 = r0.getSystemService("shortcut");
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r2, "null cannot be cast to non-null type android.content.pm.ShortcutManager");
        r2 = (android.content.pm.ShortcutManager) r2;
        r3 = new android.content.Intent(r0, com.pdf.read.view.pdfreader.pdfviewer.editor.activities.DefaultRedirectionActivity.class);
        r3.setAction("android.intent.action.CREATE_SHORTCUT");
        r3.setData(android.net.Uri.parse(r6.getFilePath()));
        r3.putExtra("KEY_SELECTED_FILE_URI", r6.getFilePath());
        r3.putExtra("KEY_SELECTED_FILE_NAME", r6.getName());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00bc, code lost:
        if (r2.isRequestPinShortcutSupported() == false) goto L_0x0114;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00be, code lost:
        r4 = new java.io.File(r6.getFilePath());
        r6 = new android.content.pm.ShortcutInfo.Builder(r0, r6.getName()).setShortLabel(r4.getName()).setLongLabel(r4.getName()).setIcon(android.graphics.drawable.Icon.createWithResource(r0, r1)).setIntent(r3).build();
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, "build(...)");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00f9, code lost:
        if (android.os.Build.VERSION.SDK_INT < 31) goto L_0x00fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00fb, code lost:
        r1 = 201326592;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00fe, code lost:
        r1 = 134217728;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0100, code lost:
        r2.requestPinShortcut(r6, android.app.PendingIntent.getBroadcast(r0, 1000, new android.content.Intent("sc"), r1).getIntentSender());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0116, code lost:
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0037, code lost:
        if (r1.equals("xlsx") == false) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0040, code lost:
        if (r1.equals("pptx") == false) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0049, code lost:
        if (r1.equals("docx") == false) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0052, code lost:
        if (r1.equals("xls") == false) goto L_0x007b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static kotlin.Unit OooO0oo(oOOO0O0O.oO000o0.OooO0OO r6) {
        /*
            android.app.Activity r0 = r6.mContext
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r6 = r6.documentModel
            java.lang.String r1 = "mContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            java.lang.String r1 = "documentModel"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r1)
            java.lang.String r1 = r6.getFilePath()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            android.net.Uri r1 = android.net.Uri.fromFile(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r1)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            int r2 = r1.hashCode()
            switch(r2) {
                case 99640: goto L_0x0073;
                case 110834: goto L_0x0066;
                case 111220: goto L_0x0059;
                case 118783: goto L_0x004c;
                case 3088960: goto L_0x0043;
                case 3447940: goto L_0x003a;
                case 3682393: goto L_0x0031;
                default: goto L_0x0030;
            }
        L_0x0030:
            goto L_0x007b
        L_0x0031:
            java.lang.String r2 = "xlsx"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0055
            goto L_0x007b
        L_0x003a:
            java.lang.String r2 = "pptx"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0062
            goto L_0x007b
        L_0x0043:
            java.lang.String r2 = "docx"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x007f
            goto L_0x007b
        L_0x004c:
            java.lang.String r2 = "xls"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0055
            goto L_0x007b
        L_0x0055:
            r1 = 2131231431(0x7f0802c7, float:1.8078943E38)
            goto L_0x0082
        L_0x0059:
            java.lang.String r2 = "ppt"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0062
            goto L_0x007b
        L_0x0062:
            r1 = 2131231530(0x7f08032a, float:1.8079144E38)
            goto L_0x0082
        L_0x0066:
            java.lang.String r2 = "pdf"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x006f
            goto L_0x007b
        L_0x006f:
            r1 = 2131231518(0x7f08031e, float:1.807912E38)
            goto L_0x0082
        L_0x0073:
            java.lang.String r2 = "doc"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x007f
        L_0x007b:
            r1 = 2131231344(0x7f080270, float:1.8078766E38)
            goto L_0x0082
        L_0x007f:
            r1 = 2131231669(0x7f0803b5, float:1.8079426E38)
        L_0x0082:
            java.lang.String r2 = "shortcut"
            java.lang.Object r2 = r0.getSystemService(r2)
            java.lang.String r3 = "null cannot be cast to non-null type android.content.pm.ShortcutManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r2, r3)
            android.content.pm.ShortcutManager r2 = (android.content.pm.ShortcutManager) r2
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<com.pdf.read.view.pdfreader.pdfviewer.editor.activities.DefaultRedirectionActivity> r4 = com.pdf.read.view.pdfreader.pdfviewer.editor.activities.DefaultRedirectionActivity.class
            r3.<init>(r0, r4)
            java.lang.String r4 = "android.intent.action.CREATE_SHORTCUT"
            r3.setAction(r4)
            java.lang.String r4 = r6.getFilePath()
            android.net.Uri r4 = android.net.Uri.parse(r4)
            r3.setData(r4)
            java.lang.String r4 = "KEY_SELECTED_FILE_URI"
            java.lang.String r5 = r6.getFilePath()
            r3.putExtra(r4, r5)
            java.lang.String r4 = "KEY_SELECTED_FILE_NAME"
            java.lang.String r5 = r6.getName()
            r3.putExtra(r4, r5)
            boolean r4 = r2.isRequestPinShortcutSupported()
            if (r4 == 0) goto L_0x0114
            java.io.File r4 = new java.io.File
            java.lang.String r5 = r6.getFilePath()
            r4.<init>(r5)
            android.content.pm.ShortcutInfo$Builder r5 = new android.content.pm.ShortcutInfo$Builder
            java.lang.String r6 = r6.getName()
            r5.<init>(r0, r6)
            java.lang.String r6 = r4.getName()
            android.content.pm.ShortcutInfo$Builder r6 = r5.setShortLabel(r6)
            java.lang.String r4 = r4.getName()
            android.content.pm.ShortcutInfo$Builder r6 = r6.setLongLabel(r4)
            android.graphics.drawable.Icon r1 = android.graphics.drawable.Icon.createWithResource(r0, r1)
            android.content.pm.ShortcutInfo$Builder r6 = r6.setIcon(r1)
            android.content.pm.ShortcutInfo$Builder r6 = r6.setIntent(r3)
            android.content.pm.ShortcutInfo r6 = r6.build()
            java.lang.String r1 = "build(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r1 < r3) goto L_0x00fe
            r1 = 201326592(0xc000000, float:9.8607613E-32)
            goto L_0x0100
        L_0x00fe:
            r1 = 134217728(0x8000000, float:3.85186E-34)
        L_0x0100:
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r4 = "sc"
            r3.<init>(r4)
            r4 = 1000(0x3e8, float:1.401E-42)
            android.app.PendingIntent r0 = android.app.PendingIntent.getBroadcast(r0, r4, r3, r1)
            android.content.IntentSender r0 = r0.getIntentSender()
            r2.requestPinShortcut(r6, r0)
        L_0x0114:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO000o0.OooO0OO.OooO0oo(oOOO0O0O.oO000o0.OooO0OO):kotlin.Unit");
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.bottom_dialog_shortcut, (ViewGroup) null, false);
        int i = R.id.btnAddAuto;
        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnAddAuto, inflate);
        if (appCompatTextView != null) {
            i = R.id.btnCancelShortcut;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnCancelShortcut, inflate);
            if (appCompatTextView2 != null) {
                i = R.id.imgDialogLine;
                View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
                if (OooOO0o != null) {
                    i = R.id.imgIconCategory;
                    if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgIconCategory, inflate)) != null) {
                        i = R.id.layoutConstraint;
                        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.layoutConstraint, inflate)) != null) {
                            i = R.id.layoutLinear;
                            if (((LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
                                i = R.id.layoutShortcutDatail;
                                if (((LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.layoutShortcutDatail, inflate)) != null) {
                                    i = R.id.tvSubTitle;
                                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvSubTitle, inflate)) != null) {
                                        i = R.id.tvTitle;
                                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate)) != null) {
                                            i = R.id.txtName;
                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.txtName, inflate)) != null) {
                                                i = R.id.txtSize;
                                                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.txtSize, inflate)) != null) {
                                                    return new C7218OooO0oo(OooOO0o, appCompatTextView, appCompatTextView2, (ConstraintLayout) inflate);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onClick(View view) {
        AdsControlModel.Control.Common commonScreen;
        C8255OooO0o0.OooOOO0(view, "v");
        int id = view.getId();
        if (id == R.id.btnCancelShortcut) {
            dismiss();
        } else if (id == R.id.btnAddAuto) {
            Oooo000 oooo000 = new Oooo000(this, 17);
            AdsControlModel.Control control = eyd3OXAZgV.HISPj7KHQ7().getControl();
            if (control == null || (commonScreen = control.getCommonScreen()) == null || !commonScreen.getShortcutInterstitialEnabled()) {
                oooo000.invoke();
            } else {
                int i = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.HISPj7KHQ7;
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(this.mContext, this.actName, false, oooo000);
            }
            dismiss();
        }
    }

    public final void onCreate(Bundle bundle) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        super.onCreate(bundle);
        C7218OooO0oo oooO0oo = (C7218OooO0oo) OooO0o();
        if (!(oooO0oo == null || (appCompatTextView2 = oooO0oo.Wja3o2vx62) == null)) {
            appCompatTextView2.setOnClickListener(this);
        }
        C7218OooO0oo oooO0oo2 = (C7218OooO0oo) OooO0o();
        if (oooO0oo2 != null && (appCompatTextView = oooO0oo2.HISPj7KHQ7) != null) {
            appCompatTextView.setOnClickListener(this);
        }
    }
}
