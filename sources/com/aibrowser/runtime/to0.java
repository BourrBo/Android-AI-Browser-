package com.aibrowser.runtime;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class to0 extends ft2 {
    public final jl0 o;

    public to0(jl0 jl0Var) {
        this.o = jl0Var;
    }

    @Override // com.aibrowser.runtime.ft2
    public final void n(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        kt2 kt2VarL = l();
        jl0 jl0Var = this.o;
        Throwable thO = jl0Var.o(kt2VarL);
        if (jl0Var.x()) {
            oi1 oi1Var = (oi1) jl0Var.n;
            long j = oi1.r;
            loop0: while (true) {
                Object objectVolatile = mx.a.getObjectVolatile(oi1Var, j);
                nv5 nv5Var = he.d;
                if (qp2.o(objectVolatile, nv5Var)) {
                    do {
                        unsafe = mx.a;
                        if (unsafe.compareAndSwapObject(oi1Var, oi1.r, nv5Var, thO)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(oi1Var, j) == nv5Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = mx.a;
                        if (unsafe2.compareAndSwapObject(oi1Var, oi1.r, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(oi1Var, j) == objectVolatile);
                }
            }
        }
        jl0Var.q(thO);
        if (jl0Var.x()) {
            return;
        }
        jl0Var.m();
    }
}
