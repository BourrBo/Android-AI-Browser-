package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class id4 implements hi0, z94 {
    public final /* synthetic */ byte k;
    public th0 l;

    public id4(byte b) {
        this.k = b;
        switch (b) {
            case 2:
                break;
            default:
                ki0 ki0Var = new ki0(sd5.d());
                this.l = ki0Var;
                ki0Var.B0(ci0.Z4, ci0.T3.k);
                ki0Var.y0(ci0.U3, 1);
                new HashMap();
                ki0Var.z0(ci0.k4, new vh0());
                break;
        }
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        switch (this.k) {
            case 0:
                return (ki0) this.l;
            case 1:
                return (ki0) this.l;
            default:
                return (rh0) this.l;
        }
    }

    @Override // com.aibrowser.runtime.z94
    public sl3 c() {
        return sl3.d(((ki0) this.l).l0(ci0.b3));
    }

    @Override // com.aibrowser.runtime.z94
    public vc4 d() {
        th0 th0VarL0 = ((ki0) this.l).l0(ci0.R);
        if (th0VarL0 instanceof rh0) {
            return new vc4((rh0) th0VarL0);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.z94
    public InputStream e() {
        return ((ki0) this.l).F0(o91.b);
    }

    @Override // com.aibrowser.runtime.z94
    public wc4 f() {
        th0 th0VarL0 = ((ki0) this.l).l0(ci0.k4);
        if (th0VarL0 instanceof vh0) {
            return new wc4((vh0) th0VarL0);
        }
        return null;
    }

    public ai0 g() {
        ki0 ki0Var = (ki0) this.l;
        ki0Var.getClass();
        return ki0Var.F0(o91.b);
    }

    public List h() {
        ki0 ki0Var = (ki0) this.l;
        ki0Var.getClass();
        ci0 ci0Var = ci0.F1;
        th0 th0VarL0 = ki0Var.l0(ci0Var);
        if (th0VarL0 instanceof ci0) {
            ci0 ci0Var2 = (ci0) th0VarL0;
            return new sh0(ci0Var2, ci0Var2, ki0Var, ci0Var);
        }
        if (th0VarL0 instanceof rh0) {
            return new ArrayList(((rh0) th0VarL0).k);
        }
        return null;
    }

    public byte[] i() throws Throwable {
        ai0 ai0VarG;
        try {
            ai0VarG = g();
            try {
                byte[] bArrE = wk8.e(ai0VarG);
                ai0VarG.close();
                return bArrE;
            } catch (Throwable th) {
                th = th;
                if (ai0VarG != null) {
                    ai0VarG.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            ai0VarG = null;
        }
    }

    public id4(ga4 ga4Var) {
        this.k = (byte) 0;
        xh0 xh0Var = ga4Var.k;
        ki0 ki0Var = new ki0(xh0Var.r);
        xh0Var.n.add(ki0Var);
        this.l = ki0Var;
    }

    public id4(ki0 ki0Var) {
        this.k = (byte) 0;
        this.l = ki0Var;
    }

    public id4(ga4 ga4Var, InputStream inputStream, th0 th0Var) throws IOException {
        this.k = (byte) 0;
        ji0 ji0VarG0 = null;
        try {
            xh0 xh0Var = ga4Var.k;
            ki0 ki0Var = new ki0(xh0Var.r);
            xh0Var.n.add(ki0Var);
            this.l = ki0Var;
            ji0VarG0 = ki0Var.G0(th0Var);
            wk8.c(inputStream, ji0VarG0);
            ji0VarG0.close();
        } finally {
            if (ji0VarG0 != null) {
                ji0VarG0.close();
            }
            inputStream.close();
        }
    }
}
