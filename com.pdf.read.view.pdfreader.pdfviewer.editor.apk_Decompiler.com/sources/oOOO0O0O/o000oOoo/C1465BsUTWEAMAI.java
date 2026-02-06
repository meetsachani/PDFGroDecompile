package oOOO0O0O.o000OoOo;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Trace;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6937OooO0Oo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import oOOO0O0O.OoooOo0.C0772OooO00o;
import oOOO0O0O.o000OOoO.OyIbF7L6XB;
import oOOO0O0O.o00Ooooo.C2642HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000OoOo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C1465BsUTWEAMAI {
    private static final Comparator<byte[]> sByteArrayComparator = new C6937OooO0Oo(4);
    private static final C0772OooO00o sProviderCache = new C0772OooO00o(2);

    public static C1468OooO00o HISPj7KHQ7(Context context, List list) {
        C2642HISPj7KHQ7.HISPj7KHQ7("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                C1476R7N8DF4OVS r7n8df4ovs = (C1476R7N8DF4OVS) list.get(i);
                ProviderInfo Wja3o2vx62 = Wja3o2vx62(context.getPackageManager(), r7n8df4ovs, context.getResources());
                if (Wja3o2vx62 == null) {
                    C1468OooO00o oooO00o = new C1468OooO00o();
                    Trace.endSection();
                    return oooO00o;
                }
                arrayList.add(eyd3OXAZgV(context, r7n8df4ovs, Wja3o2vx62.authority));
            }
            C1468OooO00o oooO00o2 = new C1468OooO00o(arrayList);
            Trace.endSection();
            return oooO00o2;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [java.lang.Object, oOOO0O0O.o000OoOo.DxDJysLV5r] */
    public static ProviderInfo Wja3o2vx62(PackageManager packageManager, C1476R7N8DF4OVS r7n8df4ovs, Resources resources) {
        C2642HISPj7KHQ7.HISPj7KHQ7("FontProvider.getProvider");
        try {
            List HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7() != null ? r7n8df4ovs.HISPj7KHQ7() : OyIbF7L6XB.Wja3o2vx62(resources, r7n8df4ovs.Wja3o2vx62());
            String DxDJysLV5r = r7n8df4ovs.DxDJysLV5r();
            String BsUTWEAMAI = r7n8df4ovs.BsUTWEAMAI();
            ? obj = new Object();
            obj.HISPj7KHQ7 = DxDJysLV5r;
            obj.Wja3o2vx62 = BsUTWEAMAI;
            obj.eyd3OXAZgV = HISPj7KHQ7;
            ProviderInfo providerInfo = (ProviderInfo) sProviderCache.get(obj);
            if (providerInfo != null) {
                return providerInfo;
            }
            String DxDJysLV5r2 = r7n8df4ovs.DxDJysLV5r();
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(DxDJysLV5r2, 0);
            if (resolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + DxDJysLV5r2);
            } else if (resolveContentProvider.packageName.equals(r7n8df4ovs.BsUTWEAMAI())) {
                Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature byteArray : signatureArr) {
                    arrayList.add(byteArray.toByteArray());
                }
                Collections.sort(arrayList, sByteArrayComparator);
                for (int i = 0; i < HISPj7KHQ7.size(); i++) {
                    ArrayList arrayList2 = new ArrayList((Collection) HISPj7KHQ7.get(i));
                    Collections.sort(arrayList2, sByteArrayComparator);
                    if (arrayList.size() == arrayList2.size()) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            if (Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                i2++;
                            }
                        }
                        sProviderCache.put(obj, resolveContentProvider);
                        Trace.endSection();
                        return resolveContentProvider;
                    }
                }
                Trace.endSection();
                return null;
            } else {
                throw new PackageManager.NameNotFoundException("Found content provider " + DxDJysLV5r2 + ", but package was not " + r7n8df4ovs.BsUTWEAMAI());
            }
        } finally {
            Trace.endSection();
        }
    }

    public static C1469OooO0O0[] eyd3OXAZgV(Context context, C1476R7N8DF4OVS r7n8df4ovs, String str) {
        C1480eyd3OXAZgV eyd3oxazgv;
        Cursor cursor;
        String str2 = str;
        C2642HISPj7KHQ7.HISPj7KHQ7("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str2).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str2).appendPath("file").build();
            eyd3oxazgv = new C1480eyd3OXAZgV(context, build);
            cursor = null;
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            C2642HISPj7KHQ7.HISPj7KHQ7("ContentQueryWrapper.query");
            cursor = eyd3oxazgv.Wja3o2vx62(build, strArr, new String[]{r7n8df4ovs.R7N8DF4OVS()});
            Trace.endSection();
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex("_id");
                int columnIndex3 = cursor.getColumnIndex("file_id");
                int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursor.getColumnIndex("font_weight");
                int columnIndex6 = cursor.getColumnIndex("font_italic");
                while (cursor.moveToNext()) {
                    int i = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                    arrayList2.add(new C1469OooO0O0(columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3)), columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i));
                }
                arrayList = arrayList2;
            }
            if (cursor != null) {
                cursor.close();
            }
            eyd3oxazgv.HISPj7KHQ7();
            C1469OooO0O0[] oooO0O0Arr = (C1469OooO0O0[]) arrayList.toArray(new C1469OooO0O0[0]);
            Trace.endSection();
            return oooO0O0Arr;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
