package com.artifex.sonui.editor;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.text.Html;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ActionMode;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.webkit.MimeTypeMap;
import android.widget.TextView;
import com.artifex.solib.ConfigOptions;
import com.artifex.solib.SODoc;
import com.artifex.solib.a;
import com.artifex.solib.k;
import com.artifex.sonui.editor.SODocSession;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.slf4j.Marker;

public class Utilities {
    private static String a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static AlertDialog f3932b = null;
    private static SODataLeakHandlers c = null;
    private static SOPersistentStorage d = null;
    private static SODocSession.SODocSessionLoadListenerCustom e = null;
    public static ActionMode.Callback editFieldDlpHandler = new ActionMode.Callback() {
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return true;
        }

        public void onDestroyActionMode(ActionMode actionMode) {
        }

        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            ConfigOptions a = ConfigOptions.a();
            if (!a.h()) {
                menu.removeItem(16908341);
            }
            if (!a.j()) {
                menu.removeItem(16908320);
                menu.removeItem(16908321);
            }
            if (a.i()) {
                return true;
            }
            menu.removeItem(16908322);
            return true;
        }
    };
    private static final Set<String> f;
    public static final String generalStore = "general";
    public static SigningFactoryListener mSigningFactory;

    public interface SigningFactoryListener {
        NUIPKCS7Signer getSigner(Activity activity);

        NUIPKCS7Verifier getVerifier(Activity activity);
    }

    public interface passwordDialogListener {
        void onCancel();

        void onOK(String str);
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("ar");
        hashSet.add("dv");
        hashSet.add("fa");
        hashSet.add("ha");
        hashSet.add("he");
        hashSet.add("iw");
        hashSet.add("ji");
        hashSet.add("ps");
        hashSet.add("ur");
        hashSet.add("yi");
        f = Collections.unmodifiableSet(hashSet);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int colorForDocExt(android.content.Context r1, java.lang.String r2) {
        /*
            int r0 = r2.hashCode()
            switch(r0) {
                case 97669: goto L_0x01a9;
                case 98299: goto L_0x019e;
                case 98822: goto L_0x0193;
                case 99640: goto L_0x0189;
                case 100542: goto L_0x017e;
                case 101110: goto L_0x0173;
                case 102340: goto L_0x0168;
                case 103745: goto L_0x015d;
                case 105441: goto L_0x0152;
                case 110834: goto L_0x0146;
                case 111145: goto L_0x013a;
                case 111219: goto L_0x012e;
                case 111220: goto L_0x0122;
                case 114276: goto L_0x0116;
                case 114833: goto L_0x010a;
                case 115312: goto L_0x00fe;
                case 117840: goto L_0x00f2;
                case 118783: goto L_0x00e7;
                case 118907: goto L_0x00db;
                case 3088949: goto L_0x00d0;
                case 3088960: goto L_0x00c5;
                case 3089476: goto L_0x00ba;
                case 3089487: goto L_0x00af;
                case 3120248: goto L_0x00a3;
                case 3268712: goto L_0x0097;
                case 3446968: goto L_0x008b;
                case 3446979: goto L_0x007f;
                case 3447898: goto L_0x0073;
                case 3447909: goto L_0x0067;
                case 3447929: goto L_0x005b;
                case 3447940: goto L_0x004f;
                case 3559925: goto L_0x0043;
                case 3682382: goto L_0x0038;
                case 3682393: goto L_0x002d;
                case 3682413: goto L_0x0021;
                case 3682424: goto L_0x0015;
                case 114035747: goto L_0x0009;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x01b4
        L_0x0009:
            java.lang.String r0 = "xhtml"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 35
            goto L_0x01b5
        L_0x0015:
            java.lang.String r0 = "xltx"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 9
            goto L_0x01b5
        L_0x0021:
            java.lang.String r0 = "xltm"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 8
            goto L_0x01b5
        L_0x002d:
            java.lang.String r0 = "xlsx"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 7
            goto L_0x01b5
        L_0x0038:
            java.lang.String r0 = "xlsm"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 6
            goto L_0x01b5
        L_0x0043:
            java.lang.String r0 = "tiff"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 28
            goto L_0x01b5
        L_0x004f:
            java.lang.String r0 = "pptx"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 12
            goto L_0x01b5
        L_0x005b:
            java.lang.String r0 = "pptm"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 13
            goto L_0x01b5
        L_0x0067:
            java.lang.String r0 = "ppsx"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 16
            goto L_0x01b5
        L_0x0073:
            java.lang.String r0 = "ppsm"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 17
            goto L_0x01b5
        L_0x007f:
            java.lang.String r0 = "potx"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 14
            goto L_0x01b5
        L_0x008b:
            java.lang.String r0 = "potm"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 15
            goto L_0x01b5
        L_0x0097:
            java.lang.String r0 = "jpeg"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 24
            goto L_0x01b5
        L_0x00a3:
            java.lang.String r0 = "epub"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 33
            goto L_0x01b5
        L_0x00af:
            java.lang.String r0 = "dotx"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 3
            goto L_0x01b5
        L_0x00ba:
            java.lang.String r0 = "dotm"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 4
            goto L_0x01b5
        L_0x00c5:
            java.lang.String r0 = "docx"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 1
            goto L_0x01b5
        L_0x00d0:
            java.lang.String r0 = "docm"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 2
            goto L_0x01b5
        L_0x00db:
            java.lang.String r0 = "xps"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 34
            goto L_0x01b5
        L_0x00e7:
            java.lang.String r0 = "xls"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 5
            goto L_0x01b5
        L_0x00f2:
            java.lang.String r0 = "wmf"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 29
            goto L_0x01b5
        L_0x00fe:
            java.lang.String r0 = "txt"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 19
            goto L_0x01b5
        L_0x010a:
            java.lang.String r0 = "tif"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 27
            goto L_0x01b5
        L_0x0116:
            java.lang.String r0 = "svg"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 31
            goto L_0x01b5
        L_0x0122:
            java.lang.String r0 = "ppt"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 10
            goto L_0x01b5
        L_0x012e:
            java.lang.String r0 = "pps"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 11
            goto L_0x01b5
        L_0x013a:
            java.lang.String r0 = "png"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 26
            goto L_0x01b5
        L_0x0146:
            java.lang.String r0 = "pdf"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 18
            goto L_0x01b5
        L_0x0152:
            java.lang.String r0 = "jpg"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 23
            goto L_0x01b5
        L_0x015d:
            java.lang.String r0 = "hwp"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 21
            goto L_0x01b5
        L_0x0168:
            java.lang.String r0 = "gif"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 25
            goto L_0x01b5
        L_0x0173:
            java.lang.String r0 = "fb2"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 36
            goto L_0x01b5
        L_0x017e:
            java.lang.String r0 = "emf"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 30
            goto L_0x01b5
        L_0x0189:
            java.lang.String r0 = "doc"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 0
            goto L_0x01b5
        L_0x0193:
            java.lang.String r0 = "csv"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 20
            goto L_0x01b5
        L_0x019e:
            java.lang.String r0 = "cbz"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 32
            goto L_0x01b5
        L_0x01a9:
            java.lang.String r0 = "bmp"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x01b4
            r2 = 22
            goto L_0x01b5
        L_0x01b4:
            r2 = -1
        L_0x01b5:
            switch(r2) {
                case 0: goto L_0x01dc;
                case 1: goto L_0x01dc;
                case 2: goto L_0x01dc;
                case 3: goto L_0x01dc;
                case 4: goto L_0x01dc;
                case 5: goto L_0x01d9;
                case 6: goto L_0x01d9;
                case 7: goto L_0x01d9;
                case 8: goto L_0x01d9;
                case 9: goto L_0x01d9;
                case 10: goto L_0x01d6;
                case 11: goto L_0x01d6;
                case 12: goto L_0x01d6;
                case 13: goto L_0x01d6;
                case 14: goto L_0x01d6;
                case 15: goto L_0x01d6;
                case 16: goto L_0x01d6;
                case 17: goto L_0x01d6;
                case 18: goto L_0x01d3;
                case 19: goto L_0x01d0;
                case 20: goto L_0x01d0;
                case 21: goto L_0x01cd;
                case 22: goto L_0x01ca;
                case 23: goto L_0x01ca;
                case 24: goto L_0x01ca;
                case 25: goto L_0x01ca;
                case 26: goto L_0x01ca;
                case 27: goto L_0x01ca;
                case 28: goto L_0x01ca;
                case 29: goto L_0x01ca;
                case 30: goto L_0x01ca;
                case 31: goto L_0x01c7;
                case 32: goto L_0x01c4;
                case 33: goto L_0x01c1;
                case 34: goto L_0x01be;
                case 35: goto L_0x01bb;
                case 36: goto L_0x01bb;
                default: goto L_0x01b8;
            }
        L_0x01b8:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_unknown_color
            goto L_0x01de
        L_0x01bb:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_fb2_color
            goto L_0x01de
        L_0x01be:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_xps_color
            goto L_0x01de
        L_0x01c1:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_epub_color
            goto L_0x01de
        L_0x01c4:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_cbz_color
            goto L_0x01de
        L_0x01c7:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_svg_color
            goto L_0x01de
        L_0x01ca:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_image_color
            goto L_0x01de
        L_0x01cd:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_hwp_color
            goto L_0x01de
        L_0x01d0:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_txt_color
            goto L_0x01de
        L_0x01d3:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_pdf_color
            goto L_0x01de
        L_0x01d6:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_ppt_color
            goto L_0x01de
        L_0x01d9:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_xls_color
            goto L_0x01de
        L_0x01dc:
            int r2 = com.artifex.sonui.editor.R.color.sodk_editor_header_doc_color
        L_0x01de:
            int r1 = r1.getColor(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.Utilities.colorForDocExt(android.content.Context, java.lang.String):int");
    }

    public static int colorForDocType(Context context, String str) {
        return colorForDocExt(context, a.g(str));
    }

    public static int convertDpToPixel(float f2) {
        return Math.round((((float) Resources.getSystem().getDisplayMetrics().densityDpi) / 160.0f) * f2);
    }

    public static ProgressDialog createAndShowWaitSpinner(Context context) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        try {
            progressDialog.show();
        } catch (WindowManager.BadTokenException unused) {
        }
        progressDialog.setCancelable(false);
        progressDialog.setIndeterminate(true);
        C3038OoooO.OooOO0o(progressDialog.getWindow(), 0);
        progressDialog.setContentView(R.layout.sodk_editor_wait_spinner);
        return progressDialog;
    }

    public static void dismissCurrentAlert() {
        AlertDialog alertDialog = f3932b;
        if (alertDialog != null) {
            try {
                alertDialog.dismiss();
            } catch (Exception unused) {
            }
            f3932b = null;
        }
    }

    public static ProgressDialog displayPleaseWaitWithCancel(Context context, final Runnable runnable) {
        ProgressDialogDelayed progressDialogDelayed = new ProgressDialogDelayed(context, 1000);
        progressDialogDelayed.setIndeterminate(true);
        progressDialogDelayed.setCancelable(false);
        progressDialogDelayed.setTitle(context.getString(R.string.sodk_editor_please_wait));
        progressDialogDelayed.setMessage((CharSequence) null);
        if (runnable != null) {
            progressDialogDelayed.setButton(-2, context.getString(R.string.sodk_editor_cancel), new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    runnable.run();
                }
            });
        }
        progressDialogDelayed.show();
        return progressDialogDelayed;
    }

    public static String formatDateForLocale(Context context, String str, String str2) {
        try {
            Date parse = new SimpleDateFormat(str2).parse(str);
            String string = Settings.System.getString(context.getContentResolver(), "date_format");
            String format = (TextUtils.isEmpty(string) ? DateFormat.getDateFormat(context) : new SimpleDateFormat(string)).format(parse);
            java.text.DateFormat timeFormat = DateFormat.getTimeFormat(context);
            return format + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + timeFormat.format(parse);
        } catch (Exception unused) {
            return str;
        }
    }

    public static String formatFloat(float f2) {
        if (f2 % 1.0f == 0.0f) {
            return String.format("%.0f", new Object[]{Float.valueOf(f2)});
        }
        String d2 = Double.toString(Math.abs((double) f2));
        int indexOf = d2.indexOf(46);
        int length = d2.length();
        StringBuilder sb = new StringBuilder("%.");
        sb.append((length - indexOf) - 1);
        sb.append("f");
        return String.format(sb.toString(), new Object[]{Float.valueOf(f2)});
    }

    public static Map<String, ?> getAllStringPreferences(Object obj) {
        SOPersistentStorage sOPersistentStorage = d;
        if (sOPersistentStorage != null) {
            return sOPersistentStorage.getAllStringPreferences(obj);
        }
        Log.d("Utilities", "No implementation of the SOPersistentStorage interface found");
        throw new RuntimeException();
    }

    public static String getApplicationName(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i = applicationInfo.labelRes;
        return i == 0 ? applicationInfo.nonLocalizedLabel.toString() : context.getString(i);
    }

    public static SODataLeakHandlers getDataLeakHandlers() {
        return c;
    }

    public static File getDownloadDirectory(Context context) {
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
    }

    public static String getFileStateForPrint() {
        return a;
    }

    public static String getMimeType(String str) {
        String g = a.g(str);
        String mimeTypeFromExtension = g != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(g) : null;
        return mimeTypeFromExtension == null ? a(str) : mimeTypeFromExtension;
    }

    public static String getOpenErrorDescription(Context context, int i) {
        return i != 5 ? String.format(context.getString(R.string.sodk_editor_doc_open_error), new Object[]{Integer.valueOf(i)}) : context.getString(R.string.sodk_editor_doc_uses_unsupported_enc);
    }

    public static SOPersistentStorage getPersistentStorage() {
        return d;
    }

    public static Object getPreferencesObject(Context context, String str) {
        SOPersistentStorage sOPersistentStorage = d;
        if (sOPersistentStorage != null) {
            return sOPersistentStorage.getStorageObject(context, str);
        }
        Log.d("Utilities", "No implementation of the SOPersistentStorage interface found");
        throw new RuntimeException();
    }

    public static Point getRealScreenSize(Activity activity) {
        return a(activity.getWindowManager());
    }

    public static File getRootDirectory(Context context) {
        return Environment.getExternalStorageDirectory();
    }

    public static String getSDCardPath(Context context) {
        String str;
        File file;
        File[] externalFilesDirs = context.getExternalFilesDirs((String) null);
        Log.d("sdcard", String.format("getSDCardPath: there are %d external locations", new Object[]{Integer.valueOf(externalFilesDirs.length)}));
        if (externalFilesDirs.length <= 1 || (file = externalFilesDirs[1]) == null) {
            str = "getSDCardPath: too few external locations";
        } else {
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                Log.d("sdcard", "getSDCardPath: possible sd card path is ".concat(absolutePath));
                int indexOf = absolutePath.toLowerCase().indexOf("/android/");
                if (indexOf > 0) {
                    String substring = absolutePath.substring(0, indexOf);
                    Log.d("sdcard", "getSDCardPath: SD card is at " + substring);
                    return substring;
                }
                str = "getSDCardPath: did not find /Android/ in ".concat(absolutePath);
            } else {
                str = "getSDCardPath: 2nd path is null";
            }
        }
        Log.d("sdcard", str);
        return null;
    }

    public static Point getScreenSize(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public static String getSelectionFontName(SODoc sODoc) {
        String selectionFontName = sODoc.getSelectionFontName();
        return selectionFontName != null ? (selectionFontName.startsWith("-") || selectionFontName.startsWith(Marker.ANY_NON_NULL_MARKER)) ? "" : selectionFontName : selectionFontName;
    }

    public static SODocSession.SODocSessionLoadListenerCustom getSessionLoadListener() {
        return e;
    }

    public static NUIPKCS7Signer getSigner(Activity activity) {
        SigningFactoryListener signingFactoryListener = mSigningFactory;
        if (signingFactoryListener != null) {
            return signingFactoryListener.getSigner(activity);
        }
        return null;
    }

    public static String getStringPreference(Object obj, String str, String str2) {
        SOPersistentStorage sOPersistentStorage = d;
        if (sOPersistentStorage != null) {
            return sOPersistentStorage.getStringPreference(obj, str, str2);
        }
        Log.d("Utilities", "No implementation of the SOPersistentStorage interface found");
        throw new RuntimeException();
    }

    public static NUIPKCS7Verifier getVerifier(Activity activity) {
        SigningFactoryListener signingFactoryListener = mSigningFactory;
        if (signingFactoryListener != null) {
            return signingFactoryListener.getVerifier(activity);
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r2 = (android.app.Activity) r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void hideKeyboard(android.content.Context r2) {
        /*
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            boolean r0 = r0.isInstance(r2)
            if (r0 == 0) goto L_0x0020
            android.app.Activity r2 = (android.app.Activity) r2
            android.view.View r0 = r2.getCurrentFocus()
            if (r0 == 0) goto L_0x0020
            java.lang.String r1 = "input_method"
            java.lang.Object r2 = r2.getSystemService(r1)
            android.view.inputmethod.InputMethodManager r2 = (android.view.inputmethod.InputMethodManager) r2
            android.os.IBinder r0 = r0.getWindowToken()
            r1 = 0
            r2.hideSoftInputFromWindow(r0, r1)
        L_0x0020:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.Utilities.hideKeyboard(android.content.Context):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int iconForDocExt(java.lang.String r1) {
        /*
            int r0 = r1.hashCode()
            switch(r0) {
                case 97669: goto L_0x01b5;
                case 98299: goto L_0x01aa;
                case 98822: goto L_0x019f;
                case 99640: goto L_0x0195;
                case 100542: goto L_0x018a;
                case 101110: goto L_0x017f;
                case 102340: goto L_0x0174;
                case 103745: goto L_0x0169;
                case 105441: goto L_0x015e;
                case 110834: goto L_0x0152;
                case 111145: goto L_0x0146;
                case 111219: goto L_0x013a;
                case 111220: goto L_0x012e;
                case 114276: goto L_0x0122;
                case 114833: goto L_0x0116;
                case 115312: goto L_0x010a;
                case 117840: goto L_0x00fe;
                case 118783: goto L_0x00f3;
                case 118907: goto L_0x00e7;
                case 3088949: goto L_0x00dc;
                case 3088960: goto L_0x00d1;
                case 3089476: goto L_0x00c6;
                case 3089487: goto L_0x00bb;
                case 3120248: goto L_0x00af;
                case 3268712: goto L_0x00a3;
                case 3446968: goto L_0x0097;
                case 3446979: goto L_0x008b;
                case 3447898: goto L_0x007f;
                case 3447909: goto L_0x0073;
                case 3447929: goto L_0x0067;
                case 3447935: goto L_0x005b;
                case 3447940: goto L_0x004f;
                case 3559925: goto L_0x0043;
                case 3682382: goto L_0x0038;
                case 3682393: goto L_0x002d;
                case 3682413: goto L_0x0021;
                case 3682424: goto L_0x0015;
                case 114035747: goto L_0x0009;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x01c0
        L_0x0009:
            java.lang.String r0 = "xhtml"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 37
            goto L_0x01c1
        L_0x0015:
            java.lang.String r0 = "xltx"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 8
            goto L_0x01c1
        L_0x0021:
            java.lang.String r0 = "xltm"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 9
            goto L_0x01c1
        L_0x002d:
            java.lang.String r0 = "xlsx"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 6
            goto L_0x01c1
        L_0x0038:
            java.lang.String r0 = "xlsm"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 7
            goto L_0x01c1
        L_0x0043:
            java.lang.String r0 = "tiff"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 29
            goto L_0x01c1
        L_0x004f:
            java.lang.String r0 = "pptx"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 12
            goto L_0x01c1
        L_0x005b:
            java.lang.String r0 = "ppts"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 11
            goto L_0x01c1
        L_0x0067:
            java.lang.String r0 = "pptm"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 13
            goto L_0x01c1
        L_0x0073:
            java.lang.String r0 = "ppsx"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 16
            goto L_0x01c1
        L_0x007f:
            java.lang.String r0 = "ppsm"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 18
            goto L_0x01c1
        L_0x008b:
            java.lang.String r0 = "potx"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 14
            goto L_0x01c1
        L_0x0097:
            java.lang.String r0 = "potm"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 15
            goto L_0x01c1
        L_0x00a3:
            java.lang.String r0 = "jpeg"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 25
            goto L_0x01c1
        L_0x00af:
            java.lang.String r0 = "epub"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 34
            goto L_0x01c1
        L_0x00bb:
            java.lang.String r0 = "dotx"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 3
            goto L_0x01c1
        L_0x00c6:
            java.lang.String r0 = "dotm"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 4
            goto L_0x01c1
        L_0x00d1:
            java.lang.String r0 = "docx"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 1
            goto L_0x01c1
        L_0x00dc:
            java.lang.String r0 = "docm"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 2
            goto L_0x01c1
        L_0x00e7:
            java.lang.String r0 = "xps"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 35
            goto L_0x01c1
        L_0x00f3:
            java.lang.String r0 = "xls"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 5
            goto L_0x01c1
        L_0x00fe:
            java.lang.String r0 = "wmf"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 30
            goto L_0x01c1
        L_0x010a:
            java.lang.String r0 = "txt"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 20
            goto L_0x01c1
        L_0x0116:
            java.lang.String r0 = "tif"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 28
            goto L_0x01c1
        L_0x0122:
            java.lang.String r0 = "svg"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 32
            goto L_0x01c1
        L_0x012e:
            java.lang.String r0 = "ppt"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 10
            goto L_0x01c1
        L_0x013a:
            java.lang.String r0 = "pps"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 17
            goto L_0x01c1
        L_0x0146:
            java.lang.String r0 = "png"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 27
            goto L_0x01c1
        L_0x0152:
            java.lang.String r0 = "pdf"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 19
            goto L_0x01c1
        L_0x015e:
            java.lang.String r0 = "jpg"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 24
            goto L_0x01c1
        L_0x0169:
            java.lang.String r0 = "hwp"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 22
            goto L_0x01c1
        L_0x0174:
            java.lang.String r0 = "gif"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 26
            goto L_0x01c1
        L_0x017f:
            java.lang.String r0 = "fb2"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 36
            goto L_0x01c1
        L_0x018a:
            java.lang.String r0 = "emf"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 31
            goto L_0x01c1
        L_0x0195:
            java.lang.String r0 = "doc"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 0
            goto L_0x01c1
        L_0x019f:
            java.lang.String r0 = "csv"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 21
            goto L_0x01c1
        L_0x01aa:
            java.lang.String r0 = "cbz"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 33
            goto L_0x01c1
        L_0x01b5:
            java.lang.String r0 = "bmp"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x01c0
            r1 = 23
            goto L_0x01c1
        L_0x01c0:
            r1 = -1
        L_0x01c1:
            switch(r1) {
                case 0: goto L_0x01f1;
                case 1: goto L_0x01ee;
                case 2: goto L_0x01ee;
                case 3: goto L_0x01ee;
                case 4: goto L_0x01ee;
                case 5: goto L_0x01eb;
                case 6: goto L_0x01e8;
                case 7: goto L_0x01e8;
                case 8: goto L_0x01e8;
                case 9: goto L_0x01e8;
                case 10: goto L_0x01e5;
                case 11: goto L_0x01e5;
                case 12: goto L_0x01e2;
                case 13: goto L_0x01e2;
                case 14: goto L_0x01e2;
                case 15: goto L_0x01e2;
                case 16: goto L_0x01e2;
                case 17: goto L_0x01e2;
                case 18: goto L_0x01e2;
                case 19: goto L_0x01df;
                case 20: goto L_0x01dc;
                case 21: goto L_0x01dc;
                case 22: goto L_0x01d9;
                case 23: goto L_0x01d6;
                case 24: goto L_0x01d6;
                case 25: goto L_0x01d6;
                case 26: goto L_0x01d6;
                case 27: goto L_0x01d6;
                case 28: goto L_0x01d6;
                case 29: goto L_0x01d6;
                case 30: goto L_0x01d6;
                case 31: goto L_0x01d6;
                case 32: goto L_0x01d3;
                case 33: goto L_0x01d0;
                case 34: goto L_0x01cd;
                case 35: goto L_0x01ca;
                case 36: goto L_0x01c7;
                case 37: goto L_0x01c7;
                default: goto L_0x01c4;
            }
        L_0x01c4:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_any
            return r1
        L_0x01c7:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_fb2
            return r1
        L_0x01ca:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_xps
            return r1
        L_0x01cd:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_epub
            return r1
        L_0x01d0:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_cbz
            return r1
        L_0x01d3:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_svg
            return r1
        L_0x01d6:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_image
            return r1
        L_0x01d9:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_hangul
            return r1
        L_0x01dc:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_txt
            return r1
        L_0x01df:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_pdf
            return r1
        L_0x01e2:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_pptx
            return r1
        L_0x01e5:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_ppt
            return r1
        L_0x01e8:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_xlsx
            return r1
        L_0x01eb:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_xls
            return r1
        L_0x01ee:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_docx
            return r1
        L_0x01f1:
            int r1 = com.artifex.sonui.editor.R.drawable.sodk_editor_icon_doc
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.Utilities.iconForDocExt(java.lang.String):int");
    }

    public static int iconForDocType(String str) {
        return iconForDocExt(a.g(str));
    }

    public static boolean isChromebook(Context context) {
        return context.getPackageManager().hasSystemFeature("org.chromium.arc.device_management");
    }

    public static boolean isDocTypeSupported(Context context, String str) {
        return !k.b((Activity) context, str);
    }

    public static boolean isEmulator() {
        String str = Build.HARDWARE;
        return "goldfish".equals(str) || "ranchu".equals(str) || Build.FINGERPRINT.contains("generic");
    }

    public static boolean isLandscapePhone(Context context) {
        if (!isPhoneDevice(context)) {
            return false;
        }
        Point realScreenSize = getRealScreenSize(context);
        return realScreenSize.x > realScreenSize.y;
    }

    public static boolean isPhoneDevice(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return configuration.smallestScreenWidthDp < context.getResources().getInteger(R.integer.sodk_editor_minimum_tablet_width);
    }

    public static boolean isRTL(Context context) {
        InputMethodSubtype currentInputMethodSubtype = ((InputMethodManager) context.getSystemService("input_method")).getCurrentInputMethodSubtype();
        if (currentInputMethodSubtype == null) {
            return false;
        }
        return f.contains(currentInputMethodSubtype.getLanguageTag());
    }

    public static boolean isValidFilename(String str) {
        return str != null && !str.isEmpty() && !str.startsWith(".") && !str.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) && !str.endsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    public static void passwordDialog(final Activity activity, final passwordDialogListener passworddialoglistener) {
        activity.runOnUiThread(new Runnable() {
            public void run() {
                Utilities.dismissCurrentAlert();
                AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.sodk_editor_alert_dialog_style);
                View inflate = LayoutInflater.from(activity).inflate(R.layout.sodk_editor_password_prompt, (ViewGroup) null);
                builder.setCancelable(false);
                final SOEditText sOEditText = (SOEditText) inflate.findViewById(R.id.editTextDialogUserInput);
                builder.setView(inflate);
                builder.setTitle("");
                builder.setPositiveButton(activity.getResources().getString(R.string.sodk_editor_ok), new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                        Utilities.hideKeyboard(activity, sOEditText);
                        dialogInterface.dismiss();
                        AlertDialog unused = Utilities.f3932b = null;
                        if (passworddialoglistener != null) {
                            passworddialoglistener.onOK(sOEditText.getText().toString());
                        }
                    }
                });
                builder.setNegativeButton(activity.getResources().getString(R.string.sodk_editor_cancel), new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                        Utilities.hideKeyboard(activity, sOEditText);
                        dialogInterface.dismiss();
                        AlertDialog unused = Utilities.f3932b = null;
                        passwordDialogListener passworddialoglistener = passworddialoglistener;
                        if (passworddialoglistener != null) {
                            passworddialoglistener.onCancel();
                        }
                    }
                });
                AlertDialog unused = Utilities.f3932b = builder.create();
                Utilities.f3932b.show();
            }
        });
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x005b A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x007e A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String preInsertImage(android.content.Context r13, java.lang.String r14) {
        /*
            com.artifex.solib.m r0 = new com.artifex.solib.m
            r0.<init>(r14)
            r1 = 0
            r2 = 0
            android.graphics.BitmapFactory$Options r3 = new android.graphics.BitmapFactory$Options     // Catch:{ Exception -> 0x001f }
            r3.<init>()     // Catch:{ Exception -> 0x001f }
            r4 = 1
            r3.inJustDecodeBounds = r4     // Catch:{ Exception -> 0x001f }
            android.graphics.BitmapFactory.decodeStream(r0, r2, r3)     // Catch:{ Exception -> 0x001f }
            int r4 = r3.outHeight     // Catch:{ Exception -> 0x001f }
            int r3 = r3.outWidth     // Catch:{ Exception -> 0x001d }
            r0.close()
            goto L_0x0028
        L_0x001a:
            r13 = move-exception
            goto L_0x00e9
        L_0x001d:
            r3 = move-exception
            goto L_0x0021
        L_0x001f:
            r3 = move-exception
            r4 = r1
        L_0x0021:
            r3.printStackTrace()     // Catch:{ all -> 0x001a }
            r0.close()
            r3 = r1
        L_0x0028:
            com.artifex.solib.m r0 = new com.artifex.solib.m
            r0.<init>(r14)
            oOOO0O0O.OooO0o0.BsUTWEAMAI r5 = new oOOO0O0O.OooO0o0.BsUTWEAMAI     // Catch:{ IOException -> 0x0053, all -> 0x004e }
            r5.<init>(r0)     // Catch:{ IOException -> 0x0053, all -> 0x004e }
            int r5 = r5.HISPj7KHQ7()     // Catch:{ IOException -> 0x0053, all -> 0x004e }
            r6 = 3
            if (r5 == r6) goto L_0x0048
            r6 = 6
            if (r5 == r6) goto L_0x0045
            r6 = 8
            if (r5 == r6) goto L_0x0042
            r5 = r1
            goto L_0x004a
        L_0x0042:
            r5 = 270(0x10e, float:3.78E-43)
            goto L_0x004a
        L_0x0045:
            r5 = 90
            goto L_0x004a
        L_0x0048:
            r5 = 180(0xb4, float:2.52E-43)
        L_0x004a:
            r0.close()
            goto L_0x0057
        L_0x004e:
            r13 = move-exception
            r0.close()
            throw r13
        L_0x0053:
            r0.close()
            r5 = r1
        L_0x0057:
            r0 = 1536(0x600, float:2.152E-42)
            if (r5 != 0) goto L_0x005f
            if (r3 > r0) goto L_0x005f
            if (r4 <= r0) goto L_0x00e4
        L_0x005f:
            com.artifex.solib.m r6 = new com.artifex.solib.m
            r6.<init>(r14)
            android.graphics.BitmapFactory$Options r7 = new android.graphics.BitmapFactory$Options     // Catch:{ Exception -> 0x0075 }
            r7.<init>()     // Catch:{ Exception -> 0x0075 }
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.RGB_565     // Catch:{ Exception -> 0x0075 }
            r7.inPreferredConfig = r8     // Catch:{ Exception -> 0x0075 }
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeStream(r6)     // Catch:{ Exception -> 0x0075 }
            goto L_0x0079
        L_0x0072:
            r13 = move-exception
            goto L_0x00e5
        L_0x0075:
            r7 = move-exception
            r7.printStackTrace()     // Catch:{ all -> 0x0072 }
        L_0x0079:
            r6.close()
            if (r2 == 0) goto L_0x00e4
            if (r3 > r0) goto L_0x0087
            if (r4 <= r0) goto L_0x0083
            goto L_0x0087
        L_0x0083:
            r6 = r2
            r9 = r3
            r10 = r4
            goto L_0x009a
        L_0x0087:
            float r14 = (float) r0
            float r0 = (float) r3
            float r3 = r14 / r0
            float r4 = (float) r4
            float r14 = r14 / r4
            float r14 = java.lang.Math.min(r3, r14)
            float r0 = r0 * r14
            int r3 = (int) r0
            float r14 = r14 * r4
            int r4 = (int) r14
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createScaledBitmap(r2, r3, r4, r1)
            goto L_0x0083
        L_0x009a:
            if (r5 == 0) goto L_0x00ac
            android.graphics.Matrix r11 = new android.graphics.Matrix
            r11.<init>()
            float r14 = (float) r5
            r11.preRotate(r14)
            r12 = 1
            r7 = 0
            r8 = 0
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r6, r7, r8, r9, r10, r11, r12)
        L_0x00ac:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r13 = com.artifex.solib.a.c((android.content.Context) r13)
            r14.append(r13)
            java.lang.String r13 = java.io.File.separator
            r14.append(r13)
            java.lang.String r13 = "scaled_or_rotated_"
            r14.append(r13)
            java.util.UUID r13 = java.util.UUID.randomUUID()
            r14.append(r13)
            java.lang.String r13 = ".png"
            r14.append(r13)
            java.lang.String r14 = r14.toString()
            com.artifex.solib.n r13 = new com.artifex.solib.n
            r13.<init>(r14)
            android.graphics.Bitmap$CompressFormat r0 = android.graphics.Bitmap.CompressFormat.PNG
            r1 = 100
            r6.compress(r0, r1, r13)
            r13.flush()
            r13.close()
        L_0x00e4:
            return r14
        L_0x00e5:
            r6.close()
            throw r13
        L_0x00e9:
            r0.close()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.Utilities.preInsertImage(android.content.Context, java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000c, code lost:
        r1 = r0.getName();
        r2 = r1.lastIndexOf(46);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String removeExtension(java.lang.String r4) {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            boolean r1 = r0.isDirectory()
            if (r1 == 0) goto L_0x000c
            return r4
        L_0x000c:
            java.lang.String r1 = r0.getName()
            r2 = 46
            int r2 = r1.lastIndexOf(r2)
            if (r2 > 0) goto L_0x0019
            return r4
        L_0x0019:
            java.io.File r4 = new java.io.File
            java.lang.String r0 = r0.getParent()
            r3 = 0
            java.lang.String r1 = r1.substring(r3, r2)
            r4.<init>(r0, r1)
            java.lang.String r4 = r4.getPath()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.Utilities.removeExtension(java.lang.String):java.lang.String");
    }

    public static void removePreference(Object obj, String str) {
        SOPersistentStorage sOPersistentStorage = d;
        if (sOPersistentStorage != null) {
            sOPersistentStorage.removePreference(obj, str);
        } else {
            Log.d("Utilities", "No implementation of the SOPersistentStorage interface found");
            throw new RuntimeException();
        }
    }

    public static int[] screenToWindow(int[] iArr, Context context) {
        int[] iArr2 = new int[2];
        ((Activity) context).getWindow().getDecorView().getLocationOnScreen(iArr2);
        return new int[]{iArr[0] - iArr2[0], iArr[1] - iArr2[1]};
    }

    public static void setDataLeakHandlers(SODataLeakHandlers sODataLeakHandlers) {
        c = sODataLeakHandlers;
    }

    public static void setFileStateForPrint(String str) {
        a = str;
    }

    public static void setFilenameText(SOTextView sOTextView, String str) {
        String str2;
        Context context = sOTextView.getContext();
        int lastIndexOf = str.lastIndexOf(".");
        String a2 = a(R.color.sodk_editor_filename_textcolor, context);
        String a3 = a(R.color.sodk_editor_extension_textcolor, context);
        if (lastIndexOf >= 0) {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("<font color='", a2, "'>");
            OooOOO0.append(str.substring(0, lastIndexOf));
            OooOOO0.append("</font><font color='");
            OooOOO0.append(a3);
            OooOOO0.append("'>");
            OooOOO0.append(str.substring(lastIndexOf));
            OooOOO0.append("</font>");
            str2 = OooOOO0.toString();
        } else {
            str2 = C2371HISPj7KHQ7.OooO00o("<font color='", a2, "'>", str, "</font>");
        }
        sOTextView.setText(Html.fromHtml(str2, 0), TextView.BufferType.SPANNABLE);
    }

    public static void setPersistentStorage(SOPersistentStorage sOPersistentStorage) {
        d = sOPersistentStorage;
    }

    public static void setSessionLoadListener(SODocSession.SODocSessionLoadListenerCustom sODocSessionLoadListenerCustom) {
        e = sODocSessionLoadListenerCustom;
    }

    public static void setSigningFactoryListener(SigningFactoryListener signingFactoryListener) {
        mSigningFactory = signingFactoryListener;
    }

    public static void setStringPreference(Object obj, String str, String str2) {
        SOPersistentStorage sOPersistentStorage = d;
        if (sOPersistentStorage != null) {
            sOPersistentStorage.setStringPreference(obj, str, str2);
        } else {
            Log.d("Utilities", "No implementation of the SOPersistentStorage interface found");
            throw new RuntimeException();
        }
    }

    public static void showKeyboard(Context context) {
        ((InputMethodManager) context.getSystemService("input_method")).toggleSoftInput(2, 1);
    }

    public static void showMessage(Activity activity, String str, String str2) {
        showMessage(activity, str, str2, activity.getResources().getString(R.string.sodk_editor_ok));
    }

    public static void showMessageAndFinish(final Activity activity, final String str, final String str2) {
        activity.runOnUiThread(new Runnable() {
            public void run() {
                Utilities.dismissCurrentAlert();
                AlertDialog unused = Utilities.f3932b = new AlertDialog.Builder(activity, R.style.sodk_editor_alert_dialog_style).setTitle(str).setMessage(str2).setCancelable(false).setPositiveButton(R.string.sodk_editor_ok, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        AlertDialog unused = Utilities.f3932b = null;
                        activity.finish();
                    }
                }).create();
                Utilities.f3932b.show();
            }
        });
    }

    public static void showMessageAndWait(final Activity activity, final String str, final String str2, final Runnable runnable) {
        activity.runOnUiThread(new Runnable() {
            public void run() {
                Utilities.dismissCurrentAlert();
                AlertDialog unused = Utilities.f3932b = new AlertDialog.Builder(activity, R.style.sodk_editor_alert_dialog_style).setTitle(str).setMessage(str2).setCancelable(false).setPositiveButton(R.string.sodk_editor_ok, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        AlertDialog unused = Utilities.f3932b = null;
                        runnable.run();
                    }
                }).create();
                Utilities.f3932b.show();
            }
        });
    }

    public static void yesNoMessage(Activity activity, String str, String str2, String str3, String str4, Runnable runnable, Runnable runnable2) {
        final Activity activity2 = activity;
        final String str5 = str;
        final String str6 = str2;
        final String str7 = str3;
        final Runnable runnable3 = runnable;
        final String str8 = str4;
        final Runnable runnable4 = runnable2;
        activity.runOnUiThread(new Runnable() {
            public void run() {
                Utilities.dismissCurrentAlert();
                AlertDialog.Builder builder = new AlertDialog.Builder(activity2, R.style.sodk_editor_alert_dialog_style);
                builder.setTitle(str5);
                builder.setMessage(str6);
                builder.setCancelable(false);
                builder.setPositiveButton(str7, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        AlertDialog unused = Utilities.f3932b = null;
                        Runnable runnable = runnable3;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                });
                builder.setNegativeButton(str8, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        AlertDialog unused = Utilities.f3932b = null;
                        Runnable runnable = runnable4;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                });
                AlertDialog unused = Utilities.f3932b = builder.create();
                Utilities.f3932b.show();
            }
        });
    }

    public static Point getRealScreenSize(Context context) {
        return a((WindowManager) context.getSystemService("window"));
    }

    public static void hideKeyboard(Context context, View view) {
        if (view != null) {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static void showMessage(final Activity activity, final String str, final String str2, final String str3) {
        activity.runOnUiThread(new Runnable() {
            public void run() {
                Utilities.dismissCurrentAlert();
                AlertDialog unused = Utilities.f3932b = new AlertDialog.Builder(activity, R.style.sodk_editor_alert_dialog_style).setTitle(str).setMessage(str2).setCancelable(false).setPositiveButton(str3, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        AlertDialog unused = Utilities.f3932b = null;
                    }
                }).create();
                Utilities.f3932b.show();
            }
        });
    }

    private static Point a(WindowManager windowManager) {
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    private static String a(int i, Context context) {
        String hexString = Integer.toHexString(context.getResources().getColor(i));
        int length = hexString.length();
        if (length > 6) {
            return C0810OooO0o.OooO0o("#", hexString.substring(length - 6));
        }
        return "rgba(0, 0, 0, 0);";
    }

    private static String a(String str) {
        String g = a.g(str);
        String str2 = g.compareToIgnoreCase("xps") == 0 ? "application/vnd.ms-xpsdocument" : null;
        if (g.compareToIgnoreCase("cbz") == 0) {
            str2 = "application/x-cbz";
        }
        return g.compareToIgnoreCase("svg") == 0 ? "image/svg+xml" : str2;
    }
}
