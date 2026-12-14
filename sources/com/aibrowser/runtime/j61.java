package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class j61 extends h11 {
    public boolean k;
    public Object l;
    public m15 m;
    public Serializable n;
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ o61 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j61(o61 o61Var, h11 h11Var) {
        super(h11Var);
        this.q = o61Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.h(false, this);
    }
}
