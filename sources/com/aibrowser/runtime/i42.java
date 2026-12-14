package com.aibrowser.runtime;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class i42 implements g42 {
    public final tf a;
    public final gm2 b;

    public i42(wz7 wz7Var, tf tfVar) {
        gm2 gm2Var = j42.a;
        l42 l42Var = m42.a;
        od2 od2Var = ti1.a;
        l42Var.getClass();
        qp2.j(t60.L(l42Var, od2Var).T(iq1.k).T(new y16(null)));
        new hq3((byte) 16);
        this.a = tfVar;
        this.b = gm2Var;
        new b6(this, (byte) 9);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097 A[Catch: Exception -> 0x009f, TRY_ENTER, TryCatch #1 {Exception -> 0x009f, blocks: (B:27:0x0042, B:29:0x004a, B:32:0x004f, B:34:0x0053, B:39:0x006f, B:55:0x0097, B:56:0x009e, B:35:0x005c, B:37:0x0060, B:38:0x006b), top: B:64:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final uk6 a(tk6 tk6Var) {
        Typeface typefaceC;
        Object objRemove;
        gm2 gm2Var = this.b;
        synchronized (((lr0) gm2Var.k)) {
            try {
                uk6 uk6Var = (uk6) ((rj3) gm2Var.l).c(tk6Var);
                uk6 uk6Var2 = null;
                if (uk6Var != null) {
                    if (uk6Var.l) {
                        return uk6Var;
                    }
                    rj3 rj3Var = (rj3) gm2Var.l;
                    synchronized (rj3Var.c) {
                        objRemove = rj3Var.b.a.remove(tk6Var);
                        if (objRemove != null) {
                            rj3Var.d--;
                        }
                    }
                    if (objRemove != null) {
                        rj3Var.b(tk6Var, objRemove, null);
                    }
                }
                try {
                    h42 h42Var = tk6Var.a;
                    int i = tk6Var.c;
                    k52 k52Var = tk6Var.b;
                    if (h42Var == null || (h42Var instanceof ma1)) {
                        typefaceC = wz7.c(null, k52Var, i);
                    } else {
                        if (!(h42Var instanceof ya2)) {
                            if (h42Var instanceof og3) {
                                typefaceC = ((og3) h42Var).a().t();
                            }
                            if (uk6Var2 != null) {
                                throw new IllegalStateException("Could not load font");
                            }
                            synchronized (((lr0) gm2Var.k)) {
                                if (((rj3) gm2Var.l).c(tk6Var) == null && uk6Var2.l) {
                                    ((rj3) gm2Var.l).d(tk6Var, uk6Var2);
                                }
                            }
                            return uk6Var2;
                        }
                        typefaceC = wz7.c(((ya2) h42Var).f, k52Var, i);
                    }
                    uk6Var2 = new uk6(typefaceC);
                    if (uk6Var2 != null) {
                        throw new IllegalStateException("Could not load font");
                    }
                    synchronized (((lr0) gm2Var.k)) {
                        if (((rj3) gm2Var.l).c(tk6Var) == null) {
                            ((rj3) gm2Var.l).d(tk6Var, uk6Var2);
                        }
                        return uk6Var2;
                    }
                } catch (Exception e) {
                    throw new IllegalStateException("Could not load font", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final uk6 b(h42 h42Var, k52 k52Var, int i, int i2) {
        int i3 = this.a.k;
        return a(new tk6(h42Var, (i3 == 0 || i3 == Integer.MAX_VALUE) ? k52Var : new k52(et2.o(k52Var.k + i3, 1, 1000)), i, i2, null));
    }
}
