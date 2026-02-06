package oOOO0O0O.oO000o0;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.xml.xmp.PdfSchema;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0o0OOOO.C6290eyd3OXAZgV;
import oOOO0O0O.o0oooo00.C7111OooO0O0;
import oOOO0O0O.o0oooo00.C7113OooO0Oo;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.oO000O0O.OooOOO;
import oOOO0O0O.oO000Ooo.OooO;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DxDJysLV5r extends C7134Wja3o2vx62 {
    public static final /* synthetic */ int o0000OO = 0;
    @Nullable
    private final oOOO0O0O.Oooo0.DxDJysLV5r defaultSetLauncher;
    @NotNull
    private String fileType = PdfObject.TEXT_PDFDOCENCODING;
    @Nullable
    private C7113OooO0Oo fileTypeAdapter;
    @NotNull
    private List<C7111OooO0O0> fileTypes = new ArrayList();
    @NotNull
    private final AppCompatActivity mActivity;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DxDJysLV5r(AppCompatActivity appCompatActivity, oOOO0O0O.Oooo0.DxDJysLV5r dxDJysLV5r) {
        super(appCompatActivity);
        C8255OooO0o0.OooOOO0(appCompatActivity, "mActivity");
        this.mActivity = appCompatActivity;
        this.defaultSetLauncher = dxDJysLV5r;
    }

    public static Unit OooO(DxDJysLV5r dxDJysLV5r, C7111OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "fileModel");
        dxDJysLV5r.fileType = oooO0O0.HISPj7KHQ7();
        C8259OooOO0O.OooooO0(dxDJysLV5r.mActivity, oooO0O0.HISPj7KHQ7(), new C4056HISPj7KHQ7(dxDJysLV5r, 10));
        dxDJysLV5r.dismiss();
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(DxDJysLV5r dxDJysLV5r, String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "fileType");
        C8255OooO0o0.OooOOO0(str2, "packageName");
        AppCompatActivity appCompatActivity = dxDJysLV5r.mActivity;
        oOOO0O0O.Oooo0.DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r.defaultSetLauncher;
        C8255OooO0o0.OooOOO0(appCompatActivity, "activity");
        new OooOOO(appCompatActivity, str, str2, dxDJysLV5r2).show();
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.bottom_sheet_default_reader, (ViewGroup) null, false);
        int i = R.id.imgDialogLine;
        View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
        if (OooOO0o != null) {
            i = R.id.rvFileTypes;
            RecyclerView recyclerView = (RecyclerView) HISPj7KHQ7.OooOO0o(R.id.rvFileTypes, inflate);
            if (recyclerView != null) {
                i = R.id.tvTitle;
                if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate)) != null) {
                    return new OooO((ConstraintLayout) inflate, OooOO0o, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void OooOO0() {
        String lowerCase = this.fileType.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        if (C8259OooOO0O.OooOo00(this.mActivity, C8259OooOO0O.Oooo000(lowerCase)) == null) {
            dismiss();
            C8259OooOO0O.OooooO0(this.mActivity, this.fileType, new C6290eyd3OXAZgV(6));
        }
    }

    public final void onCreate(Bundle bundle) {
        RecyclerView recyclerView;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        if (window != null) {
            C3038OoooO.OooOO0o(window, 0);
        }
        if (window != null) {
            window.setGravity(80);
        }
        if (window != null) {
            window.setDimAmount(0.5f);
        }
        ArrayList o00o0O = OooOO0O.o00o0O(new C7111OooO0O0(1, PdfObject.TEXT_PDFDOCENCODING, C8259OooOO0O.OoooO0O(this.mActivity, C8259OooOO0O.Oooo000(PdfSchema.DEFAULT_XPATH_ID))), new C7111OooO0O0(2, "DOCX", C8259OooOO0O.OoooO0O(this.mActivity, C8259OooOO0O.Oooo000("docx"))), new C7111OooO0O0(3, "DOC", C8259OooOO0O.OoooO0O(this.mActivity, C8259OooOO0O.Oooo000("doc"))), new C7111OooO0O0(4, "XLSX", C8259OooOO0O.OoooO0O(this.mActivity, C8259OooOO0O.Oooo000("xlsx"))), new C7111OooO0O0(5, "XLS", C8259OooOO0O.OoooO0O(this.mActivity, C8259OooOO0O.Oooo000("xls"))), new C7111OooO0O0(6, "PPTX", C8259OooOO0O.OoooO0O(this.mActivity, C8259OooOO0O.Oooo000("pptx"))), new C7111OooO0O0(7, "PPT", C8259OooOO0O.OoooO0O(this.mActivity, C8259OooOO0O.Oooo000("ppt"))));
        this.fileTypes = o00o0O;
        this.fileTypeAdapter = new C7113OooO0Oo(this.mActivity, o00o0O, new eyd3OXAZgV(this, 24));
        OooO oooO = (OooO) OooO0o();
        if (oooO != null && (recyclerView = oooO.Wja3o2vx62) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager());
            recyclerView.setAdapter(this.fileTypeAdapter);
        }
    }
}
