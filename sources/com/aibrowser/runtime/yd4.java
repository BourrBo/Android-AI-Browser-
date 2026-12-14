package com.aibrowser.runtime;

import android.graphics.Path;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class yd4 extends dd4 {
    public static final HashMap D;
    public static final yd4 E;
    public static final yd4 F;
    public static final yd4 G;
    public static final yd4 H;
    public final g6 A;
    public y60 B;
    public final AbstractMap C;
    public final e42 x;
    public final boolean y;
    public sl3 z;

    static {
        HashMap map = new HashMap();
        D = map;
        map.put("ff", "f_f");
        map.put("ffi", "f_f_i");
        map.put("ffl", "f_f_l");
        map.put("fi", "f_i");
        map.put("fl", "f_l");
        map.put("st", "s_t");
        map.put("IJ", "I_J");
        map.put("ij", "i_j");
        map.put("ellipsis", "elipsis");
        new yd4("Times-Roman");
        new yd4("Times-Bold");
        new yd4("Times-Italic");
        new yd4("Times-BoldItalic");
        E = new yd4("Helvetica");
        F = new yd4("Helvetica-Bold");
        new yd4("Helvetica-Oblique");
        new yd4("Helvetica-BoldOblique");
        new yd4("Courier");
        new yd4("Courier-Bold");
        new yd4("Courier-Oblique");
        new yd4("Courier-BoldOblique");
        G = new yd4("Symbol");
        H = new yd4("ZapfDingbats");
    }

    public yd4(vh0 vh0Var) throws Throwable {
        int i;
        super(vh0Var);
        this.C = new HashMap();
        za4 za4Var = this.n;
        boolean z = false;
        ni6 ni6VarO0 = null;
        if (za4Var != null) {
            if (za4Var.e() != null) {
                Log.w("PdfBox-Android", "/FontFile3 for Type1 font not supported");
            }
            th0 th0VarL0 = za4Var.k.l0(ci0.Q1);
            id4 id4Var = th0VarL0 instanceof ki0 ? new id4((ki0) th0VarL0) : null;
            if (id4Var != null) {
                try {
                    ki0 ki0Var = (ki0) id4Var.l;
                    int iR0 = ki0Var.r0(ci0.N2, null, -1);
                    int iR1 = ki0Var.r0(ci0.O2, null, -1);
                    byte[] bArrI = id4Var.i();
                    if (bArrI.length == 0) {
                        throw new IOException("Font data unavailable");
                    }
                    int iP = P(iR0, bArrI);
                    int iQ = Q(bArrI, iP, iR1);
                    if ((bArrI[0] & 255) == 128) {
                        ni6VarO0 = ni6.c(bArrI);
                    } else {
                        if (iP < 0 || iP > (i = iP + iQ)) {
                            throw new IOException("Invalid length data, actual length: " + bArrI.length + ", /Length1: " + iP + ", /Length2: " + iQ);
                        }
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrI, 0, iP);
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrI, iP, i);
                        if (iP > 0 && iQ > 0) {
                            ni6VarO0 = new d14((byte) 23, z).O0(bArrCopyOfRange, bArrCopyOfRange2);
                        }
                    }
                } catch (d51 unused) {
                    Log.w("PdfBox-Android", "Can't read damaged embedded Type1 font " + za4Var.f());
                } catch (IOException e) {
                    Log.e("PdfBox-Android", "Can't read the embedded Type1 font " + za4Var.f(), e);
                }
            }
        }
        this.y = ni6VarO0 != null;
        if (ni6VarO0 != null) {
            this.x = ni6VarO0;
        } else {
            qh0 qh0VarH = pj8.a().h(N(), za4Var);
            e42 e42Var = (e42) qh0VarH.c;
            this.x = e42Var;
            if (qh0VarH.b) {
                Log.w("PdfBox-Android", "Using fallback font " + e42Var.getName() + " for " + N());
            }
        }
        K();
        g6 g6VarC = d().c();
        this.A = g6VarC;
        g6VarC.f(1000.0d, 1000.0d);
    }

    public static int M(int i, byte[] bArr) {
        byte b;
        while (i > 0) {
            if (bArr[i] == 101 && bArr[i + 1] == 120 && bArr[i + 2] == 101 && bArr[i + 3] == 99) {
                int i2 = i + 4;
                while (i2 < bArr.length && ((b = bArr[i2]) == 13 || b == 10 || b == 32 || b == 9)) {
                    i2++;
                }
                return i2;
            }
            i--;
        }
        return i;
    }

    @Override // com.aibrowser.runtime.ya4
    public final int B(ByteArrayInputStream byteArrayInputStream) {
        return byteArrayInputStream.read();
    }

    @Override // com.aibrowser.runtime.dd4
    public final Path H(String str) {
        return (!str.equals(".notdef") || this.y) ? this.x.w(O(str)) : new Path();
    }

    @Override // com.aibrowser.runtime.dd4
    public final boolean J(String str) {
        return this.x.m(O(str));
    }

    @Override // com.aibrowser.runtime.dd4
    public final dr1 L() {
        r42 r42Var;
        if (!this.y && (r42Var = this.m) != null) {
            return new de0(r42Var);
        }
        e42 e42Var = this.x;
        return e42Var instanceof xq1 ? de0.g(((xq1) e42Var).a()) : zx5.n;
    }

    public final String N() {
        return this.k.u0(ci0.P);
    }

    public final String O(String str) {
        Integer num;
        if (!this.y) {
            e42 e42Var = this.x;
            if (!e42Var.m(str)) {
                String str2 = (String) D.get(str);
                if (str2 != null && !str.equals(".notdef") && e42Var.m(str2)) {
                    return str2;
                }
                String strD = this.u.d(str);
                if (strD != null && strD.length() == 1) {
                    String strA = ba8.a(strD.codePointAt(0));
                    if (e42Var.m(strA)) {
                        return strA;
                    }
                    if ("SymbolMT".equals(e42Var.getName()) && (num = (Integer) Collections.unmodifiableMap(l36.n.l).get(str)) != null) {
                        String strA2 = ba8.a(num.intValue() + 61440);
                        if (e42Var.m(strA2)) {
                            return strA2;
                        }
                    }
                }
                return ".notdef";
            }
        }
        return str;
    }

    public final int P(int i, byte[] bArr) {
        int iMax = Math.max(0, i - 4);
        if (iMax <= 0 || iMax > bArr.length - 4) {
            iMax = bArr.length - 4;
        }
        int iM = M(iMax, bArr);
        if (iM == 0 && i > 0) {
            iM = M(bArr.length - 4, bArr);
        }
        if (i - iM == 0 || iM <= 0) {
            return i;
        }
        StringBuilder sbP = ps4.p("Ignored invalid Length1 ", i, " for Type 1 font ");
        sbP.append(N());
        Log.w("PdfBox-Android", sbP.toString());
        return iM;
    }

    public final int Q(byte[] bArr, int i, int i2) {
        if (i2 >= 0 && i2 <= bArr.length - i) {
            return i2;
        }
        StringBuilder sbP = ps4.p("Ignored invalid Length2 ", i2, " for Type 1 font ");
        sbP.append(N());
        Log.w("PdfBox-Android", sbP.toString());
        return bArr.length - i;
    }

    @Override // com.aibrowser.runtime.ya4, com.aibrowser.runtime.ab4
    public final sl3 d() {
        List listD;
        sl3 sl3Var = ya4.s;
        sl3 sl3Var2 = this.z;
        if (sl3Var2 != null) {
            return sl3Var2;
        }
        try {
            listD = this.x.d();
        } catch (IOException unused) {
            this.z = sl3Var;
            listD = null;
        }
        if (listD == null || listD.size() != 6) {
            return sl3Var;
        }
        sl3 sl3Var3 = new sl3(((Number) listD.get(0)).floatValue(), ((Number) listD.get(1)).floatValue(), ((Number) listD.get(2)).floatValue(), ((Number) listD.get(3)).floatValue(), ((Number) listD.get(4)).floatValue(), ((Number) listD.get(5)).floatValue());
        this.z = sl3Var3;
        return sl3Var3;
    }

    @Override // com.aibrowser.runtime.ab4
    public final y60 e() {
        vc4 vc4VarD;
        y60 y60Var = this.B;
        if (y60Var != null) {
            return y60Var;
        }
        za4 za4Var = this.n;
        y60 y60VarJ = (za4Var == null || (vc4VarD = za4Var.d()) == null || (vc4VarD.e() == 0.0f && vc4VarD.f() == 0.0f && vc4VarD.g() == 0.0f && vc4VarD.h() == 0.0f)) ? this.x.j() : new y60(vc4VarD.e(), vc4VarD.f(), vc4VarD.g(), vc4VarD.h());
        this.B = y60VarJ;
        return y60VarJ;
    }

    @Override // com.aibrowser.runtime.ab4
    public final float f(int i) {
        dr1 dr1Var = this.t;
        String strO = O(dr1Var != null ? dr1Var.f(i) : ".notdef");
        if (!this.y && ".notdef".equals(strO)) {
            return 250.0f;
        }
        float[] fArr = {this.x.t(strO), 0.0f};
        this.A.i(fArr, fArr);
        return fArr[0];
    }

    @Override // com.aibrowser.runtime.ab4
    public final String getName() {
        return N();
    }

    @Override // com.aibrowser.runtime.ab4
    public final boolean h() {
        return this.y;
    }

    @Override // com.aibrowser.runtime.ya4
    public final byte[] k(int i) {
        Integer numValueOf = Integer.valueOf(i);
        AbstractMap abstractMap = this.C;
        byte[] bArr = (byte[]) abstractMap.get(numValueOf);
        if (bArr != null) {
            return bArr;
        }
        String strA = this.u.a(i);
        boolean zY = y();
        dr1 dr1Var = this.t;
        e42 e42Var = this.x;
        if (zY) {
            if (!dr1Var.l.containsKey(strA)) {
                bv1.n("U+%04X ('%s') is not available in the font %s, encoding: %s", new Object[]{Integer.valueOf(i), strA, N(), this.t.d()});
                return null;
            }
            if (".notdef".equals(strA)) {
                bv1.n("No glyph for U+%04X in the font %s", new Object[]{Integer.valueOf(i), N()});
                return null;
            }
        } else {
            if (!dr1Var.l.containsKey(strA)) {
                bv1.n("U+%04X ('%s') is not available in the font %s (generic: %s), encoding: %s", new Object[]{Integer.valueOf(i), strA, N(), e42Var.getName(), this.t.d()});
                return null;
            }
            String strO = O(strA);
            if (strO.equals(".notdef") || !e42Var.m(strO)) {
                bv1.n("No glyph for U+%04X in the font %s (generic: %s)", new Object[]{Integer.valueOf(i), N(), e42Var.getName()});
                return null;
            }
        }
        int iIntValue = ((Integer) Collections.unmodifiableMap(this.t.l).get(strA)).intValue();
        if (iIntValue < 0) {
            bv1.n("U+%04X ('%s') is not available in the font %s (generic: %s), encoding: %s", new Object[]{Integer.valueOf(i), strA, N(), e42Var.getName(), this.t.d()});
            return null;
        }
        byte[] bArr2 = {(byte) iIntValue};
        abstractMap.put(Integer.valueOf(i), bArr2);
        return bArr2;
    }

    @Override // com.aibrowser.runtime.ya4
    public final float n() {
        r42 r42Var = this.m;
        return r42Var != null ? r42Var.a() : super.n();
    }

    public yd4(String str) {
        String name;
        super(str);
        this.k.z0(ci0.M4, ci0.b5);
        this.k.B0(ci0.P, str);
        if ("ZapfDingbats".equals(str)) {
            this.t = cz6.n;
        } else if ("Symbol".equals(str)) {
            this.t = l36.n;
        } else {
            this.t = zu6.n;
            this.k.z0(ci0.x1, ci0.o5);
        }
        this.C = new ConcurrentHashMap();
        qh0 qh0VarH = pj8.a().h(N(), this.n);
        e42 e42Var = (e42) qh0VarH.c;
        this.x = e42Var;
        if (qh0VarH.b) {
            try {
                name = e42Var.getName();
            } catch (IOException unused) {
                name = "?";
            }
            Log.w("PdfBox-Android", "Using fallback font " + name + " for base font " + N());
        }
        this.y = false;
        this.A = new g6();
    }
}
