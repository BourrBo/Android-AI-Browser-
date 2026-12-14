package com.aibrowser.runtime;

import android.graphics.Path;
import android.graphics.PointF;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q94 extends p94 {
    public final int[] A;
    public final dg0 t;
    public final e42 u;
    public final boolean v;
    public Float w;
    public sl3 x;
    public final g6 y;
    public y60 z;

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00cf, please report this as an issue */
    public q94(vh0 vh0Var, wd4 wd4Var) {
        kg0 kg0Var;
        ih0 ih0VarE;
        e42 e42Var;
        e42 e42Var2;
        kg0 kg0Var2;
        id4 id4VarE;
        super(vh0Var, wd4Var);
        new HashMap();
        this.w = null;
        this.A = null;
        za4 za4VarR = r();
        byte[] bArrI = (za4VarR == null || (id4VarE = za4VarR.e()) == null) ? null : id4VarE.i();
        if (bArrI == null || bArrI.length <= 0 || (bArrI[0] & 255) != 37) {
            if (bArrI != null) {
                try {
                    kg0Var = (kg0) new eh0((byte) 0).Y(bArrI, new sr8((byte) 26)).get(0);
                } catch (IOException e) {
                    Log.e("PdfBox-Android", "Can't read the embedded CFF font " + za4VarR.f(), e);
                    kg0Var = null;
                }
            }
            if (kg0Var != null) {
                if (kg0Var instanceof dg0) {
                    this.t = (dg0) kg0Var;
                    this.u = null;
                } else {
                    this.t = null;
                    this.u = kg0Var;
                }
                this.A = s();
                this.v = true;
            } else {
                ih0VarE = pj8.a().e(o(), r(), p());
                e42Var = (e42) ih0VarE.c;
                if (e42Var != null) {
                    kg0Var2 = ((d54) e42Var).X().f;
                    if (kg0Var2 instanceof dg0) {
                        dg0 dg0Var = (dg0) kg0Var2;
                        this.t = dg0Var;
                        this.u = null;
                        e42Var2 = dg0Var;
                    } else {
                        hh0 hh0Var = (hh0) kg0Var2;
                        this.t = null;
                        this.u = hh0Var;
                        e42Var2 = hh0Var;
                    }
                } else {
                    this.t = null;
                    e42 e42Var3 = ih0VarE.d;
                    this.u = e42Var3;
                    e42Var2 = e42Var3;
                }
                if (ih0VarE.b) {
                    Log.w("PdfBox-Android", "Using fallback " + e42Var2.getName() + " for CID-keyed font " + o());
                }
                this.v = false;
            }
            g6 g6VarC = d().c();
            this.y = g6VarC;
            g6VarC.f(1000.0d, 1000.0d);
        }
        Log.w("PdfBox-Android", "Found PFB but expected embedded CFF font " + za4VarR.f());
        kg0Var = null;
        if (kg0Var != null) {
            if (kg0Var instanceof dg0) {
                this.t = (dg0) kg0Var;
                this.u = null;
            } else {
                this.t = null;
                this.u = kg0Var;
            }
            this.A = s();
            this.v = true;
        } else {
            ih0VarE = pj8.a().e(o(), r(), p());
            e42Var = (e42) ih0VarE.c;
            if (e42Var != null) {
                kg0Var2 = ((d54) e42Var).X().f;
                if (kg0Var2 instanceof dg0) {
                    dg0 dg0Var2 = (dg0) kg0Var2;
                    this.t = dg0Var2;
                    this.u = null;
                    e42Var2 = dg0Var2;
                } else {
                    hh0 hh0Var2 = (hh0) kg0Var2;
                    this.t = null;
                    this.u = hh0Var2;
                    e42Var2 = hh0Var2;
                }
            } else {
                this.t = null;
                e42 e42Var4 = ih0VarE.d;
                this.u = e42Var4;
                e42Var2 = e42Var4;
            }
            if (ih0VarE.b) {
                Log.w("PdfBox-Android", "Using fallback " + e42Var2.getName() + " for CID-keyed font " + o());
            }
            this.v = false;
        }
        g6 g6VarC2 = d().c();
        this.y = g6VarC2;
        g6VarC2.f(1000.0d, 1000.0d);
    }

    @Override // com.aibrowser.runtime.ab4
    public final sl3 d() {
        List listD;
        sl3 sl3Var = this.x;
        if (sl3Var != null) {
            return sl3Var;
        }
        dg0 dg0Var = this.t;
        if (dg0Var != null) {
            listD = dg0Var.d();
        } else {
            try {
                listD = this.u.d();
            } catch (IOException unused) {
                return new sl3(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
            }
        }
        if (listD == null || listD.size() != 6) {
            sl3 sl3Var2 = new sl3(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
            this.x = sl3Var2;
            return sl3Var2;
        }
        sl3 sl3Var3 = new sl3(((Number) listD.get(0)).floatValue(), ((Number) listD.get(1)).floatValue(), ((Number) listD.get(2)).floatValue(), ((Number) listD.get(3)).floatValue(), ((Number) listD.get(4)).floatValue(), ((Number) listD.get(5)).floatValue());
        this.x = sl3Var3;
        return sl3Var3;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.aibrowser.runtime.ab4
    public final y60 e() {
        dg0 dg0Var;
        y60 y60Var;
        y60 y60Var2 = this.z;
        if (y60Var2 != null) {
            return y60Var2;
        }
        if (r() != null) {
            vc4 vc4VarD = r().d();
            if (vc4VarD.e() == 0.0f && vc4VarD.f() == 0.0f && vc4VarD.g() == 0.0f && vc4VarD.h() == 0.0f) {
                dg0Var = this.t;
                if (dg0Var != null) {
                    y60Var = dg0Var.j();
                } else {
                    try {
                        y60Var = this.u.j();
                    } catch (IOException unused) {
                        y60Var = new y60();
                    }
                }
            } else {
                y60Var = new y60(vc4VarD.e(), vc4VarD.f(), vc4VarD.g(), vc4VarD.h());
            }
        } else {
            dg0Var = this.t;
            if (dg0Var != null) {
                y60Var = dg0Var.j();
            } else {
                y60Var = this.u.j();
            }
        }
        this.z = y60Var;
        return y60Var;
    }

    @Override // com.aibrowser.runtime.ab4
    public final float f(int i) {
        float fT;
        int iB;
        int i2 = i(i);
        if (this.t == null) {
            boolean z = this.v;
            e42 e42Var = this.u;
            if (z && (e42Var instanceof hh0)) {
                iB = ((hh0) e42Var).c(i2).b();
            } else {
                fT = e42Var.t(u(i));
            }
            PointF pointF = new PointF(fT, 0.0f);
            this.y.h(pointF, pointF);
            return pointF.x;
        }
        iB = v(i2).b();
        fT = iB;
        PointF pointF2 = new PointF(fT, 0.0f);
        this.y.h(pointF2, pointF2);
        return pointF2.x;
    }

    @Override // com.aibrowser.runtime.ee4
    public final Path g(int i) {
        int i2 = i(i);
        boolean z = this.v;
        int[] iArr = this.A;
        if (iArr != null && z) {
            i2 = iArr[i2];
        }
        pi6 pi6VarV = v(i2);
        if (pi6VarV != null) {
            return pi6VarV.a();
        }
        e42 e42Var = this.u;
        return (z && (e42Var instanceof hh0)) ? ((hh0) e42Var).c(i2).a() : e42Var.w(u(i));
    }

    @Override // com.aibrowser.runtime.ab4
    public final boolean h() {
        return this.v;
    }

    @Override // com.aibrowser.runtime.p94
    public final int k(int i) {
        int i2 = i(i);
        dg0 dg0Var = this.t;
        return dg0Var != null ? dg0Var.m.c(i2) : i2;
    }

    @Override // com.aibrowser.runtime.p94
    public final float n() {
        Float fValueOf = this.w;
        if (fValueOf == null) {
            fValueOf = Float.valueOf(500.0f);
            this.w = fValueOf;
        }
        return fValueOf.floatValue();
    }

    public final String u(int i) {
        String strC = this.k.C(i);
        return strC == null ? ".notdef" : ba8.a(strC.codePointAt(0));
    }

    public final pi6 v(int i) {
        dg0 dg0Var = this.t;
        if (dg0Var != null) {
            return dg0Var.c(i);
        }
        e42 e42Var = this.u;
        if (e42Var instanceof hh0) {
            return ((hh0) e42Var).c(i);
        }
        return null;
    }
}
