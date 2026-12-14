package com.aibrowser.runtime;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bh5 extends h11 {
    public xf5 k;
    public wf5 l;
    public Set m;
    public String n;
    public LinkedHashSet o;
    public String p;
    public Object q;
    public boolean r;
    public int s;
    public /* synthetic */ Object t;
    public final /* synthetic */ fh5 u;
    public int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh5(fh5 fh5Var, h11 h11Var) {
        super(h11Var);
        this.u = fh5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.v |= Integer.MIN_VALUE;
        return this.u.c(null, null, null, null, null, this);
    }
}
