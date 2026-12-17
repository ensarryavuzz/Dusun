package com.ensar.dusun;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.view.accessibility.AccessibilityEvent;

public class GuardService extends AccessibilityService {

    // Bu zamana kadar Instagram serbest (milisaniye)
    public static volatile long allowUntil = 0;
    private long lastLaunch = 0;

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getEventType() != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return;
        CharSequence pkg = event.getPackageName();
        if (pkg == null || !"com.instagram.android".contentEquals(pkg)) return;

        long now = System.currentTimeMillis();
        if (now < allowUntil) return;
        if (now - lastLaunch < 3000) return;
        lastLaunch = now;

        Intent i = new Intent(this, DelayActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(i);
    }

    @Override
    public void onInterrupt() {}
}
