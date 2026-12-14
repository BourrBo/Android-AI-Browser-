package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.Engine;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k44 extends h11 {
    public yu3 k;
    public m44 l;
    public Engine m;
    public /* synthetic */ Object n;
    public final /* synthetic */ m44 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k44(m44 m44Var, h11 h11Var) {
        super(h11Var);
        this.o = m44Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.o.b(this);
    }
}
