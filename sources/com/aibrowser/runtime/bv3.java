package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bv3 extends zm5 implements yu3 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater u = AtomicReferenceFieldUpdater.newUpdater(bv3.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long v = mx.a.objectFieldOffset(bv3.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public bv3() {
        super(1);
        this.owner$volatile = he.M;
    }

    @Override // com.aibrowser.runtime.yu3
    public final Object a(g11 g11Var) {
        boolean zG = g();
        nm6 nm6Var = nm6.a;
        if (!zG) {
            jl0 jl0VarF0 = pj6.f0(vp2.n(g11Var));
            try {
                av3 av3Var = new av3(this, jl0VarF0);
                while (true) {
                    int andDecrement = zm5.q.getAndDecrement(this);
                    if (andDecrement <= this.k) {
                        if (andDecrement > 0) {
                            av3Var.g(nm6Var, this.l);
                            break;
                        }
                        if (d(av3Var)) {
                            break;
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

    @Override // com.aibrowser.runtime.yu3
    public final void b(Object obj) {
        while (this.f()) {
            Unsafe unsafe = mx.a;
            long j = v;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            nv5 nv5Var = he.M;
            if (objectVolatile != nv5Var) {
                if (objectVolatile != obj && obj != null) {
                    zu3.j("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    bv3 bv3Var = this;
                    if (mx.a.compareAndSwapObject(bv3Var, v, objectVolatile, nv5Var)) {
                        bv3Var.e();
                        return;
                    } else {
                        if (mx.a.getObjectVolatile(bv3Var, j) != objectVolatile) {
                            this = bv3Var;
                            break;
                        }
                        this = bv3Var;
                    }
                }
            }
        }
        lw.r("This mutex is not locked");
    }

    public final boolean f() {
        return Math.max(mx.a.getIntVolatile(this, zm5.r), 0) == 0;
    }

    public final boolean g() {
        bv3 bv3Var;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = zm5.r;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > this.k) {
                while (true) {
                    Unsafe unsafe2 = mx.a;
                    long j2 = zm5.r;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    int i = this.k;
                    if (intVolatile2 <= i) {
                        bv3Var = this;
                        break;
                    }
                    bv3 bv3Var2 = this;
                    bv3Var = bv3Var2;
                    if (unsafe2.compareAndSwapInt(bv3Var2, j2, intVolatile2, i)) {
                        break;
                    }
                    this = bv3Var;
                }
            } else {
                bv3Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(bv3Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(bv3Var, v, (Object) null);
                    return true;
                }
            }
            this = bv3Var;
        }
    }

    public final String toString() {
        return "Mutex@" + b91.z(this) + "[isLocked=" + f() + ",owner=" + mx.a.getObjectVolatile(this, v) + ']';
    }
}
