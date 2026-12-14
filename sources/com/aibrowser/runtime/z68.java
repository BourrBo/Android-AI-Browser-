package com.aibrowser.runtime;

import android.view.InputDevice;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z68 {
    public static final MotionEvent a(yf yfVar) {
        return (MotionEvent) yfVar.n;
    }

    public static final an b(bb6 bb6Var) {
        an anVar = bb6Var.a;
        long j = bb6Var.b;
        anVar.getClass();
        return anVar.subSequence(zb6.g(j), zb6.f(j));
    }

    public static final an c(bb6 bb6Var, int i) {
        an anVar = bb6Var.a;
        an anVar2 = bb6Var.a;
        long j = bb6Var.b;
        int iF = zb6.f(j);
        int iF2 = zb6.f(j);
        int length = iF2 + i;
        if (((i ^ length) & (iF2 ^ length)) < 0) {
            length = anVar2.l.length();
        }
        return anVar.subSequence(iF, Math.min(length, anVar2.l.length()));
    }

    public static final an d(bb6 bb6Var, int i) {
        an anVar = bb6Var.a;
        long j = bb6Var.b;
        int iG = zb6.g(j);
        int i2 = iG - i;
        if (((iG ^ i2) & (i ^ iG)) < 0) {
            i2 = 0;
        }
        return anVar.subSequence(Math.max(0, i2), zb6.g(j));
    }

    public static final int e(MotionEvent motionEvent) {
        if (!motionEvent.isFromSource(2097152)) {
            lw.n("MotionEvent must be a touch navigation source");
            return 0;
        }
        InputDevice device = motionEvent.getDevice();
        if (device != null) {
            InputDevice.MotionRange motionRange = device.getMotionRange(0);
            InputDevice.MotionRange motionRange2 = device.getMotionRange(1);
            if (motionRange == null || motionRange2 != null) {
                if (motionRange2 != null && motionRange == null) {
                    return 2;
                }
                if (motionRange != null && motionRange2 != null) {
                    float range = motionRange.getRange();
                    float range2 = motionRange2.getRange();
                    if (range <= range2 || (range2 != 0.0f && range / range2 < 5.0f)) {
                        if (range2 > range && (range == 0.0f || range2 / range >= 5.0f)) {
                            return 2;
                        }
                    }
                }
            }
            return 1;
        }
        return 0;
    }
}
