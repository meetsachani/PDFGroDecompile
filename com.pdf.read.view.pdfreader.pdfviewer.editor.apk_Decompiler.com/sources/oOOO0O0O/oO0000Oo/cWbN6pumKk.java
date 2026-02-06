package oOOO0O0O.oO0000oO;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.grow.common.utilities.ads.AdModuleController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0O0.OyIbF7L6XB;
import oOOO0O0O.o000OOO.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00OoO.C2446o00000Oo;
import oOOO0O0O.o00ooOO.OooOOO;
import oOOO0O0O.o0O0000O.BsUTWEAMAI;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0oooOoO.C7077Wja3o2vx62;
import oOOO0O0O.oO000O0O.OooO0O0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.Nullable;

public final class cWbN6pumKk {
    @Nullable
    private static volatile cWbN6pumKk instance;
    @Nullable
    private DxDJysLV5r internetPanelLauncher;
    @Nullable
    private PermissionManager$PermissionsType lastRequestedPermissionType;
    @Nullable
    private DxDJysLV5r managedExternalStorageLauncher;
    @Nullable
    private DxDJysLV5r permissionLauncher;
    @Nullable
    private BsUTWEAMAI permissionResultListener;

    public static void BsUTWEAMAI(cWbN6pumKk cwbn6pumkk, ComponentActivity componentActivity, Map map) {
        C8255OooO0o0.OooOOO0(map, "permissions");
        Iterable entrySet = map.entrySet();
        boolean z = true;
        if (!(entrySet instanceof Collection) || !((Collection) entrySet).isEmpty()) {
            Iterator it2 = entrySet.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!((Boolean) ((Map.Entry) it2.next()).getValue()).booleanValue()) {
                        z = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        PermissionManager$PermissionsType permissionManager$PermissionsType = cwbn6pumkk.lastRequestedPermissionType;
        if (permissionManager$PermissionsType != null) {
            cwbn6pumkk.R7N8DF4OVS(componentActivity, permissionManager$PermissionsType, z);
        }
    }

    public static void DxDJysLV5r(Activity activity, cWbN6pumKk cwbn6pumkk, C7077Wja3o2vx62 wja3o2vx62, DialogInterface dialogInterface) {
        if (HISPj7KHQ7.eyd3OXAZgV(activity)) {
            dialogInterface.dismiss();
            BsUTWEAMAI bsUTWEAMAI = cwbn6pumkk.permissionResultListener;
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.OooO0OO();
            }
            wja3o2vx62.invoke();
        }
    }

