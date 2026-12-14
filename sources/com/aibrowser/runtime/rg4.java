package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rg4 extends h11 {
    public List k;
    public mg3 l;
    public mg3 m;
    public ue2 n;
    public ig4 o;
    public ue2 p;
    public ig4 q;
    public int r;
    public int s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ sb3 v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg4(sb3 sb3Var, h11 h11Var) {
        super(h11Var);
        this.v = sb3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Integer.MIN_VALUE;
        return this.v.a(null, 0, 0, false, null, null, null, this);
    }
}
