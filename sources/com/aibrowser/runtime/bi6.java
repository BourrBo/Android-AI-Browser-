package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bi6 implements Closeable {
    public final ky4 k;
    public final int l;
    public final long[] m;

    public bi6(File file) throws IOException {
        ky4 ky4Var = new ky4(file);
        this.k = ky4Var;
        if (!new String(ky4Var.j(4), io0.d).equals("ttcf")) {
            lw.u("Missing TTC header");
            throw null;
        }
        float fM = ky4Var.m();
        int iH = (int) ky4Var.H();
        this.l = iH;
        if (iH <= 0 || iH > 1024) {
            lw.u(ps4.h(iH, "Invalid number of fonts "));
            throw null;
        }
        this.m = new long[iH];
        for (int i = 0; i < this.l; i++) {
            this.m[i] = ky4Var.H();
        }
        if (fM >= 2.0f) {
            ky4Var.J();
            ky4Var.J();
            ky4Var.J();
        }
    }

    public final ci6 a(int i) throws IOException {
        long[] jArr = this.m;
        long j = jArr[i];
        ky4 ky4Var = this.k;
        ky4Var.seek(j);
        a46 q14Var = new String(ky4Var.j(4), io0.d).equals("OTTO") ? new q14(false, true) : new a46(false, true);
        ky4Var.seek(jArr[i]);
        return q14Var.b(new x36(ky4Var));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.k.close();
    }
}
