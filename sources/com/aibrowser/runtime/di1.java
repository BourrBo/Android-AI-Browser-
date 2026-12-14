package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class di1 extends a62 {
    public boolean l;
    public final /* synthetic */ li1 m;
    public final /* synthetic */ ei1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di1(ow5 ow5Var, li1 li1Var, ei1 ei1Var) {
        super(ow5Var);
        this.m = li1Var;
        this.n = ei1Var;
    }

    @Override // com.aibrowser.runtime.a62, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        if (this.l) {
            return;
        }
        this.l = true;
        li1 li1Var = this.m;
        ei1 ei1Var = this.n;
        synchronized (li1Var) {
            int i = ei1Var.h - 1;
            ei1Var.h = i;
            if (i == 0 && ei1Var.f) {
                li1Var.H(ei1Var);
            }
        }
    }
}
