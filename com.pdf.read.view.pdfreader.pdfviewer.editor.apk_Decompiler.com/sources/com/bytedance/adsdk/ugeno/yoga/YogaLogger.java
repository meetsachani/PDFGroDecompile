package com.bytedance.adsdk.ugeno.yoga;

import com.bytedance.adsdk.ugeno.yoga.Is.Is;

@Is
public interface YogaLogger {
    @Is
    void log(YogaLogLevel yogaLogLevel, String str);
}
