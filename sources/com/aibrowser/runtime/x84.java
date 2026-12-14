package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x84 implements hi0 {
    public final vh0 k;

    public x84(vh0 vh0Var) {
        this.k = vh0Var;
        ci0 ci0Var = ci0.Z4;
        th0 th0VarL0 = vh0Var.l0(ci0Var);
        if (th0VarL0 == null) {
            vh0Var.z0(ci0Var, ci0.y);
        } else {
            if (ci0.y.equals(th0VarL0)) {
                return;
            }
            Log.w("PdfBox-Android", "Annotation has type " + th0VarL0 + ", further mayhem may follow");
        }
    }

    public static x84 d(th0 th0Var) throws IOException {
        if (!(th0Var instanceof vh0)) {
            zu3.w("Error: Unknown annotation type ", th0Var);
            return null;
        }
        vh0 vh0Var = (vh0) th0Var;
        String strU0 = vh0Var.u0(ci0.M4);
        if ("FileAttachment".equals(strU0)) {
            return new y84(vh0Var);
        }
        if ("Line".equals(strU0)) {
            return new z84(vh0Var);
        }
        if (hy5.L.equals(strU0)) {
            return new a94(vh0Var);
        }
        if ("Popup".equals(strU0)) {
            return new c94(vh0Var);
        }
        if ("Stamp".equals(strU0)) {
            return new d94(vh0Var);
        }
        if (wb4.v.equals(strU0) || wb4.p.equals(strU0)) {
            return new e94(vh0Var);
        }
        if ("Text".equals(strU0)) {
            return new f94(vh0Var);
        }
        if ("Highlight".equals(strU0) || sb4.C0.equals(strU0) || "Squiggly".equals(strU0) || "StrikeOut".equals(strU0)) {
            return new g94(vh0Var);
        }
        if ("Widget".equals(strU0)) {
            return new i94(vh0Var);
        }
        if ("FreeText".equals(strU0) || "Polygon".equals(strU0) || "PolyLine".equals(strU0) || "Caret".equals(strU0) || "Ink".equals(strU0) || "Sound".equals(strU0)) {
            return new b94(vh0Var);
        }
        h94 h94Var = new h94(vh0Var);
        Log.d("PdfBox-Android", "Unknown or unsupported annotation subtype " + strU0);
        return h94Var;
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.k;
    }

    public final j94 e() {
        th0 th0VarL0 = this.k.l0(ci0.C);
        if (th0VarL0 instanceof vh0) {
            return new j94((vh0) th0VarL0, (byte) 1);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x84) {
            return ((x84) obj).k.equals(this.k);
        }
        return false;
    }

    public final rh0 f() {
        th0 th0VarL0 = this.k.l0(ci0.b0);
        if (!(th0VarL0 instanceof rh0)) {
            rh0 rh0Var = new rh0();
            bi0 bi0Var = bi0.n;
            rh0Var.f0(bi0Var);
            rh0Var.f0(bi0Var);
            rh0Var.f0(bi0.o);
            return rh0Var;
        }
        rh0 rh0Var2 = (rh0) th0VarL0;
        ArrayList arrayList = rh0Var2.k;
        if (arrayList.size() < 3) {
            rh0Var2 = new rh0();
            ArrayList arrayList2 = rh0Var2.k;
            arrayList2.addAll(arrayList);
            while (arrayList2.size() < 3) {
                rh0Var2.f0(bi0.n);
            }
        }
        return rh0Var2;
    }

    public final w94 g(ci0 ci0Var) {
        th0 th0VarS0 = this.k.s0(ci0Var);
        x94 x94Var = null;
        if (!(th0VarS0 instanceof rh0)) {
            return null;
        }
        rh0 rh0Var = (rh0) th0VarS0;
        int size = rh0Var.k.size();
        if (size == 1) {
            x94Var = da4.l;
        } else if (size == 3) {
            x94Var = ea4.l;
        }
        return new w94(rh0Var, x94Var);
    }

    public final String h() {
        return this.k.v0(ci0.K0);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final l94 i() {
        j94 j94VarG;
        j94 j94VarE = e();
        if (j94VarE == null || (j94VarG = j94VarE.g()) == null) {
            return null;
        }
        return !(j94VarG.l instanceof ki0) ? (l94) j94VarG.i().l.get(this.k.j0(ci0.E)) : j94VarG.c();
    }

    public final vc4 k() {
        rh0 rh0Var = (rh0) this.k.l0(ci0.i4);
        if (rh0Var != null) {
            if (rh0Var.k.size() == 4 && (rh0Var.j0(0) instanceof ei0) && (rh0Var.j0(1) instanceof ei0) && (rh0Var.j0(2) instanceof ei0) && (rh0Var.j0(3) instanceof ei0)) {
                return new vc4(rh0Var);
            }
            Log.w("PdfBox-Android", rh0Var + " is not a rectangle array, returning null");
        }
        return null;
    }

    public String l() {
        return this.k.u0(ci0.M4);
    }

    public final void n(vc4 vc4Var) {
        this.k.z0(ci0.i4, vc4Var.k);
    }

    public void c(ga4 ga4Var) {
    }
}
