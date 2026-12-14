package com.aibrowser.runtime;

import android.graphics.Path;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xd4 extends dd4 {
    public final hh0 A;
    public final e42 B;
    public final boolean C;
    public y60 D;
    public Float x;
    public sl3 y;
    public final g6 z;

    public xd4(vh0 vh0Var) throws Throwable {
        byte[] bArrI;
        id4 id4VarE;
        super(vh0Var);
        new HashMap();
        hh0 hh0Var = null;
        this.x = null;
        za4 za4Var = this.n;
        if (za4Var == null || (id4VarE = za4Var.e()) == null) {
            bArrI = null;
        } else {
            bArrI = id4VarE.i();
            if (bArrI.length == 0) {
                Log.e("PdfBox-Android", "Invalid data for embedded Type1C font " + M());
                bArrI = null;
            }
        }
        if (bArrI != null) {
            try {
                kg0 kg0Var = (kg0) new eh0((byte) 0).Y(bArrI, new qe0((byte) 27)).get(0);
                if (kg0Var instanceof hh0) {
                    hh0Var = (hh0) kg0Var;
                } else {
                    Log.e("PdfBox-Android", "Expected CFFType1Font, got ".concat(kg0Var.getClass().getSimpleName()));
                }
            } catch (IOException e) {
                Log.e("PdfBox-Android", "Can't read the embedded Type1C font " + M(), e);
            }
        }
        this.A = hh0Var;
        if (hh0Var != null) {
            this.B = hh0Var;
            this.C = true;
        } else {
            qh0 qh0VarH = pj8.a().h(M(), za4Var);
            e42 e42Var = (e42) qh0VarH.c;
            this.B = e42Var;
            if (qh0VarH.b) {
                Log.w("PdfBox-Android", "Using fallback font " + e42Var.getName() + " for " + M());
            }
            this.C = false;
        }
        K();
        g6 g6VarC = d().c();
        this.z = g6VarC;
        g6VarC.f(1000.0d, 1000.0d);
    }

    @Override // com.aibrowser.runtime.ya4
    public final int B(ByteArrayInputStream byteArrayInputStream) {
        return byteArrayInputStream.read();
    }

    @Override // com.aibrowser.runtime.dd4
    public final Path H(String str) {
        if (str.equals(".notdef") && !this.C && !y()) {
            return new Path();
        }
        boolean zEquals = "sfthyphen".equals(str);
        e42 e42Var = this.B;
        if (zEquals) {
            return e42Var.w("hyphen");
        }
        if ("nbspace".equals(str)) {
            return !e42Var.m("space") ? new Path() : e42Var.w("space");
        }
        return e42Var.w(str);
    }

    @Override // com.aibrowser.runtime.dd4
    public final boolean J(String str) {
        return this.B.m(str);
    }

    @Override // com.aibrowser.runtime.dd4
    public final dr1 L() {
        r42 r42Var;
        if (!this.C && (r42Var = this.m) != null) {
            return new de0(r42Var);
        }
        e42 e42Var = this.B;
        return e42Var instanceof xq1 ? de0.g(((xq1) e42Var).a()) : zx5.n;
    }

    public final String M() {
        return this.k.u0(ci0.P);
    }

    public final String N(String str) {
        if (!this.C) {
            e42 e42Var = this.B;
            if (!e42Var.m(str)) {
                String strD = this.u.d(str);
                if (strD == null || strD.length() != 1) {
                    return ".notdef";
                }
                String strA = ba8.a(strD.codePointAt(0));
                return e42Var.m(strA) ? strA : ".notdef";
            }
        }
        return str;
    }

    @Override // com.aibrowser.runtime.ya4, com.aibrowser.runtime.ab4
    public final sl3 d() {
        List listD;
        sl3 sl3Var = ya4.s;
        sl3 sl3Var2 = this.y;
        if (sl3Var2 != null) {
            return sl3Var2;
        }
        try {
            listD = this.B.d();
        } catch (IOException unused) {
            this.y = sl3Var;
            listD = null;
        }
        if (listD == null || listD.size() != 6) {
            return sl3Var;
        }
        sl3 sl3Var3 = new sl3(((Number) listD.get(0)).floatValue(), ((Number) listD.get(1)).floatValue(), ((Number) listD.get(2)).floatValue(), ((Number) listD.get(3)).floatValue(), ((Number) listD.get(4)).floatValue(), ((Number) listD.get(5)).floatValue());
        this.y = sl3Var3;
        return sl3Var3;
    }

    @Override // com.aibrowser.runtime.ab4
    public final y60 e() {
        vc4 vc4VarD;
        y60 y60Var = this.D;
        if (y60Var != null) {
            return y60Var;
        }
        za4 za4Var = this.n;
        y60 y60VarJ = (za4Var == null || (vc4VarD = za4Var.d()) == null || (vc4VarD.e() == 0.0f && vc4VarD.f() == 0.0f && vc4VarD.g() == 0.0f && vc4VarD.h() == 0.0f)) ? this.B.j() : new y60(vc4VarD.e(), vc4VarD.f(), vc4VarD.g(), vc4VarD.h());
        this.D = y60VarJ;
        return y60VarJ;
    }

    @Override // com.aibrowser.runtime.ab4
    public final float f(int i) {
        float[] fArr = {this.B.t(N(this.t.f(i))), 0.0f};
        this.z.i(fArr, fArr);
        return fArr[0];
    }

    @Override // com.aibrowser.runtime.ab4
    public final String getName() {
        return M();
    }

    @Override // com.aibrowser.runtime.ab4
    public final boolean h() {
        return this.C;
    }

    @Override // com.aibrowser.runtime.ya4
    public final byte[] k(int i) {
        String strA = this.u.a(i);
        if (!this.t.l.containsKey(strA)) {
            bv1.n("U+%04X ('%s') is not available in this font's encoding: %s", new Object[]{Integer.valueOf(i), strA, this.t.d()});
            return null;
        }
        String strN = N(strA);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(this.t.l);
        if (!strN.equals(".notdef") && this.B.m(strN)) {
            return new byte[]{(byte) ((Integer) mapUnmodifiableMap.get(strA)).intValue()};
        }
        bv1.n("No glyph for U+%04X in font %s", new Object[]{Integer.valueOf(i), M()});
        return null;
    }

    @Override // com.aibrowser.runtime.ya4
    public final float n() {
        Float fValueOf = this.x;
        if (fValueOf == null) {
            fValueOf = Float.valueOf(500.0f);
            this.x = fValueOf;
        }
        return fValueOf.floatValue();
    }

    @Override // com.aibrowser.runtime.ya4
    public final float u(String str) {
        float fB = 0.0f;
        hh0 hh0Var = this.A;
        if (hh0Var == null) {
            Log.w("PdfBox-Android", "No embedded CFF font, returning 0");
            return 0.0f;
        }
        for (int i = 0; i < str.length(); i++) {
            fB += hh0Var.e(this.u.a(str.codePointAt(i))).b();
        }
        return fB;
    }
}
