package com.detox.app;

import android.content.Context;
import java.util.HashSet;
import java.util.Set;

public final class Prefs {
    private Prefs() {}
    private static android.content.SharedPreferences p(Context c) {
        return c.getSharedPreferences("detox", Context.MODE_PRIVATE);
    }
    public static Set<String> blocked(Context c) {
        return new HashSet<>(p(c).getStringSet("blocked", new HashSet<>()));
    }
    public static void setBlocked(Context c, String pkg, boolean value) {
        Set<String> set = blocked(c);
        if (value) set.add(pkg); else set.remove(pkg);
        p(c).edit().putStringSet("blocked", set).apply();
    }
    public static void saveReason(Context c, String reason) {
        p(c).edit().putString("last_reason", reason).putLong("last_reason_time", System.currentTimeMillis()).apply();
    }
    public static String lastReason(Context c) {
        return p(c).getString("last_reason", "No reason recorded yet.");
    }
    public static int limit(Context c) { return p(c).getInt("limit", 30); }
    public static void setLimit(Context c, int minutes) { p(c).edit().putInt("limit", minutes).apply(); }
}
