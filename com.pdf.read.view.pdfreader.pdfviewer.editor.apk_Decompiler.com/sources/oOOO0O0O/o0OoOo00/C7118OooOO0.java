package oOOO0O0O.o0oooo00;

import android.view.View;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.LoadAutoIntClickEvent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import kotlin.Unit;
import oOOO0O0O.o0oooOo.C7035eyd3OXAZgV;
import oOOO0O0O.o0oooooo.C7179OooOoo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO.C9203BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oooo00.OooOO0  reason: case insensitive filesystem */
public final class C7118OooOO0 extends C0372OooOO0o {
    public final /* synthetic */ HISPj7KHQ7 Wja3o2vx62;
    @NotNull
    private final C7179OooOoo0 binding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7118OooOO0(HISPj7KHQ7 hISPj7KHQ7, C7179OooOoo0 oooOoo0) {
        super(oooOoo0.HISPj7KHQ7());
        this.Wja3o2vx62 = hISPj7KHQ7;
        this.binding = oooOoo0;
    }

    public static Unit HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, int i, C7118OooOO0 oooOO0, MasterDocsEntity masterDocsEntity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
        if (!hISPj7KHQ7.OooO0oO().BsUTWEAMAI() || ((MasterDocsEntity) hISPj7KHQ7.documentList.get(i)).isDemo()) {
            hISPj7KHQ7.openDocument.invoke(masterDocsEntity);
        } else if (i != -1) {
            HISPj7KHQ7 hISPj7KHQ72 = oooOO0.Wja3o2vx62;
            oooOO0.binding.HISPj7KHQ7.setChecked(hISPj7KHQ72.OooO0oO().OyIbF7L6XB(i));
            C7035eyd3OXAZgV SJowARcXwM = hISPj7KHQ72.multiSelectListener;
            if (SJowARcXwM != null) {
                ((MasterDocsFragment) SJowARcXwM).OooOO0(hISPj7KHQ72.OooO0oO().eyd3OXAZgV(), hISPj7KHQ72.eyd3OXAZgV());
            }
            hISPj7KHQ72.notifyDataSetChanged();
        } else {
            oooOO0.getClass();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x00ad, code lost:
        if (r2.equals("docx") == false) goto L_0x0122;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x00b7, code lost:
        if (r2.equals("xls") == false) goto L_0x0122;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x00ba, code lost:
        r0 = r8.binding.DxDJysLV5r;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "imgFile");
        oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoO0(com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_xls, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00e6, code lost:
        if (r2.equals("ppt") == false) goto L_0x0122;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00e9, code lost:
        r0 = r8.binding.DxDJysLV5r;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "imgFile");
        oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoO0(com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_ppt, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0120, code lost:
        if (r2.equals("doc") == false) goto L_0x0122;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0122, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "imgFile");
        oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoO0(com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_other, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x012c, code lost:
        r0 = r8.binding.DxDJysLV5r;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "imgFile");
        oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoO0(com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_doc, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0139, code lost:
        r0 = r8.binding.BsUTWEAMAI;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "optionMenu");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, new oOOO0O0O.o0oooo00.C7117OooO0oo(r1, r10, r9, 0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x014f, code lost:
        if (oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.Wja3o2vx62() != com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes.ALL) goto L_0x0165;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0151, code lost:
        r2 = r10.getId();
        r0 = r8.binding.R7N8DF4OVS;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "selectionRl");
        r1.OooOO0O(r2, r0, r10.isHighlighted());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0165, code lost:
        r0 = r8.itemView;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "itemView");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, new oOOO0O0O.o00OoOo.C2516DxDJysLV5r(24, r1, r10));
        r0 = r8.binding.HISPj7KHQ7;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "checkboxSelect");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, new oOOO0O0O.o0oooo00.C7109OooO(r1, r9, r8, r10));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0185, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0099, code lost:
        if (r2.equals("xlsx") == false) goto L_0x0122;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x00a3, code lost:
        if (r2.equals("pptx") == false) goto L_0x0122;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(int r9, com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r10) {
        /*
            r8 = this;
            oOOO0O0O.o0oooooo.OooOoo0 r0 = r8.binding
            android.widget.TextView r1 = r0.Wja3o2vx62
            java.lang.String r2 = r10.getName()
            java.lang.String r2 = r2.toString()
            r1.setText(r2)
            long r1 = r10.getLastModified()
            java.lang.String r3 = "dd-MMM-yyyy"
            java.lang.String r1 = oOOO0O0O.oO0oOO0O.C8258OooOO0.SJowARcXwM(r1, r3)
            android.widget.TextView r2 = r0.cWbN6pumKk
            r2.setText(r1)
            com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 r1 = r8.Wja3o2vx62
            android.app.Activity r2 = r1.mActivity
            long r3 = r10.getLength()
            java.lang.String r2 = android.text.format.Formatter.formatShortFileSize(r2, r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = ","
            java.lang.String r4 = "."
            r5 = 0
            java.lang.String r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r2, r3, r4, r5)
            android.widget.TextView r3 = r0.eyd3OXAZgV
            r3.setText(r2)
            oOOO0O0O.o0oooOo.Wja3o2vx62 r2 = r1.OooO0oO()
            boolean r2 = r2.BsUTWEAMAI()
            java.lang.String r3 = "optionMenu"
            java.lang.String r4 = "checkboxSelect"
            androidx.appcompat.widget.AppCompatImageView r6 = r0.BsUTWEAMAI
            androidx.appcompat.widget.AppCompatCheckBox r7 = r0.HISPj7KHQ7
            if (r2 == 0) goto L_0x0068
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r4)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r7)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r3)
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r6)
            oOOO0O0O.o0oooOo.Wja3o2vx62 r2 = r1.OooO0oO()
            boolean r2 = r2.R7N8DF4OVS(r9)
            r7.setChecked(r2)
            goto L_0x0077
        L_0x0068:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r4)
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r7)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r3)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r6)
            r7.setChecked(r5)
        L_0x0077:
            java.lang.String r2 = r10.getExtension()
            java.util.Locale r5 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r5)
            java.lang.String r5 = "toLowerCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r5)
            int r5 = r2.hashCode()
            java.lang.String r6 = "imgFile"
            androidx.appcompat.widget.AppCompatImageView r0 = r0.DxDJysLV5r
            switch(r5) {
                case 99640: goto L_0x011a;
                case 110834: goto L_0x00f7;
                case 111220: goto L_0x00e0;
                case 115312: goto L_0x00c9;
                case 118783: goto L_0x00b1;
                case 3088960: goto L_0x00a7;
                case 3447940: goto L_0x009d;
                case 3682393: goto L_0x0093;
                default: goto L_0x0091;
            }
        L_0x0091:
            goto L_0x0122
        L_0x0093:
            java.lang.String r5 = "xlsx"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x00ba
            goto L_0x0122
        L_0x009d:
            java.lang.String r5 = "pptx"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x00e9
            goto L_0x0122
        L_0x00a7:
            java.lang.String r5 = "docx"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x012c
            goto L_0x0122
        L_0x00b1:
            java.lang.String r5 = "xls"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x00ba
            goto L_0x0122
        L_0x00ba:
            oOOO0O0O.o0oooooo.OooOoo0 r0 = r8.binding
            androidx.appcompat.widget.AppCompatImageView r0 = r0.DxDJysLV5r
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)
            r2 = 2131231725(0x7f0803ed, float:1.807954E38)
            oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoO0(r2, r0)
            goto L_0x0139
        L_0x00c9:
            java.lang.String r5 = "txt"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x00d2
            goto L_0x0122
        L_0x00d2:
            oOOO0O0O.o0oooooo.OooOoo0 r0 = r8.binding
            androidx.appcompat.widget.AppCompatImageView r0 = r0.DxDJysLV5r
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)
            r2 = 2131231723(0x7f0803eb, float:1.8079535E38)
            oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoO0(r2, r0)
            goto L_0x0139
        L_0x00e0:
            java.lang.String r5 = "ppt"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x00e9
            goto L_0x0122
        L_0x00e9:
            oOOO0O0O.o0oooooo.OooOoo0 r0 = r8.binding
            androidx.appcompat.widget.AppCompatImageView r0 = r0.DxDJysLV5r
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)
            r2 = 2131231717(0x7f0803e5, float:1.8079523E38)
            oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoO0(r2, r0)
            goto L_0x0139
        L_0x00f7:
            java.lang.String r5 = "pdf"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x0100
            goto L_0x0122
        L_0x0100:
            boolean r2 = r10.isProtected()
            if (r2 == 0) goto L_0x0110
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)
            r2 = 2131231715(0x7f0803e3, float:1.8079519E38)
            oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoO0(r2, r0)
            goto L_0x0139
        L_0x0110:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)
            r2 = 2131231472(0x7f0802f0, float:1.8079026E38)
            oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoO0(r2, r0)
            goto L_0x0139
        L_0x011a:
            java.lang.String r5 = "doc"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x012c
        L_0x0122:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)
            r2 = 2131231714(0x7f0803e2, float:1.8079517E38)
            oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoO0(r2, r0)
            goto L_0x0139
        L_0x012c:
            oOOO0O0O.o0oooooo.OooOoo0 r0 = r8.binding
            androidx.appcompat.widget.AppCompatImageView r0 = r0.DxDJysLV5r
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)
            r2 = 2131231706(0x7f0803da, float:1.80795E38)
            oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoO0(r2, r0)
        L_0x0139:
            oOOO0O0O.o0oooooo.OooOoo0 r0 = r8.binding
            androidx.appcompat.widget.AppCompatImageView r0 = r0.BsUTWEAMAI
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r3)
            oOOO0O0O.o0oooo00.OooO0oo r2 = new oOOO0O0O.o0oooo00.OooO0oo
            r3 = 0
            r2.<init>(r1, r10, r9, r3)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r2)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes r0 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.Wja3o2vx62()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes.ALL
            if (r0 != r2) goto L_0x0165
            long r2 = r10.getId()
            oOOO0O0O.o0oooooo.OooOoo0 r0 = r8.binding
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.R7N8DF4OVS
            java.lang.String r5 = "selectionRl"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)
            boolean r5 = r10.isHighlighted()
            r1.OooOO0O(r2, r0, r5)
        L_0x0165:
            android.view.View r0 = r8.itemView
            java.lang.String r2 = "itemView"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            oOOO0O0O.o00OoOo.DxDJysLV5r r2 = new oOOO0O0O.o00OoOo.DxDJysLV5r
            r3 = 24
            r2.<init>(r3, r1, r10)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r2)
            oOOO0O0O.o0oooooo.OooOoo0 r0 = r8.binding
            androidx.appcompat.widget.AppCompatCheckBox r0 = r0.HISPj7KHQ7
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r4)
            oOOO0O0O.o0oooo00.OooO r2 = new oOOO0O0O.o0oooo00.OooO
            r2.<init>((com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7) r1, (int) r9, (oOOO0O0O.o0oooo00.C7118OooOO0) r8, (com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity) r10)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oooo00.C7118OooOO0.Wja3o2vx62(int, com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity):void");
    }
}
