package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ze4 extends h11 {
    public o82 k;
    public af4 l;
    public ng3 m;
    public Collection n;
    public Iterator o;
    public xf6 p;
    public int[] q;
    public Collection r;
    public Iterator s;
    public Collection t;
    public Collection u;
    public /* synthetic */ Object v;
    public final /* synthetic */ af4 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze4(af4 af4Var, h11 h11Var) {
        super(h11Var);
        this.w = af4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(null, this);
    }
}
