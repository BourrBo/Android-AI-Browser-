package com.aibrowser.runtime;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vu0 implements ViewTreeObserver.OnDrawListener, Runnable, Executor {
    public final long k = SystemClock.uptimeMillis() + 10000;
    public Runnable l;
    public boolean m;
    public final /* synthetic */ zu0 n;

    public vu0(zu0 zu0Var) {
        this.n = zu0Var;
    }

    public final void a(View view) {
        if (this.m) {
            return;
        }
        this.m = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.l = runnable;
        View decorView = this.n.getWindow().getDecorView();
        decorView.getClass();
        if (!this.m) {
            decorView.postOnAnimation(new j0(this, (byte) 4));
        } else if (qp2.o(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        zu0 zu0Var = this.n;
        Runnable runnable = this.l;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.k) {
                this.m = false;
                zu0Var.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.l = null;
        x72 x72Var = (x72) zu0Var.q.getValue();
        synchronized (x72Var.c) {
            z = x72Var.f;
        }
        if (z) {
            this.m = false;
            zu0Var.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
