package com.bytedance.sdk.openadsdk.core;

import androidx.media3.common.PlaybackException;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bytedance.sdk.component.utils.iEF;
import com.mbridge.msdk.playercommon.exoplayer2.C;

public class Da {
    public static String Is(int i) {
        if (i == -16) {
            return iEF.Is(uQ.Is(), "tt_error_ad_able_false_msg");
        }
        if (i == -15) {
            return iEF.Is(uQ.Is(), "tt_lack_android_manifest_configuration");
        }
        if (i == 117) {
            return "dynamic1 render time_out";
        }
        if (i == 118) {
            return "dynamic1 render error";
        }
        if (i == 127) {
            return "dynamic2 render time_out";
        }
        if (i == 128) {
            return "dynamic2 render error";
        }
        if (i == 137) {
            return "ugen render time_out";
        }
        if (i == 138) {
            return "ugen render error";
        }
        if (i == 201) {
            return iEF.Is(uQ.Is(), "tt_load_creative_icon_response_error");
        }
        if (i == 202) {
            return iEF.Is(uQ.Is(), "tt_load_creative_icon_error");
        }
        switch (i) {
            case PlaybackException.ERROR_CODE_DISCONNECTED:
                return iEF.Is(uQ.Is(), "tt_init_setting_config_not_complete");
            case 113:
                return "dynamic1 parse error";
            case INVALID_RI_ENDPOINT_VALUE:
                return "dynamic2 parse error";
            case OMSDK_JS_WRITE_FAILED_VALUE:
                return "ugen parse error";
            case AD_SERVER_ERROR_VALUE:
                return iEF.Is(uQ.Is(), "tt_no_ad");
            case 40000:
                return iEF.Is(uQ.Is(), "tt_content_type");
            case 40001:
                return iEF.Is(uQ.Is(), "tt_request_pb_error");
            case 40002:
                return iEF.Is(uQ.Is(), "tt_app_empty");
            case 40003:
                return iEF.Is(uQ.Is(), "tt_wap_empty");
            case 40004:
                return iEF.Is(uQ.Is(), "tt_adslot_empty");
            case 40005:
                return iEF.Is(uQ.Is(), "tt_adslot_size_empty");
            case 40006:
                return iEF.Is(uQ.Is(), "tt_adslot_id_error");
            case 40007:
                return iEF.Is(uQ.Is(), "tt_error_code_adcount_error");
            case 40008:
                return iEF.Is(uQ.Is(), "tt_error_image_size");
            case 40009:
                return iEF.Is(uQ.Is(), "tt_error_media_id");
            case 40010:
                return iEF.Is(uQ.Is(), "tt_error_media_type");
            case 40011:
                return iEF.Is(uQ.Is(), "tt_error_ad_type");
            case 40012:
            case 40017:
                return iEF.Is(uQ.Is(), "tt_error_access_method_pass");
            case 40013:
                return iEF.Is(uQ.Is(), "tt_error_splash_ad_type");
            case 40014:
                return iEF.Is(uQ.Is(), "tt_error_redirect");
            case 40015:
                return iEF.Is(uQ.Is(), "tt_error_request_invalid");
            case 40016:
                return iEF.Is(uQ.Is(), "tt_error_slot_id_app_id_differ");
            case 40018:
                return iEF.Is(uQ.Is(), "tt_error_package_name");
            case 40019:
                return iEF.Is(uQ.Is(), "tt_error_adtype_differ");
            case 40020:
                return iEF.Is(uQ.Is(), "tt_error_new_register_limit");
            case 40021:
                return iEF.Is(uQ.Is(), "tt_error_apk_sign_check_error");
            case 40022:
                return iEF.Is(uQ.Is(), "tt_error_origin_ad_error");
            case 40023:
                return iEF.Is(uQ.Is(), "tt_error_union_os_error");
            case 40024:
                return iEF.Is(uQ.Is(), "tt_error_union_sdk_too_old");
            case 40026:
                return iEF.Is(uQ.Is(), "tt_error_device_ip");
            case 40028:
                return iEF.Is(uQ.Is(), "tt_error_update_version");
            case 40034:
                return iEF.Is(uQ.Is(), "tt_error_bidding_type");
            case 40042:
                return iEF.Is(uQ.Is(), "tt_error_interstitial_version");
            case 40060:
                return "Appid is not registered on pangle media platform";
            case 50001:
                return iEF.Is(uQ.Is(), "tt_sys_error");
            case 60001:
                return iEF.Is(uQ.Is(), "tt_ror_code_show_event_error");
            case 60002:
                return iEF.Is(uQ.Is(), "tt_error_code_click_event_error");
            case 60007:
                return iEF.Is(uQ.Is(), "tt_error_verify_reward");
            default:
                switch (i) {
                    case -12:
                        return iEF.Is(uQ.Is(), "tt_splash_not_have_cache_error");
                    case -11:
                        return iEF.Is(uQ.Is(), "tt_splash_cache_expired_error");
                    case -10:
                        return iEF.Is(uQ.Is(), "tt_splash_cache_parse_error");
                    case -9:
                        return iEF.Is(uQ.Is(), "tt_request_body_error");
                    case AppLovinErrorCodes.INVALID_AD_TOKEN:
                        return iEF.Is(uQ.Is(), "tt_frequent_call_erroe");
                    case AppLovinErrorCodes.INVALID_ZONE:
                        return iEF.Is(uQ.Is(), "tt_splash_ad_load_image_error");
                    case -6:
                        return iEF.Is(uQ.Is(), "tt_insert_ad_load_image_error");
                    case C.RESULT_FORMAT_READ /*-5*/:
                        return iEF.Is(uQ.Is(), "tt_banner_ad_load_image_error");
                    case -4:
                        return iEF.Is(uQ.Is(), "tt_ad_data_error");
                    case -3:
                        return iEF.Is(uQ.Is(), "tt_no_ad_parse");
                    case -2:
                        return iEF.Is(uQ.Is(), "tt_net_error");
                    case -1:
                        return iEF.Is(uQ.Is(), "tt_parse_fail");
                    default:
                        switch (i) {
                            case 101:
                                return iEF.Is(uQ.Is(), "tt_render_render_parse_error");
                            case 102:
                                return iEF.Is(uQ.Is(), "tt_render_main_template_invalid");
                            case 103:
                                return iEF.Is(uQ.Is(), "tt_render_diff_template_invalid");
                            case 104:
                                return iEF.Is(uQ.Is(), "tt_render_fail_meta_invalid");
                            case 105:
                                return iEF.Is(uQ.Is(), "tt_render_fail_template_parse_error");
                            case 106:
                                return iEF.Is(uQ.Is(), "tt_render_fail_unknown");
                            case 107:
                                return iEF.Is(uQ.Is(), "tt_render_fail_timeout");
                            case 108:
                                return iEF.Is(uQ.Is(), "tt_reder_ad_load_timeout");
                            case 109:
                                return iEF.Is(uQ.Is(), "tt_template_load_fail");
                            default:
                                switch (i) {
                                    case AD_LOAD_TOO_FREQUENTLY_VALUE:
                                        return "load time out";
                                    case 10003:
                                        return "resource error";
                                    case 10004:
                                        return "Not allowed PAConsent value, please set 0 or 1";
                                    default:
                                        switch (i) {
                                            case 40052:
                                                return iEF.Is(uQ.Is(), "tt_error_empty_content");
                                            case 40053:
                                                return "The material meta data was incorrect.";
                                            default:
                                                try {
                                                    return iEF.Is(uQ.Is(), "tt_error_unknow");
                                                } catch (Throwable unused) {
                                                    return "";
                                                }
                                        }
                                }
                        }
                }
        }
        return "";
    }
}
