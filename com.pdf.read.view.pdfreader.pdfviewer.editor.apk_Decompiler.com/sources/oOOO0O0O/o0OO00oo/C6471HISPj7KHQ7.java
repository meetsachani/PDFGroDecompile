package oOOO0O0O.o0oo00oO;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB;
import oOOO0O0O.o0oooo0O.C7132HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oo00oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6471HISPj7KHQ7 extends C7132HISPj7KHQ7 {
    @NotNull
    private final Context mContext;
    @Nullable
    private MasterDocsEntity masterDocsEntity;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6471HISPj7KHQ7(Context context, MasterDocsEntity masterDocsEntity2) {
        super(context, R.style.applicationDialog);
        C8255OooO0o0.OooOOO0(context, "mContext");
        this.mContext = context;
        this.masterDocsEntity = masterDocsEntity2;
    }

    public final C2695HISPj7KHQ7 HISPj7KHQ7() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_pdf_detail, (ViewGroup) null, false);
        int i = R.id.btnOK;
        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnOK, inflate);
        if (appCompatTextView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
            i = R.id.iv_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.iv_icon, inflate);
            if (appCompatImageView != null) {
                i = R.id.tv_file_path;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_file_path, inflate);
                if (appCompatTextView2 != null) {
                    i = R.id.tv_file_size;
                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_file_size, inflate);
                    if (appCompatTextView3 != null) {
                        i = R.id.tv_last_modified_time;
                        AppCompatTextView appCompatTextView4 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_last_modified_time, inflate);
                        if (appCompatTextView4 != null) {
                            i = R.id.tv_name;
                            AppCompatTextView appCompatTextView5 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_name, inflate);
                            if (appCompatTextView5 != null) {
                                return new C6401OyIbF7L6XB(constraintLayout, appCompatTextView, appCompatImageView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x00a2, code lost:
        if (r1.equals("xlsx") == false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00ac, code lost:
        if (r1.equals("pptx") == false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00b6, code lost:
        if (r1.equals("docx") == false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00c0, code lost:
        if (r1.equals("xls") == false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00c4, code lost:
        r0 = (oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB) eyd3OXAZgV();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00ca, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00cc, code lost:
        r0 = r0.Wja3o2vx62;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00ce, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00d0, code lost:
        oOOO0O0O.o00oo000.OooO0O0.OooOoOO(r0, com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_xls);
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0100, code lost:
        if (r1.equals("ppt") == false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0103, code lost:
        r0 = (oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB) eyd3OXAZgV();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0109, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x010b, code lost:
        r0 = r0.Wja3o2vx62;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x010d, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x010f, code lost:
        oOOO0O0O.o00oo000.OooO0O0.OooOoOO(r0, com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_ppt);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0115, code lost:
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0164, code lost:
        if (r1.equals("doc") == false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0167, code lost:
        r0 = (oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB) eyd3OXAZgV();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x016d, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x016f, code lost:
        r0 = r0.Wja3o2vx62;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0171, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0173, code lost:
        oOOO0O0O.o00oo000.OooO0O0.OooOoOO(r0, com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_doc);
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62() {
        /*
            r6 = this;
            r0 = 0
            r6.setCancelable(r0)
            r6.setCanceledOnTouchOutside(r0)
            oOOO0O0O.o00o000o.HISPj7KHQ7 r1 = r6.eyd3OXAZgV()
            oOOO0O0O.o0oOoOoO.OyIbF7L6XB r1 = (oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB) r1
            if (r1 != 0) goto L_0x0010
            return
        L_0x0010:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r1 = r6.eyd3OXAZgV()
            oOOO0O0O.o0oOoOoO.OyIbF7L6XB r1 = (oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB) r1
            if (r1 == 0) goto L_0x006a
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r2 = r6.masterDocsEntity
            if (r2 == 0) goto L_0x0059
            androidx.appcompat.widget.AppCompatTextView r3 = r1.eyd3OXAZgV
            java.lang.String r4 = r2.getFilePath()
            r3.setText(r4)
            androidx.appcompat.widget.AppCompatTextView r3 = r1.R7N8DF4OVS
            java.lang.String r4 = r2.getName()
            r3.setText(r4)
            long r3 = r2.getLength()
            android.content.Context r5 = r6.mContext
            java.lang.String r3 = android.text.format.Formatter.formatShortFileSize(r5, r3)
            java.lang.String r4 = "formatShortFileSize(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r4)
            java.lang.String r4 = ","
            java.lang.String r5 = "."
            java.lang.String r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r3, r4, r5, r0)
            androidx.appcompat.widget.AppCompatTextView r3 = r1.DxDJysLV5r
            r3.setText(r0)
            long r2 = r2.getLastModified()
            java.lang.String r0 = "MMM dd, yyyy"
            java.lang.String r0 = oOOO0O0O.oO0oOO0O.C8258OooOO0.SJowARcXwM(r2, r0)
            androidx.appcompat.widget.AppCompatTextView r2 = r1.BsUTWEAMAI
            r2.setText(r0)
        L_0x0059:
            java.lang.String r0 = "btnOK"
            androidx.appcompat.widget.AppCompatTextView r1 = r1.HISPj7KHQ7
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r0)
            com.moloco.sdk.acm.db.eyd3OXAZgV r0 = new com.moloco.sdk.acm.db.eyd3OXAZgV
            r2 = 12
            r0.<init>(r6, r2)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r0)
        L_0x006a:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r0 = r6.masterDocsEntity
            if (r0 == 0) goto L_0x017b
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r0.getFilePath()
            r1.<init>(r2)
            android.net.Uri r1 = android.net.Uri.fromFile(r1)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r1)
            java.lang.String r2 = "getFileExtensionFromUrl(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r2)
            java.lang.String r2 = "toLowerCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            int r2 = r1.hashCode()
            switch(r2) {
                case 99640: goto L_0x015e;
                case 110834: goto L_0x0118;
                case 111220: goto L_0x00fa;
                case 115312: goto L_0x00da;
                case 118783: goto L_0x00ba;
                case 3088960: goto L_0x00b0;
                case 3447940: goto L_0x00a6;
                case 3682393: goto L_0x009c;
                default: goto L_0x009a;
            }
        L_0x009a:
            goto L_0x0166
        L_0x009c:
            java.lang.String r0 = "xlsx"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x00c4
            goto L_0x0166
        L_0x00a6:
            java.lang.String r0 = "pptx"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0103
            goto L_0x0166
        L_0x00b0:
            java.lang.String r0 = "docx"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0167
            goto L_0x0166
        L_0x00ba:
            java.lang.String r0 = "xls"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x00c4
            goto L_0x0166
        L_0x00c4:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r6.eyd3OXAZgV()
            oOOO0O0O.o0oOoOoO.OyIbF7L6XB r0 = (oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB) r0
            if (r0 == 0) goto L_0x017b
            androidx.appcompat.widget.AppCompatImageView r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x017b
            r1 = 2131231725(0x7f0803ed, float:1.807954E38)
            oOOO0O0O.o00oo000.OooO0O0.OooOoOO(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x017b
        L_0x00da:
            java.lang.String r0 = "txt"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x00e4
            goto L_0x0166
        L_0x00e4:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r6.eyd3OXAZgV()
            oOOO0O0O.o0oOoOoO.OyIbF7L6XB r0 = (oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB) r0
            if (r0 == 0) goto L_0x017b
            androidx.appcompat.widget.AppCompatImageView r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x017b
            r1 = 2131231723(0x7f0803eb, float:1.8079535E38)
            oOOO0O0O.o00oo000.OooO0O0.OooOoOO(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x017b
        L_0x00fa:
            java.lang.String r0 = "ppt"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0103
            goto L_0x0166
        L_0x0103:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r6.eyd3OXAZgV()
            oOOO0O0O.o0oOoOoO.OyIbF7L6XB r0 = (oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB) r0
            if (r0 == 0) goto L_0x017b
            androidx.appcompat.widget.AppCompatImageView r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x017b
            r1 = 2131231717(0x7f0803e5, float:1.8079523E38)
            oOOO0O0O.o00oo000.OooO0O0.OooOoOO(r0, r1)
        L_0x0115:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x017b
        L_0x0118:
            java.lang.String r2 = "pdf"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0121
            goto L_0x0166
        L_0x0121:
            r0.getFilePath()
            oOOO0O0O.o00o000o.HISPj7KHQ7 r1 = r6.eyd3OXAZgV()
            oOOO0O0O.o0oOoOoO.OyIbF7L6XB r1 = (oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB) r1
            if (r1 == 0) goto L_0x0146
            androidx.appcompat.widget.AppCompatImageView r1 = r1.Wja3o2vx62
            if (r1 == 0) goto L_0x0146
            android.content.Context r2 = r6.mContext
            int r3 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.HISPj7KHQ7
            java.lang.String r0 = r0.getFilePath()
            boolean r0 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooOOoo(r2, r0)
            android.graphics.drawable.Drawable r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.Oooo000(r2, r0)
            r1.setImageDrawable(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x0147
        L_0x0146:
            r0 = 0
        L_0x0147:
            if (r0 != 0) goto L_0x017b
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r6.eyd3OXAZgV()
            oOOO0O0O.o0oOoOoO.OyIbF7L6XB r0 = (oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB) r0
            if (r0 == 0) goto L_0x017b
            androidx.appcompat.widget.AppCompatImageView r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x017b
            r1 = 2131231472(0x7f0802f0, float:1.8079026E38)
            oOOO0O0O.o00oo000.OooO0O0.OooOoOO(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x017b
        L_0x015e:
            java.lang.String r0 = "doc"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0167
        L_0x0166:
            goto L_0x0115
        L_0x0167:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r6.eyd3OXAZgV()
            oOOO0O0O.o0oOoOoO.OyIbF7L6XB r0 = (oOOO0O0O.o0oOoOoO.C6401OyIbF7L6XB) r0
            if (r0 == 0) goto L_0x017b
            androidx.appcompat.widget.AppCompatImageView r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x017b
            r1 = 2131231706(0x7f0803da, float:1.80795E38)
            oOOO0O0O.o00oo000.OooO0O0.OooOoOO(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x017b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo00oO.C6471HISPj7KHQ7.Wja3o2vx62():void");
    }
}
