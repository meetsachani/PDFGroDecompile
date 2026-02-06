package oOOO0O0O.oO000O0O;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.DatabaseExtKt$checkIsDocumentWasFavorite$$inlined$callInCoroutine$1;
import java.io.File;
import java.util.Locale;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.o0oooooo.C7187cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DxDJysLV5r extends C7134Wja3o2vx62 {
    @Nullable
    private final DocumentsDao documentDatabase;
    /* access modifiers changed from: private */
    public final long documentId;
    /* access modifiers changed from: private */
    @NotNull
    public final File file;
    /* access modifiers changed from: private */
    @NotNull
    public final Context mContext;
    /* access modifiers changed from: private */
    @NotNull
    public final eyd3OXAZgV onMoreButtonListener;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DxDJysLV5r(Context context, long j, DocumentsDao documentsDao, File file2, eyd3OXAZgV eyd3oxazgv) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "mContext");
        this.mContext = context;
        this.documentId = j;
        this.documentDatabase = documentsDao;
        this.file = file2;
        this.onMoreButtonListener = eyd3oxazgv;
    }

    public static Unit OooO(DxDJysLV5r dxDJysLV5r, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        dxDJysLV5r.OooOo0O("go_to_page");
        dxDJysLV5r.onMoreButtonListener.onGoTOPageClick();
        dxDJysLV5r.dismiss();
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(DxDJysLV5r dxDJysLV5r, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        dxDJysLV5r.OooOo0O("print");
        dxDJysLV5r.onMoreButtonListener.onPrintButtonClick();
        dxDJysLV5r.dismiss();
        return Unit.INSTANCE;
    }

    public static Unit OooOO0(DxDJysLV5r dxDJysLV5r, View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        dxDJysLV5r.OooOo0O("favorites");
        HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, new DatabaseExtKt$checkIsDocumentWasFavorite$$inlined$callInCoroutine$1((C9872eyd3OXAZgV) null, dxDJysLV5r.getContext(), dxDJysLV5r.documentId, new C2516DxDJysLV5r(29, view, dxDJysLV5r)), 3);
        return Unit.INSTANCE;
    }

    public static Unit OooOO0O(DxDJysLV5r dxDJysLV5r) {
        DocumentsDao documentsDao = dxDJysLV5r.documentDatabase;
        if (documentsDao != null) {
            documentsDao.updateStarred(dxDJysLV5r.documentId, true);
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOO0o(DxDJysLV5r dxDJysLV5r, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        dxDJysLV5r.OooOo0O("convert_to_pdf");
        dxDJysLV5r.onMoreButtonListener.onConvertButtonClick();
        dxDJysLV5r.dismiss();
        return Unit.INSTANCE;
    }

    public static Unit OooOOO(DxDJysLV5r dxDJysLV5r, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        dxDJysLV5r.OooOo0O("delete");
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(dxDJysLV5r.mContext, new C3471R7N8DF4OVS(dxDJysLV5r, 7));
        Window window = r7n8df4ovs.getWindow();
        if (window != null) {
            Window window2 = r7n8df4ovs.getWindow();
            if (window2 != null) {
                C3038OoooO.OooOO0o(window2, 0);
            }
            window.setLayout(-1, -2);
            r7n8df4ovs.show();
            dxDJysLV5r.dismiss();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static Unit OooOOO0(DxDJysLV5r dxDJysLV5r, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        dxDJysLV5r.OooOo0O("slide_show");
        dxDJysLV5r.onMoreButtonListener.onSlideShowListener();
        dxDJysLV5r.dismiss();
        return Unit.INSTANCE;
    }

    public static Unit OooOOOO(DxDJysLV5r dxDJysLV5r) {
        DocumentsDao documentsDao = dxDJysLV5r.documentDatabase;
        if (documentsDao != null) {
            documentsDao.updateStarred(dxDJysLV5r.documentId, false);
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOOOo(DxDJysLV5r dxDJysLV5r, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        dxDJysLV5r.OooOo0O("share");
        dxDJysLV5r.onMoreButtonListener.onDocumentShare();
        dxDJysLV5r.dismiss();
        return Unit.INSTANCE;
    }

    public static Unit OooOOo0(DxDJysLV5r dxDJysLV5r, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        dxDJysLV5r.OooOo0O("details");
        dxDJysLV5r.onMoreButtonListener.onDetailButtonClick();
        dxDJysLV5r.dismiss();
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_doc_more, (ViewGroup) null, false);
        int i = R.id.btnConvertPDF;
        LinearLayout linearLayout = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnConvertPDF, inflate);
        if (linearLayout != null) {
            i = R.id.btnDelete;
            LinearLayout linearLayout2 = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnDelete, inflate);
            if (linearLayout2 != null) {
                i = R.id.btnDetail;
                LinearLayout linearLayout3 = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnDetail, inflate);
                if (linearLayout3 != null) {
                    i = R.id.btnGotoPage;
                    LinearLayout linearLayout4 = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnGotoPage, inflate);
                    if (linearLayout4 != null) {
                        i = R.id.btnPrint;
                        LinearLayout linearLayout5 = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnPrint, inflate);
                        if (linearLayout5 != null) {
                            i = R.id.btnShare;
                            LinearLayout linearLayout6 = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnShare, inflate);
                            if (linearLayout6 != null) {
                                i = R.id.btnSlideShow;
                                LinearLayout linearLayout7 = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnSlideShow, inflate);
                                if (linearLayout7 != null) {
                                    i = R.id.fileSizeTv;
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.fileSizeTv, inflate);
                                    if (appCompatTextView != null) {
                                        i = R.id.imgConvertressPDF;
                                        if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgConvertressPDF, inflate)) != null) {
                                            i = R.id.imgDelete;
                                            if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgDelete, inflate)) != null) {
                                                i = R.id.imgDetails;
                                                if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgDetails, inflate)) != null) {
                                                    i = R.id.imgDialogLine;
                                                    View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
                                                    if (OooOO0o != null) {
                                                        i = R.id.imgFile;
                                                        AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgFile, inflate);
                                                        if (appCompatImageView != null) {
                                                            i = R.id.imgGotoPage;
                                                            if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgGotoPage, inflate)) != null) {
                                                                i = R.id.imgPrint;
                                                                if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgPrint, inflate)) != null) {
                                                                    i = R.id.imgShare;
                                                                    if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgShare, inflate)) != null) {
                                                                        i = R.id.imgSlideShow;
                                                                        if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgSlideShow, inflate)) != null) {
                                                                            i = R.id.imgStar;
                                                                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgStar, inflate);
                                                                            if (appCompatImageView2 != null) {
                                                                                i = R.id.imvType;
                                                                                if (((RelativeLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imvType, inflate)) != null) {
                                                                                    i = R.id.layout;
                                                                                    if (((LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layout, inflate)) != null) {
                                                                                        i = R.id.layout2;
                                                                                        if (((LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layout2, inflate)) != null) {
                                                                                            i = R.id.layoutConstraint;
                                                                                            if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutConstraint, inflate)) != null) {
                                                                                                i = R.id.layoutConstraint2;
                                                                                                if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutConstraint2, inflate)) != null) {
                                                                                                    i = R.id.layoutDetailsPDF;
                                                                                                    if (((LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutDetailsPDF, inflate)) != null) {
                                                                                                        i = R.id.lineDetail2;
                                                                                                        View OooOO0o2 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.lineDetail2, inflate);
                                                                                                        if (OooOO0o2 != null) {
                                                                                                            i = R.id.tvFileModified;
                                                                                                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvFileModified, inflate);
                                                                                                            if (appCompatTextView2 != null) {
                                                                                                                i = R.id.tvFileType;
                                                                                                                if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvFileType, inflate)) != null) {
                                                                                                                    i = R.id.tv_name;
                                                                                                                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tv_name, inflate);
                                                                                                                    if (appCompatTextView3 != null) {
                                                                                                                        i = R.id.txtConvertPDF;
                                                                                                                        if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtConvertPDF, inflate)) != null) {
                                                                                                                            i = R.id.txtDelete;
                                                                                                                            if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtDelete, inflate)) != null) {
                                                                                                                                i = R.id.txtDetails;
                                                                                                                                if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtDetails, inflate)) != null) {
                                                                                                                                    i = R.id.txtGotoPage;
                                                                                                                                    if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtGotoPage, inflate)) != null) {
                                                                                                                                        i = R.id.txtPrint;
                                                                                                                                        if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtPrint, inflate)) != null) {
                                                                                                                                            i = R.id.txtShare;
                                                                                                                                            if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtShare, inflate)) != null) {
                                                                                                                                                i = R.id.txtSlideShow;
                                                                                                                                                if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtSlideShow, inflate)) != null) {
                                                                                                                                                    return new C7187cWbN6pumKk((ConstraintLayout) inflate, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, appCompatTextView, OooOO0o, appCompatImageView, appCompatImageView2, OooOO0o2, appCompatTextView2, appCompatTextView3);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void OooOo0O(String str) {
        StringBuilder sb = new StringBuilder();
        String lowerCase = C8259OooOO0O.OooOoo(this.file).toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        sb.append("_setting_");
        sb.append(str);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, sb.toString());
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x00ba, code lost:
        if (r4.equals("docx") == false) goto L_0x010f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x00c3, code lost:
        if (r4.equals("xls") == false) goto L_0x010f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x00c6, code lost:
        r6 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_xls;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00e0, code lost:
        if (r4.equals("ppt") == false) goto L_0x010f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00e3, code lost:
        com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r3);
        r13 = r13.cWbN6pumKk;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, "btnSlideShow");
        com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r13);
        r6 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_ppt;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x010d, code lost:
        if (r4.equals("doc") == false) goto L_0x010f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x010f, code lost:
        r6 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_other;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0113, code lost:
        com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r3);
        r6 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_doc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0119, code lost:
        r13 = (oOOO0O0O.o0oooooo.C7187cWbN6pumKk) OooO0o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x011f, code lost:
        if (r13 == null) goto L_0x0128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0121, code lost:
        r13 = r13.OooO00o;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0123, code lost:
        if (r13 == null) goto L_0x0128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0125, code lost:
        oOOO0O0O.o00oo000.OooO0O0.OooOoOO(r13, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x009d, code lost:
        if (r4.equals("xlsx") == false) goto L_0x010f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x00a7, code lost:
        if (r4.equals("pptx") == false) goto L_0x010f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x00b1, code lost:
        if (r4.equals("html") == false) goto L_0x010f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r13) {
        /*
            r12 = this;
            super.onCreate(r13)
            oOOO0O0O.o00o000o.HISPj7KHQ7 r13 = r12.OooO0o()
            oOOO0O0O.o0oooooo.cWbN6pumKk r13 = (oOOO0O0O.o0oooooo.C7187cWbN6pumKk) r13
            java.lang.String r0 = "btnConvertPDF"
            java.lang.String r1 = "btnSlideShow"
            java.lang.String r2 = "btnGotoPage"
            if (r13 == 0) goto L_0x0128
            java.io.File r3 = r12.file
            java.lang.String r3 = r3.getName()
            androidx.appcompat.widget.AppCompatTextView r4 = r13.OooO0o0
            r4.setText(r3)
            java.io.File r3 = r12.file
            long r3 = r3.lastModified()
            java.lang.String r5 = "dd/MM/yyyy"
            java.lang.String r3 = oOOO0O0O.oO0oOO0O.C8258OooOO0.SJowARcXwM(r3, r5)
            androidx.appcompat.widget.AppCompatTextView r4 = r13.OooO0Oo
            r4.setText(r3)
            android.content.Context r3 = r12.mContext
            java.io.File r4 = r12.file
            long r4 = r4.length()
            java.lang.String r3 = android.text.format.Formatter.formatShortFileSize(r3, r4)
            java.lang.String r4 = "formatShortFileSize(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r4)
            r4 = 0
            java.lang.String r5 = ","
            java.lang.String r6 = "."
            java.lang.String r3 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r3, r5, r6, r4)
            androidx.appcompat.widget.AppCompatTextView r4 = r13.SJowARcXwM
            r4.setText(r3)
            android.widget.LinearLayout r3 = r13.DxDJysLV5r
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r2)
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r3)
            android.content.Context r6 = r12.getContext()
            long r7 = r12.documentId
            oOOO0O0O.oO000O0O.HISPj7KHQ7 r9 = new oOOO0O0O.oO000O0O.HISPj7KHQ7
            r4 = 0
            r9.<init>(r12, r4)
            kotlinx.coroutines.eyd3OXAZgV r4 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r10 = com.moloco.sdk.internal.publisher.C6887OooO0oo.HISPj7KHQ7(r4)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.DatabaseExtKt$checkIsDocumentWasFavorite$$inlined$callInCoroutine$1 r11 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.DatabaseExtKt$checkIsDocumentWasFavorite$$inlined$callInCoroutine$1
            r5 = 0
            r4 = r11
            r4.<init>(r5, r6, r7, r9)
            r4 = 3
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r10, r5, r5, r11, r4)
            java.io.File r4 = r12.file
            java.lang.String r5 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r5)
            android.net.Uri r4 = android.net.Uri.fromFile(r4)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r4)
            java.lang.String r5 = "getFileExtensionFromUrl(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)
            int r5 = r4.hashCode()
            r6 = 2131231472(0x7f0802f0, float:1.8079026E38)
            switch(r5) {
                case 99640: goto L_0x0107;
                case 110834: goto L_0x00f2;
                case 111220: goto L_0x00da;
                case 115312: goto L_0x00ca;
                case 118783: goto L_0x00bd;
                case 3088960: goto L_0x00b4;
                case 3213227: goto L_0x00ab;
                case 3447940: goto L_0x00a1;
                case 3682393: goto L_0x0097;
                default: goto L_0x0095;
            }
        L_0x0095:
            goto L_0x010f
        L_0x0097:
            java.lang.String r13 = "xlsx"
            boolean r13 = r4.equals(r13)
            if (r13 != 0) goto L_0x00c6
            goto L_0x010f
        L_0x00a1:
            java.lang.String r5 = "pptx"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00e3
            goto L_0x010f
        L_0x00ab:
            java.lang.String r13 = "html"
            boolean r13 = r4.equals(r13)
            if (r13 != 0) goto L_0x0119
            goto L_0x010f
        L_0x00b4:
            java.lang.String r13 = "docx"
            boolean r13 = r4.equals(r13)
            if (r13 != 0) goto L_0x0113
            goto L_0x010f
        L_0x00bd:
            java.lang.String r13 = "xls"
            boolean r13 = r4.equals(r13)
            if (r13 != 0) goto L_0x00c6
            goto L_0x010f
        L_0x00c6:
            r6 = 2131231725(0x7f0803ed, float:1.807954E38)
            goto L_0x0119
        L_0x00ca:
            java.lang.String r13 = "txt"
            boolean r13 = r4.equals(r13)
            if (r13 != 0) goto L_0x00d3
            goto L_0x010f
        L_0x00d3:
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r3)
            r6 = 2131231723(0x7f0803eb, float:1.8079535E38)
            goto L_0x0119
        L_0x00da:
            java.lang.String r5 = "ppt"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00e3
            goto L_0x010f
        L_0x00e3:
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r3)
            android.widget.LinearLayout r13 = r13.cWbN6pumKk
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r1)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r13)
            r6 = 2131231717(0x7f0803e5, float:1.8079523E38)
            goto L_0x0119
        L_0x00f2:
            java.lang.String r5 = "pdf"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00fb
            goto L_0x010f
        L_0x00fb:
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r3)
            android.widget.LinearLayout r13 = r13.HISPj7KHQ7
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r0)
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r13)
            goto L_0x0119
        L_0x0107:
            java.lang.String r13 = "doc"
            boolean r13 = r4.equals(r13)
            if (r13 != 0) goto L_0x0113
        L_0x010f:
            r6 = 2131231714(0x7f0803e2, float:1.8079517E38)
            goto L_0x0119
        L_0x0113:
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r3)
            r6 = 2131231706(0x7f0803da, float:1.80795E38)
        L_0x0119:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r13 = r12.OooO0o()
            oOOO0O0O.o0oooooo.cWbN6pumKk r13 = (oOOO0O0O.o0oooooo.C7187cWbN6pumKk) r13
            if (r13 == 0) goto L_0x0128
            androidx.appcompat.widget.AppCompatImageView r13 = r13.OooO00o
            if (r13 == 0) goto L_0x0128
            oOOO0O0O.o00oo000.OooO0O0.OooOoOO(r13, r6)
        L_0x0128:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r13 = r12.OooO0o()
            oOOO0O0O.o0oooooo.cWbN6pumKk r13 = (oOOO0O0O.o0oooooo.C7187cWbN6pumKk) r13
            if (r13 == 0) goto L_0x01b0
            java.lang.String r3 = "btnDetail"
            android.widget.LinearLayout r4 = r13.eyd3OXAZgV
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r3)
            oOOO0O0O.oO000O0O.HISPj7KHQ7 r3 = new oOOO0O0O.oO000O0O.HISPj7KHQ7
            r5 = 1
            r3.<init>(r12, r5)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r4, r3)
            java.lang.String r3 = "btnPrint"
            android.widget.LinearLayout r4 = r13.BsUTWEAMAI
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r3)
            oOOO0O0O.oO000O0O.HISPj7KHQ7 r3 = new oOOO0O0O.oO000O0O.HISPj7KHQ7
            r5 = 2
            r3.<init>(r12, r5)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r4, r3)
            android.widget.LinearLayout r3 = r13.HISPj7KHQ7
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r0)
            oOOO0O0O.oO000O0O.HISPj7KHQ7 r0 = new oOOO0O0O.oO000O0O.HISPj7KHQ7
            r4 = 3
            r0.<init>(r12, r4)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r3, r0)
            java.lang.String r0 = "btnShare"
            android.widget.LinearLayout r3 = r13.R7N8DF4OVS
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r0)
            oOOO0O0O.oO000O0O.HISPj7KHQ7 r0 = new oOOO0O0O.oO000O0O.HISPj7KHQ7
            r4 = 4
            r0.<init>(r12, r4)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r3, r0)
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r12.OooO0o()
            oOOO0O0O.o0oooooo.cWbN6pumKk r0 = (oOOO0O0O.o0oooooo.C7187cWbN6pumKk) r0
            if (r0 == 0) goto L_0x0183
            androidx.appcompat.widget.AppCompatImageView r0 = r0.OooO0O0
            if (r0 == 0) goto L_0x0183
            oOOO0O0O.oO000O0O.HISPj7KHQ7 r3 = new oOOO0O0O.oO000O0O.HISPj7KHQ7
            r4 = 5
            r3.<init>(r12, r4)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r3)
        L_0x0183:
            android.widget.LinearLayout r0 = r13.DxDJysLV5r
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            oOOO0O0O.oO000O0O.HISPj7KHQ7 r2 = new oOOO0O0O.oO000O0O.HISPj7KHQ7
            r3 = 6
            r2.<init>(r12, r3)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r2)
            android.widget.LinearLayout r0 = r13.cWbN6pumKk
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            oOOO0O0O.oO000O0O.HISPj7KHQ7 r1 = new oOOO0O0O.oO000O0O.HISPj7KHQ7
            r2 = 7
            r1.<init>(r12, r2)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r1)
            java.lang.String r0 = "btnDelete"
            android.widget.LinearLayout r13 = r13.Wja3o2vx62
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r0)
            oOOO0O0O.oO000O0O.HISPj7KHQ7 r0 = new oOOO0O0O.oO000O0O.HISPj7KHQ7
            r1 = 8
            r0.<init>(r12, r1)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r13, r0)
        L_0x01b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO000O0O.DxDJysLV5r.onCreate(android.os.Bundle):void");
    }
}
