package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ys6 implements z45, va1 {
    public final zz4 k;
    public final yi2 l;
    public final bb2 m;
    public final rd3 n;
    public final bt2 o;

    public ys6(zz4 zz4Var, yi2 yi2Var, bb2 bb2Var, rd3 rd3Var, bt2 bt2Var) {
        this.k = zz4Var;
        this.l = yi2Var;
        this.m = bb2Var;
        this.n = rd3Var;
        this.o = bt2Var;
    }

    @Override // com.aibrowser.runtime.z45
    public final void a() {
        bb2 bb2Var = this.m;
        if (bb2Var.getView().isAttachedToWindow()) {
            return;
        }
        zs6 zs6VarF = kb8.f(bb2Var.getView());
        ys6 ys6Var = zs6VarF.m;
        if (ys6Var != null) {
            rd3 rd3Var = ys6Var.n;
            ys6Var.o.a(null);
            bb2 bb2Var2 = ys6Var.m;
            if (bb2Var2 != null && rd3Var != null) {
                rd3Var.f(bb2Var2);
            }
            if (rd3Var != null) {
                rd3Var.f(ys6Var);
            }
        }
        zs6VarF.m = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // com.aibrowser.runtime.z45
    public final Object c(yz4 yz4Var) {
        rd3 rd3Var = this.n;
        return rd3Var != null ? tp8.a(rd3Var, yz4Var) : nm6.a;
    }

    @Override // com.aibrowser.runtime.va1
    public final void onDestroy(od3 od3Var) {
        zs6 zs6VarF = kb8.f(this.m.getView());
        synchronized (zs6VarF) {
            try {
                vx5 vx5Var = zs6VarF.l;
                if (vx5Var != null) {
                    vx5Var.a(null);
                }
                kb2 kb2Var = kb2.k;
                za1 za1Var = ui1.a;
                zs6VarF.l = qp2.U(kb2Var, mk3.a.p, null, new sk((byte) 10, null, zs6VarF), 2);
                zs6VarF.k = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.aibrowser.runtime.z45
    public final void start() {
        rd3 rd3Var = this.n;
        if (rd3Var != null) {
            rd3Var.a(this);
        }
        bb2 bb2Var = this.m;
        if (bb2Var != null && rd3Var != null) {
            rd3Var.f(bb2Var);
            rd3Var.a(bb2Var);
        }
        zs6 zs6VarF = kb8.f(bb2Var.getView());
        ys6 ys6Var = zs6VarF.m;
        if (ys6Var != null) {
            rd3 rd3Var2 = ys6Var.n;
            ys6Var.o.a(null);
            bb2 bb2Var2 = ys6Var.m;
            if (bb2Var2 != null && rd3Var2 != null) {
                rd3Var2.f(bb2Var2);
            }
            if (rd3Var2 != null) {
                rd3Var2.f(ys6Var);
            }
        }
        zs6VarF.m = this;
    }
}
