package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oOooo0o.C3485HISPj7KHQ7;
import oOOO0O0O.oOooo0o.C3499OooOOO0;
import oOOO0O0O.oOooo0o.C3507OooOo0O;
import oOOO0O0O.oOooo0o.C3510OooOoO0;
import oOOO0O0O.oOooo0o.C3515R7N8DF4OVS;

@C3510OooOoO0("activity")
public class HISPj7KHQ7 extends OooO00o {
    private static final String EXTRA_NAV_CURRENT = "android-support-navigation:ActivityNavigator:current";
    private static final String EXTRA_NAV_SOURCE = "android-support-navigation:ActivityNavigator:source";
    private static final String EXTRA_POP_ENTER_ANIM = "android-support-navigation:ActivityNavigator:popEnterAnim";
    private static final String EXTRA_POP_EXIT_ANIM = "android-support-navigation:ActivityNavigator:popExitAnim";
    private static final String LOG_TAG = "ActivityNavigator";
    private final Context context;
    private final Activity hostActivity;

    public HISPj7KHQ7(Context context2) {
        Object obj;
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
        Iterator it2 = C8313OooO0Oo.DxDJysLV5r(ActivityNavigator$hostActivity$1.INSTANCE, context2).iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (((Context) obj) instanceof Activity) {
                break;
            }
        }
        this.hostActivity = (Activity) obj;
    }

    public final cWbN6pumKk DxDJysLV5r(cWbN6pumKk cwbn6pumkk, Bundle bundle, C3499OooOOO0 oooOOO0) {
        Intent intent;
        int intExtra;
        C3485HISPj7KHQ7 hISPj7KHQ7 = (C3485HISPj7KHQ7) cwbn6pumkk;
        if (hISPj7KHQ7.OooOOO0() != null) {
            Intent intent2 = new Intent(hISPj7KHQ7.OooOOO0());
            if (bundle != null) {
                intent2.putExtras(bundle);
                String OooOO0o = hISPj7KHQ7.OooOO0o();
                if (!(OooOO0o == null || OooOO0o.length() == 0)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(OooOO0o);
                    while (matcher.find()) {
                        String group = matcher.group(1);
                        if (bundle.containsKey(group)) {
                            matcher.appendReplacement(stringBuffer, "");
                            Map SJowARcXwM = hISPj7KHQ7.SJowARcXwM();
                            C8255OooO0o0.OooOO0(group);
                            C3515R7N8DF4OVS r7n8df4ovs = (C3515R7N8DF4OVS) SJowARcXwM.get(group);
                            C3507OooOo0O HISPj7KHQ7 = r7n8df4ovs != null ? r7n8df4ovs.HISPj7KHQ7() : null;
                            stringBuffer.append(HISPj7KHQ7 != null ? HISPj7KHQ7.cWbN6pumKk(HISPj7KHQ7.HISPj7KHQ7(bundle, group)) : Uri.encode(String.valueOf(bundle.get(group))));
                        } else {
                            throw new IllegalArgumentException(("Could not find " + group + " in " + bundle + " to fill data pattern " + OooOO0o).toString());
                        }
                    }
                    matcher.appendTail(stringBuffer);
                    intent2.setData(Uri.parse(stringBuffer.toString()));
                }
            }
            if (this.hostActivity == null) {
                intent2.addFlags(268435456);
            }
            if (oooOOO0 != null && oooOOO0.OooO00o()) {
                intent2.addFlags(536870912);
            }
            Activity activity = this.hostActivity;
            int i = 0;
            if (!(activity == null || (intent = activity.getIntent()) == null || (intExtra = intent.getIntExtra(EXTRA_NAV_CURRENT, 0)) == 0)) {
                intent2.putExtra(EXTRA_NAV_SOURCE, intExtra);
            }
            intent2.putExtra(EXTRA_NAV_CURRENT, hISPj7KHQ7.OooO0O0());
            Resources resources = this.context.getResources();
            if (oooOOO0 != null) {
                int eyd3OXAZgV = oooOOO0.eyd3OXAZgV();
                int DxDJysLV5r = oooOOO0.DxDJysLV5r();
                if ((eyd3OXAZgV <= 0 || !C8255OooO0o0.OooO0o(resources.getResourceTypeName(eyd3OXAZgV), "animator")) && (DxDJysLV5r <= 0 || !C8255OooO0o0.OooO0o(resources.getResourceTypeName(DxDJysLV5r), "animator"))) {
                    intent2.putExtra(EXTRA_POP_ENTER_ANIM, eyd3OXAZgV);
                    intent2.putExtra(EXTRA_POP_EXIT_ANIM, DxDJysLV5r);
                } else {
                    Log.w(LOG_TAG, "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(eyd3OXAZgV) + " and popExit resource " + resources.getResourceName(DxDJysLV5r) + " when launching " + hISPj7KHQ7);
                }
            }
            this.context.startActivity(intent2);
            if (!(oooOOO0 == null || this.hostActivity == null)) {
                int HISPj7KHQ72 = oooOOO0.HISPj7KHQ7();
                int Wja3o2vx62 = oooOOO0.Wja3o2vx62();
                if ((HISPj7KHQ72 > 0 && C8255OooO0o0.OooO0o(resources.getResourceTypeName(HISPj7KHQ72), "animator")) || (Wja3o2vx62 > 0 && C8255OooO0o0.OooO0o(resources.getResourceTypeName(Wja3o2vx62), "animator"))) {
                    Log.w(LOG_TAG, "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(HISPj7KHQ72) + " and exit resource " + resources.getResourceName(Wja3o2vx62) + "when launching " + hISPj7KHQ7);
                } else if (HISPj7KHQ72 >= 0 || Wja3o2vx62 >= 0) {
                    if (HISPj7KHQ72 < 0) {
                        HISPj7KHQ72 = 0;
                    }
                    if (Wja3o2vx62 >= 0) {
                        i = Wja3o2vx62;
                    }
                    this.hostActivity.overridePendingTransition(HISPj7KHQ72, i);
                }
            }
            return null;
        }
        throw new IllegalStateException(("Destination " + hISPj7KHQ7.OooO0O0() + " does not have an Intent set.").toString());
    }

    public final cWbN6pumKk HISPj7KHQ7() {
        return new cWbN6pumKk(this);
    }

    public final boolean OooO0O0() {
        Activity activity = this.hostActivity;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
