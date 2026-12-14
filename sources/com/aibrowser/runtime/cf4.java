package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cf4 extends h11 {
    public o82 k;
    public Collection l;
    public Iterator m;
    public Collection n;
    public /* synthetic */ Object o;
    public final /* synthetic */ df4 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf4(df4 df4Var, h11 h11Var) {
        super(h11Var);
        this.p = df4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.a(null, this);
    }
}
