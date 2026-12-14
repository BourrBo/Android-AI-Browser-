package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zs1 implements tc2 {
    public final /* synthetic */ ig6 a;
    public final /* synthetic */ nq5 b;
    public final /* synthetic */ ig6 c;
    public final /* synthetic */ rg6 d;
    public final /* synthetic */ pt1 e;
    public final /* synthetic */ gw1 f;
    public final /* synthetic */ ig6 g;

    public /* synthetic */ zs1(ig6 ig6Var, nq5 nq5Var, ig6 ig6Var2, rg6 rg6Var, pt1 pt1Var, gw1 gw1Var, ig6 ig6Var3) {
        this.a = ig6Var;
        this.b = nq5Var;
        this.c = ig6Var2;
        this.d = rg6Var;
        this.e = pt1Var;
        this.f = gw1Var;
        this.g = ig6Var3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    public final dt1 a() {
        hg6 hg6VarA;
        hg6 hg6VarA2;
        wf6 wf6Var;
        pm pmVar;
        float fFloatValue;
        ig6 ig6Var = this.a;
        nq5 nq5Var = this.b;
        pt1 pt1Var = this.e;
        gw1 gw1Var = this.f;
        hg6 hg6VarA3 = null;
        if (ig6Var != null) {
            hg6VarA = ig6Var.a(new bt1(pt1Var, gw1Var), nq5Var.l() ? Float.valueOf(nq5Var.f) : null, null, new ct1(pt1Var, gw1Var, nq5Var));
        } else {
            hg6VarA = null;
        }
        ig6 ig6Var2 = this.c;
        if (ig6Var2 != null) {
            et1 et1Var = new et1(pt1Var, gw1Var, (byte) 0);
            Float fValueOf = nq5Var.l() ? Float.valueOf(nq5Var.g) : null;
            if (nq5Var.l()) {
                uq6 uq6Var = nq5Var.j;
                if (uq6Var != null) {
                    float fB = uq6Var.b();
                    Float fValueOf2 = Float.valueOf(fB);
                    if (Float.isNaN(fB)) {
                        fValueOf2 = null;
                    }
                    if (fValueOf2 != null) {
                        fFloatValue = fValueOf2.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                } else {
                    fFloatValue = 0.0f;
                }
                pmVar = new pm(fFloatValue);
            } else {
                pmVar = null;
            }
            hg6VarA2 = ig6Var2.a(et1Var, fValueOf, pmVar, new kl(pt1Var, gw1Var, nq5Var, (byte) 1));
        } else {
            hg6VarA2 = null;
        }
        if (this.d.a.g() == xs1.k) {
            ed5 ed5Var = pt1Var.a.d;
            if (ed5Var != null) {
                wf6Var = new wf6(ed5Var.b);
            } else {
                ed5 ed5Var2 = gw1Var.a.d;
                if (ed5Var2 != null) {
                    wf6Var = new wf6(ed5Var2.b);
                } else {
                    wf6Var = null;
                }
            }
        } else {
            ed5 ed5Var3 = gw1Var.a.d;
            if (ed5Var3 != null) {
                wf6Var = new wf6(ed5Var3.b);
            } else {
                ed5 ed5Var4 = pt1Var.a.d;
                if (ed5Var4 != null) {
                    wf6Var = new wf6(ed5Var4.b);
                } else {
                    wf6Var = null;
                }
            }
        }
        ig6 ig6Var3 = this.g;
        if (ig6Var3 != null) {
            hg6VarA3 = ig6Var3.a(ft1.m, nq5Var.l() ? new wf6(nq5Var.h) : null, null, new gt1(wf6Var, pt1Var, gw1Var, nq5Var));
        }
        return new dt1(nq5Var, hg6VarA, hg6VarA2, hg6VarA3);
    }
}
