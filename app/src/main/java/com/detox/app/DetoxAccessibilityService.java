package com.detox.app;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.view.accessibility.AccessibilityEvent;

public class DetoxAccessibilityService extends AccessibilityService {
    private String lastPackage = "";
    @Override public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getEventType() != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return;
        String pkg = event.getPackageName() == null ? "" : event.getPackageName().toString();
        if (pkg.equals(getPackageName()) || pkg.equals(lastPackage)) return;
        lastPackage = pkg;
        if (Prefs.blocked(this).contains(pkg)) {
            Intent gate = new Intent(this, GateActivity.class);
            gate.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(gate);
        }
    }
    @Override public void onInterrupt() {}
}
