package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j95 extends h11 {
    public String k;
    public String l;
    public String m;
    public e46 n;
    public String o;
    public String p;
    public String q;
    public long r;
    public /* synthetic */ Object s;
    public final /* synthetic */ lc t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j95(lc lcVar, h11 h11Var) {
        super(h11Var);
        this.t = lcVar;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.s = obj;
        this.u |= Integer.MIN_VALUE;
        return this.t.y(null, null, this);
    }
}
