package com.aibrowser.runtime;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ia1 extends iv1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final ia1 u;
    public static final long v;

    static {
        Long l;
        ia1 ia1Var = new ia1();
        u = ia1Var;
        ia1Var.k0(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        v = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // com.aibrowser.runtime.iv1
    public final void n0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.n0(runnable);
    }

    @Override // com.aibrowser.runtime.iv1
    public final Thread q0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "com.aibrowser.runtime.ia1");
                _thread = thread;
                thread.setContextClassLoader(u.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zc6.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    u0();
                    if (r0()) {
                        return;
                    }
                    q0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jL0 = l0();
                    if (jL0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = v + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            u0();
                            if (r0()) {
                                return;
                            }
                            q0();
                            return;
                        }
                        if (jL0 > j2) {
                            jL0 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jL0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            u0();
                            if (r0()) {
                                return;
                            }
                            q0();
                            return;
                        }
                        LockSupport.parkNanos(this, jL0);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            u0();
            if (!r0()) {
                q0();
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.iv1
    public final void s0(long j, gv1 gv1Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // com.aibrowser.runtime.iv1, com.aibrowser.runtime.dv1
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // com.aibrowser.runtime.w21
    public final String toString() {
        return "DefaultExecutor";
    }

    public final synchronized void u0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = mx.a;
            unsafe.putObjectVolatile(this, iv1.t, (Object) null);
            unsafe.putObjectVolatile(this, iv1.r, (Object) null);
            notifyAll();
        }
    }

    @Override // com.aibrowser.runtime.fc1
    public final gj1 w(long j, Runnable runnable, u21 u21Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return yz3.k;
        }
        long jNanoTime = System.nanoTime();
        fv1 fv1Var = new fv1(j2 + jNanoTime, runnable);
        t0(jNanoTime, fv1Var);
        return fv1Var;
    }
}
