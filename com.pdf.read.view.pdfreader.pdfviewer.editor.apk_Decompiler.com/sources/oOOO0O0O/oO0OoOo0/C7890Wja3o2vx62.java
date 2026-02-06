package oOOO0O0O.oO0OOoo0;

import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import com.grow.common.utilities.ads.AdModuleController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.PermissionEventType;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0O0.OyIbF7L6XB;
import oOOO0O0O.o000OOO.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.oO0000oO.SJowARcXwM;
import oOOO0O0O.oO0Ooooo.C8062HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOoo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7890Wja3o2vx62 {
    @NotNull
    private final String[] ALL_REQUESTED_PERMISSIONS = {"android.permission.CALL_PHONE", "android.permission.READ_PHONE_STATE"};
    @NotNull
    private final AppCompatActivity activity;
    @NotNull
    private final DxDJysLV5r appSettingsResult;
    private int callPermissionCode = 486;
    @NotNull
    private final DxDJysLV5r displayOverAppResult;
    @NotNull
    private String eventName = "";
    @NotNull
    private final Function0<Unit> onPermissionDenied;
    @NotNull
    private final Function0<Unit> onPermissionGranted;
    private int permissionType;
    private int phonePermissionCode = 756;
    @NotNull
    private final DxDJysLV5r requestMultiplePermissions;
    @Nullable
    private Integer screenNameResId;

    public C7890Wja3o2vx62(AppCompatActivity appCompatActivity, Function0 function0, Function0 function02) {
        C8255OooO0o0.OooOOO0(appCompatActivity, "activity");
        this.activity = appCompatActivity;
        this.onPermissionGranted = function0;
        this.onPermissionDenied = function02;
        this.requestMultiplePermissions = appCompatActivity.registerForActivityResult(new OyIbF7L6XB(1), new C7889HISPj7KHQ7(this, 0));
        this.displayOverAppResult = appCompatActivity.registerForActivityResult(new OyIbF7L6XB(2), new C7889HISPj7KHQ7(this, 1));
        this.appSettingsResult = appCompatActivity.registerForActivityResult(new OyIbF7L6XB(2), new C7889HISPj7KHQ7(this, 2));
    }

    public static void HISPj7KHQ7(C7890Wja3o2vx62 wja3o2vx62, ActivityResult activityResult) {
        C8255OooO0o0.OooOOO0(activityResult, "<unused var>");
        int checkSelfPermission = Wja3o2vx62.checkSelfPermission(wja3o2vx62.activity, "android.permission.CALL_PHONE");
        int i = R.string.event_key_phone_call;
        if (checkSelfPermission == 0) {
            AppCompatActivity appCompatActivity = wja3o2vx62.activity;
            Integer num = wja3o2vx62.screenNameResId;
            if (num != null) {
                i = num.intValue();
            }
            HISPj7KHQ7.OooO0oO(appCompatActivity, i, PermissionEventType.PHONE_CALL, true);
            wja3o2vx62.SJowARcXwM(wja3o2vx62.phonePermissionCode);
            return;
        }
        AppCompatActivity appCompatActivity2 = wja3o2vx62.activity;
        Integer num2 = wja3o2vx62.screenNameResId;
        if (num2 != null) {
            i = num2.intValue();
        }
        HISPj7KHQ7.OooO0oO(appCompatActivity2, i, PermissionEventType.PHONE_CALL, false);
        wja3o2vx62.cWbN6pumKk();
        AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
    }

    public static void Wja3o2vx62(C7890Wja3o2vx62 wja3o2vx62, ActivityResult activityResult) {
        C8255OooO0o0.OooOOO0(activityResult, "<unused var>");
        boolean canDrawOverlays = Settings.canDrawOverlays(wja3o2vx62.activity);
        int i = R.string.event_key_display_overlay;
        if (!canDrawOverlays) {
            AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            AppCompatActivity appCompatActivity = wja3o2vx62.activity;
            Integer num = wja3o2vx62.screenNameResId;
            if (num != null) {
                i = num.intValue();
            }
            HISPj7KHQ7.OooO0oO(appCompatActivity, i, PermissionEventType.DISPLAY_OVERLAY, false);
            wja3o2vx62.onPermissionDenied.invoke();
        } else if (Settings.canDrawOverlays(wja3o2vx62.activity)) {
            AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            AppCompatActivity appCompatActivity2 = wja3o2vx62.activity;
            Integer num2 = wja3o2vx62.screenNameResId;
            if (num2 != null) {
                i = num2.intValue();
            }
            HISPj7KHQ7.OooO0oO(appCompatActivity2, i, PermissionEventType.DISPLAY_OVERLAY, true);
            wja3o2vx62.onPermissionGranted.invoke();
        }
    }

    public static void eyd3OXAZgV(C7890Wja3o2vx62 wja3o2vx62, Map map) {
        C8255OooO0o0.OooOOO0(map, "permissions");
        Iterator it2 = map.entrySet().iterator();
        while (true) {
            int i = 1;
            if (!it2.hasNext()) {
                break;
            }
            String str = (String) ((Map.Entry) it2.next()).getKey();
            if (!C8255OooO0o0.OooO0o(str, "android.permission.CALL_PHONE")) {
                i = C8255OooO0o0.OooO0o(str, "android.permission.READ_PHONE_STATE") ? 2 : 0;
            }
            wja3o2vx62.permissionType = i;
        }
        int i2 = wja3o2vx62.permissionType;
        if (i2 == 1) {
            boolean OooO0o = C8255OooO0o0.OooO0o(map.get("android.permission.CALL_PHONE"), Boolean.TRUE);
            int i3 = R.string.event_key_phone_call;
            if (OooO0o) {
                wja3o2vx62.SJowARcXwM(wja3o2vx62.phonePermissionCode);
                AppCompatActivity appCompatActivity = wja3o2vx62.activity;
                Integer num = wja3o2vx62.screenNameResId;
                if (num != null) {
                    i3 = num.intValue();
                }
                HISPj7KHQ7.OooO0oO(appCompatActivity, i3, PermissionEventType.PHONE_CALL, true);
            } else if (C8255OooO0o0.OooO0o(map.get("android.permission.CALL_PHONE"), Boolean.FALSE)) {
                AppCompatActivity appCompatActivity2 = wja3o2vx62.activity;
                Integer num2 = wja3o2vx62.screenNameResId;
                if (num2 != null) {
                    i3 = num2.intValue();
                }
                HISPj7KHQ7.OooO0oO(appCompatActivity2, i3, PermissionEventType.PHONE_CALL, false);
                boolean Wja3o2vx62 = eyd3OXAZgV.Wja3o2vx62(wja3o2vx62.activity, "android.permission.CALL_PHONE");
                Log.e("@@@", ":shouldShowRequestPermission " + Wja3o2vx62);
                AdModuleController.Companion companion = AdModuleController.Companion;
                companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
                if (!eyd3OXAZgV.Wja3o2vx62(wja3o2vx62.activity, "android.permission.CALL_PHONE")) {
                    companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
                    SJowARcXwM sJowARcXwM = new SJowARcXwM(wja3o2vx62.activity, 2);
                    String packageName = wja3o2vx62.activity.getPackageName();
                    try {
                        wja3o2vx62.appSettingsResult.Wja3o2vx62(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + packageName)));
                        C8062HISPj7KHQ7.HISPj7KHQ7().cancel();
                        C8062HISPj7KHQ7.Wja3o2vx62(new Timer());
                        C8062HISPj7KHQ7.HISPj7KHQ7().schedule(new oOOO0O0O.o0OOOOO0.eyd3OXAZgV(sJowARcXwM, 1), 1000);
                    } catch (Exception e) {
                        AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
                        System.out.println(e.getMessage());
                    }
                } else {
                    wja3o2vx62.cWbN6pumKk();
                }
            } else {
                wja3o2vx62.cWbN6pumKk();
            }
        } else if (i2 != 2) {
        } else {
            if (C8255OooO0o0.OooO0o(map.get("android.permission.READ_PHONE_STATE"), Boolean.TRUE)) {
                wja3o2vx62.cWbN6pumKk();
            } else if (C8255OooO0o0.OooO0o(map.get("android.permission.READ_PHONE_STATE"), Boolean.FALSE)) {
                AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            }
        }
    }

    public final int BsUTWEAMAI() {
        int i = 0;
        for (String checkSelfPermission : this.ALL_REQUESTED_PERMISSIONS) {
            i += Wja3o2vx62.checkSelfPermission(this.activity, checkSelfPermission);
        }
        return i;
    }

    public final boolean DxDJysLV5r() {
        return BsUTWEAMAI() == 0 && Settings.canDrawOverlays(this.activity);
    }

    public final void OyIbF7L6XB(int i) {
        this.screenNameResId = Integer.valueOf(i);
    }

    public final void R7N8DF4OVS() {
        SJowARcXwM(this.callPermissionCode);
    }

    public final void SJowARcXwM(int i) {
        AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
        String[] strArr = {"android.permission.CALL_PHONE"};
        String[] strArr2 = {"android.permission.READ_PHONE_STATE"};
        if (i == this.callPermissionCode) {
            this.requestMultiplePermissions.Wja3o2vx62(strArr);
        } else if (i == this.phonePermissionCode) {
            this.requestMultiplePermissions.Wja3o2vx62(strArr2);
        } else {
            this.requestMultiplePermissions.Wja3o2vx62(strArr);
        }
    }

    public final void cWbN6pumKk() {
        AdModuleController.Companion companion = AdModuleController.Companion;
        companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
        if (Settings.canDrawOverlays(this.activity)) {
            companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            this.onPermissionGranted.invoke();
            return;
        }
        SJowARcXwM sJowARcXwM = new SJowARcXwM(this.activity, 1);
        String packageName = this.activity.getPackageName();
        try {
            this.displayOverAppResult.Wja3o2vx62(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + packageName)));
            sJowARcXwM.HISPj7KHQ7(false);
        } catch (Exception e) {
            AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            System.out.println(e.getMessage());
        }
    }
}
