package com.aibrowser.runtime;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nr1 extends h11 {
    public Uri k;
    public char[] l;
    public yu3 m;
    public /* synthetic */ Object n;
    public final /* synthetic */ rr1 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr1(rr1 rr1Var, h11 h11Var) {
        super(h11Var);
        this.o = rr1Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.o.a(null, null, this);
    }
}
