package oOOO0O0O.OooOOoo;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.supportv1.v4.util.SimpleArrayMap;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import oOOO0O0O.OooOO0o.BsUTWEAMAI;
import oOOO0O0O.OooOOO0.Wja3o2vx62;
import oOOO0O0O.OooOo0.C0449SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class SJowARcXwM {
    private static final int BACKGROUND_THREAD_KEEP_ALIVE_DURATION_MS = 10000;
    public static final Object HISPj7KHQ7 = new Object();
    private static final String TAG = "FontsContractCompat";
    public static final SimpleArrayMap Wja3o2vx62 = new SimpleArrayMap();
    public static final C0449SJowARcXwM eyd3OXAZgV = new C0449SJowARcXwM(16);
    private static final C0432OooO0Oo sBackgroundThread = new C0432OooO0Oo();
    private static final Comparator<byte[]> sByteArrayComparator = new OyIbF7L6XB(3);

    /* JADX WARNING: type inference failed for: r6v2, types: [oOOO0O0O.OooOOoo.R7N8DF4OVS[], android.database.Cursor] */
    public static BsUTWEAMAI HISPj7KHQ7(Context context, C0431HISPj7KHQ7 hISPj7KHQ7) {
        ? r6;
        BsUTWEAMAI bsUTWEAMAI;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(DxDJysLV5r, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + DxDJysLV5r);
        } else if (resolveContentProvider.packageName.equals(hISPj7KHQ7.BsUTWEAMAI())) {
            Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
            ArrayList arrayList = new ArrayList();
            for (Signature byteArray : signatureArr) {
                arrayList.add(byteArray.toByteArray());
            }
            Collections.sort(arrayList, sByteArrayComparator);
            List HISPj7KHQ72 = hISPj7KHQ7.HISPj7KHQ7() != null ? hISPj7KHQ7.HISPj7KHQ7() : BsUTWEAMAI.Wja3o2vx62(resources, hISPj7KHQ7.Wja3o2vx62());
            int i = 0;
            loop1:
            while (true) {
                r6 = 0;
                if (i >= HISPj7KHQ72.size()) {
                    resolveContentProvider = r6;
                    break;
                }
                ArrayList arrayList2 = new ArrayList((Collection) HISPj7KHQ72.get(i));
                Collections.sort(arrayList2, sByteArrayComparator);
                if (arrayList.size() == arrayList2.size()) {
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        if (Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                            i2++;
                        }
                    }
                    break loop1;
                }
                i++;
            }
            if (resolveContentProvider == null) {
                return bsUTWEAMAI;
            }
            String str = resolveContentProvider.authority;
            ArrayList arrayList3 = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            try {
                Cursor query = context.getContentResolver().query(build, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{hISPj7KHQ7.R7N8DF4OVS()}, (String) null, (CancellationSignal) null);
                if (query != null && query.getCount() > 0) {
                    int columnIndex = query.getColumnIndex("result_code");
                    ArrayList arrayList4 = new ArrayList();
                    int columnIndex2 = query.getColumnIndex("_id");
                    int columnIndex3 = query.getColumnIndex("file_id");
                    int columnIndex4 = query.getColumnIndex("font_ttc_index");
                    int columnIndex5 = query.getColumnIndex("font_weight");
                    int columnIndex6 = query.getColumnIndex("font_italic");
                    while (query.moveToNext()) {
                        arrayList4.add(new R7N8DF4OVS(columnIndex3 == -1 ? ContentUris.withAppendedId(build, query.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, query.getLong(columnIndex3)), columnIndex4 != -1 ? query.getInt(columnIndex4) : 0, columnIndex5 != -1 ? query.getInt(columnIndex5) : 400, columnIndex6 != -1 && query.getInt(columnIndex6) == 1, columnIndex != -1 ? query.getInt(columnIndex) : 0));
                    }
                    arrayList3 = arrayList4;
                }
                if (query != null) {
                    query.close();
                }
                bsUTWEAMAI = new BsUTWEAMAI(0, (R7N8DF4OVS[]) arrayList3.toArray(new R7N8DF4OVS[0]));
                return bsUTWEAMAI;
            } catch (Throwable th) {
                if (r6 != 0) {
                    r6.close();
                }
                throw th;
            }
        } else {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Found content provider ", DxDJysLV5r, ", but package was not ");
            OooOOO0.append(hISPj7KHQ7.BsUTWEAMAI());
            throw new PackageManager.NameNotFoundException(OooOOO0.toString());
        }
    }

    public static cWbN6pumKk Wja3o2vx62(Context context, C0431HISPj7KHQ7 hISPj7KHQ7, int i) {
        try {
            BsUTWEAMAI HISPj7KHQ72 = HISPj7KHQ7(context, hISPj7KHQ7);
            int i2 = -3;
            if (HISPj7KHQ72.Wja3o2vx62() == 0) {
                Typeface HISPj7KHQ73 = Wja3o2vx62.HISPj7KHQ7(context, HISPj7KHQ72.HISPj7KHQ7(), i);
                if (HISPj7KHQ73 != null) {
                    i2 = 0;
                }
                return new cWbN6pumKk(HISPj7KHQ73, i2);
            }
            if (HISPj7KHQ72.Wja3o2vx62() == 1) {
                i2 = -2;
            }
            return new cWbN6pumKk((Typeface) null, i2);
        } catch (PackageManager.NameNotFoundException unused) {
            return new cWbN6pumKk((Typeface) null, -1);
        }
    }

    public static Typeface eyd3OXAZgV(Context context, C0431HISPj7KHQ7 hISPj7KHQ7, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx62, boolean z, int i, int i2) {
        String str = hISPj7KHQ7.eyd3OXAZgV() + "-" + i2;
        Typeface typeface = (Typeface) eyd3OXAZgV.HISPj7KHQ7(str);
        if (typeface != null) {
            wja3o2vx62.OooOO0(typeface);
            return typeface;
        } else if (!z || i != -1) {
            C0433Wja3o2vx62 wja3o2vx622 = new C0433Wja3o2vx62(context, hISPj7KHQ7, i2, str);
            if (z) {
                try {
                    return ((cWbN6pumKk) sBackgroundThread.BsUTWEAMAI(wja3o2vx622, i)).Wja3o2vx62;
                } catch (InterruptedException unused) {
                    return null;
                }
            } else {
                C0434eyd3OXAZgV eyd3oxazgv = new C0434eyd3OXAZgV(wja3o2vx62);
                synchronized (HISPj7KHQ7) {
                    try {
                        SimpleArrayMap simpleArrayMap = Wja3o2vx62;
                        if (simpleArrayMap.containsKey(str)) {
                            ((ArrayList) simpleArrayMap.get(str)).add(eyd3oxazgv);
                            return null;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(eyd3oxazgv);
                        simpleArrayMap.put(str, arrayList);
                        sBackgroundThread.DxDJysLV5r(wja3o2vx622, new C0430DxDJysLV5r(str));
                        return null;
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            cWbN6pumKk Wja3o2vx622 = Wja3o2vx62(context, hISPj7KHQ7, i2);
            int i3 = Wja3o2vx622.HISPj7KHQ7;
            if (i3 == 0) {
                wja3o2vx62.OooO(Wja3o2vx622.Wja3o2vx62);
            } else {
                wja3o2vx62.OooO0oo(i3);
            }
            return Wja3o2vx622.Wja3o2vx62;
        }
    }
}
