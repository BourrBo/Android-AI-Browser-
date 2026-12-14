package com.aibrowser.runtime;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u24 extends h11 {
    public String k;
    public String l;
    public String m;
    public File n;
    public oz5 o;
    public l24 p;
    public /* synthetic */ Object q;
    public final /* synthetic */ oz5 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u24(oz5 oz5Var, h11 h11Var) {
        super(h11Var);
        this.r = oz5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.F(null, null, null, this);
    }
}
