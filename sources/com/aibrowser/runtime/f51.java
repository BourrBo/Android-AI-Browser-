package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class f51 extends h11 {
    public Serializable k;
    public Iterator l;
    public /* synthetic */ Object m;
    public final /* synthetic */ hq3 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f51(hq3 hq3Var, h11 h11Var) {
        super(h11Var);
        this.n = hq3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.o(null, null, this);
    }
}
