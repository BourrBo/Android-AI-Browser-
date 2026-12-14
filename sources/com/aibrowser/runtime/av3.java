package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class av3 implements il0, ut6 {
    public final jl0 k;
    public final /* synthetic */ bv3 l;

    public av3(bv3 bv3Var, jl0 jl0Var) {
        this.l = bv3Var;
        this.k = jl0Var;
    }

    @Override // com.aibrowser.runtime.ut6
    public final void a(yj5 yj5Var, int i) {
        this.k.a(yj5Var, i);
    }

    @Override // com.aibrowser.runtime.il0
    public final void g(Object obj, p82 p82Var) throws ni1 {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bv3.u;
        bv3 bv3Var = this.l;
        atomicReferenceFieldUpdater.set(bv3Var, null);
        rm1 rm1Var = new rm1(bv3Var, this, (byte) 13);
        jl0 jl0Var = this.k;
        jl0Var.B((nm6) obj, jl0Var.m, new z50(rm1Var, (byte) 10));
    }

    @Override // com.aibrowser.runtime.g11
    public final u21 getContext() {
        return this.k.o;
    }

    @Override // com.aibrowser.runtime.il0
    public final nv5 k(Object obj, p82 p82Var) {
        bv3 bv3Var = this.l;
        z50 z50Var = new z50(bv3Var, this);
        nv5 nv5VarK = this.k.k((nm6) obj, z50Var);
        if (nv5VarK != null) {
            bv3.u.set(bv3Var, null);
        }
        return nv5VarK;
    }

    @Override // com.aibrowser.runtime.il0
    public final boolean q(Throwable th) {
        return this.k.q(th);
    }

    @Override // com.aibrowser.runtime.il0
    public final void r(Object obj) throws ni1 {
        this.k.r(obj);
    }

    @Override // com.aibrowser.runtime.g11
    public final void resumeWith(Object obj) throws ni1 {
        this.k.resumeWith(obj);
    }
}
