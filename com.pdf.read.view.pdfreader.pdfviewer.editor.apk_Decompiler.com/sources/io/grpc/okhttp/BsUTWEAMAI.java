package io.grpc.okhttp;

import io.grpc.okhttp.internal.framed.ErrorCode;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooo0.OooO0o;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oOo000oo.C9748OooO0Oo;
import okio.ByteString;

public final class BsUTWEAMAI {
    private static final int BUFFER_LENGTH_THRESHOLD = 64;
    private final Level level;
    private final Logger logger;

    public BsUTWEAMAI(Level level2) {
        Logger logger2 = Logger.getLogger(OooO0o.class.getName());
        C5505OooOOO0.OoooO0O(level2, "level");
        this.level = level2;
        C5505OooOOO0.OoooO0O(logger2, "logger");
        this.logger = logger2;
    }

    public static String OooO0OO(C8803OyIbF7L6XB oyIbF7L6XB) {
        if (oyIbF7L6XB.o000oOoO() <= 64) {
            return oyIbF7L6XB.OoooOoO().hex();
        }
        return oyIbF7L6XB.o00ooo((int) Math.min(oyIbF7L6XB.o000oOoO(), 64)).hex() + "...";
    }

    public final void BsUTWEAMAI(OkHttpFrameLogger$Direction okHttpFrameLogger$Direction, long j) {
        if (HISPj7KHQ7()) {
            Logger logger2 = this.logger;
            Level level2 = this.level;
            logger2.log(level2, okHttpFrameLogger$Direction + " PING: ack=false bytes=" + j);
        }
    }

    public final void DxDJysLV5r(OkHttpFrameLogger$Direction okHttpFrameLogger$Direction, int i, ArrayList arrayList, boolean z) {
        if (HISPj7KHQ7()) {
            Logger logger2 = this.logger;
            Level level2 = this.level;
            logger2.log(level2, okHttpFrameLogger$Direction + " HEADERS: streamId=" + i + " headers=" + arrayList + " endStream=" + z);
        }
    }

    public final boolean HISPj7KHQ7() {
        return this.logger.isLoggable(this.level);
    }

    public final void OooO00o(OkHttpFrameLogger$Direction okHttpFrameLogger$Direction) {
        if (HISPj7KHQ7()) {
            Logger logger2 = this.logger;
            Level level2 = this.level;
            logger2.log(level2, okHttpFrameLogger$Direction + " SETTINGS: ack=true");
        }
    }

    public final void OooO0O0(OkHttpFrameLogger$Direction okHttpFrameLogger$Direction, int i, long j) {
        if (HISPj7KHQ7()) {
            Logger logger2 = this.logger;
            Level level2 = this.level;
            logger2.log(level2, okHttpFrameLogger$Direction + " WINDOW_UPDATE: streamId=" + i + " windowSizeIncrement=" + j);
        }
    }

    public final void OyIbF7L6XB(OkHttpFrameLogger$Direction okHttpFrameLogger$Direction, C9748OooO0Oo oooO0Oo) {
        if (HISPj7KHQ7()) {
            Logger logger2 = this.logger;
            Level level2 = this.level;
            StringBuilder sb = new StringBuilder();
            sb.append(okHttpFrameLogger$Direction);
            sb.append(" SETTINGS: ack=false settings=");
            EnumMap enumMap = new EnumMap(OkHttpFrameLogger$SettingParams.class);
            for (OkHttpFrameLogger$SettingParams okHttpFrameLogger$SettingParams : OkHttpFrameLogger$SettingParams.values()) {
                if (oooO0Oo.DxDJysLV5r(okHttpFrameLogger$SettingParams.getBit())) {
                    enumMap.put(okHttpFrameLogger$SettingParams, Integer.valueOf(oooO0Oo.HISPj7KHQ7(okHttpFrameLogger$SettingParams.getBit())));
                }
            }
            sb.append(enumMap.toString());
            logger2.log(level2, sb.toString());
        }
    }

    public final void R7N8DF4OVS(OkHttpFrameLogger$Direction okHttpFrameLogger$Direction, long j) {
        if (HISPj7KHQ7()) {
            Logger logger2 = this.logger;
            Level level2 = this.level;
            logger2.log(level2, okHttpFrameLogger$Direction + " PING: ack=true bytes=" + j);
        }
    }

    public final void SJowARcXwM(OkHttpFrameLogger$Direction okHttpFrameLogger$Direction, int i, ErrorCode errorCode) {
        if (HISPj7KHQ7()) {
            Logger logger2 = this.logger;
            Level level2 = this.level;
            logger2.log(level2, okHttpFrameLogger$Direction + " RST_STREAM: streamId=" + i + " errorCode=" + errorCode);
        }
    }

    public final void Wja3o2vx62(OkHttpFrameLogger$Direction okHttpFrameLogger$Direction, int i, C8803OyIbF7L6XB oyIbF7L6XB, int i2, boolean z) {
        if (HISPj7KHQ7()) {
            Logger logger2 = this.logger;
            Level level2 = this.level;
            logger2.log(level2, okHttpFrameLogger$Direction + " DATA: streamId=" + i + " endStream=" + z + " length=" + i2 + " bytes=" + OooO0OO(oyIbF7L6XB));
        }
    }

    public final void cWbN6pumKk(OkHttpFrameLogger$Direction okHttpFrameLogger$Direction, int i, int i2, ArrayList arrayList) {
        if (HISPj7KHQ7()) {
            Logger logger2 = this.logger;
            Level level2 = this.level;
            logger2.log(level2, okHttpFrameLogger$Direction + " PUSH_PROMISE: streamId=" + i + " promisedStreamId=" + i2 + " headers=" + arrayList);
        }
    }

    /* JADX WARNING: type inference failed for: r4v6, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final void eyd3OXAZgV(OkHttpFrameLogger$Direction okHttpFrameLogger$Direction, int i, ErrorCode errorCode, ByteString byteString) {
        if (HISPj7KHQ7()) {
            Logger logger2 = this.logger;
            Level level2 = this.level;
            StringBuilder sb = new StringBuilder();
            sb.append(okHttpFrameLogger$Direction);
            sb.append(" GO_AWAY: lastStreamId=");
            sb.append(i);
            sb.append(" errorCode=");
            sb.append(errorCode);
            sb.append(" length=");
            sb.append(byteString.size());
            sb.append(" bytes=");
            ? obj = new Object();
            obj.o0Oo0oo(byteString);
            sb.append(OooO0OO(obj));
            logger2.log(level2, sb.toString());
        }
    }
}
