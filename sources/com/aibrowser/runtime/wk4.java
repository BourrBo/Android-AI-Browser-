package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wk4 implements Closeable {
    public final ga4 k;
    public final File l;
    public final bv3 m = new bv3();
    public final int n;

    public wk4(ga4 ga4Var, File file) {
        this.k = ga4Var;
        this.l = file;
        this.n = ga4Var.a().d().k.r0(ci0.L0, null, 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, int i2, h11 h11Var) throws Throwable {
        uk4 uk4Var;
        if (h11Var instanceof uk4) {
            uk4Var = (uk4) h11Var;
            int i3 = uk4Var.m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uk4Var.m = i3 - Integer.MIN_VALUE;
            } else {
                uk4Var = new uk4(this, h11Var);
            }
        } else {
            uk4Var = new uk4(this, h11Var);
        }
        Object objO0 = uk4Var.k;
        int i4 = uk4Var.m;
        if (i4 == 0) {
            et2.M(objO0);
            za1 za1Var = ui1.a;
            qa1 qa1Var = qa1.m;
            vk4 vk4Var = new vk4(this, i, i2, null);
            uk4Var.m = 1;
            objO0 = qp2.o0(qa1Var, vk4Var, uk4Var);
            e31 e31Var = e31.k;
            if (objO0 == e31Var) {
                return e31Var;
            }
        } else {
            if (i4 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(objO0);
        }
        objO0.getClass();
        return objO0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.k.close();
        this.l.delete();
    }
}
