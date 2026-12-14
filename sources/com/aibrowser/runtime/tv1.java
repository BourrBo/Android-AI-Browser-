package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tv1 extends sv1 implements fc1 {
    public final Executor m;

    public tv1(Executor executor) {
        Method method;
        this.m = executor;
        Method method2 = iy0.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = iy0.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.aibrowser.runtime.fc1
    public final void H(long j, jl0 jl0Var) {
        Executor executor = this.m;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            j4 j4Var = new j4((byte) 8, this, jl0Var, false);
            u21 u21Var = jl0Var.o;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(j4Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                et2.k(u21Var, lh8.a("The task was rejected", e));
            }
        }
        if (scheduledFutureSchedule != null) {
            jl0Var.w(new dl0(scheduledFutureSchedule));
        } else {
            ia1.u.H(j, jl0Var);
        }
    }

    @Override // com.aibrowser.runtime.w21
    public final void c0(u21 u21Var, Runnable runnable) {
        try {
            this.m.execute(runnable);
        } catch (RejectedExecutionException e) {
            et2.k(u21Var, lh8.a("The task was rejected", e));
            za1 za1Var = ui1.a;
            qa1.m.c0(u21Var, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.m;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof tv1) && ((tv1) obj).m == this.m;
    }

    public final int hashCode() {
        return System.identityHashCode(this.m);
    }

    @Override // com.aibrowser.runtime.w21
    public final String toString() {
        return this.m.toString();
    }

    @Override // com.aibrowser.runtime.fc1
    public final gj1 w(long j, Runnable runnable, u21 u21Var) {
        Executor executor = this.m;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                et2.k(u21Var, lh8.a("The task was rejected", e));
            }
        }
        return scheduledFutureSchedule != null ? new fj1(scheduledFutureSchedule) : ia1.u.w(j, runnable, u21Var);
    }
}