    public static void HISPj7KHQ7(cWbN6pumKk cwbn6pumkk, Fragment fragment, Map map) {
        C8255OooO0o0.OooOOO0(map, "permissions");
        Iterable entrySet = map.entrySet();
        boolean z = true;
        if (!(entrySet instanceof Collection) || !((Collection) entrySet).isEmpty()) {
            Iterator it2 = entrySet.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!((Boolean) ((Map.Entry) it2.next()).getValue()).booleanValue()) {
                        z = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        PermissionManager$PermissionsType permissionManager$PermissionsType = cwbn6pumkk.lastRequestedPermissionType;
        if (permissionManager$PermissionsType != null) {
            FragmentActivity requireActivity = fragment.requireActivity();
            C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
            cwbn6pumkk.R7N8DF4OVS(requireActivity, permissionManager$PermissionsType, z);
        }
    }

    public static boolean OooO(Activity activity, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (!eyd3OXAZgV.Wja3o2vx62(activity, (String) it2.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooO00o(Context context, PermissionManager$PermissionsType permissionManager$PermissionsType) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(permissionManager$PermissionsType, "permissionType");
        int i = R7N8DF4OVS.HISPj7KHQ7[permissionManager$PermissionsType.ordinal()];
        boolean z = false;
        if (i == 1) {
            return Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() || Wja3o2vx62.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES") == 0 : OyIbF7L6XB(context, OooOO0O.ooOO("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"));
        }
        if (i == 2) {
            return Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : OyIbF7L6XB(context, OooOO0O.ooOO("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"));
        }
        if (i == 3) {
            if (Build.VERSION.SDK_INT < 33 || Wja3o2vx62.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0) {
                z = true;
            }
            return z;
        } else if (i == 4) {
            return OyIbF7L6XB(context, OooOO0O.ooOO("android.permission.CALL_PHONE", "android.permission.READ_PHONE_STATE"));
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            throw new NotImplementedError((String) null, 1, (C8263OyIbF7L6XB) null);
        }
    }

    public static boolean OyIbF7L6XB(Context context, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (Wja3o2vx62.checkSelfPermission(context, (String) it2.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    public static Unit Wja3o2vx62(cWbN6pumKk cwbn6pumkk, PermissionManager$PermissionsType permissionManager$PermissionsType, Activity activity) {
        BsUTWEAMAI bsUTWEAMAI = cwbn6pumkk.permissionResultListener;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.OooO00o();
        }
        if (permissionManager$PermissionsType == PermissionManager$PermissionsType.PERMISSION_FOR_DOCUMENTS) {
            activity.finish();
            activity.finishAffinity();
        }
        return Unit.INSTANCE;
    }

    public static void eyd3OXAZgV(cWbN6pumKk cwbn6pumkk, Activity activity, DialogInterface dialogInterface) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", activity.getPackageName(), (String) null));
        intent.addFlags(268435456);
        BsUTWEAMAI bsUTWEAMAI = cwbn6pumkk.permissionResultListener;
        activity.startActivity(intent);
        if (HISPj7KHQ7.eyd3OXAZgV(activity)) {
            dialogInterface.dismiss();
        }
    }

    public final void OooO0O0(Activity activity, C3471R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.permissionResultListener = r7n8df4ovs;
        PermissionManager$PermissionsType permissionManager$PermissionsType = PermissionManager$PermissionsType.PERMISSION_FOR_CALLER;
        if (!OooO00o(activity, permissionManager$PermissionsType)) {
            AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            OooO0oo(activity, permissionManager$PermissionsType, false);
            return;
        }
        r7n8df4ovs.OooO0o(false);
    }

    public final void OooO0OO(Activity activity, BsUTWEAMAI bsUTWEAMAI, boolean z) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.permissionResultListener = bsUTWEAMAI;
        PermissionManager$PermissionsType permissionManager$PermissionsType = PermissionManager$PermissionsType.PERMISSION_FOR_DOCUMENTS;
        if (!OooO00o(activity, permissionManager$PermissionsType)) {
            OooO0oo(activity, permissionManager$PermissionsType, z);
        } else {
            bsUTWEAMAI.OooO0o(false);
        }
    }

    public final void OooO0Oo(FragmentActivity fragmentActivity, C2446o00000Oo o00000oo) {
        this.permissionResultListener = o00000oo;
        PermissionManager$PermissionsType permissionManager$PermissionsType = PermissionManager$PermissionsType.PERMISSION_FOR_IMAGES;
        if (!OooO00o(fragmentActivity, permissionManager$PermissionsType)) {
            OooO0oo(fragmentActivity, permissionManager$PermissionsType, false);
        } else {
            o00000oo.OooO0o(false);
        }
    }

    public final void OooO0o(Activity activity, C6668Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.permissionResultListener = wja3o2vx62;
        PermissionManager$PermissionsType permissionManager$PermissionsType = PermissionManager$PermissionsType.PERMISSION_FOR_NOTIFICATION;
        if (!OooO00o(activity, permissionManager$PermissionsType)) {
            AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            OooO0oo(activity, permissionManager$PermissionsType, false);
        }
    }

    public final void OooO0o0(Activity activity, C6668Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.permissionResultListener = wja3o2vx62;
        this.lastRequestedPermissionType = PermissionManager$PermissionsType.PERMISSION_FOR_INTERNET;
        try {
            Intent intent = Build.VERSION.SDK_INT >= 29 ? new Intent("android.settings.panel.action.INTERNET_CONNECTIVITY") : new Intent("android.settings.DATA_ROAMING_SETTINGS");
            DxDJysLV5r dxDJysLV5r = this.internetPanelLauncher;
            if (dxDJysLV5r != null) {
                dxDJysLV5r.Wja3o2vx62(intent);
            }
        } catch (Exception unused) {
            activity.startActivity(new Intent("android.settings.WIRELESS_SETTINGS"));
            R7N8DF4OVS(activity, PermissionManager$PermissionsType.PERMISSION_FOR_INTERNET, true);
        }
    }

    public final void OooO0oO(Activity activity) {
        SJowARcXwM sJowARcXwM = new SJowARcXwM(activity, 0);
        Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
        intent.setData(Uri.parse("package:" + activity.getPackageName()));
        intent.setFlags(1073741824);
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            DxDJysLV5r dxDJysLV5r = this.managedExternalStorageLauncher;
            if (dxDJysLV5r != null) {
                dxDJysLV5r.Wja3o2vx62(intent);
            }
            sJowARcXwM.HISPj7KHQ7(false);
            return;
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0Oo(activity, C3607eyd3OXAZgV.OooOo0o(R.string.cannot_open_manage_all_files_permission_settings_on_this_device, activity));
    }

    public final void OooO0oo(Activity activity, PermissionManager$PermissionsType permissionManager$PermissionsType, boolean z) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(permissionManager$PermissionsType, "permissionType");
        AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
        this.lastRequestedPermissionType = permissionManager$PermissionsType;
        int i = R7N8DF4OVS.HISPj7KHQ7[permissionManager$PermissionsType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        String[] strArr = {"android.permission.CALL_PHONE", "android.permission.READ_PHONE_STATE"};
                        DxDJysLV5r dxDJysLV5r = this.permissionLauncher;
                        if (dxDJysLV5r != null) {
                            dxDJysLV5r.Wja3o2vx62(strArr);
                        }
                    } else if (i != 5) {
                        throw new NoWhenBranchMatchedException();
                    } else {
                        throw new NotImplementedError((String) null, 1, (C8263OyIbF7L6XB) null);
                    }
                } else if (Build.VERSION.SDK_INT >= 33) {
                    String[] strArr2 = {"android.permission.POST_NOTIFICATIONS"};
                    DxDJysLV5r dxDJysLV5r2 = this.permissionLauncher;
                    if (dxDJysLV5r2 != null) {
                        dxDJysLV5r2.Wja3o2vx62(strArr2);
                    }
                }
            } else if (Build.VERSION.SDK_INT < 30) {
                String[] strArr3 = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
                DxDJysLV5r dxDJysLV5r3 = this.permissionLauncher;
                if (dxDJysLV5r3 != null) {
                    dxDJysLV5r3.Wja3o2vx62(strArr3);
                }
            } else if (z) {
                OooO0O0 oooO0O0 = new OooO0O0(activity, new oOOO0O0O.o0O00000.HISPj7KHQ7(5, this, activity));
                if (!activity.isDestroyed() && !activity.isFinishing()) {
                    oooO0O0.show();
                }
            } else {
                OooO0oO(activity);
            }
        } else if (Build.VERSION.SDK_INT >= 33) {
            String[] strArr4 = {"android.permission.READ_MEDIA_IMAGES"};
            DxDJysLV5r dxDJysLV5r4 = this.permissionLauncher;
            if (dxDJysLV5r4 != null) {
                dxDJysLV5r4.Wja3o2vx62(strArr4);
            }
        } else {
            String[] strArr5 = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
            DxDJysLV5r dxDJysLV5r5 = this.permissionLauncher;
            if (dxDJysLV5r5 != null) {
                dxDJysLV5r5.Wja3o2vx62(strArr5);
            }
        }
    }

    public final void R7N8DF4OVS(Activity activity, PermissionManager$PermissionsType permissionManager$PermissionsType, boolean z) {
        boolean z2 = true;
        if (permissionManager$PermissionsType == PermissionManager$PermissionsType.PERMISSION_FOR_INTERNET) {
            BsUTWEAMAI bsUTWEAMAI = this.permissionResultListener;
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.OooO0o(true);
            }
        } else if (z) {
            BsUTWEAMAI bsUTWEAMAI2 = this.permissionResultListener;
            if (bsUTWEAMAI2 != null) {
                bsUTWEAMAI2.OooO0o(true);
            }
        } else {
            int i = R7N8DF4OVS.HISPj7KHQ7[permissionManager$PermissionsType.ordinal()];
            String str = "Storage";
            if (i == 1) {
                z2 = Build.VERSION.SDK_INT >= 33 ? OooO(activity, OooOO0O.ooOO("android.permission.READ_MEDIA_IMAGES")) : OooO(activity, OooOO0O.ooOO("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"));
            } else if (i != 2) {
                if (i == 3) {
                    str = "Notification";
                    if (OyIbF7L6XB(activity, OooOO0O.ooOO("android.permission.CALL_PHONE", "android.permission.READ_PHONE_STATE"))) {
                        z2 = Build.VERSION.SDK_INT >= 33 ? OooO(activity, OooOO0O.ooOO("android.permission.POST_NOTIFICATIONS")) : false;
                    }
                } else if (i == 4) {
                    if (Build.VERSION.SDK_INT >= 33 && Wja3o2vx62.checkSelfPermission(activity, "android.permission.POST_NOTIFICATIONS") != 0) {
                        z2 = false;
                    }
                    ArrayList ooOO = OooOO0O.ooOO("android.permission.CALL_PHONE", "android.permission.READ_PHONE_STATE");
                    if (!z2) {
                        ooOO.add("android.permission.POST_NOTIFICATIONS");
                    }
                    str = (z2 || C8255OooO0o0.OooO0o(C8256OooO0oO.Wja3o2vx62(activity.getClass()).getSimpleName(), "OverlayPermissionActivity")) ? "Call" : "Call & Notification";
                    z2 = OooO(activity, ooOO);
                } else if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                } else {
                    throw new NotImplementedError((String) null, 1, (C8263OyIbF7L6XB) null);
                }
            } else if (Build.VERSION.SDK_INT < 30) {
                z2 = OooO(activity, OooOO0O.ooOO("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"));
            }
            if (z2) {
                BsUTWEAMAI bsUTWEAMAI3 = this.permissionResultListener;
                if (bsUTWEAMAI3 != null) {
                    bsUTWEAMAI3.OooO00o();
                    return;
                }
                return;
            }
            C7077Wja3o2vx62 wja3o2vx62 = new C7077Wja3o2vx62(this, permissionManager$PermissionsType, activity, 3);
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle(str.concat(" Permission Required"));
            builder.setMessage("This app needs " + str + " permission to function properly. Please enable it in app settings.");
            builder.setPositiveButton("Go to Settings", new OooOOO(1, this, activity));
            builder.setNegativeButton("Cancel", new DxDJysLV5r(activity, this, wja3o2vx62));
            builder.setCancelable(false);
            AlertDialog create = builder.create();
            create.setOnShowListener(new BsUTWEAMAI(1, create, activity));
            if (HISPj7KHQ7.eyd3OXAZgV(activity)) {
                create.show();
            }
        }
    }

    public final void SJowARcXwM(Fragment fragment) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        this.permissionLauncher = fragment.registerForActivityResult(new OyIbF7L6XB(1), new C7193eyd3OXAZgV(this, fragment, 0));
        this.managedExternalStorageLauncher = fragment.registerForActivityResult(new OyIbF7L6XB(2), new C7193eyd3OXAZgV(this, fragment, 1));
        this.internetPanelLauncher = fragment.registerForActivityResult(new OyIbF7L6XB(2), new C7193eyd3OXAZgV(this, fragment, 2));
    }

    public final void cWbN6pumKk(ComponentActivity componentActivity) {
        C8255OooO0o0.OooOOO0(componentActivity, "activity");
        this.permissionLauncher = componentActivity.registerForActivityResult(new OyIbF7L6XB(1), new C7192Wja3o2vx62(this, componentActivity, 0));
        this.managedExternalStorageLauncher = componentActivity.registerForActivityResult(new OyIbF7L6XB(2), new C7192Wja3o2vx62(this, componentActivity, 1));
        this.internetPanelLauncher = componentActivity.registerForActivityResult(new OyIbF7L6XB(2), new C7192Wja3o2vx62(this, componentActivity, 2));
    }
}
