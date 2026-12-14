package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kc1 extends zr5 {
    @Override // com.aibrowser.runtime.s43
    public final um3 J() {
        return x0().J();
    }

    @Override // com.aibrowser.runtime.s43
    public final List m0() {
        return x0().m0();
    }

    @Override // com.aibrowser.runtime.s43
    public ui6 n0() {
        return x0().n0();
    }

    @Override // com.aibrowser.runtime.s43
    public final zi6 o0() {
        return x0().o0();
    }

    @Override // com.aibrowser.runtime.s43
    public boolean p0() {
        return x0().p0();
    }

    public abstract zr5 x0();

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public zr5 t0(x43 x43Var) {
        zr5 zr5VarX0 = x0();
        zr5VarX0.getClass();
        return z0(zr5VarX0);
    }

    public kc1 z0(zr5 zr5Var) {
        return new q04(zr5Var);
    }
}
