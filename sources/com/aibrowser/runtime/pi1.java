package com.aibrowser.runtime;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pi1 extends pd5 {
    public static final /* synthetic */ long p = mx.a.objectFieldOffset(pi1.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // com.aibrowser.runtime.pd5, com.aibrowser.runtime.kt2
    public final void n(Object obj) throws ni1 {
        o(obj);
    }

    @Override // com.aibrowser.runtime.pd5, com.aibrowser.runtime.kt2
    public final void o(Object obj) throws ni1 {
        while (true) {
            Unsafe unsafe = mx.a;
            long j = p;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    he.g0(vp2.n(this.o), rl3.R(obj));
                    return;
                } else {
                    lw.r("Already resumed");
                    return;
                }
            }
            pi1 pi1Var = this;
            if (unsafe.compareAndSwapInt(pi1Var, j, 0, 2)) {
                return;
            } else {
                this = pi1Var;
            }
        }
    }
}
