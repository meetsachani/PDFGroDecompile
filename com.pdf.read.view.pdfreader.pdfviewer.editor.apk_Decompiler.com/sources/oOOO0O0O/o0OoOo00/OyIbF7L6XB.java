package oOOO0O0O.o0OOOO00;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.common.PlaybackException;
import com.five_corp.ad.internal.n;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import oOOO0O0O.o00O000.C1889Oooo0OO;
import oOOO0O0O.o00O00o0.C1974OooOoOO;
import oOOO0O0O.o00O00o0.OooOOOO;
import oOOO0O0O.o00OoO.C2452o0ooOoO;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;

public final class OyIbF7L6XB implements C1889Oooo0OO {
    public final Long BsUTWEAMAI;
    public final R7N8DF4OVS DxDJysLV5r;
    public final OooOOOO HISPj7KHQ7;
    public C2452o0ooOoO R7N8DF4OVS;
    public final Handler Wja3o2vx62 = new Handler(Looper.getMainLooper());
    public final SJowARcXwM eyd3OXAZgV;

    public OyIbF7L6XB(C1974OooOoOO oooOoOO, SJowARcXwM sJowARcXwM, Long l, R7N8DF4OVS r7n8df4ovs) {
        this.HISPj7KHQ7 = oooOoOO;
        oooOoOO.Oooo0oO(this);
        this.eyd3OXAZgV = sJowARcXwM;
        this.BsUTWEAMAI = l;
        this.DxDJysLV5r = r7n8df4ovs;
        this.R7N8DF4OVS = null;
    }

    public final void OooO0OO() {
        C2452o0ooOoO o0ooooo = this.R7N8DF4OVS;
        if (o0ooooo != null) {
            this.Wja3o2vx62.removeCallbacksAndMessages(o0ooooo);
            this.R7N8DF4OVS = null;
        }
    }

    public final void OooO0o0(C2452o0ooOoO o0ooooo) {
        if (SystemClock.uptimeMillis() > o0ooooo.HISPj7KHQ7) {
            cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(n.FIVE_EXO_PLAYER_ERROR_STALL_TIMEOUT, (String) null, (Throwable) null);
            R7N8DF4OVS r7n8df4ovs = this.DxDJysLV5r;
            ((Handler) r7n8df4ovs.o0000OOO).post(new DxDJysLV5r(r7n8df4ovs, cwbn6pumkk));
            return;
        }
        this.Wja3o2vx62.postAtTime(new C3419BsUTWEAMAI(23, this, o0ooooo), o0ooooo, SystemClock.uptimeMillis() + 500);
    }

