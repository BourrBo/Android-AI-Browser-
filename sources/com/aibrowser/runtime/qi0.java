package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qi0 implements Closeable, Flushable {
    public final li1 k;

    public qi0(File file) {
        vx2 vx2Var = ty1.k;
        String str = pj4.l;
        pj4 pj4VarG0 = zs8.G0(file);
        vx2Var.getClass();
        p56 p56Var = p56.l;
        p56Var.getClass();
        this.k = new li1(vx2Var, pj4VarG0, p56Var);
    }

    public final void a(t45 t45Var) {
        t45Var.getClass();
        li1 li1Var = this.k;
        String strA = ta8.a(t45Var.a);
        synchronized (li1Var) {
            strA.getClass();
            li1Var.m();
            li1Var.a();
            li1.L(strA);
            ei1 ei1Var = (ei1) li1Var.s.get(strA);
            if (ei1Var == null) {
                return;
            }
            li1Var.H(ei1Var);
            if (li1Var.q <= li1Var.m) {
                li1Var.y = false;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.k.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.k.flush();
    }
}
