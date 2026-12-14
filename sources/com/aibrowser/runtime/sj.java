package com.aibrowser.runtime;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sj implements Choreographer.FrameCallback {
    public final /* synthetic */ jl0 k;
    public final /* synthetic */ k82 l;

    public sj(jl0 jl0Var, tj tjVar, k82 k82Var) {
        this.k = jl0Var;
        this.l = k82Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) throws ni1 {
        Object a65Var;
        try {
            a65Var = this.l.A(Long.valueOf(j));
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        this.k.resumeWith(a65Var);
    }
}
