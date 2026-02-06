package com.mbridge.msdk.video.dynview.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class a {
    public static int a(CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
            return 1;
        }
        return campaignEx.getRewardTemplateMode().b();
    }

    public static int b(CampaignEx campaignEx) {
        if (!(campaignEx == null || campaignEx.getRewardTemplateMode() == null)) {
            int f = campaignEx.getRewardTemplateMode().f();
            if (!(f == 302 || f == 802 || f == 902)) {
                if (f == 904) {
                    if (!a(campaignEx.getRewardTemplateMode().e())) {
                        return -1;
                    }
                }
            }
            return -3;
        }
        return 100;
    }

    public static boolean a(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static String a(long j, Context context) {
        String p = k0.p(context);
        if (p.startsWith("zh")) {
            if (p.contains("TW") || p.contains("HK")) {
                return j + " 秒後自動播放";
            }
            return j + " 秒后自动播放";
        } else if (p.startsWith("ja")) {
            return j + " 秒後自動的に再生 ";
        } else if (p.startsWith(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)) {
            return C0810OooO0o.OooO0oO("Automatische Wiedergabe nach ", " Sekunden", j);
        } else {
            if (p.startsWith("ko")) {
                return j + " 초 후 자동 재생 ";
            } else if (p.startsWith("fr")) {
                return C0810OooO0o.OooO0oO("Lecture de vidéo dans ", " secondes", j);
            } else {
                if (p.startsWith("ar")) {
                    return C0810OooO0o.OooO0oO(" ثوان", "لعب تلقائيا بعد ", j);
                }
                if (p.startsWith("ru")) {
                    return C0810OooO0o.OooO0oO("Автовоспроизведение через ", " секунд", j);
                }
                return C0810OooO0o.OooO0oO("Auto play after ", " s", j);
            }
        }
    }

    public static String a(Context context, int i) {
        String str;
        if (i == 1) {
            str = "_por";
        } else {
            str = "_land";
        }
        String p = k0.p(context);
        if (p.startsWith("zh")) {
            if (p.contains("TW") || p.contains("HK")) {
                return "mbridge_reward_two_title_zh_trad";
            }
            return "mbridge_reward_two_title_zh";
        } else if (p.startsWith("ja")) {
            return "mbridge_reward_two_title_japan".concat(str);
        } else {
            if (p.startsWith(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)) {
                return "mbridge_reward_two_title_germany".concat(str);
            }
            if (p.startsWith("ko")) {
                return "mbridge_reward_two_title_korea".concat(str);
            }
            if (p.startsWith("fr")) {
                return "mbridge_reward_two_title_france".concat(str);
            }
            if (p.startsWith("ar")) {
                return "mbridge_reward_two_title_arabia".concat(str);
            }
            if (p.startsWith("ru")) {
                return "mbridge_reward_two_title_russian".concat(str);
            }
            return "mbridge_reward_two_title_en".concat(str);
        }
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return false;
            }
            String queryParameter = parse.getQueryParameter("alecfc");
            if (TextUtils.isEmpty(queryParameter) || !queryParameter.equals("1")) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse != null) {
                String queryParameter = parse.getQueryParameter(str2);
                if (!TextUtils.isEmpty(queryParameter)) {
                    return queryParameter;
                }
            }
            return "";
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return "";
        }
    }
}
