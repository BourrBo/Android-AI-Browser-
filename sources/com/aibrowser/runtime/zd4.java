package com.aibrowser.runtime;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zd4 extends dd4 {
    public y60 A;
    public final lc B;
    public wc4 x;
    public vh0 y;
    public sl3 z;

    public zd4(vh0 vh0Var, lc lcVar) {
        super(vh0Var);
        this.B = lcVar;
        K();
    }

    @Override // com.aibrowser.runtime.ya4
    public final int B(ByteArrayInputStream byteArrayInputStream) {
        return byteArrayInputStream.read();
    }

    @Override // com.aibrowser.runtime.dd4
    public final boolean J(String str) {
        return (N() == null || N().k0(ci0.f0(str)) == null) ? false : true;
    }

    @Override // com.aibrowser.runtime.dd4
    public final void K() {
        th0 th0VarL0 = this.k.l0(ci0.x1);
        if (th0VarL0 instanceof ci0) {
            ci0 ci0Var = (ci0) th0VarL0;
            dr1 dr1VarE = dr1.e(ci0Var);
            this.t = dr1VarE;
            if (dr1VarE == null) {
                Log.w("PdfBox-Android", "Unknown encoding: " + ci0Var.k);
            }
        } else if (th0VarL0 instanceof vh0) {
            this.t = new rh1((vh0) th0VarL0);
        }
        this.u = vb2.d;
    }

    public final v84 M(int i) {
        if (this.t != null && N() != null) {
            ki0 ki0VarK0 = N().k0(ci0.f0(this.t.f(i)));
            if (ki0VarK0 != null) {
                return new v84(this, ki0VarK0, (byte) 3);
            }
        }
        return null;
    }

    public final vh0 N() {
        vh0 vh0Var = this.y;
        if (vh0Var != null) {
            return vh0Var;
        }
        vh0 vh0VarI0 = this.k.i0(ci0.u0);
        this.y = vh0VarI0;
        return vh0VarI0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    @Override // com.aibrowser.runtime.ya4, com.aibrowser.runtime.ab4
    public final sl3 d() {
        sl3 sl3VarD = this.z;
        if (sl3VarD == null) {
            rh0 rh0VarH0 = this.k.h0(ci0.T1);
            if (rh0VarH0 != null) {
                ArrayList arrayList = rh0VarH0.k;
                if (arrayList.size() != 6) {
                    sl3VarD = ya4.s;
                } else {
                    Iterator it = new ArrayList(arrayList).iterator();
                    do {
                        if (!it.hasNext()) {
                            sl3VarD = sl3.d(rh0VarH0);
                        }
                    } while (((th0) it.next()) instanceof ei0);
                    sl3VarD = ya4.s;
                }
            } else {
                sl3VarD = ya4.s;
            }
            this.z = sl3VarD;
        }
        return sl3VarD;
    }

    @Override // com.aibrowser.runtime.ab4
    public final y60 e() {
        vh0 vh0VarN;
        y60 y60Var = this.A;
        if (y60Var == null) {
            th0 th0VarL0 = this.k.l0(ci0.N1);
            vc4 vc4Var = th0VarL0 instanceof rh0 ? new vc4((rh0) th0VarL0) : null;
            if (vc4Var == null) {
                Log.w("PdfBox-Android", "FontBBox missing, returning empty rectangle");
                y60Var = new y60();
            } else {
                if (vc4Var.e() == 0.0f && vc4Var.f() == 0.0f && vc4Var.g() == 0.0f && vc4Var.h() == 0.0f && (vh0VarN = N()) != null) {
                    Iterator it = vh0VarN.k.keySet().iterator();
                    while (it.hasNext()) {
                        ki0 ki0VarK0 = vh0VarN.k0((ci0) it.next());
                        if (ki0VarK0 != null) {
                            try {
                                vc4 vc4VarK = new v84(this, ki0VarK0, (byte) 3).k();
                                if (vc4VarK != null) {
                                    vc4Var.k(Math.min(vc4Var.e(), vc4VarK.e()));
                                    vc4Var.l(Math.min(vc4Var.f(), vc4VarK.f()));
                                    vc4Var.n(Math.max(vc4Var.g(), vc4VarK.g()));
                                    vc4Var.o(Math.max(vc4Var.h(), vc4VarK.h()));
                                }
                            } catch (IOException unused) {
                            }
                        }
                    }
                }
                y60Var = new y60(vc4Var.e(), vc4Var.f(), vc4Var.g(), vc4Var.h());
            }
            this.A = y60Var;
        }
        return y60Var;
    }

    @Override // com.aibrowser.runtime.ab4
    public final float f(int i) throws IOException {
        v84 v84VarM = M(i);
        if (v84VarM != null && ((ki0) v84VarM.l).r0(ci0.M2, null, 0) != 0) {
            ArrayList arrayList = new ArrayList();
            oa4 oa4Var = new oa4(v84VarM);
            for (Object objW = oa4Var.w(); objW != null; objW = oa4Var.w()) {
                if (objW instanceof p64) {
                    String str = ((p64) objW).a;
                    if (!str.equals("d0") && !str.equals("d1")) {
                        lw.u("First operator must be d0 or d1");
                        return 0.0f;
                    }
                    th0 th0Var = (th0) arrayList.get(0);
                    if (th0Var instanceof ei0) {
                        return ((ei0) th0Var).f0();
                    }
                    lw.u("Unexpected argument type: ".concat(th0Var.getClass().getName()));
                    return 0.0f;
                }
                arrayList.add((th0) objW);
            }
            lw.u("Unexpected end of stream");
        }
        return 0.0f;
    }

    @Override // com.aibrowser.runtime.ab4
    public final String getName() {
        return this.k.u0(ci0.o3);
    }

    @Override // com.aibrowser.runtime.ab4
    public final boolean h() {
        return true;
    }

    @Override // com.aibrowser.runtime.ya4
    public final zp6 o(int i) {
        sl3 sl3VarD = d();
        float fV = v(i);
        float[] fArr = sl3VarD.k;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[3];
        float f4 = fArr[4];
        return new zp6((f3 * 0.0f) + (f * fV) + fArr[6], (0.0f * f4) + (fV * f2) + fArr[7]);
    }

    @Override // com.aibrowser.runtime.ya4
    public final float v(int i) {
        Float f;
        ci0 ci0Var = ci0.H1;
        vh0 vh0Var = this.k;
        int iR0 = vh0Var.r0(ci0Var, null, -1);
        int iR1 = vh0Var.r0(ci0.J2, null, -1);
        List listX = x();
        if (listX.isEmpty() || i < iR0 || i > iR1) {
            za4 za4Var = this.n;
            return za4Var != null ? za4Var.k.q0(ci0.h3, 0.0f) : f(i);
        }
        int i2 = i - iR0;
        if (i2 < listX.size() && (f = (Float) listX.get(i2)) != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    @Override // com.aibrowser.runtime.dd4, com.aibrowser.runtime.ya4
    public final boolean y() {
        return false;
    }
}
