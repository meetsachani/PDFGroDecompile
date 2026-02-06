package com.ironsource;

public class mh {

    public enum a {
        None,
        Device,
        Controller
    }

    public enum b {
        None,
        Loading,
        c,
        Ready,
        Failed
    }

    public enum c {
        Web,
        f4997b,
        None
    }

    public enum d {
        MODE_0(0),
        MODE_1(1),
        MODE_2(2),
        MODE_3(3);
        
        private int a;

        private d(int i) {
            this.a = i;
        }

        public int a() {
            return this.a;
        }
    }

    public enum e {
        Banner,
        Interstitial,
        RewardedVideo,
        NativeAd,
        None
    }
}
