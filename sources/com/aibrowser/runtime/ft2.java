package com.aibrowser.runtime;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ft2 extends di3 implements gj1, yj2 {
    public kt2 n;

    @Override // com.aibrowser.runtime.gj1
    public final void a() {
        ft2 ft2Var;
        Unsafe unsafe;
        long j;
        kt2 kt2VarL = l();
        while (true) {
            Object objK = kt2VarL.K();
            if (objK instanceof ft2) {
                if (objK != this) {
                    return;
                }
                bq1 bq1Var = t60.E;
                do {
                    unsafe = mx.a;
                    j = kt2.m;
                    if (unsafe.compareAndSwapObject(kt2VarL, j, objK, bq1Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(kt2VarL, j) == objK);
            } else {
                if (!(objK instanceof yj2) || ((yj2) objK).d() == null) {
                    return;
                }
                while (true) {
                    Object objH = this.h();
                    if (objH instanceof f45) {
                        return;
                    }
                    if (objH == this) {
                        return;
                    }
                    objH.getClass();
                    di3 di3Var = (di3) objH;
                    Unsafe unsafe2 = mx.a;
                    long j2 = di3.m;
                    f45 f45Var = (f45) unsafe2.getObjectVolatile(di3Var, j2);
                    if (f45Var == null) {
                        f45Var = new f45(di3Var);
                        unsafe2.putObjectVolatile(di3Var, j2, f45Var);
                    }
                    f45 f45Var2 = f45Var;
                    while (true) {
                        Unsafe unsafe3 = mx.a;
                        long j3 = di3.k;
                        ft2Var = this;
                        if (unsafe3.compareAndSwapObject(ft2Var, j3, objH, f45Var2)) {
                            di3Var.f();
                            return;
                        } else if (unsafe3.getObjectVolatile(ft2Var, j3) != objH) {
                            break;
                        } else {
                            this = ft2Var;
                        }
                    }
                    this = ft2Var;
                }
            }
        }
    }

    @Override // com.aibrowser.runtime.yj2
    public final boolean b() {
        return true;
    }

    @Override // com.aibrowser.runtime.yj2
    public final sz3 d() {
        return null;
    }

    public final kt2 l() {
        kt2 kt2Var = this.n;
        if (kt2Var != null) {
            return kt2Var;
        }
        qp2.m0("job");
        throw null;
    }

    public boolean m() {
        return true;
    }

    public abstract void n(Throwable th);

    @Override // com.aibrowser.runtime.di3
    public final String toString() {
        return getClass().getSimpleName() + '@' + b91.z(this) + "[job@" + b91.z(l()) + ']';
    }
}
