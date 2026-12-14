package com.aibrowser.runtime;

import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rh2 extends iy {
    public final /* synthetic */ sh2 n;

    public rh2(sh2 sh2Var) {
        this.n = sh2Var;
    }

    @Override // com.aibrowser.runtime.iy
    public final void j() {
        this.n.f(ju1.CANCEL);
        lh2 lh2Var = this.n.l;
        synchronized (lh2Var) {
            long j = lh2Var.y;
            long j2 = lh2Var.x;
            if (j < j2) {
                return;
            }
            lh2Var.x = j2 + 1;
            lh2Var.z = System.nanoTime() + 1000000000;
            o56.b(lh2Var.r, ps4.n(new StringBuilder(), lh2Var.m, " ping"), new s6(lh2Var, (byte) 25));
        }
    }

    public final void k() {
        if (i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
