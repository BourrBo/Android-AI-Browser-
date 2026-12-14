package com.aibrowser.runtime;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class di3 {
    public static final /* synthetic */ long k;
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = mx.a;
        k = unsafe.objectFieldOffset(di3.class.getDeclaredField("_next$volatile"));
        l = unsafe.objectFieldOffset(di3.class.getDeclaredField("_prev$volatile"));
        m = unsafe.objectFieldOffset(di3.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean e(di3 di3Var, int i) {
        di3 di3Var2;
        di3 di3Var3;
        while (true) {
            di3 di3VarJ = this.j();
            if (di3VarJ instanceof ef3) {
                return (((ef3) di3VarJ).n & i) == 0 && di3VarJ.e(di3Var, i);
            }
            Unsafe unsafe = mx.a;
            unsafe.putObjectVolatile(di3Var, l, di3VarJ);
            long j = k;
            unsafe.putObjectVolatile(di3Var, j, this);
            while (true) {
                Unsafe unsafe2 = mx.a;
                di3Var2 = this;
                di3Var3 = di3Var;
                if (unsafe2.compareAndSwapObject(di3VarJ, k, di3Var2, di3Var3)) {
                    di3Var3.g(di3Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(di3VarJ, j) != di3Var2) {
                    break;
                }
                this = di3Var2;
                di3Var = di3Var3;
            }
            this = di3Var2;
            di3Var = di3Var3;
        }
    }

    public final di3 f() {
        while (true) {
            Unsafe unsafe = mx.a;
            long j = l;
            di3 di3Var = (di3) unsafe.getObjectVolatile(this, j);
            di3 di3Var2 = null;
            di3 di3Var3 = di3Var;
            while (true) {
                if (di3Var3 == null) {
                    zu3.c();
                    return null;
                }
                Unsafe unsafe2 = mx.a;
                long j2 = k;
                Object objectVolatile = unsafe2.getObjectVolatile(di3Var3, j2);
                if (objectVolatile == this) {
                    if (di3Var != di3Var3) {
                        while (true) {
                            Unsafe unsafe3 = mx.a;
                            di3 di3Var4 = this;
                            boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(di3Var4, l, di3Var, di3Var3);
                            di3 di3Var5 = di3Var;
                            this = di3Var4;
                            if (!zCompareAndSwapObject) {
                                if (unsafe3.getObjectVolatile(this, j) != di3Var5) {
                                    break;
                                }
                                this = this;
                                di3Var = di3Var5;
                            }
                        }
                    }
                    return di3Var3;
                }
                di3Var = di3Var;
                this = this;
                if (this.k()) {
                    return null;
                }
                if (!(objectVolatile instanceof f45)) {
                    objectVolatile.getClass();
                    di3Var2 = di3Var3;
                    di3Var3 = (di3) objectVolatile;
                } else if (di3Var2 != null) {
                    di3 di3Var6 = ((f45) objectVolatile).a;
                    while (true) {
                        di3 di3Var7 = di3Var3;
                        Unsafe unsafe4 = mx.a;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(di3Var2, k, di3Var7, di3Var6);
                        di3Var3 = di3Var7;
                        if (zCompareAndSwapObject2) {
                            di3Var3 = di3Var2;
                            di3Var2 = null;
                            break;
                        }
                        if (unsafe4.getObjectVolatile(di3Var2, j2) != di3Var3) {
                            break;
                        }
                    }
                } else {
                    if (di3Var3 == null) {
                        zu3.c();
                        return null;
                    }
                    di3Var3 = (di3) unsafe2.getObjectVolatile(di3Var3, j);
                }
            }
            this = this;
        }
    }

    public final void g(di3 di3Var) {
        di3 di3Var2;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = l;
            di3 di3Var3 = (di3) unsafe.getObjectVolatile(di3Var, j);
            if (this.h() != di3Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = mx.a;
                di3Var2 = this;
                di3 di3Var4 = di3Var;
                if (unsafe2.compareAndSwapObject(di3Var4, l, di3Var3, di3Var2)) {
                    if (di3Var2.k()) {
                        di3Var4.f();
                        return;
                    }
                    return;
                } else {
                    di3Var = di3Var4;
                    if (unsafe2.getObjectVolatile(di3Var4, j) != di3Var3) {
                        break;
                    } else {
                        this = di3Var2;
                    }
                }
            }
            this = di3Var2;
        }
    }

    public final Object h() {
        return mx.a.getObjectVolatile(this, k);
    }

    public final di3 i() {
        Object objH = h();
        f45 f45Var = objH instanceof f45 ? (f45) objH : null;
        if (f45Var != null) {
            return f45Var.a;
        }
        objH.getClass();
        return (di3) objH;
    }

    public final di3 j() {
        di3 di3VarF = f();
        if (di3VarF != null) {
            return di3VarF;
        }
        Unsafe unsafe = mx.a;
        long j = l;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            di3 di3Var = (di3) objectVolatile;
            if (!di3Var.k()) {
                return di3Var;
            }
            objectVolatile = mx.a.getObjectVolatile(di3Var, j);
        }
    }

    public boolean k() {
        return h() instanceof f45;
    }

    public String toString() {
        return new n73(this) + '@' + b91.z(this);
    }
}
