package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iv1 extends dv1 implements fc1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(iv1.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ long r;
    public static final /* synthetic */ long s;
    public static final /* synthetic */ long t;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = mx.a;
        t = unsafe.objectFieldOffset(iv1.class.getDeclaredField("_queue$volatile"));
        r = unsafe.objectFieldOffset(iv1.class.getDeclaredField("_delayed$volatile"));
        s = unsafe.objectFieldOffset(iv1.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // com.aibrowser.runtime.fc1
    public final void H(long j, jl0 jl0Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            ev1 ev1Var = new ev1(this, j2 + jNanoTime, jl0Var);
            t0(jNanoTime, ev1Var);
            jl0Var.w(new el0(ev1Var, (byte) 1));
        }
    }

    @Override // com.aibrowser.runtime.w21
    public final void c0(u21 u21Var, Runnable runnable) {
        n0(runnable);
    }

    @Override // com.aibrowser.runtime.dv1
    public final long l0() {
        Unsafe unsafe;
        iv1 iv1Var;
        Unsafe unsafe2;
        Runnable runnable;
        gv1 gv1Var;
        nv5 nv5Var = ds3.k;
        long j = t;
        if (!m0()) {
            o0();
            loop0: while (true) {
                unsafe = mx.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile == null) {
                    iv1Var = this;
                } else if (objectVolatile instanceof gi3) {
                    gi3 gi3Var = (gi3) objectVolatile;
                    Object objD = gi3Var.d();
                    if (objD != gi3.f) {
                        Runnable runnable2 = (Runnable) objD;
                        iv1Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    gi3 gi3VarC = gi3Var.c();
                    while (true) {
                        Unsafe unsafe3 = mx.a;
                        iv1Var = this;
                        if (unsafe3.compareAndSwapObject(iv1Var, t, objectVolatile, gi3VarC) || unsafe3.getObjectVolatile(iv1Var, j) != objectVolatile) {
                            break;
                        }
                        this = iv1Var;
                    }
                    this = iv1Var;
                } else {
                    iv1Var = this;
                    if (objectVolatile != nv5Var) {
                        do {
                            unsafe2 = mx.a;
                            if (unsafe2.compareAndSwapObject(iv1Var, t, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(iv1Var, j) == objectVolatile);
                        this = iv1Var;
                    }
                }
                unsafe2 = unsafe;
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            uw uwVar = iv1Var.o;
            if (((uwVar == null || uwVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(iv1Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof gi3) {
                        long longVolatile = unsafe2.getLongVolatile((gi3) objectVolatile2, gi3.h);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == nv5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                hv1 hv1Var = (hv1) unsafe.getObjectVolatile(iv1Var, r);
                if (hv1Var != null) {
                    synchronized (hv1Var) {
                        gv1[] gv1VarArr = hv1Var.a;
                        gv1Var = gv1VarArr != null ? gv1VarArr[0] : null;
                    }
                    if (gv1Var != null) {
                        long jNanoTime = gv1Var.k - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void n0(Runnable runnable) {
        o0();
        if (!p0(runnable)) {
            ia1.u.n0(runnable);
            return;
        }
        Thread threadQ0 = q0();
        if (Thread.currentThread() != threadQ0) {
            LockSupport.unpark(threadQ0);
        }
    }

    public final void o0() {
        gv1 gv1VarC;
        hv1 hv1Var = (hv1) mx.a.getObjectVolatile(this, r);
        if (hv1Var == null || hv1Var.b() == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (hv1Var) {
                try {
                    gv1[] gv1VarArr = hv1Var.a;
                    gv1VarC = null;
                    gv1 gv1Var = gv1VarArr != null ? gv1VarArr[0] : null;
                    if (gv1Var != null) {
                        if (jNanoTime - gv1Var.k >= 0 ? p0(gv1Var) : false) {
                            gv1VarC = hv1Var.c(0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (gv1VarC != null);
    }

    public final boolean p0(Runnable runnable) {
        while (true) {
            Unsafe unsafe = mx.a;
            Object objectVolatile = unsafe.getObjectVolatile(this, t);
            if (unsafe.getIntVolatile(this, s) == 1) {
                return false;
            }
            if (objectVolatile == null) {
                if (l8.w(this, runnable)) {
                    return true;
                }
            } else if (objectVolatile instanceof gi3) {
                gi3 gi3Var = (gi3) objectVolatile;
                int iA = gi3Var.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    l8.n(this, objectVolatile, gi3Var.c());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (objectVolatile == ds3.k) {
                    return false;
                }
                gi3 gi3Var2 = new gi3(8, true);
                gi3Var2.a((Runnable) objectVolatile);
                gi3Var2.a(runnable);
                if (l8.v(this, objectVolatile, gi3Var2)) {
                    return true;
                }
            }
        }
    }

    public abstract Thread q0();

    public final boolean r0() {
        uw uwVar = this.o;
        if (uwVar != null ? uwVar.isEmpty() : true) {
            Unsafe unsafe = mx.a;
            hv1 hv1Var = (hv1) unsafe.getObjectVolatile(this, r);
            if (hv1Var != null && hv1Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, t);
            if (objectVolatile != null) {
                if (objectVolatile instanceof gi3) {
                    long longVolatile = unsafe.getLongVolatile((gi3) objectVolatile, gi3.h);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == ds3.k) {
                }
            }
            return true;
        }
        return false;
    }

    public void s0(long j, gv1 gv1Var) {
        ia1.u.t0(j, gv1Var);
    }

    @Override // com.aibrowser.runtime.dv1
    public void shutdown() {
        gv1 gv1VarC;
        zc6.a.set(null);
        mx.a.putIntVolatile(this, s, 1);
        nv5 nv5Var = ds3.k;
        while (true) {
            Object objectVolatile = mx.a.getObjectVolatile(this, t);
            if (objectVolatile == null) {
                if (l8.u(this)) {
                    break;
                }
            } else if (objectVolatile instanceof gi3) {
                ((gi3) objectVolatile).b();
                break;
            } else {
                if (objectVolatile == nv5Var) {
                    break;
                }
                gi3 gi3Var = new gi3(8, true);
                gi3Var.a((Runnable) objectVolatile);
                if (l8.v(this, objectVolatile, gi3Var)) {
                    break;
                }
            }
        }
        while (l0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            hv1 hv1Var = (hv1) mx.a.getObjectVolatile(this, r);
            if (hv1Var == null) {
                return;
            }
            synchronized (hv1Var) {
                gv1VarC = hv1Var.b() > 0 ? hv1Var.c(0) : null;
            }
            if (gv1VarC == null) {
                return;
            } else {
                s0(jNanoTime, gv1VarC);
            }
        }
    }

    public final void t0(long j, gv1 gv1Var) {
        iv1 iv1Var;
        int iB;
        Unsafe unsafe;
        Thread threadQ0;
        long j2 = r;
        Unsafe unsafe2 = mx.a;
        if (unsafe2.getIntVolatile(this, s) == 1) {
            iv1Var = this;
            iB = 1;
        } else {
            hv1 hv1Var = (hv1) unsafe2.getObjectVolatile(this, j2);
            if (hv1Var == null) {
                hv1 hv1Var2 = new hv1();
                hv1Var2.c = j;
                while (true) {
                    unsafe = mx.a;
                    iv1Var = this;
                    if (unsafe.compareAndSwapObject(iv1Var, r, (Object) null, hv1Var2) || unsafe.getObjectVolatile(iv1Var, j2) != null) {
                        break;
                    } else {
                        this = iv1Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(iv1Var, j2);
                objectVolatile.getClass();
                hv1Var = (hv1) objectVolatile;
                unsafe2 = unsafe;
            } else {
                iv1Var = this;
            }
            iB = gv1Var.b(j, hv1Var, iv1Var);
        }
        if (iB != 0) {
            if (iB == 1) {
                iv1Var.s0(j, gv1Var);
                return;
            } else {
                if (iB == 2) {
                    return;
                }
                lw.r("unexpected result");
                return;
            }
        }
        hv1 hv1Var3 = (hv1) unsafe2.getObjectVolatile(iv1Var, j2);
        gv1 gv1Var2 = null;
        if (hv1Var3 != null) {
            synchronized (hv1Var3) {
                gv1[] gv1VarArr = hv1Var3.a;
                gv1Var2 = gv1VarArr != null ? gv1VarArr[0] : null;
            }
        }
        if (gv1Var2 != gv1Var || Thread.currentThread() == (threadQ0 = iv1Var.q0())) {
            return;
        }
        LockSupport.unpark(threadQ0);
    }
}
