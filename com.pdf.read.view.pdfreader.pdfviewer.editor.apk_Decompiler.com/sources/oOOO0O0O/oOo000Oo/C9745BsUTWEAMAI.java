package oOOO0O0O.oOo000oo;

import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.jn;
import com.ironsource.ko;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import okio.ByteString;

/* renamed from: oOOO0O0O.oOo000oo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C9745BsUTWEAMAI {
    /* access modifiers changed from: private */
    public static final Map<ByteString, Integer> NAME_TO_FIRST_INDEX;
    private static final int PREFIX_4_BITS = 15;
    private static final int PREFIX_5_BITS = 31;
    private static final int PREFIX_6_BITS = 63;
    private static final int PREFIX_7_BITS = 127;
    /* access modifiers changed from: private */
    public static final ByteString PSEUDO_PREFIX = ByteString.encodeUtf8(":");
    private static final int SETTINGS_HEADER_TABLE_SIZE = 4096;
    private static final int SETTINGS_HEADER_TABLE_SIZE_LIMIT = 16384;
    /* access modifiers changed from: private */
    public static final C9753Wja3o2vx62[] STATIC_HEADER_TABLE;

    static {
        C9753Wja3o2vx62 wja3o2vx62 = r0;
        C9753Wja3o2vx62 wja3o2vx622 = new C9753Wja3o2vx62(C9753Wja3o2vx62.SJowARcXwM, "");
        C9753Wja3o2vx62 wja3o2vx623 = r0;
        ByteString byteString = C9753Wja3o2vx62.BsUTWEAMAI;
        C9753Wja3o2vx62 wja3o2vx624 = new C9753Wja3o2vx62(byteString, ko.a);
        C9753Wja3o2vx62 wja3o2vx625 = r0;
        C9753Wja3o2vx62 wja3o2vx626 = new C9753Wja3o2vx62(byteString, ko.f4878b);
        C9753Wja3o2vx62 wja3o2vx627 = r0;
        ByteString byteString2 = C9753Wja3o2vx62.R7N8DF4OVS;
        C9753Wja3o2vx62 wja3o2vx628 = new C9753Wja3o2vx62(byteString2, RemoteSettings.FORWARD_SLASH_STRING);
        C9753Wja3o2vx62 wja3o2vx629 = r0;
        C9753Wja3o2vx62 wja3o2vx6210 = new C9753Wja3o2vx62(byteString2, "/index.html");
        C9753Wja3o2vx62 wja3o2vx6211 = r0;
        ByteString byteString3 = C9753Wja3o2vx62.cWbN6pumKk;
        C9753Wja3o2vx62 wja3o2vx6212 = new C9753Wja3o2vx62(byteString3, "http");
        C9753Wja3o2vx62 wja3o2vx6213 = r0;
        C9753Wja3o2vx62 wja3o2vx6214 = new C9753Wja3o2vx62(byteString3, TournamentShareDialogURIBuilder.scheme);
        C9753Wja3o2vx62 wja3o2vx6215 = r0;
        ByteString byteString4 = C9753Wja3o2vx62.DxDJysLV5r;
        C9753Wja3o2vx62 wja3o2vx6216 = new C9753Wja3o2vx62(byteString4, "200");
        C9753Wja3o2vx62 wja3o2vx6217 = r0;
        C9753Wja3o2vx62 wja3o2vx6218 = new C9753Wja3o2vx62(byteString4, "204");
        C9753Wja3o2vx62 wja3o2vx6219 = r0;
        C9753Wja3o2vx62 wja3o2vx6220 = new C9753Wja3o2vx62(byteString4, "206");
        C9753Wja3o2vx62 wja3o2vx6221 = r0;
        C9753Wja3o2vx62 wja3o2vx6222 = new C9753Wja3o2vx62(byteString4, "304");
        C9753Wja3o2vx62 wja3o2vx6223 = r0;
        C9753Wja3o2vx62 wja3o2vx6224 = new C9753Wja3o2vx62(byteString4, "400");
        C9753Wja3o2vx62 wja3o2vx6225 = r0;
        C9753Wja3o2vx62 wja3o2vx6226 = new C9753Wja3o2vx62(byteString4, "404");
        ByteString byteString5 = byteString4;
        C9753Wja3o2vx62 wja3o2vx6227 = r0;
        C9753Wja3o2vx62 wja3o2vx6228 = wja3o2vx62;
        C9753Wja3o2vx62 wja3o2vx6229 = new C9753Wja3o2vx62(byteString5, "500");
        String str = "";
        C9753Wja3o2vx62 wja3o2vx6230 = r0;
        C9753Wja3o2vx62 wja3o2vx6231 = new C9753Wja3o2vx62("accept-charset", str);
        C9753Wja3o2vx62 wja3o2vx6232 = r0;
        C9753Wja3o2vx62 wja3o2vx6233 = new C9753Wja3o2vx62("accept-encoding", "gzip, deflate");
        C9753Wja3o2vx62 wja3o2vx6234 = r0;
        C9753Wja3o2vx62 wja3o2vx6235 = new C9753Wja3o2vx62("accept-language", str);
        C9753Wja3o2vx62 wja3o2vx6236 = r0;
        C9753Wja3o2vx62 wja3o2vx6237 = new C9753Wja3o2vx62("accept-ranges", str);
        C9753Wja3o2vx62 wja3o2vx6238 = r0;
        C9753Wja3o2vx62 wja3o2vx6239 = new C9753Wja3o2vx62("accept", str);
        C9753Wja3o2vx62 wja3o2vx6240 = r0;
        C9753Wja3o2vx62 wja3o2vx6241 = new C9753Wja3o2vx62("access-control-allow-origin", str);
        C9753Wja3o2vx62 wja3o2vx6242 = r0;
        C9753Wja3o2vx62 wja3o2vx6243 = new C9753Wja3o2vx62(IronSourceSegment.AGE, str);
        C9753Wja3o2vx62 wja3o2vx6244 = r0;
        C9753Wja3o2vx62 wja3o2vx6245 = new C9753Wja3o2vx62("allow", str);
        C9753Wja3o2vx62 wja3o2vx6246 = r0;
        C9753Wja3o2vx62 wja3o2vx6247 = new C9753Wja3o2vx62("authorization", str);
        C9753Wja3o2vx62 wja3o2vx6248 = r0;
        C9753Wja3o2vx62 wja3o2vx6249 = new C9753Wja3o2vx62("cache-control", str);
        C9753Wja3o2vx62 wja3o2vx6250 = r0;
        C9753Wja3o2vx62 wja3o2vx6251 = new C9753Wja3o2vx62("content-disposition", str);
        C9753Wja3o2vx62 wja3o2vx6252 = r0;
        C9753Wja3o2vx62 wja3o2vx6253 = new C9753Wja3o2vx62("content-encoding", str);
        C9753Wja3o2vx62 wja3o2vx6254 = r0;
        C9753Wja3o2vx62 wja3o2vx6255 = new C9753Wja3o2vx62("content-language", str);
        C9753Wja3o2vx62 wja3o2vx6256 = r0;
        C9753Wja3o2vx62 wja3o2vx6257 = new C9753Wja3o2vx62("content-length", str);
        C9753Wja3o2vx62 wja3o2vx6258 = r0;
        C9753Wja3o2vx62 wja3o2vx6259 = new C9753Wja3o2vx62("content-location", str);
        C9753Wja3o2vx62 wja3o2vx6260 = r0;
        C9753Wja3o2vx62 wja3o2vx6261 = new C9753Wja3o2vx62("content-range", str);
        C9753Wja3o2vx62 wja3o2vx6262 = r0;
        C9753Wja3o2vx62 wja3o2vx6263 = new C9753Wja3o2vx62("content-type", str);
        C9753Wja3o2vx62 wja3o2vx6264 = r0;
        C9753Wja3o2vx62 wja3o2vx6265 = new C9753Wja3o2vx62("cookie", str);
        C9753Wja3o2vx62 wja3o2vx6266 = r0;
        C9753Wja3o2vx62 wja3o2vx6267 = new C9753Wja3o2vx62("date", str);
        C9753Wja3o2vx62 wja3o2vx6268 = r0;
        C9753Wja3o2vx62 wja3o2vx6269 = new C9753Wja3o2vx62(DownloadModel.ETAG, str);
        C9753Wja3o2vx62 wja3o2vx6270 = r0;
        C9753Wja3o2vx62 wja3o2vx6271 = new C9753Wja3o2vx62("expect", str);
        C9753Wja3o2vx62 wja3o2vx6272 = r0;
        C9753Wja3o2vx62 wja3o2vx6273 = new C9753Wja3o2vx62("expires", str);
        C9753Wja3o2vx62 wja3o2vx6274 = r0;
        C9753Wja3o2vx62 wja3o2vx6275 = new C9753Wja3o2vx62(Constants.MessagePayloadKeys.FROM, str);
        C9753Wja3o2vx62 wja3o2vx6276 = r0;
        C9753Wja3o2vx62 wja3o2vx6277 = new C9753Wja3o2vx62("host", str);
        C9753Wja3o2vx62 wja3o2vx6278 = r0;
        C9753Wja3o2vx62 wja3o2vx6279 = new C9753Wja3o2vx62("if-match", str);
        C9753Wja3o2vx62 wja3o2vx6280 = r0;
        C9753Wja3o2vx62 wja3o2vx6281 = new C9753Wja3o2vx62("if-modified-since", str);
        C9753Wja3o2vx62 wja3o2vx6282 = r0;
        C9753Wja3o2vx62 wja3o2vx6283 = new C9753Wja3o2vx62("if-none-match", str);
        C9753Wja3o2vx62 wja3o2vx6284 = r0;
        C9753Wja3o2vx62 wja3o2vx6285 = new C9753Wja3o2vx62("if-range", str);
        C9753Wja3o2vx62 wja3o2vx6286 = r0;
        C9753Wja3o2vx62 wja3o2vx6287 = new C9753Wja3o2vx62("if-unmodified-since", str);
        C9753Wja3o2vx62 wja3o2vx6288 = r0;
        C9753Wja3o2vx62 wja3o2vx6289 = new C9753Wja3o2vx62("last-modified", str);
        C9753Wja3o2vx62 wja3o2vx6290 = r0;
        C9753Wja3o2vx62 wja3o2vx6291 = new C9753Wja3o2vx62("link", str);
        C9753Wja3o2vx62 wja3o2vx6292 = r0;
        C9753Wja3o2vx62 wja3o2vx6293 = new C9753Wja3o2vx62(FirebaseAnalytics.Param.LOCATION, str);
        C9753Wja3o2vx62 wja3o2vx6294 = r0;
        C9753Wja3o2vx62 wja3o2vx6295 = new C9753Wja3o2vx62("max-forwards", str);
        C9753Wja3o2vx62 wja3o2vx6296 = r0;
        C9753Wja3o2vx62 wja3o2vx6297 = new C9753Wja3o2vx62("proxy-authenticate", str);
        C9753Wja3o2vx62 wja3o2vx6298 = r0;
        C9753Wja3o2vx62 wja3o2vx6299 = new C9753Wja3o2vx62("proxy-authorization", str);
        C9753Wja3o2vx62 wja3o2vx62100 = r0;
        C9753Wja3o2vx62 wja3o2vx62101 = new C9753Wja3o2vx62("range", str);
        C9753Wja3o2vx62 wja3o2vx62102 = r0;
        C9753Wja3o2vx62 wja3o2vx62103 = new C9753Wja3o2vx62("referer", str);
        C9753Wja3o2vx62 wja3o2vx62104 = r0;
        C9753Wja3o2vx62 wja3o2vx62105 = new C9753Wja3o2vx62(ToolBar.REFRESH, str);
        C9753Wja3o2vx62 wja3o2vx62106 = r0;
        C9753Wja3o2vx62 wja3o2vx62107 = new C9753Wja3o2vx62("retry-after", str);
        C9753Wja3o2vx62 wja3o2vx62108 = r0;
        C9753Wja3o2vx62 wja3o2vx62109 = new C9753Wja3o2vx62(jn.a, str);
        C9753Wja3o2vx62 wja3o2vx62110 = r0;
        C9753Wja3o2vx62 wja3o2vx62111 = new C9753Wja3o2vx62("set-cookie", str);
        C9753Wja3o2vx62 wja3o2vx62112 = r0;
        C9753Wja3o2vx62 wja3o2vx62113 = new C9753Wja3o2vx62("strict-transport-security", str);
        C9753Wja3o2vx62 wja3o2vx62114 = r0;
        C9753Wja3o2vx62 wja3o2vx62115 = new C9753Wja3o2vx62("transfer-encoding", str);
        C9753Wja3o2vx62 wja3o2vx62116 = r0;
        C9753Wja3o2vx62 wja3o2vx62117 = new C9753Wja3o2vx62("user-agent", str);
        C9753Wja3o2vx62 wja3o2vx62118 = r0;
        C9753Wja3o2vx62 wja3o2vx62119 = new C9753Wja3o2vx62("vary", str);
        C9753Wja3o2vx62 wja3o2vx62120 = r0;
        C9753Wja3o2vx62 wja3o2vx62121 = new C9753Wja3o2vx62("via", str);
        C9753Wja3o2vx62 wja3o2vx62122 = r0;
        C9753Wja3o2vx62 wja3o2vx62123 = new C9753Wja3o2vx62("www-authenticate", str);
        C9753Wja3o2vx62[] wja3o2vx62Arr = {wja3o2vx6228, wja3o2vx623, wja3o2vx625, wja3o2vx627, wja3o2vx629, wja3o2vx6211, wja3o2vx6213, wja3o2vx6215, wja3o2vx6217, wja3o2vx6219, wja3o2vx6221, wja3o2vx6223, wja3o2vx6225, wja3o2vx6227, wja3o2vx6230, wja3o2vx6232, wja3o2vx6234, wja3o2vx6236, wja3o2vx6238, wja3o2vx6240, wja3o2vx6242, wja3o2vx6244, wja3o2vx6246, wja3o2vx6248, wja3o2vx6250, wja3o2vx6252, wja3o2vx6254, wja3o2vx6256, wja3o2vx6258, wja3o2vx6260, wja3o2vx6262, wja3o2vx6264, wja3o2vx6266, wja3o2vx6268, wja3o2vx6270, wja3o2vx6272, wja3o2vx6274, wja3o2vx6276, wja3o2vx6278, wja3o2vx6280, wja3o2vx6282, wja3o2vx6284, wja3o2vx6286, wja3o2vx6288, wja3o2vx6290, wja3o2vx6292, wja3o2vx6294, wja3o2vx6296, wja3o2vx6298, wja3o2vx62100, wja3o2vx62102, wja3o2vx62104, wja3o2vx62106, wja3o2vx62108, wja3o2vx62110, wja3o2vx62112, wja3o2vx62114, wja3o2vx62116, wja3o2vx62118, wja3o2vx62120, wja3o2vx62122};
        STATIC_HEADER_TABLE = wja3o2vx62Arr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(wja3o2vx62Arr.length);
        int i = 0;
        while (true) {
            C9753Wja3o2vx62[] wja3o2vx62Arr2 = STATIC_HEADER_TABLE;
            if (i < wja3o2vx62Arr2.length) {
                if (!linkedHashMap.containsKey(wja3o2vx62Arr2[i].HISPj7KHQ7)) {
                    linkedHashMap.put(wja3o2vx62Arr2[i].HISPj7KHQ7, Integer.valueOf(i));
                }
                i++;
            } else {
                NAME_TO_FIRST_INDEX = Collections.unmodifiableMap(linkedHashMap);
                return;
            }
        }
    }

    public static void Wja3o2vx62(ByteString byteString) {
        int size = byteString.size();
        int i = 0;
        while (i < size) {
            byte b2 = byteString.getByte(i);
            if (b2 < 65 || b2 > 90) {
                i++;
            } else {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
    }
}
