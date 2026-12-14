package com.aibrowser.runtime;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zv6 {
    public final mw6 a;
    public qm2[] b;
    public final Rect[][] c;
    public final Rect[][] d;

    public zv6(mw6 mw6Var) {
        this.c = new Rect[10][];
        this.d = new Rect[10][];
        this.a = mw6Var;
        c(mw6Var);
    }

    public final void a() {
        qm2[] qm2VarArr = this.b;
        if (qm2VarArr != null) {
            qm2 qm2VarI = qm2VarArr[0];
            qm2 qm2VarI2 = qm2VarArr[1];
            mw6 mw6Var = this.a;
            if (qm2VarI2 == null) {
                qm2VarI2 = mw6Var.a.i(2);
            }
            if (qm2VarI == null) {
                qm2VarI = mw6Var.a.i(1);
            }
            h(qm2.a(qm2VarI, qm2VarI2));
            qm2 qm2Var = this.b[ip2.v(16)];
            if (qm2Var != null) {
                g(qm2Var);
            }
            qm2 qm2Var2 = this.b[ip2.v(32)];
            if (qm2Var2 != null) {
                e(qm2Var2);
            }
            qm2 qm2Var3 = this.b[ip2.v(64)];
            if (qm2Var3 != null) {
                i(qm2Var3);
            }
        }
    }

    public abstract mw6 b();

    public void c(mw6 mw6Var) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> listF = mw6Var.a.f(i);
            int iV = ip2.v(i);
            this.c[iV] = (Rect[]) listF.toArray(new Rect[listF.size()]);
            if (i != 8) {
                List<Rect> listG = mw6Var.a.g(i);
                this.d[iV] = (Rect[]) listG.toArray(new Rect[listG.size()]);
            }
        }
    }

    public void d(int i, qm2 qm2Var) {
        if (this.b == null) {
            this.b = new qm2[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[ip2.v(i2)] = qm2Var;
            }
        }
    }

    public abstract void e(qm2 qm2Var);

    public abstract void f(qm2 qm2Var);

    public abstract void g(qm2 qm2Var);

    public abstract void h(qm2 qm2Var);

    public abstract void i(qm2 qm2Var);

    public zv6() {
        this(new mw6((mw6) null));
    }
}
