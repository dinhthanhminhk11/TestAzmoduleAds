package com.ads.control.util;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/util/AppUtil.class */
public class AppUtil {
    public static Boolean VARIANT_DEV = true;
    public static float currentTotalRevenue001Ad;

    public static int countCharInStr(String str, char targetChar) {
        int count = 0;
        for (char c : str.toCharArray()) {
            if (c == targetChar) {
                count++;
            }
        }
        return count;
    }
}