    public final void OooOO0O(PlaybackException playbackException) {
        n nVar;
        int i = playbackException.errorCode;
        if (i == 5001) {
            nVar = n.EXO_PLAYER_ERROR_CODE_AUDIO_TRACK_INIT_FAILED;
        } else if (i != 5002) {
            switch (i) {
                case 1000:
                    nVar = n.EXO_PLAYER_ERROR_CODE_UNSPECIFIED;
                    break;
                case 1001:
                    nVar = n.EXO_PLAYER_ERROR_CODE_REMOTE_ERROR;
                    break;
                case 1002:
                    nVar = n.EXO_PLAYER_ERROR_CODE_BEHIND_LIVE_WINDOW;
                    break;
                case 1003:
                    nVar = n.EXO_PLAYER_ERROR_CODE_TIMEOUT;
                    break;
                case 1004:
                    nVar = n.EXO_PLAYER_ERROR_CODE_FAILED_RUNTIME_CHECK;
                    break;
                default:
                    switch (i) {
                        case 2000:
                            nVar = n.EXO_PLAYER_ERROR_CODE_IO_UNSPECIFIED;
                            break;
                        case 2001:
                            nVar = n.EXO_PLAYER_ERROR_CODE_IO_NETWORK_CONNECTION_FAILED;
                            break;
                        case 2002:
                            nVar = n.EXO_PLAYER_ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT;
                            break;
                        case 2003:
                            nVar = n.EXO_PLAYER_ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE;
                            break;
                        case 2004:
                            nVar = n.EXO_PLAYER_ERROR_CODE_IO_BAD_HTTP_STATUS;
                            break;
                        case 2005:
                            nVar = n.EXO_PLAYER_ERROR_CODE_IO_FILE_NOT_FOUND;
                            break;
                        case 2006:
                            nVar = n.EXO_PLAYER_ERROR_CODE_IO_NO_PERMISSION;
                            break;
                        case 2007:
                            nVar = n.EXO_PLAYER_ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED;
                            break;
                        case 2008:
                            nVar = n.EXO_PLAYER_ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE;
                            break;
                        default:
                            switch (i) {
                                case 3001:
                                    nVar = n.EXO_PLAYER_ERROR_CODE_PARSING_CONTAINER_MALFORMED;
                                    break;
                                case 3002:
                                    nVar = n.EXO_PLAYER_ERROR_CODE_PARSING_MANIFEST_MALFORMED;
                                    break;
                                case 3003:
                                    nVar = n.EXO_PLAYER_ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED;
                                    break;
                                case 3004:
                                    nVar = n.EXO_PLAYER_ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED;
                                    break;
                                default:
                                    switch (i) {
                                        case 4001:
                                            nVar = n.EXO_PLAYER_ERROR_CODE_DECODER_INIT_FAILED;
                                            break;
                                        case 4002:
                                            nVar = n.EXO_PLAYER_ERROR_CODE_DECODER_QUERY_FAILED;
                                            break;
                                        case 4003:
                                            nVar = n.EXO_PLAYER_ERROR_CODE_DECODING_FAILED;
                                            break;
                                        case 4004:
                                            nVar = n.EXO_PLAYER_ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES;
                                            break;
                                        case 4005:
                                            nVar = n.EXO_PLAYER_ERROR_CODE_DECODING_FORMAT_UNSUPPORTED;
                                            break;
                                        default:
                                            switch (i) {
                                                case 6000:
                                                    nVar = n.EXO_PLAYER_ERROR_CODE_DRM_UNSPECIFIED;
                                                    break;
                                                case 6001:
                                                    nVar = n.EXO_PLAYER_ERROR_CODE_DRM_SCHEME_UNSUPPORTED;
                                                    break;
                                                case 6002:
                                                    nVar = n.EXO_PLAYER_ERROR_CODE_DRM_PROVISIONING_FAILED;
                                                    break;
                                                case 6003:
                                                    nVar = n.EXO_PLAYER_ERROR_CODE_DRM_CONTENT_ERROR;
                                                    break;
                                                case 6004:
                                                    nVar = n.EXO_PLAYER_ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
                                                    break;
                                                case 6005:
                                                    nVar = n.EXO_PLAYER_ERROR_CODE_DRM_DISALLOWED_OPERATION;
                                                    break;
                                                case 6006:
                                                    nVar = n.EXO_PLAYER_ERROR_CODE_DRM_SYSTEM_ERROR;
                                                    break;
                                                case 6007:
                                                    nVar = n.EXO_PLAYER_ERROR_CODE_DRM_DEVICE_REVOKED;
                                                    break;
                                                case 6008:
                                                    nVar = n.EXO_PLAYER_ERROR_CODE_DRM_LICENSE_EXPIRED;
                                                    break;
                                                default:
                                                    nVar = n.EXO_PLAYER_UNKNOWN_ERROR_CODE;
                                                    break;
                                            }
                                    }
                            }
                    }
            }
        } else {
            nVar = n.EXO_PLAYER_ERROR_CODE_AUDIO_TRACK_WRITE_FAILED;
        }
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(nVar, (String) null, playbackException);
        R7N8DF4OVS r7n8df4ovs = this.DxDJysLV5r;
        ((Handler) r7n8df4ovs.o0000OOO).post(new DxDJysLV5r(r7n8df4ovs, cwbn6pumkk));
    }

    public final void Wja3o2vx62(int i) {
        R7N8DF4OVS r7n8df4ovs = this.DxDJysLV5r;
        if (i == 2) {
            ((Handler) r7n8df4ovs.o0000OOO).post(new HISPj7KHQ7(7, r7n8df4ovs));
        } else if (i == 3) {
            ((Handler) r7n8df4ovs.o0000OOO).post(new HISPj7KHQ7(1, r7n8df4ovs));
        } else if (i != 4) {
            String.format("onPlaybackStateChanged: %d", new Object[]{Integer.valueOf(i)});
        } else {
            ((Handler) r7n8df4ovs.o0000OOO).post(new HISPj7KHQ7(2, r7n8df4ovs));
        }
    }
}
