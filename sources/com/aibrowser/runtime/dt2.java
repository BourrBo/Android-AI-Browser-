package com.aibrowser.runtime;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class dt2 extends kt2 {
    public final boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt2(bt2 bt2Var) {
        super(true);
        boolean z = true;
        O(bt2Var);
        Unsafe unsafe = mx.a;
        long j = kt2.l;
        uo0 uo0Var = (uo0) unsafe.getObjectVolatile(this, j);
        vo0 vo0Var = uo0Var instanceof vo0 ? (vo0) uo0Var : null;
        if (vo0Var == null) {
            z = false;
            break;
        }
        kt2 kt2VarL = vo0Var.l();
        while (!kt2VarL.F()) {
            uo0 uo0Var2 = (uo0) mx.a.getObjectVolatile(kt2VarL, j);
            vo0 vo0Var2 = uo0Var2 instanceof vo0 ? (vo0) uo0Var2 : null;
            if (vo0Var2 == null) {
                z = false;
                break;
            }
            kt2VarL = vo0Var2.l();
        }
        this.n = z;
    }

    @Override // com.aibrowser.runtime.kt2
    public final boolean F() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.kt2
    public final boolean H() {
        return true;
    }
}
