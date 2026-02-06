package oOOO0O0O.o0oOoOOo;

import android.content.Context;
import android.os.Environment;
import com.artifex.mupdfdemo.MuPDFCore;
import com.ironsource.vc;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOoOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C6378HISPj7KHQ7 {
    private static int DIALOG_CONFIRM_CLEAR_FAV = 6;
    private static int DIALOG_CONFIRM_CLEAR_RECENT = 5;
    private static int DIALOG_CONFIRM_DELETE;
    private static int DIALOG_CONFIRM_EXIT_MERGE = 3;
    private static int DIALOG_CONFIRM_EXIT_PHOTO_2_PDF = 4;
    private static int DIALOG_CONFIRM_EXIT_SPLIT = 2;
    private static int DIALOG_CONFIRM_REMOVE_FAV = 7;
    private static int DIALOG_CONFIRM_REMOVE_RECENT = 1;
    @NotNull
    private static String FROM_SAVE_IMAGE = "from_save_image";
    public static final int HISPj7KHQ7 = 2290;
    private static int Home_type;
    private static boolean IsBackToEditScreen;
    @NotNull
    private static String LANGUAGE_KEY = "language_key";
    @NotNull
    private static String LANGUAGE_KEY_NUMBER = "language_key_number";
    @NotNull
    private static String LANGUAGE_NAME = "language_name";
    @NotNull
    private static String MERGE_ORDER_TIP = "merge_order_tip";
    @NotNull
    private static String MERGE_PDF_FILE_NAME = "merge_pdf_file_name";
    @NotNull
    private static String PDF_MODEL_SEND = "pdf_model_send";
    @NotNull
    private static String PDF_SET_PASSWORD = "pdf_set_password";
    @NotNull
    private static String PHOTO_2_PDF_FILE_NAME = "photo_2_pdf_file_name";
    @NotNull
    private static String PHOTO_ORDER_TIP = "photo_order_tip";
    @NotNull
    private static String RootDirectoryCompress;
    @NotNull
    private static String RootDirectoryImage;
    @NotNull
    private static String RootDirectoryImage2Pdf;
    @NotNull
    private static String RootDirectoryMerged;
    @NotNull
    private static String RootDirectorySplit;
    @NotNull
    private static final List<String> SCAN_MEDIA_JPEG_DOCUMENT = C8368OooOo0o.Oooo0o0("image/jpeg");
    @NotNull
    private static final List<String> SCAN_MEDIA_PDF_DOCUMENT = C8368OooOo0o.Oooo0o0("application/pdf");
    @NotNull
    private static String TAG_LOG = "Thang FATAL";
    private static int TOOL_BROWSE_PDF = 7;
    private static int TOOL_COMPRESS = 2;
    private static int TOOL_LOCK_PDF = 8;
    private static int TOOL_MERGE = 4;
    private static int TOOL_PDF_EDIT = 12;
    private static int TOOL_PDF_TO_PHOTO = 5;
    private static int TOOL_PHOTO_TO_PDF = 6;
    private static int TOOL_PRINT;
    private static int TOOL_SHARE_PDF_AS_PHOTO = 10;
    private static int TOOL_SPLIT = 1;
    @NotNull
    private static String TOOL_TYPE = "tool_type";
    private static int TOOL_UNLOCK_PDF = 11;
    private static int TOOL_YOUR_PDF = 9;
    @NotNull
    private static String UPDATE_ALL_FRAGMENT = "update_all_fragment";
    @NotNull
    private static String UPDATE_FAV_FRAGMENT = "update_fav_fragment";
    @NotNull
    private static String UPDATE_RECENT_FRAGMENT = "update_recent_fragment";
    public static final int Wja3o2vx62 = 2296;
    @NotNull
    private static OperationTypes operationTypes = OperationTypes.ALL;
    private static int wantToRefreshDataIntCode;

    static {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        RootDirectoryCompress = externalStorageDirectory + "/Documents/AllPdf/Compressed/";
        File externalStorageDirectory2 = Environment.getExternalStorageDirectory();
        RootDirectoryMerged = externalStorageDirectory2 + "/Documents/AllPdf/Merged/";
        File externalStorageDirectory3 = Environment.getExternalStorageDirectory();
        RootDirectorySplit = externalStorageDirectory3 + "/Documents/AllPdf/Split/";
        File externalStorageDirectory4 = Environment.getExternalStorageDirectory();
        RootDirectoryImage2Pdf = externalStorageDirectory4 + "/Documents/AllPdf/Image2Pdf/";
        File externalStorageDirectory5 = Environment.getExternalStorageDirectory();
        RootDirectoryImage = externalStorageDirectory5 + "/Documents/AllPdf/Images/";
    }

    public static String BsUTWEAMAI() {
        return PHOTO_ORDER_TIP;
    }

    public static String DxDJysLV5r() {
        return PDF_SET_PASSWORD;
    }

    public static int HISPj7KHQ7() {
        return Home_type;
    }

    public static int OooO() {
        return TOOL_PDF_TO_PHOTO;
    }

    public static List OooO00o() {
        return SCAN_MEDIA_JPEG_DOCUMENT;
    }

    public static List OooO0O0() {
        return SCAN_MEDIA_PDF_DOCUMENT;
    }

    public static String OooO0OO() {
        return TAG_LOG;
    }

    public static int OooO0Oo() {
        return TOOL_BROWSE_PDF;
    }

    public static int OooO0o() {
        return TOOL_LOCK_PDF;
    }

    public static int OooO0o0() {
        return TOOL_COMPRESS;
    }

    public static int OooO0oO() {
        return TOOL_MERGE;
    }

    public static int OooO0oo() {
        return TOOL_PDF_EDIT;
    }

    public static int OooOO0() {
        return TOOL_PHOTO_TO_PDF;
    }

    public static int OooOO0O() {
        return TOOL_PRINT;
    }

    public static int OooOO0o() {
        return TOOL_SHARE_PDF_AS_PHOTO;
    }

    public static String OooOOO() {
        return TOOL_TYPE;
    }

    public static int OooOOO0() {
        return TOOL_SPLIT;
    }

    public static int OooOOOO() {
        return TOOL_UNLOCK_PDF;
    }

    public static int OooOOOo() {
        return TOOL_YOUR_PDF;
    }

    public static boolean OooOOo(Context context, String str, String str2) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, vc.c.c);
        try {
            MuPDFCore muPDFCore = new MuPDFCore(context, str);
            boolean authenticatePassword = muPDFCore.authenticatePassword(str2);
            muPDFCore.stopAlerts();
            muPDFCore.onDestroy();
            return authenticatePassword;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static int OooOOo0() {
        return wantToRefreshDataIntCode;
    }

    public static boolean OooOOoo(Context context, String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, vc.c.c);
        try {
            MuPDFCore muPDFCore = new MuPDFCore(context, str);
            boolean needsPassword = muPDFCore.needsPassword();
            muPDFCore.stopAlerts();
            muPDFCore.onDestroy();
            return needsPassword;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static ArrayList OooOo(Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        return OooOO0O.ooOO(C3607eyd3OXAZgV.OooOo0o(R.string.print_pdf, context), C3607eyd3OXAZgV.OooOo0o(R.string.split_pdf, context), C3607eyd3OXAZgV.OooOo0o(R.string.compress_pdf, context), C3607eyd3OXAZgV.OooOo0o(R.string.merge_pdf, context), C3607eyd3OXAZgV.OooOo0o(R.string.pdf_to_photo, context), C3607eyd3OXAZgV.OooOo0o(R.string.pdf_to_image, context), "", C3607eyd3OXAZgV.OooOo0o(R.string.lock_pdf, context), C3607eyd3OXAZgV.OooOo0o(R.string.lock_pdf, context), "", C3607eyd3OXAZgV.OooOo0o(R.string.share, context), C3607eyd3OXAZgV.OooOo0o(R.string.unlock_pdf, context), C3607eyd3OXAZgV.OooOo0o(R.string.str_action_view_pdf, context));
    }

    public static void OooOo0() {
        IsBackToEditScreen = true;
    }

    public static void OooOo00(int i) {
        Home_type = i;
    }

    public static void OooOo0O(OperationTypes operationTypes2) {
        C8255OooO0o0.OooOOO0(operationTypes2, "<set-?>");
        operationTypes = operationTypes2;
    }

    public static void OooOo0o(int i) {
        wantToRefreshDataIntCode = i;
    }

    public static String OyIbF7L6XB() {
        return RootDirectorySplit;
    }

    public static String R7N8DF4OVS() {
        return RootDirectoryCompress;
    }

    public static String SJowARcXwM() {
        return RootDirectoryImage2Pdf;
    }

    public static OperationTypes Wja3o2vx62() {
        return operationTypes;
    }

    public static String cWbN6pumKk() {
        return RootDirectoryImage;
    }

    public static String eyd3OXAZgV() {
        return PDF_MODEL_SEND;
    }
}
