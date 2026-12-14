package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class db4 extends u84 {
    public static final Pattern i = Pattern.compile(".*color\\:\\s*\\#([0-9a-fA-F][0-9a-fA-F][0-9a-fA-F][0-9a-fA-F][0-9a-fA-F][0-9a-fA-F]).*");
    public float g;
    public ci0 h;

    public static w94 n(b94 b94Var) {
        w94 w94Var = new w94(new float[]{0.0f}, da4.l);
        String strV0 = b94Var.k.v0(ci0.T0);
        if (strV0 != null) {
            try {
                oa4 oa4Var = new oa4(strV0.getBytes(io0.d));
                rh0 rh0Var = new rh0();
                p64 p64Var = null;
                rh0 rh0Var2 = null;
                for (Object objW = oa4Var.w(); objW != null; objW = oa4Var.w()) {
                    if (objW instanceof p64) {
                        p64 p64Var2 = (p64) objW;
                        String str = p64Var2.a;
                        if ("g".equals(str) || "rg".equals(str) || "k".equals(str)) {
                            p64Var = p64Var2;
                        } else {
                            rh0Var = rh0Var2;
                        }
                        rh0Var2 = rh0Var;
                        rh0Var = new rh0();
                    } else {
                        rh0Var.f0((th0) objW);
                    }
                }
                if (p64Var != null) {
                    String str2 = p64Var.a;
                    if ("g".equals(str2)) {
                        return new w94(rh0Var2, da4.l);
                    }
                    if ("rg".equals(str2)) {
                        return new w94(rh0Var2, ea4.l);
                    }
                    "k".equals(str2);
                }
            } catch (IOException e) {
                Log.w("PdfBox-Android", "Problem parsing /DA, will use default black", e);
                return w94Var;
            }
        }
        return w94Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:85:0x0238 A[Catch: all -> 0x00a8, IOException -> 0x00ac, TryCatch #7 {IOException -> 0x00ac, all -> 0x00a8, blocks: (B:17:0x0046, B:19:0x006a, B:21:0x0076, B:27:0x00b3, B:29:0x00b7, B:30:0x00ba, B:31:0x00c0, B:35:0x00cc, B:37:0x00d4, B:41:0x00e2, B:43:0x00e8, B:45:0x0111, B:47:0x0121, B:49:0x012e, B:48:0x0125, B:50:0x013a, B:52:0x0143, B:53:0x0146, B:55:0x0152, B:58:0x015b, B:60:0x0161, B:62:0x0165, B:65:0x0179, B:67:0x017f, B:69:0x019a, B:74:0x01a5, B:76:0x01c0, B:78:0x01c6, B:82:0x01d6, B:84:0x01de, B:86:0x026a, B:90:0x028d, B:92:0x0296, B:96:0x02a4, B:97:0x02a8, B:99:0x02b4, B:101:0x02cf, B:103:0x02d5, B:112:0x02ed, B:113:0x0309, B:117:0x036a, B:119:0x0376, B:121:0x037a, B:123:0x03d4, B:135:0x03ee, B:137:0x03f1, B:138:0x03fd, B:140:0x0402, B:141:0x041d, B:130:0x03e1, B:131:0x03e4, B:132:0x03e5, B:133:0x03ec, B:114:0x030d, B:115:0x032b, B:116:0x034b, B:98:0x02af, B:91:0x0292, B:85:0x0238, B:68:0x0191, B:122:0x03d1, B:128:0x03db, B:129:0x03e0), top: B:159:0x0046, inners: #2 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.u84
    public final void g() throws Throwable {
        float[] fArrN0;
        k94 k94Var;
        char c;
        w94 w94Var;
        float f;
        vc4 vc4VarA;
        float f2;
        float fG;
        float fE;
        float f3;
        int i2;
        wc4 wc4VarH;
        ya4 ya4VarG;
        x84 x84Var;
        int i3;
        x84 x84Var2 = this.a;
        b94 b94Var = (b94) x84Var2;
        vh0 vh0Var = b94Var.k;
        int i4 = 0;
        if ("FreeTextCallout".equals(vh0Var.u0(ci0.z2))) {
            th0 th0VarL0 = vh0Var.l0(ci0.A0);
            fArrN0 = th0VarL0 instanceof rh0 ? ((rh0) th0VarL0).n0() : null;
            if (fArrN0 == null || (fArrN0.length != 4 && fArrN0.length != 6)) {
                fArrN0 = new float[0];
            }
        } else {
            fArrN0 = new float[0];
        }
        en enVarA = en.a(b94Var, b94Var.p());
        try {
            k94 k94VarI = i(true);
            try {
                boolean zM0 = k94VarI.m0(b94Var.g(ci0.g0));
                u84.l(k94VarI, b94Var.q());
                w94 w94VarN = n(b94Var);
                boolean zO0 = k94VarI.o0(w94VarN);
                String strV0 = vh0Var.v0(ci0.q1);
                char c2 = 3;
                if (strV0 != null) {
                    Matcher matcher = i.matcher(strV0);
                    if (matcher.find()) {
                        int i5 = Integer.parseInt(matcher.group(1), 16);
                        c = 1;
                        w94Var = new w94(new float[]{((i5 >> 16) & 255) / 255.0f, ((i5 >> 8) & 255) / 255.0f, (i5 & 255) / 255.0f}, ea4.l);
                    } else {
                        c = 1;
                        w94Var = w94VarN;
                    }
                } else {
                    c = 1;
                    w94Var = w94VarN;
                }
                float[] fArr = enVarA.a;
                if (fArr != null) {
                    k94VarI.f0(fArr);
                }
                k94VarI.h0(enVarA.b);
                int i6 = 0;
                while (true) {
                    String str = "None";
                    if (i6 >= fArrN0.length / 2) {
                        break;
                    }
                    int i7 = i6 * 2;
                    char c3 = c2;
                    float f4 = fArrN0[i7];
                    float f5 = fArrN0[i7 + 1];
                    if (i6 == 0) {
                        Set set = u84.c;
                        String strU0 = vh0Var.u0(ci0.L2);
                        if (strU0 != null) {
                            str = strU0;
                        }
                        if (set.contains(str)) {
                            float f6 = fArrN0[2];
                            float f7 = fArrN0[c3];
                            i3 = i6;
                            x84Var = x84Var2;
                            float fSqrt = (float) Math.sqrt(Math.pow(f4 - f6, 2.0d) + Math.pow(f5 - f7, 2.0d));
                            if (Float.compare(fSqrt, 0.0f) != 0) {
                                float f8 = enVarA.b;
                                f4 += ((f6 - f4) / fSqrt) * f8;
                                f5 += ((f7 - f5) / fSqrt) * f8;
                            }
                        } else {
                            x84Var = x84Var2;
                            i3 = i6;
                        }
                        k94VarI.J(f4, f5);
                    } else {
                        x84Var = x84Var2;
                        i3 = i6;
                        k94VarI.H(f4, f5);
                    }
                    i6 = i3 + 1;
                    c2 = c3;
                    i4 = i4;
                    x84Var2 = x84Var;
                }
                x84 x84Var3 = x84Var2;
                int i8 = i4;
                char c4 = c2;
                if (fArrN0.length > 0) {
                    k94VarI.q0();
                }
                if ("FreeTextCallout".equals(vh0Var.u0(ci0.z2))) {
                    ci0 ci0Var = ci0.L2;
                    String strU1 = vh0Var.u0(ci0Var);
                    if (strU1 == null) {
                        strU1 = "None";
                    }
                    if ("None".equals(strU1) || fArrN0.length < 4) {
                        w94Var = w94Var;
                    } else {
                        float f9 = fArrN0[2];
                        float f10 = fArrN0[c4];
                        float f11 = fArrN0[i8];
                        float f12 = fArrN0[c];
                        k94VarI.S();
                        Set set2 = u84.f;
                        String strU2 = vh0Var.u0(ci0Var);
                        if (strU2 == null) {
                            strU2 = "None";
                        }
                        if (set2.contains(strU2)) {
                            k94VarI.r0(sl3.e(Math.atan2(f10 - f12, f9 - f11), f11, f12));
                        } else {
                            k94VarI.r0(sl3.i(f11, f12));
                        }
                        String strU3 = vh0Var.u0(ci0Var);
                        u84.f(strU3 == null ? "None" : strU3, k94VarI, 0.0f, 0.0f, enVarA.b, zO0, zM0, false);
                        k94VarI.P();
                    }
                } else {
                    w94Var = w94Var;
                }
                j94 j94VarO = b94Var.o();
                if (j94VarO != null) {
                    vh0 vh0Var2 = j94VarO.l;
                    String str2 = o94.l;
                    String strU4 = vh0Var2.u0(ci0.f0(o94.l));
                    if (strU4 != null) {
                        str2 = strU4;
                    }
                    if (str2.equals("C")) {
                        vc4VarA = u84.a(x84Var3.k(), b94Var.x());
                        f = 2.0f;
                        rr0 rr0Var = new rr0(k94VarI, vh0Var2.q0(ci0.f0("I"), 0.0f), enVarA.b, x84Var3.k());
                        rr0Var.g(b94Var.v());
                        b94Var.n(rr0Var.m());
                        b94Var.z(rr0Var.l());
                        l94 l94VarI = b94Var.i();
                        l94VarI.h(rr0Var.m());
                        l94VarI.i(g6.e(-rr0Var.g, -rr0Var.h));
                    } else {
                        f = 2.0f;
                        vc4 vc4VarA2 = u84.a(x84Var3.k(), b94Var.x());
                        b94Var.i().h(vc4VarA2);
                        vc4 vc4VarJ = u84.j(vc4VarA2, enVarA.b / 2.0f);
                        k94VarI.a(vc4VarJ.e(), vc4VarJ.f(), vc4VarJ.i(), vc4VarJ.d());
                        vc4VarA = vc4VarA2;
                    }
                } else {
                    f = 2.0f;
                    vc4 vc4VarA3 = u84.a(x84Var3.k(), b94Var.x());
                    b94Var.i().h(vc4VarA3);
                    vc4 vc4VarJ2 = u84.j(vc4VarA3, enVarA.b / 2.0f);
                    k94VarI.a(vc4VarJ2.e(), vc4VarJ2.f(), vc4VarJ2.i(), vc4VarJ2.d());
                    vc4VarA = vc4VarA3;
                }
                k94VarI.w(enVarA.b, zO0, zM0);
                int iR0 = vh0Var.r0(ci0.p4, null, i8);
                k94VarI.r0(sl3.e(Math.toRadians(iR0), r15, r15));
                float fD = (iR0 == 90 || iR0 == 270) ? vc4VarA.d() : vc4VarA.i();
                ya4 ya4Var = yd4.E;
                float f13 = fD - (enVarA.b * 4.0f);
                float fI = ((iR0 == 90 || iR0 == 270) ? vc4VarA.i() : vc4VarA.d()) - (enVarA.b * 4.0f);
                m(b94Var);
                ha4 ha4VarA = this.b.a();
                ga4 ga4Var = ha4VarA.l;
                u95 u95Var = new u95((byte) c4, false);
                u95Var.l = ga4Var;
                v84 v84VarC = ha4VarA.c(u95Var);
                if (v84VarC != null && (wc4VarH = v84VarC.h()) != null && (ya4VarG = wc4VarH.g(this.h)) != null) {
                    ya4Var = ya4VarG;
                }
                if (iR0 == 90) {
                    f2 = (enVarA.b * f) + vc4VarA.f();
                    fG = ((-vc4VarA.e()) - (enVarA.b * f)) - (this.g * 0.7896f);
                    fE = -vc4VarA.g();
                    f3 = enVarA.b;
                } else if (iR0 == 180) {
                    f2 = (enVarA.b * f) + (-vc4VarA.g());
                    fG = ((-vc4VarA.f()) - (enVarA.b * f)) - (this.g * 0.7896f);
                    fE = -vc4VarA.h();
                    f3 = enVarA.b;
                } else if (iR0 != 270) {
                    f2 = (enVarA.b * f) + vc4VarA.e();
                    fG = (vc4VarA.h() - (enVarA.b * f)) - (this.g * 0.7896f);
                    fE = vc4VarA.f();
                    f3 = enVarA.b;
                } else {
                    f2 = (enVarA.b * f) + (-vc4VarA.h());
                    fG = (vc4VarA.g() - (enVarA.b * f)) - (this.g * 0.7896f);
                    fE = vc4VarA.e();
                    f3 = enVarA.b;
                }
                k94VarI.a(f2, (f3 * f) + fE, f13, fI);
                k94VarI.b();
                if (b94Var.h() == null) {
                    i2 = 0;
                } else {
                    if (k94VarI.m) {
                        throw new IllegalStateException("Error: Nested beginText() calls are not allowed.");
                    }
                    k94VarI.v0("BT");
                    k94VarI.m = c;
                    k94VarI.X(ya4Var, this.g);
                    k94VarI.l0(w94Var.a());
                    xv xvVar = new xv();
                    xvVar.a = ya4Var;
                    float f14 = this.g;
                    xvVar.b = f14;
                    xvVar.c = f14 * 1.2f;
                    hn4 hn4Var = new hn4();
                    i2 = 0;
                    hn4Var.b = false;
                    hn4Var.c = 0.0f;
                    hn4Var.f = 0.0f;
                    hn4Var.g = 0.0f;
                    hn4Var.d = k94VarI;
                    hn4Var.a = xvVar;
                    hn4Var.e = new zv(b94Var.h());
                    hn4Var.c = fD - (enVarA.b * 4.0f);
                    hn4Var.b = true;
                    hn4Var.f = f2;
                    hn4Var.g = fG;
                    try {
                        try {
                            new hn4(hn4Var).a();
                            k94VarI.x();
                        } catch (IllegalArgumentException e) {
                            throw new IOException(e);
                        }
                    } catch (Throwable th) {
                        k94VarI.x();
                        throw th;
                    }
                }
                if (fArrN0.length > 0) {
                    vc4 vc4VarK = x84Var3.k();
                    float fMax = Float.MIN_VALUE;
                    float fMin = Float.MAX_VALUE;
                    float fMax2 = Float.MIN_VALUE;
                    float fMin2 = Float.MAX_VALUE;
                    for (int i9 = i2; i9 < fArrN0.length / 2; i9++) {
                        int i10 = i9 * 2;
                        float f15 = fArrN0[i10];
                        float f16 = fArrN0[i10 + 1];
                        fMin = Math.min(fMin, f15);
                        fMin2 = Math.min(fMin2, f16);
                        fMax = Math.max(fMax, f15);
                        fMax2 = Math.max(fMax2, f16);
                    }
                    vc4VarK.k(Math.min(fMin - (enVarA.b * 10.0f), vc4VarK.e()));
                    vc4VarK.l(Math.min(fMin2 - (enVarA.b * 10.0f), vc4VarK.f()));
                    vc4VarK.n(Math.max((enVarA.b * 10.0f) + fMax, vc4VarK.g()));
                    vc4VarK.o(Math.max((enVarA.b * 10.0f) + fMax2, vc4VarK.h()));
                    b94Var.n(vc4VarK);
                    b94Var.i().h(x84Var3.k());
                }
                wk8.b(k94VarI);
            } catch (IOException e2) {
                e = e2;
                k94Var = k94VarI;
                try {
                    Log.e("PdfBox-Android", e.getMessage(), e);
                    wk8.b(k94Var);
                } catch (Throwable th2) {
                    th = th2;
                    wk8.b(k94Var);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                k94Var = k94VarI;
                wk8.b(k94Var);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            k94Var = null;
        } catch (Throwable th4) {
            th = th4;
            k94Var = null;
        }
    }

    public final void m(b94 b94Var) {
        vh0 vh0Var = b94Var.k;
        ci0 ci0Var = ci0.T0;
        String strV0 = vh0Var.v0(ci0Var);
        if (strV0 == null) {
            ha4 ha4VarA = this.b.a();
            ga4 ga4Var = ha4VarA.l;
            u95 u95Var = new u95((byte) 3, false);
            u95Var.l = ga4Var;
            v84 v84VarC = ha4VarA.c(u95Var);
            if (v84VarC != null && (strV0 = v84VarC.l.v0(ci0Var)) == null) {
                strV0 = "";
            }
        }
        if (strV0 == null) {
            return;
        }
        try {
            oa4 oa4Var = new oa4(strV0.getBytes(io0.d));
            rh0 rh0Var = new rh0();
            rh0 rh0Var2 = new rh0();
            while (true) {
                Object objW = oa4Var.w();
                if (objW == null) {
                    break;
                }
                if (objW instanceof p64) {
                    if (!"Tf".equals(((p64) objW).a)) {
                        rh0Var = rh0Var2;
                    }
                    rh0Var2 = rh0Var;
                    rh0Var = new rh0();
                } else {
                    rh0Var.f0((th0) objW);
                }
            }
            if (rh0Var2.k.size() >= 2) {
                th0 th0VarG0 = rh0Var2.g0(0);
                if (th0VarG0 instanceof ci0) {
                    this.h = (ci0) th0VarG0;
                }
                th0 th0VarG1 = rh0Var2.g0(1);
                if (th0VarG1 instanceof ei0) {
                    this.g = ((ei0) th0VarG1).f0();
                }
            }
        } catch (IOException e) {
            Log.w("PdfBox-Android", "Problem parsing /DA, will use default 'Helv 10'", e);
        }
    }
}
