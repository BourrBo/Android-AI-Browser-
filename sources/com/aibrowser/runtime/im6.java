package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class im6 {
    public gm2 a;
    public gm2 b;
    public int c;
    public Long d;
    public boolean e;

    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    public final void a(bb6 bb6Var) {
        gm2 gm2Var;
        bb6 bb6Var2;
        this.e = false;
        gm2 gm2Var2 = this.a;
        if (qp2.o(bb6Var, gm2Var2 != null ? (bb6) gm2Var2.l : null)) {
            return;
        }
        String str = bb6Var.a.l;
        gm2 gm2Var3 = this.a;
        boolean zO = qp2.o(str, (gm2Var3 == null || (bb6Var2 = (bb6) gm2Var3.l) == null) ? null : bb6Var2.a.l);
        gm2 gm2Var4 = this.a;
        if (zO) {
            if (gm2Var4 != null) {
                gm2Var4.l = bb6Var;
                return;
            }
            return;
        }
        this.a = new gm2(gm2Var4, bb6Var);
        this.b = null;
        int length = bb6Var.a.l.length() + this.c;
        this.c = length;
        if (length > 100000) {
            gm2 gm2Var5 = this.a;
            if ((gm2Var5 != null ? (gm2) gm2Var5.k : null) == null) {
                return;
            }
            while (true) {
                if (gm2Var5 == null) {
                    gm2Var = null;
                } else {
                    gm2 gm2Var6 = (gm2) gm2Var5.k;
                    if (gm2Var6 != null) {
                        gm2Var = (gm2) gm2Var6.k;
                    } else {
                        gm2Var = null;
                    }
                }
                if (gm2Var == null) {
                    break;
                } else {
                    gm2Var5 = (gm2) gm2Var5.k;
                }
            }
            if (gm2Var5 != null) {
                gm2Var5.k = null;
            }
        }
    }
}
