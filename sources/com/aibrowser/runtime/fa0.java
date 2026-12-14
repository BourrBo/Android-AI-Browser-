package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fa0 implements AutoCloseable {
    public final ga0 k;
    public final n8 l;
    public boolean m;
    public View n;
    public int o;
    public int p;
    public float q = 1.0f;
    public int r;
    public final iv s;

    public fa0(ga0 ga0Var, n8 n8Var) {
        this.k = ga0Var;
        this.l = n8Var;
        this.s = ga0Var.b(new s6(this, (byte) 9));
    }

    public static void b(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.flags = i;
        if (view.isAttachedToWindow()) {
            Object systemService = view.getContext().getSystemService("window");
            systemService.getClass();
            ((WindowManager) systemService).updateViewLayout(view, layoutParams2);
        }
    }

    public final void a() {
        View view = this.n;
        if (view != null) {
            view.setVisibility(4);
            view.setAlpha(0.0f);
            view.setImportantForAccessibility(4);
            view.clearFocus();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
            b(view, (layoutParams2 != null ? layoutParams2.flags : this.o) | 8216);
        }
        this.l.a();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        this.m = true;
        a();
        AutoCloseable autoCloseable = this.s;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
        } else {
            if (!(autoCloseable instanceof ExecutorService)) {
                zu3.m();
                return;
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                executorService.shutdown();
                boolean z = false;
                while (!zIsTerminated) {
                    try {
                        zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                    } catch (InterruptedException unused) {
                        if (!z) {
                            executorService.shutdownNow();
                            z = true;
                        }
                    }
                }
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        this.n = null;
    }
}
