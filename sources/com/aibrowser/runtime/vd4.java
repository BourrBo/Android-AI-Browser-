package com.aibrowser.runtime;

import android.graphics.Path;
import android.util.Log;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vd4 extends dd4 implements ee4 {
    public static final HashMap F = new HashMap(250);
    public boolean A;
    public HashMap B;
    public final ci6 C;
    public final boolean D;
    public y60 E;
    public ur0 x;
    public ur0 y;
    public ur0 z;

    static {
        for (Map.Entry entry : Collections.unmodifiableMap(uj3.p.k).entrySet()) {
            HashMap map = F;
            if (!map.containsKey(entry.getValue())) {
                map.put(entry.getValue(), entry.getKey());
            }
        }
    }

    public vd4(vh0 vh0Var) {
        ai0 ai0VarG;
        super(vh0Var);
        ci6 ci6VarD = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = false;
        za4 za4Var = this.n;
        if (za4Var != null) {
            th0 th0VarL0 = za4Var.k.l0(ci0.R1);
            id4 id4Var = th0VarL0 instanceof ki0 ? new id4((ki0) th0VarL0) : null;
            if (id4Var != null) {
                try {
                    a46 a46Var = new a46(true, false);
                    ai0VarG = id4Var.g();
                    try {
                        ci6VarD = a46Var.d(ai0VarG);
                    } catch (IOException e) {
                        e = e;
                        Log.w("PdfBox-Android", "Could not read embedded TTF for font " + N(), e);
                        wk8.b(ai0VarG);
                    }
                } catch (IOException e2) {
                    e = e2;
                    ai0VarG = null;
                }
            }
        }
        this.D = ci6VarD != null;
        if (ci6VarD == null) {
            qh0 qh0VarI = pj8.a().i(N(), this.n);
            ci6 ci6Var = (ci6) ((e42) qh0VarI.c);
            if (qh0VarI.b) {
                Log.w("PdfBox-Android", "Using fallback font '" + ci6Var + "' for '" + N() + "'");
            }
            ci6VarD = ci6Var;
        }
        this.C = ci6VarD;
        K();
    }

    @Override // com.aibrowser.runtime.dd4
    public final Path H(String str) {
        ci6 ci6Var = this.C;
        int iP = ci6Var.P(str);
        if (iP == 0) {
            iP = 0;
            try {
                int i = Integer.parseInt(str);
                if (i <= ci6Var.x()) {
                    iP = i;
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (iP == 0) {
            return new Path();
        }
        ub2 ub2VarB = ci6Var.a().b(iP);
        return ub2VarB != null ? ub2VarB.a() : new Path();
    }

    @Override // com.aibrowser.runtime.dd4
    public final boolean J(String str) {
        return this.C.P(str) != 0;
    }

    @Override // com.aibrowser.runtime.dd4
    public final dr1 L() {
        String[] strArr;
        r42 r42Var;
        if (!this.D && (r42Var = this.m) != null) {
            return new de0(r42Var);
        }
        if (I() != null && !I().booleanValue()) {
            return zx5.n;
        }
        String str = (String) wx5.a.get(N());
        if (y() && !str.equals("Symbol") && !str.equals("ZapfDingbats")) {
            return zx5.n;
        }
        or4 or4Var = (or4) this.C.D("post");
        HashMap map = new HashMap();
        for (int i = 0; i <= 256; i++) {
            int iM = M(i);
            if (iM > 0) {
                String string = null;
                if (or4Var != null && iM >= 0 && (strArr = or4Var.i) != null && iM < strArr.length) {
                    string = strArr[iM];
                }
                if (string == null) {
                    string = Integer.toString(iM);
                }
                map.put(Integer.valueOf(i), string);
            }
        }
        de0 de0Var = new de0((byte) 0);
        for (Map.Entry entry : map.entrySet()) {
            de0Var.c(((Integer) entry.getKey()).intValue(), (String) entry.getValue());
        }
        return de0Var;
    }

    public final int M(int i) {
        ur0 ur0Var;
        Integer num;
        String strD;
        boolean z = this.A;
        ci6 ci6Var = this.C;
        int iB = 0;
        boolean z2 = true;
        if (!z) {
            vr0 vr0Var = (vr0) ci6Var.D("cmap");
            if (vr0Var != null) {
                for (ur0 ur0Var2 : vr0Var.f) {
                    int i2 = ur0Var2.a;
                    if (3 == i2) {
                        int i3 = ur0Var2.b;
                        if (1 == i3) {
                            this.x = ur0Var2;
                        } else if (i3 == 0) {
                            this.y = ur0Var2;
                        }
                    } else if (1 == i2 && ur0Var2.b == 0) {
                        this.z = ur0Var2;
                    } else if (i2 == 0 && ur0Var2.b == 0) {
                        this.x = ur0Var2;
                    } else if (i2 == 0 && 3 == ur0Var2.b) {
                        this.x = ur0Var2;
                    }
                }
            }
            this.A = true;
        }
        Boolean boolI = this.v;
        if (boolI == null) {
            boolI = I();
            if (boolI == null) {
                if (y()) {
                    String str = (String) wx5.a.get(getName());
                    if (!str.equals("Symbol") && !str.equals("ZapfDingbats")) {
                        z2 = false;
                    }
                    boolI = Boolean.valueOf(z2);
                } else {
                    dr1 dr1Var = this.t;
                    if (dr1Var == null) {
                        boolI = Boolean.TRUE;
                    } else if ((dr1Var instanceof zu6) || (dr1Var instanceof vj3) || (dr1Var instanceof zx5)) {
                        boolI = Boolean.FALSE;
                    } else if (dr1Var instanceof rh1) {
                        Iterator it = ((rh1) dr1Var).o.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                boolI = Boolean.FALSE;
                                break;
                            }
                            String str2 = (String) it.next();
                            if (!".notdef".equals(str2) && (!zu6.n.l.containsKey(str2) || !vj3.n.l.containsKey(str2) || !zx5.n.l.containsKey(str2))) {
                                boolI = Boolean.TRUE;
                                break;
                            }
                        }
                    } else {
                        boolI = null;
                    }
                }
            }
            if (boolI != null) {
                this.v = boolI;
            } else {
                boolI = Boolean.TRUE;
                this.v = boolI;
            }
        }
        if (boolI.booleanValue()) {
            ur0 ur0Var3 = this.x;
            if (ur0Var3 != null) {
                dr1 dr1Var2 = this.t;
                if ((dr1Var2 instanceof zu6) || (dr1Var2 instanceof vj3)) {
                    String strF = dr1Var2.f(i);
                    if (!".notdef".equals(strF)) {
                        String strD2 = vb2.d.d(strF);
                        if (strD2 != null) {
                            iB = this.x.b(strD2.codePointAt(0));
                        }
                    }
                } else {
                    iB = ur0Var3.b(i);
                }
            }
            ur0 ur0Var4 = this.y;
            if (ur0Var4 != null) {
                iB = ur0Var4.b(i);
                if (i >= 0 && i <= 255) {
                    if (iB == 0) {
                        iB = this.y.b(61440 + i);
                    }
                    if (iB == 0) {
                        iB = this.y.b(61696 + i);
                    }
                    if (iB == 0) {
                        iB = this.y.b(61952 + i);
                    }
                }
            }
            return (iB != 0 || (ur0Var = this.z) == null) ? iB : ur0Var.b(i);
        }
        String strF2 = this.t.f(i);
        if (!".notdef".equals(strF2)) {
            if (this.x != null && (strD = vb2.d.d(strF2)) != null) {
                iB = this.x.b(strD.codePointAt(0));
            }
            if (iB == 0 && this.z != null && (num = (Integer) F.get(strF2)) != null) {
                iB = this.z.b(num.intValue());
            }
            return iB == 0 ? ci6Var.P(strF2) : iB;
        }
        return 0;
    }

    public final String N() {
        return this.k.u0(ci0.P);
    }

    @Override // com.aibrowser.runtime.ab4
    public final y60 e() {
        vc4 vc4VarD;
        y60 y60Var = this.E;
        if (y60Var != null) {
            return y60Var;
        }
        za4 za4Var = this.n;
        y60 y60VarJ = (za4Var == null || (vc4VarD = za4Var.d()) == null) ? this.C.j() : new y60(vc4VarD.e(), vc4VarD.f(), vc4VarD.g(), vc4VarD.h());
        this.E = y60VarJ;
        return y60VarJ;
    }

    @Override // com.aibrowser.runtime.ab4
    public final float f(int i) {
        int iM = M(i);
        ci6 ci6Var = this.C;
        hg2 hg2Var = (hg2) ci6Var.D("hmtx");
        float fB = hg2Var != null ? hg2Var.b(iM) : 250;
        float fL = ci6Var.L();
        return fL != 1000.0f ? (1000.0f / fL) * fB : fB;
    }

    @Override // com.aibrowser.runtime.ee4
    public final Path g(int i) {
        ub2 ub2VarB = this.C.a().b(M(i));
        return ub2VarB == null ? new Path() : ub2VarB.a();
    }

    @Override // com.aibrowser.runtime.ab4
    public final String getName() {
        return N();
    }

    @Override // com.aibrowser.runtime.ab4
    public final boolean h() {
        return this.D;
    }

    @Override // com.aibrowser.runtime.ya4
    public final byte[] k(int i) {
        dr1 dr1Var = this.t;
        vb2 vb2Var = this.u;
        ci6 ci6Var = this.C;
        if (dr1Var != null) {
            if (!dr1Var.l.containsKey(vb2Var.a(i))) {
                bv1.n("U+%04X is not available in this font's encoding: %s", new Object[]{Integer.valueOf(i), this.t.d()});
                return null;
            }
            String strA = this.u.a(i);
            Map mapUnmodifiableMap = Collections.unmodifiableMap(this.t.l);
            if (ci6Var.m(strA) || ci6Var.m(ba8.a(i))) {
                return new byte[]{(byte) ((Integer) mapUnmodifiableMap.get(strA)).intValue()};
            }
            bv1.n("No glyph for U+%04X in font %s", new Object[]{Integer.valueOf(i), N()});
            return null;
        }
        String strA2 = vb2Var.a(i);
        if (!ci6Var.m(strA2)) {
            bv1.n("No glyph for U+%04X in font %s", new Object[]{Integer.valueOf(i), N()});
            return null;
        }
        int iP = ci6Var.P(strA2);
        HashMap map = this.B;
        if (map == null) {
            this.B = new HashMap();
            for (int i2 = 0; i2 <= 255; i2++) {
                int iM = M(i2);
                if (!this.B.containsKey(Integer.valueOf(iM))) {
                    this.B.put(Integer.valueOf(iM), Integer.valueOf(i2));
                }
            }
            map = this.B;
        }
        Integer num = (Integer) map.get(Integer.valueOf(iP));
        if (num != null) {
            return new byte[]{(byte) num.intValue()};
        }
        bv1.n("U+%04X is not available in this font's Encoding", new Object[]{Integer.valueOf(i)});
        return null;
    }
}
