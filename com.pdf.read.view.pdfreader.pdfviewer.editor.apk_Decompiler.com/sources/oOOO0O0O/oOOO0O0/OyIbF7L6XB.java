package oOOO0O0O.Oooo0O0;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.OooOO0O;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.Oooo0.C0586OooO0Oo;
import oOOO0O0O.Oooo0.OooO0O0;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB extends C0613Wja3o2vx62 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ OyIbF7L6XB(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Intent createIntent(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.HISPj7KHQ7) {
            case 0:
                C0586OooO0Oo oooO0Oo = (C0586OooO0Oo) obj;
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(oooO0Oo, "input");
                int i = Build.VERSION.SDK_INT;
                if (i >= 33 || (i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                    Intent intent = new Intent("android.provider.action.PICK_IMAGES");
                    intent.setType(C6887OooO0oo.Oooo00O(oooO0Oo.eyd3OXAZgV()));
                    intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", oooO0Oo.Wja3o2vx62().HISPj7KHQ7());
                    if (!oooO0Oo.DxDJysLV5r()) {
                        return intent;
                    }
                    intent.putExtra("android.provider.extra.PICK_IMAGES_ACCENT_COLOR", oooO0Oo.HISPj7KHQ7());
                    return intent;
                } else if (context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112) != null) {
                    ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
                    if (resolveActivity != null) {
                        ActivityInfo activityInfo = resolveActivity.activityInfo;
                        Intent intent2 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                        intent2.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                        intent2.setType(C6887OooO0oo.Oooo00O(oooO0Oo.eyd3OXAZgV()));
                        intent2.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", oooO0Oo.Wja3o2vx62().HISPj7KHQ7());
                        if (oooO0Oo.DxDJysLV5r()) {
                            intent2.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_ACCENT_COLOR", oooO0Oo.HISPj7KHQ7());
                        }
                        return intent2;
                    }
                    throw new IllegalStateException("Required value was null.".toString());
                } else {
                    Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent3.setType(C6887OooO0oo.Oooo00O(oooO0Oo.eyd3OXAZgV()));
                    if (intent3.getType() != null) {
                        return intent3;
                    }
                    intent3.setType("*/*");
                    intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                    return intent3;
                }
            case 1:
                String[] strArr = (String[]) obj;
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(strArr, "input");
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                C8255OooO0o0.OooOO0o(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return putExtra;
            case 2:
                Intent intent4 = (Intent) obj;
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(intent4, "input");
                return intent4;
            case 3:
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) obj;
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(intentSenderRequest, "input");
                Intent putExtra2 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
                C8255OooO0o0.OooOO0o(putExtra2, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
                return putExtra2;
            default:
                IntentSenderRequest intentSenderRequest2 = (IntentSenderRequest) obj;
                Intent intent5 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent HISPj7KHQ72 = intentSenderRequest2.HISPj7KHQ7();
                if (!(HISPj7KHQ72 == null || (bundleExtra = HISPj7KHQ72.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) == null)) {
                    intent5.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    HISPj7KHQ72.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (HISPj7KHQ72.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        OooO0O0 oooO0O0 = new OooO0O0(intentSenderRequest2.R7N8DF4OVS());
                        oooO0O0.Wja3o2vx62((Intent) null);
                        oooO0O0.eyd3OXAZgV(intentSenderRequest2.BsUTWEAMAI(), intentSenderRequest2.eyd3OXAZgV());
                        intentSenderRequest2 = oooO0O0.HISPj7KHQ7();
                    }
                }
                intent5.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest2);
                if (OooOO0O.OoooOo0(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent5);
                }
                return intent5;
        }
    }

    public C0612HISPj7KHQ7 getSynchronousResult(Context context, Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0((C0586OooO0Oo) obj, "input");
                return null;
            case 1:
                String[] strArr = (String[]) obj;
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(strArr, "input");
                if (strArr.length == 0) {
                    return new C0612HISPj7KHQ7(HISPj7KHQ7.BsUTWEAMAI());
                }
                for (String checkSelfPermission : strArr) {
                    if (Wja3o2vx62.checkSelfPermission(context, checkSelfPermission) != 0) {
                        return null;
                    }
                }
                int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(strArr.length);
                if (Wja3o2vx62 < 16) {
                    Wja3o2vx62 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
                for (String pair : strArr) {
                    Pair pair2 = new Pair(pair, Boolean.TRUE);
                    linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                }
                return new C0612HISPj7KHQ7(linkedHashMap);
            default:
                return super.getSynchronousResult(context, obj);
        }
    }

    public final Object parseResult(int i, Intent intent) {
        List list;
        switch (this.HISPj7KHQ7) {
            case 0:
                if (i != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data = intent.getData();
                if (data == null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Uri data2 = intent.getData();
                    if (data2 != null) {
                        linkedHashSet.add(data2);
                    }
                    ClipData clipData = intent.getClipData();
                    if (clipData != null || !linkedHashSet.isEmpty()) {
                        if (clipData != null) {
                            int itemCount = clipData.getItemCount();
                            for (int i2 = 0; i2 < itemCount; i2++) {
                                Uri uri = clipData.getItemAt(i2).getUri();
                                if (uri != null) {
                                    linkedHashSet.add(uri);
                                }
                            }
                        }
                        list = new ArrayList(linkedHashSet);
                    } else {
                        list = EmptyList.INSTANCE;
                    }
                    data = (Uri) OooOO0.o0000(list);
                }
                return data;
            case 1:
                if (i != -1) {
                    return HISPj7KHQ7.BsUTWEAMAI();
                }
                if (intent == null) {
                    return HISPj7KHQ7.BsUTWEAMAI();
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return HISPj7KHQ7.BsUTWEAMAI();
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                int length = intArrayExtra.length;
                for (int i3 = 0; i3 < length; i3++) {
                    arrayList.add(Boolean.valueOf(intArrayExtra[i3] == 0));
                }
                ArrayList o00o0O = C8179OooO0oO.o00o0O(stringArrayExtra);
                Iterator it2 = o00o0O.iterator();
                Iterator it3 = arrayList.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(C8181OooOO0o.o0ooOO0(o00o0O, 10), C8181OooOO0o.o0ooOO0(arrayList, 10)));
                while (it2.hasNext() && it3.hasNext()) {
                    arrayList2.add(new Pair(it2.next(), it3.next()));
                }
                return HISPj7KHQ7.OooO0OO(arrayList2);
            case 2:
                return new ActivityResult(i, intent);
            case 3:
                return new ActivityResult(i, intent);
            default:
                return new ActivityResult(i, intent);
        }
    }
}
