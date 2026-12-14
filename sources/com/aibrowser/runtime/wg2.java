package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wg2 implements ow5 {
    public final zh2 k;
    public final b62 l;
    public boolean m;
    public final /* synthetic */ bh2 n;

    public wg2(bh2 bh2Var, zh2 zh2Var) {
        zh2Var.getClass();
        this.n = bh2Var;
        this.k = zh2Var;
        this.l = new b62(((oz4) bh2Var.c.m).k.e());
    }

    public final void a(he2 he2Var) {
        r34 r34Var;
        sr8 sr8Var;
        he2Var.getClass();
        bh2 bh2Var = this.n;
        byte b = bh2Var.d;
        if (b == 6) {
            return;
        }
        if (b != 5) {
            throw new IllegalStateException("state: " + ((int) bh2Var.d));
        }
        b62 b62Var = this.l;
        be6 be6Var = b62Var.e;
        b62Var.e = be6.d;
        be6Var.a();
        be6Var.b();
        bh2Var.d = (byte) 6;
        if (he2Var.size() <= 0 || (r34Var = bh2Var.a) == null || (sr8Var = r34Var.j) == null) {
            return;
        }
        uh2.b(sr8Var, this.k, he2Var);
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.ow5
    public long l(id0 id0Var, long j) throws IOException {
        bh2 bh2Var = this.n;
        id0Var.getClass();
        try {
            return ((oz4) bh2Var.c.m).l(id0Var, j);
        } catch (IOException e) {
            bh2Var.b.f();
            a(bh2.f);
            throw e;
        }
    }
}
