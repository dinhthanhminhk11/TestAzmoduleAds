package com.ads.control.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/util/TimeUtils.class */
public class TimeUtils {
    public static String formatCurrentTime() {
        long millis = System.currentTimeMillis();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date(millis));
    }
}
