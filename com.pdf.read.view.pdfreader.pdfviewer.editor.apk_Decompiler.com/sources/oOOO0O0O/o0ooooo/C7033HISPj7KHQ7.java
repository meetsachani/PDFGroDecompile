package oOOO0O0O.o0oooOo;

import com.ironsource.d9;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import oOOO0O0O.oO000oOO.C7240HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oooOo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7033HISPj7KHQ7 {
    private static int DIALOG_CONFIRM_CLEAR_FAV = 6;
    private static int DIALOG_CONFIRM_CLEAR_RECENT = 5;
    private static int DIALOG_CONFIRM_DELETE = 0;
    private static int DIALOG_CONFIRM_EXIT_MERGE = 3;
    private static int DIALOG_CONFIRM_EXIT_PHOTO_2_PDF = 4;
    private static int DIALOG_CONFIRM_EXIT_SPLIT = 2;
    private static int DIALOG_CONFIRM_REMOVE_FAV = 7;
    private static int DIALOG_CONFIRM_REMOVE_RECENT = 1;
    @NotNull
    private static String EMAIL_FEEDBACK = "goat.mobile.apps@gmail.com";
    @NotNull
    private static String FAMILY_APP = "https://play.google.com/store/apps/dev?id=6127028344835403599";
    @NotNull
    private static String FILE_TYPE = "file_type";
    @NotNull
    private static String MERGE_ORDER_TIP = "merge_order_tip";
    @NotNull
    private static String TOOL_TYPE = "tool_type";
    private static boolean isLanguageGotChanged = false;
    private static boolean wantToReloadNativeAd = true;

    public static void BsUTWEAMAI(boolean z) {
        isLanguageGotChanged = z;
    }

    public static boolean DxDJysLV5r() {
        return isLanguageGotChanged;
    }

    public static final ArrayList HISPj7KHQ7() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_tran, d9.h.T, false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_1, "#000000", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_2, "#ffffff", true));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_3, "#888888", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_4, "#fe0000", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_5, "#00f402", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_6, "#1f20fb", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_7, "#ff00aa", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_8, "#00effe", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_9, "#ff5c02", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_10, "#ffc44e", false));
        return arrayList;
    }

    public static String Wja3o2vx62() {
        return MERGE_ORDER_TIP;
    }

    public static String eyd3OXAZgV() {
        return TOOL_TYPE;
    }
}
