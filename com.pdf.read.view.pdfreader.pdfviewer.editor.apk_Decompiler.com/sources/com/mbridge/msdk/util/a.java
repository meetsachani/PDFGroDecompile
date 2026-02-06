package com.mbridge.msdk.util;

import android.text.TextUtils;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.google.logging.type.LogSeverity;

public class a {
    public static int a(int i, String str) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = i;
        String str2 = str;
        try {
            if (TextUtils.isEmpty(str)) {
                return i14;
            }
            int i15 = 15;
            if (str2.startsWith("errorCode: ") && str.length() > 16) {
                return Integer.parseInt(str2.substring(11, 15));
            }
            if (str2.equals("do not have sorceList")) {
                i2 = i14 + 600;
            } else {
                if (str2.equals("Network error,UnknownHostException")) {
                    i13 = i14 + 600;
                } else {
                    if (str2.equals("v3 is timeout")) {
                        i4 = i14 + 600;
                    } else {
                        if (!str2.equals("Current unit is loading!")) {
                            if (!str2.equals("current unit is loading")) {
                                if (str2.equals("Network error,I/O exception response null")) {
                                    i12 = i14 + 600;
                                } else {
                                    if (str2.equals("Network error,ConnectException")) {
                                        i11 = i14 + 600;
                                    } else {
                                        if (str2.equals("Network error,socket timeout exception")) {
                                            i10 = i14 + 600;
                                        } else {
                                            if (str2.equals("Network error,disconnected network exception")) {
                                                i5 = i14 + 600;
                                            } else {
                                                if (str2.equals("Network error,timeout exception")) {
                                                    i9 = i14 + 600;
                                                } else {
                                                    if (str2.startsWith("Network error,please check state code")) {
                                                        i8 = i14 + 600;
                                                    } else {
                                                        if (str2.equals("Network error,I/O exception contents null")) {
                                                            i7 = i14 + 600;
                                                        } else {
                                                            if (str2.equals("Network unknown error")) {
                                                                i6 = i14 + 600;
                                                            } else {
                                                                if (str2.equals("Network error,I/O exception")) {
                                                                    i2 = i14 + 600;
                                                                    i15 = 13;
                                                                } else if (str2.equals("web env is not support")) {
                                                                    i2 = i14 + 600;
                                                                    i15 = 14;
                                                                } else if (str2.equals("Network error,unknown")) {
                                                                    i2 = i14 + 600;
                                                                } else if (str2.equals("Network error，sslp exception")) {
                                                                    i2 = i14 + 600;
                                                                    i15 = 16;
                                                                } else if (str2.startsWith("Cast exception, return data")) {
                                                                    i2 = i14 + 600;
                                                                    i15 = 17;
                                                                } else if (str2.equals("REQUEST_TIMEOUT")) {
                                                                    i2 = i14 + 700;
                                                                } else if (str2.startsWith("The server returns an exception")) {
                                                                    i13 = i14 + 700;
                                                                } else {
                                                                    if (!str2.equals("APP ALREADY INSTALLED")) {
                                                                        if (!str2.equals("Need show campaign list is NULL!")) {
                                                                            if (str2.startsWith("load no ad")) {
                                                                                i3 = i14 + 700;
                                                                            } else if (str2.equals("EXCEPTION_UNIT_NOT_FOUND_IN_APP")) {
                                                                                i12 = i14 + 700;
                                                                            } else if (str2.equals("EXCEPTION_UNIT_BIDDING_TYPE_ERROR")) {
                                                                                i11 = i14 + 700;
                                                                            } else if (str2.equals("No video campaign")) {
                                                                                i10 = i14 + 700;
                                                                            } else if (str2.equals("EXCEPTION_RETURN_EMPTY")) {
                                                                                i5 = i14 + 700;
                                                                            } else if (str2.equals("EXCEPTION_APP_PLATFORM_ERROR")) {
                                                                                i9 = i14 + 700;
                                                                            } else if (str2.equals("EXCEPTION_SERVICE_REQUEST_OS_VERSION_REQUIRED")) {
                                                                                i8 = i14 + 700;
                                                                            } else if (str2.equals("banner res load failed")) {
                                                                                i2 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                            } else if (str2.equals("resource load timeout is tpl: false")) {
                                                                                i13 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                            } else if (str2.startsWith("resource download failed")) {
                                                                                i4 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                            } else if (str2.equals("temp preload success but isReady false")) {
                                                                                i3 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                            } else if (str2.equals("temp resource download failed")) {
                                                                                i12 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                            } else if (str2.equals("tpl temp resource download failed")) {
                                                                                i11 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                            } else if (str2.equals("resource load timeout is tpl: true")) {
                                                                                i10 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                            } else {
                                                                                if (!str2.startsWith("https://")) {
                                                                                    if (!str2.startsWith("http://")) {
                                                                                        if (str2.equals("mraid resource write fail")) {
                                                                                            i9 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                                        } else if (str2.startsWith("data save failed:")) {
                                                                                            i8 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                                        } else if (str2.equals("resource load timeout")) {
                                                                                            i7 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                                        } else {
                                                                                            if (str2.startsWith("tpl temp preload failed")) {
                                                                                                i6 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                                            }
                                                                                            return i14;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i5 = i14 + LogSeverity.EMERGENCY_VALUE;
                                                                            }
                                                                            i15 = 4;
                                                                        }
                                                                    }
                                                                    i4 = i14 + 700;
                                                                }
                                                                return i2 + i15;
                                                            }
                                                            i15 = 12;
                                                            return i2 + i15;
                                                        }
                                                        i15 = 11;
                                                        return i2 + i15;
                                                    }
                                                    i15 = 10;
                                                    return i2 + i15;
                                                }
                                                i15 = 9;
                                                return i2 + i15;
                                            }
                                            i15 = 8;
                                            return i2 + i15;
                                        }
                                        i15 = 7;
                                        return i2 + i15;
                                    }
                                    i15 = 6;
                                    return i2 + i15;
                                }
                                i15 = 5;
                                return i2 + i15;
                            }
                        }
                        i3 = i14 + 600;
                        i15 = 4;
                        return i2 + i15;
                    }
                    i15 = 3;
                    return i2 + i15;
                }
                i15 = 2;
                return i2 + i15;
            }
            i15 = 1;
            return i2 + i15;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int b(int i, String str) {
        return i + DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
    }
}
