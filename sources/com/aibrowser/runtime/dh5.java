package com.aibrowser.runtime;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dh5 extends h11 {
    public List k;
    public xf5 l;
    public String m;
    public LinkedHashSet n;
    public String o;
    public String p;
    public String q;
    public Set r;
    public /* synthetic */ Object s;
    public final /* synthetic */ fh5 t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh5(fh5 fh5Var, h11 h11Var) {
        super(h11Var);
        this.t = fh5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.s = obj;
        this.u |= Integer.MIN_VALUE;
        return this.t.f(null, this);
    }
}
