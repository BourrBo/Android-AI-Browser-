package com.aibrowser.runtime;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xh implements ts4, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static long r;
    public final View k;
    public boolean m;
    public boolean p;
    public long q;
    public final PriorityQueue l = new PriorityQueue(11, new vh(0));
    public final Choreographer n = Choreographer.getInstance();
    public final wh o = new wh();

    /* JADX WARN: Code duplicated, block: B:10:0x0040  */
    public xh(View view) {
        float refreshRate;
        this.k = view;
        if (r == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            r = (long) (1.0E9f / refreshRate);
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.p = true;
        }
    }

    @Override // com.aibrowser.runtime.ts4
    public final void a(ss4 ss4Var) {
        this.l.add(new qt4(1, ss4Var));
        if (this.m) {
            return;
        }
        this.m = true;
        this.k.post(this);
    }

    public final boolean b() {
        wh whVar = this.o;
        long jA = whVar.a();
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jA);
        boolean z = true;
        if (jA > 0) {
            PriorityQueue priorityQueue = this.l;
            Object objPeek = priorityQueue.peek();
            objPeek.getClass();
            if (!((qt4) objPeek).b().c(whVar)) {
                priorityQueue.poll();
                z = false;
            }
            whVar.a = false;
        }
        return z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.p) {
            this.q = j;
            this.k.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.p = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.p = false;
        this.k.removeCallbacks(this);
        this.n.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue priorityQueue = this.l;
        if (!priorityQueue.isEmpty() && this.m && this.p) {
            View view = this.k;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z = System.nanoTime() > (2 * r) + nanos;
                wh whVar = this.o;
                whVar.a = z;
                whVar.b = Math.max(this.q, nanos) + r;
                boolean zB = false;
                while (!priorityQueue.isEmpty() && !zB) {
                    if (whVar.a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            zB = b();
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } else {
                        zB = b();
                    }
                }
                if (zB) {
                    this.n.postFrameCallback(this);
                } else {
                    this.m = false;
                }
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", 0L);
                return;
            }
        }
        this.m = false;
    }
}
