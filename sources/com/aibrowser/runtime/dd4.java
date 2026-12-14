package com.aibrowser.runtime;

import android.graphics.Path;
import android.util.Log;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dd4 extends ya4 {
    public dr1 t;
    public vb2 u;
    public Boolean v;
    public final HashSet w;

    public dd4(String str) {
        super(str);
        this.w = new HashSet();
        if ("ZapfDingbats".equals(str)) {
            this.u = vb2.e;
        } else {
            this.u = vb2.d;
        }
    }

    @Override // com.aibrowser.runtime.ya4
    public final String C(int i) {
        return E(i, vb2.d);
    }

    @Override // com.aibrowser.runtime.ya4
    public final String E(int i, vb2 vb2Var) {
        String strF;
        vb2 vb2Var2 = this.u;
        if (vb2Var2 != vb2.d) {
            vb2Var = vb2Var2;
        }
        String strC = super.C(i);
        if (strC != null) {
            return strC;
        }
        dr1 dr1Var = this.t;
        if (dr1Var != null) {
            strF = dr1Var.f(i);
            String strD = vb2Var.d(strF);
            if (strD != null) {
                return strD;
            }
        } else {
            strF = null;
        }
        Integer numValueOf = Integer.valueOf(i);
        HashSet hashSet = this.w;
        if (!hashSet.contains(numValueOf)) {
            hashSet.add(Integer.valueOf(i));
            if (strF != null) {
                Log.w("PdfBox-Android", "No Unicode mapping for " + strF + " (" + i + ") in font " + getName());
                return null;
            }
            StringBuilder sbP = ps4.p("No Unicode mapping for character code ", i, " in font ");
            sbP.append(getName());
            Log.w("PdfBox-Android", sbP.toString());
        }
        return null;
    }

    @Override // com.aibrowser.runtime.ya4
    public final boolean F() {
        return false;
    }

    public Path H(String str) {
        throw new UnsupportedOperationException("not supported for Type 3 fonts");
    }

    public final Boolean I() {
        za4 za4Var = this.n;
        if (za4Var != null) {
            return Boolean.valueOf(za4Var.h(4));
        }
        return null;
    }

    public abstract boolean J(String str);

    public void K() {
        th0 th0VarL0 = this.k.l0(ci0.x1);
        if (th0VarL0 instanceof ci0) {
            ci0 ci0Var = (ci0) th0VarL0;
            dr1 dr1VarE = dr1.e(ci0Var);
            this.t = dr1VarE;
            if (dr1VarE == null) {
                Log.w("PdfBox-Android", "Unknown encoding: " + ci0Var.k);
                this.t = L();
            }
        } else if (th0VarL0 instanceof vh0) {
            vh0 vh0Var = (vh0) th0VarL0;
            Boolean boolI = I();
            ci0 ci0VarJ0 = vh0Var.j0(ci0.O);
            dr1 dr1VarL = ((ci0VarJ0 == null || dr1.e(ci0VarJ0) == null) && Boolean.TRUE.equals(boolI)) ? L() : null;
            if (boolI == null) {
                boolI = Boolean.FALSE;
            }
            this.t = new rh1(vh0Var, !boolI.booleanValue(), dr1VarL);
        } else {
            this.t = L();
        }
        if ("ZapfDingbats".equals((String) wx5.a.get(getName()))) {
            this.u = vb2.e;
        } else {
            this.u = vb2.d;
        }
    }

    public dr1 L() {
        throw new UnsupportedOperationException("not supported for Type 3 fonts");
    }

    @Override // com.aibrowser.runtime.ab4
    public final boolean c(int i) {
        int iR0;
        ci0 ci0Var = ci0.n5;
        vh0 vh0Var = this.k;
        return vh0Var.k.containsKey(ci0Var) && i >= (iR0 = vh0Var.r0(ci0.H1, null, -1)) && i - iR0 < x().size();
    }

    @Override // com.aibrowser.runtime.ya4
    public final void i(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.aibrowser.runtime.ya4
    public final float s(int i) {
        r42 r42Var = this.m;
        if (r42Var == null) {
            lw.r("No AFM");
            return 0.0f;
        }
        String strF = this.t.f(i);
        if (".notdef".equals(strF)) {
            return 250.0f;
        }
        if ("nbspace".equals(strF)) {
            strF = "space";
        } else if ("sfthyphen".equals(strF)) {
            strF = "hyphen";
        }
        zn0 zn0Var = (zn0) r42Var.m.get(strF);
        if (zn0Var != null) {
            return zn0Var.b;
        }
        return 0.0f;
    }

    @Override // com.aibrowser.runtime.ya4
    public boolean y() {
        dr1 dr1Var = this.t;
        if (dr1Var instanceof rh1) {
            rh1 rh1Var = (rh1) dr1Var;
            HashMap map = rh1Var.o;
            if (map.size() > 0) {
                dr1 dr1Var2 = rh1Var.n;
                for (Map.Entry entry : map.entrySet()) {
                    if (!((String) entry.getValue()).equals(dr1Var2.f(((Integer) entry.getKey()).intValue()))) {
                        return false;
                    }
                }
            }
        }
        if (h()) {
            return false;
        }
        return wx5.a.containsKey(getName());
    }

    public dd4(vh0 vh0Var) {
        super(vh0Var);
        this.w = new HashSet();
    }
}
