package com.aibrowser.runtime;

import android.graphics.Path;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r94 extends p94 {
    public final HashSet A;
    public final ci6 t;
    public final int[] u;
    public final boolean v;
    public final boolean w;
    public final sr0 x;
    public sl3 y;
    public y60 z;

    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097 A[PHI: r8
  0x0097: PHI (r8v14 com.aibrowser.runtime.ci6) = (r8v1 com.aibrowser.runtime.ci6), (r8v4 com.aibrowser.runtime.ci6) binds: [B:19:0x0052, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    public r94(vh0 vh0Var, wd4 wd4Var, ci6 ci6Var) {
        id4 id4Var;
        boolean z;
        super(vh0Var, wd4Var);
        this.A = new HashSet();
        za4 za4VarR = r();
        if (ci6Var != null) {
            this.t = ci6Var;
            this.v = true;
            this.w = false;
        } else {
            ci6Var = null;
            if (za4VarR != null) {
                vh0 vh0Var2 = za4VarR.k;
                th0 th0VarL0 = vh0Var2.l0(ci0.R1);
                id4Var = th0VarL0 instanceof ki0 ? new id4((ki0) th0VarL0) : null;
                id4Var = id4Var == null ? za4VarR.e() : id4Var;
                if (id4Var == null) {
                    th0 th0VarL1 = vh0Var2.l0(ci0.Q1);
                    if (th0VarL1 instanceof ki0) {
                        id4Var = new id4((ki0) th0VarL1);
                    } else {
                        id4Var = null;
                    }
                }
            } else {
                id4Var = null;
            }
            if (id4Var != null) {
                try {
                    ci6Var = new q14(true, false).f(id4Var.g());
                    if (ci6Var.m.containsKey("CFF ")) {
                        Log.w("PdfBox-Android", "Found CFF/OTF but expected embedded TTF font " + za4VarR.f());
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (IOException e) {
                    Log.w("PdfBox-Android", "Could not read embedded OTF for font " + o(), e);
                }
            } else {
                z = false;
            }
            this.v = ci6Var != null;
            this.w = z;
            if (ci6Var == null) {
                ih0 ih0VarE = pj8.a().e(o(), r(), p());
                e42 e42Var = (e42) ih0VarE.c;
                ci6Var = e42Var != null ? (ci6) e42Var : (ci6) ih0VarE.d;
                if (ih0VarE.b) {
                    Log.w("PdfBox-Android", "Using fallback font " + ci6Var.getName() + " for CID-keyed TrueType font " + o());
                }
            }
            this.t = ci6Var;
        }
        this.x = ci6Var.J(false);
        this.u = s();
    }

    @Override // com.aibrowser.runtime.ab4
    public final sl3 d() {
        sl3 sl3Var = this.y;
        if (sl3Var != null) {
            return sl3Var;
        }
        sl3 sl3Var2 = new sl3(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
        this.y = sl3Var2;
        return sl3Var2;
    }

    @Override // com.aibrowser.runtime.ab4
    public final y60 e() {
        vc4 vc4VarD;
        y60 y60Var = this.z;
        if (y60Var != null) {
            return y60Var;
        }
        y60 y60VarJ = (r() == null || (vc4VarD = r().d()) == null || (Float.compare(vc4VarD.e(), 0.0f) == 0 && Float.compare(vc4VarD.f(), 0.0f) == 0 && Float.compare(vc4VarD.g(), 0.0f) == 0 && Float.compare(vc4VarD.h(), 0.0f) == 0)) ? this.t.j() : new y60(vc4VarD.e(), vc4VarD.f(), vc4VarD.g(), vc4VarD.h());
        this.z = y60VarJ;
        return y60VarJ;
    }

    @Override // com.aibrowser.runtime.ab4
    public final float f(int i) {
        int iK = k(i);
        ci6 ci6Var = this.t;
        hg2 hg2Var = (hg2) ci6Var.D("hmtx");
        float fB = hg2Var != null ? hg2Var.b(iK) : 250;
        int iL = ci6Var.L();
        return iL != 1000 ? (1000.0f / iL) * fB : fB;
    }

    @Override // com.aibrowser.runtime.ee4
    public final Path g(int i) {
        ci6 ci6Var = this.t;
        if (ci6Var instanceof d54) {
            d54 d54Var = (d54) ci6Var;
            if (d54Var.m.containsKey("CFF ")) {
                return d54Var.X().f.c(k(i)).a();
            }
        }
        ub2 ub2VarB = ci6Var.a().b(k(i));
        return ub2VarB != null ? ub2VarB.a() : new Path();
    }

    @Override // com.aibrowser.runtime.ab4
    public final boolean h() {
        return this.v;
    }

    @Override // com.aibrowser.runtime.p94
    public final int i(int i) {
        String str;
        mh0 mh0Var = this.k.u;
        HashMap map = mh0Var.j;
        HashMap map2 = mh0Var.h;
        return (!map.isEmpty() || !mh0Var.k.isEmpty() || map2.isEmpty() || (str = (String) map2.get(Integer.valueOf(i))) == null) ? mh0Var.b(i) : str.codePointAt(0);
    }

    @Override // com.aibrowser.runtime.p94
    public final int k(int i) {
        boolean z = this.v;
        int[] iArr = this.u;
        if (z) {
            int i2 = i(i);
            if (iArr != null) {
                if (i2 < iArr.length) {
                    return iArr[i2];
                }
            } else if (i2 < this.t.x()) {
                return i2;
            }
        } else {
            if (iArr == null || this.w) {
                String strC = this.k.C(i);
                if (strC != null) {
                    if (strC.length() > 1) {
                        Log.w("PdfBox-Android", "Trying to map multi-byte character using 'cmap', result will be poor");
                    }
                    return this.x.b(strC.codePointAt(0));
                }
                Integer numValueOf = Integer.valueOf(i);
                HashSet hashSet = this.A;
                if (!hashSet.contains(numValueOf)) {
                    hashSet.add(Integer.valueOf(i));
                    Log.w("PdfBox-Android", "Failed to find a character mapping for " + i + " in " + o());
                }
                return i(i);
            }
            Log.w("PdfBox-Android", "Using non-embedded GIDs in font " + o());
            int i3 = i(i);
            if (i3 < iArr.length) {
                return iArr[i3];
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // com.aibrowser.runtime.p94
    public final byte[] l(int i) {
        int iB;
        byte[] bArr;
        boolean z = this.v;
        sr0 sr0Var = this.x;
        if (z) {
            wd4 wd4Var = this.k;
            if (!wd4Var.u.b.startsWith("Identity-")) {
                mh0 mh0Var = wd4Var.v;
                if (mh0Var != null) {
                    iB = mh0Var.b(i);
                } else {
                    iB = -1;
                }
            } else if (sr0Var != null) {
                iB = sr0Var.b(i);
            } else {
                iB = -1;
            }
            if (iB == -1) {
                mh0 mh0Var2 = wd4Var.l;
                if (mh0Var2 != null && (bArr = (byte[]) mh0Var2.i.get(Character.toString((char) i))) != null) {
                    return bArr;
                }
                iB = 0;
            }
        } else {
            iB = sr0Var.b(i);
        }
        if (iB != 0) {
            return new byte[]{(byte) ((iB >> 8) & 255), (byte) (iB & 255)};
        }
        bv1.n("No glyph for U+%04X (%c) in font %s", new Object[]{Integer.valueOf(i), Character.valueOf((char) i), o()});
        return null;
    }
}
