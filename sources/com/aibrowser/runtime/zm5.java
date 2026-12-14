package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class zm5 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(zm5.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater n;
    public static final /* synthetic */ AtomicReferenceFieldUpdater o;
    public static final /* synthetic */ AtomicLongFieldUpdater p;
    public static final /* synthetic */ AtomicIntegerFieldUpdater q;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ long s;
    public static final /* synthetic */ long t;
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    public final int k;
    public final v5 l;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = mx.a;
        s = unsafe.objectFieldOffset(zm5.class.getDeclaredField("head$volatile"));
        n = AtomicLongFieldUpdater.newUpdater(zm5.class, "deqIdx$volatile");
        o = AtomicReferenceFieldUpdater.newUpdater(zm5.class, Object.class, "tail$volatile");
        t = unsafe.objectFieldOffset(zm5.class.getDeclaredField("tail$volatile"));
        p = AtomicLongFieldUpdater.newUpdater(zm5.class, "enqIdx$volatile");
        q = AtomicIntegerFieldUpdater.newUpdater(zm5.class, "_availablePermits$volatile");
        r = unsafe.objectFieldOffset(zm5.class.getDeclaredField("_availablePermits$volatile"));
    }

    public zm5(int i) {
        this.k = i;
        if (i <= 0) {
            lw.e(ps4.h(i, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i < 0) {
            lw.e(ps4.h(i, "The number of acquired permits should be in 0.."));
            throw null;
        }
        cn5 cn5Var = new cn5(0L, null, 2);
        this.head$volatile = cn5Var;
        this.tail$volatile = cn5Var;
        this._availablePermits$volatile = i;
        this.l = new v5(this, (byte) 3);
    }

    public final Object c(h11 h11Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i;
        do {
            atomicIntegerFieldUpdater = q;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i = this.k;
        } while (andDecrement > i);
        nm6 nm6Var = nm6.a;
        if (andDecrement <= 0) {
            jl0 jl0VarF0 = pj6.f0(vp2.n(h11Var));
            try {
                if (!d(jl0VarF0)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i) {
                            if (andDecrement2 > 0) {
                                jl0VarF0.g(nm6Var, this.l);
                                break;
                            }
                            if (d(jl0VarF0)) {
                                break;
                            }
                        }
                    }
                }
                Object objP = jl0VarF0.p();
                e31 e31Var = e31.k;
                if (objP != e31Var) {
                    objP = nm6Var;
                }
                if (objP == e31Var) {
                    return objP;
                }
            } catch (Throwable th) {
                jl0VarF0.A();
                throw th;
            }
        }
        return nm6Var;
    }

    public final boolean d(ut6 ut6Var) {
        Object objK;
        long j;
        cn5 cn5Var;
        Unsafe unsafe = mx.a;
        long j2 = t;
        cn5 cn5Var2 = (cn5) unsafe.getObjectVolatile(this, j2);
        long andIncrement = p.getAndIncrement(this);
        xm5 xm5Var = xm5.r;
        long j3 = andIncrement / ((long) bn5.f);
        loop0: while (true) {
            objK = qp2.K(cn5Var2, j3, xm5Var);
            if (hq2.B(objK)) {
                break;
            }
            yj5 yj5VarX = hq2.x(objK);
            while (true) {
                yj5 yj5Var = (yj5) mx.a.getObjectVolatile(this, j2);
                j = j2;
                cn5Var = cn5Var2;
                if (yj5Var.n >= yj5VarX.n) {
                    break loop0;
                }
                if (!yj5VarX.j()) {
                    break;
                }
                if (gt2.t(this, yj5Var, yj5VarX)) {
                    if (!yj5Var.f()) {
                        break loop0;
                    }
                    yj5Var.e();
                    break loop0;
                }
                if (yj5VarX.f()) {
                    yj5VarX.e();
                }
                cn5Var2 = cn5Var;
                j2 = j;
            }
            cn5Var2 = cn5Var;
            j2 = j;
        }
        cn5 cn5Var3 = (cn5) hq2.x(objK);
        AtomicReferenceArray atomicReferenceArray = cn5Var3.q;
        int i = (int) (andIncrement % ((long) bn5.f));
        if (gt2.x(atomicReferenceArray, i, ut6Var)) {
            ut6Var.a(cn5Var3, i);
            return true;
        }
        if (!gt2.y(atomicReferenceArray, i, bn5.b, bn5.c)) {
            return false;
        }
        ((il0) ut6Var).g(nm6.a, this.l);
        return true;
    }

    public final void e() {
        Object objK;
        boolean zG;
        do {
            int andIncrement = q.getAndIncrement(this);
            int i = this.k;
            if (andIncrement >= i) {
                while (true) {
                    Unsafe unsafe = mx.a;
                    long j = r;
                    int intVolatile = unsafe.getIntVolatile(this, j);
                    int i2 = this.k;
                    if (intVolatile <= i2) {
                        break;
                    }
                    zm5 zm5Var = this;
                    if (unsafe.compareAndSwapInt(zm5Var, j, intVolatile, i2)) {
                        break;
                    } else {
                        this = zm5Var;
                    }
                }
                zu3.d(i, "The number of released permits cannot be greater than ");
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = mx.a;
            long j2 = s;
            cn5 cn5Var = (cn5) unsafe2.getObjectVolatile(this, j2);
            long andIncrement2 = n.getAndIncrement(this);
            long j3 = andIncrement2 / ((long) bn5.f);
            ym5 ym5Var = ym5.r;
            while (true) {
                objK = qp2.K(cn5Var, j3, ym5Var);
                if (!hq2.B(objK)) {
                    yj5 yj5VarX = hq2.x(objK);
                    while (true) {
                        yj5 yj5Var = (yj5) mx.a.getObjectVolatile(this, j2);
                        if (yj5Var.n >= yj5VarX.n) {
                            break;
                        }
                        if (!yj5VarX.j()) {
                            break;
                        }
                        if (gt2.A(this, yj5Var, yj5VarX)) {
                            if (!yj5Var.f()) {
                                break;
                            }
                            yj5Var.e();
                            break;
                        } else if (yj5VarX.f()) {
                            yj5VarX.e();
                        }
                    }
                } else {
                    break;
                }
            }
            cn5 cn5Var2 = (cn5) hq2.x(objK);
            AtomicReferenceArray atomicReferenceArray = cn5Var2.q;
            cn5Var2.a();
            zG = false;
            int i3 = 0;
            zG = false;
            zG = false;
            if (cn5Var2.n <= j3) {
                int i4 = (int) (andIncrement2 % ((long) bn5.f));
                Object andSet = atomicReferenceArray.getAndSet(i4, bn5.b);
                if (andSet == null) {
                    int i5 = bn5.a;
                    while (true) {
                        if (i3 >= i5) {
                            zG = !gt2.y(atomicReferenceArray, i4, bn5.b, bn5.d);
                            break;
                        } else {
                            if (atomicReferenceArray.get(i4) == bn5.c) {
                                zG = true;
                                break;
                            }
                            i3++;
                        }
                    }
                } else if (andSet != bn5.e) {
                    boolean z = andSet instanceof il0;
                    nm6 nm6Var = nm6.a;
                    if (z) {
                        il0 il0Var = (il0) andSet;
                        nv5 nv5VarK = il0Var.k(nm6Var, this.l);
                        if (nv5VarK != null) {
                            il0Var.r(nv5VarK);
                            zG = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof fk5)) {
                            lw.i("unexpected: ", andSet);
                            return;
                        }
                        zG = ((ek5) ((fk5) andSet)).g(this, nm6Var);
                    }
                }
            }
        } while (!zG);
    }
}
