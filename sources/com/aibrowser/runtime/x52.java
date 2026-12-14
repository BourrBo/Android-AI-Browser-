package com.aibrowser.runtime;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x52 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ y52 l;

    public /* synthetic */ x52(y52 y52Var, byte b) {
        this.k = b;
        this.l = y52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        y52 y52Var = this.l;
        switch (b) {
            case 0:
                ViewParent parent = y52Var.n.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                y52Var.a();
                View view = y52Var.n;
                if (view.isEnabled() && !view.isLongClickable() && y52Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    y52Var.q = true;
                    break;
                }
                break;
        }
    }
}
