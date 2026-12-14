package com.aibrowser.runtime;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f30 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ f30(z72 z72Var, ku3 ku3Var, ku3 ku3Var2) {
        this.k = (byte) 13;
        this.l = z72Var;
        this.n = ku3Var;
        this.m = ku3Var2;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() throws ni1 {
        c15 c15Var;
        byte b = 0;
        g11 g11Var = null;
        switch (this.k) {
            case 0:
                ff6 ff6Var = (ff6) this.l;
                d31 d31Var = (d31) this.m;
                ku3 ku3Var = (ku3) this.n;
                if (ff6Var.b()) {
                    qp2.U(d31Var, null, null, new sk((byte) 2, g11Var, ff6Var), 3);
                    ku3Var.setValue(Boolean.FALSE);
                }
                return nm6.a;
            case 1:
                x70 x70Var = (x70) this.l;
                c15 c15VarE1 = x70.e1(x70Var, (qz3) this.m, (f8) this.n);
                if (c15VarE1 == null) {
                    return null;
                }
                j01 j01Var = x70Var.y;
                if (eo2.a(j01Var.F, -1L)) {
                    ul2.c("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return c15VarE1.k(j01Var.i1(c15VarE1, j01Var.f1(), 0L) ^ (-9223372034707292160L));
            case 2:
                uk ukVar = (uk) this.l;
                nu6 nu6Var = (nu6) this.m;
                j84 j84Var = (j84) this.n;
                if (ukVar != null) {
                    pb0 pb0Var = new pb0(j84Var, b);
                    xy5 xy5Var = nu6Var.d;
                    if (!((mu6) xy5Var.getValue()).b) {
                        xy5Var.j(null, mu6.a((mu6) xy5Var.getValue(), null, 1));
                        qp2.U(b91.D(nu6Var), null, null, new yo2(ukVar, nu6Var, pb0Var, null), 3);
                    }
                }
                return nm6.a;
            case 3:
                ((r46) this.l).j(dt5.a, (uk) this.m, (String) this.n);
                return nm6.a;
            case 4:
                ym0 ym0Var = (ym0) this.l;
                List<Certificate> listB = (List) this.m;
                String str = (String) this.n;
                gc8 gc8Var = ym0Var.b;
                if (gc8Var != null) {
                    listB = gc8Var.b(str, listB);
                }
                ArrayList arrayList = new ArrayList(js0.p0(listB, 10));
                for (Certificate certificate : listB) {
                    certificate.getClass();
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ym0 ym0Var2 = (ym0) this.l;
                sd2 sd2Var = (sd2) this.m;
                f6 f6Var = (f6) this.n;
                gc8 gc8Var2 = ym0Var2.b;
                gc8Var2.getClass();
                return gc8Var2.b(f6Var.i.d, sd2Var.a());
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                j01 j01Var2 = (j01) this.l;
                rn6 rn6Var = (rn6) this.m;
                a80 a80Var = (a80) this.n;
                nm6 nm6Var = nm6.a;
                q70 q70Var = j01Var2.D;
                while (true) {
                    nu3 nu3Var = q70Var.a;
                    int i = nu3Var.m;
                    if (i != 0) {
                        if (i == 0) {
                            zu3.n("MutableVector is empty.");
                            return null;
                        }
                        c15 c15Var2 = (c15) ((g01) nu3Var.k[i - 1]).a.a();
                        if (c15Var2 == null ? true : j01.g1(j01Var2, c15Var2, 0L, 0L, 3)) {
                            nu3 nu3Var2 = q70Var.a;
                            ((g01) nu3Var2.k(nu3Var2.m - 1)).b.resumeWith(nm6Var);
                        }
                    }
                }
                if (j01Var2.E && (c15Var = (c15) j01Var2.C.a()) != null && j01.g1(j01Var2, c15Var, 0L, 0L, 3)) {
                    j01Var2.E = false;
                }
                rn6Var.e = j01Var2.e1(a80Var, 0L);
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                z92 z92Var = (z92) this.l;
                an0 an0Var = (an0) this.m;
                au5 au5Var = (au5) this.n;
                fx0 fx0Var = z92Var.M;
                an0 an0Var2 = fx0Var.b;
                try {
                    fx0Var.b = an0Var;
                    au5 au5Var2 = z92Var.G;
                    int[] iArr = z92Var.o;
                    et3 et3Var = z92Var.v;
                    z92Var.o = null;
                    z92Var.v = null;
                    try {
                        z92Var.G = au5Var;
                        boolean z = fx0Var.e;
                        try {
                            fx0Var.e = false;
                            z92Var.B(null, null);
                            fx0Var.e = z;
                            z92Var.G = au5Var2;
                            z92Var.o = iArr;
                            z92Var.v = et3Var;
                            fx0Var.b = an0Var2;
                            return nm6.a;
                        } catch (Throwable th) {
                            fx0Var.e = z;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        z92Var.G = au5Var2;
                        z92Var.o = iArr;
                        z92Var.v = et3Var;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    fx0Var.b = an0Var2;
                    throw th3;
                }
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                o82 o82Var = (o82) this.l;
                m15 m15Var = (m15) this.m;
                kg2 kg2Var = (kg2) this.n;
                gj3 gj3Var = (gj3) m15Var.k;
                du3 du3Var = gj3Var.w;
                if (du3Var == null) {
                    long[] jArr = gd5.a;
                    du3Var = new du3();
                    gj3Var.w = du3Var;
                }
                Object objG = du3Var.g(kg2Var);
                if (objG == null) {
                    objG = new ej3(gj3Var);
                    du3Var.n(kg2Var, objG);
                }
                ej3 ej3Var = (ej3) objG;
                ej3Var.k = false;
                o82Var.invoke(ej3Var, kg2Var);
                return nm6.a;
            case lo8.a /* 9 */:
                xq5 xq5Var = (xq5) this.l;
                d31 d31Var2 = (d31) this.m;
                xq5 xq5Var2 = (xq5) this.n;
                if (((Boolean) xq5Var.c.d.A(yq5.l)).booleanValue()) {
                    qp2.U(d31Var2, null, null, new wp3(xq5Var2, g11Var, (byte) 6), 3);
                }
                return Boolean.TRUE;
            case lo8.b /* 10 */:
                t92 t92Var = (t92) this.l;
                eu5 eu5Var = (eu5) this.m;
                m64 m64Var = (m64) this.n;
                if (t92Var != null) {
                    eu5Var.a(eu5Var.c(t92Var) - eu5Var.t);
                }
                List listB2 = hd8.b(eu5Var, null, eu5Var.t, null);
                ww0 ww0Var = (ww0) is0.O0(listB2);
                Integer num = ww0Var != null ? ww0Var.b : null;
                List listK = m64Var.k(num);
                if (num != null && !listK.isEmpty()) {
                    listK = is0.T0(qp2.V(new ww0(((ww0) is0.D0(listK)).a, null, num)), is0.A0(1, listK));
                }
                return new uw0(is0.T0(listB2, listK), m64Var.l());
            case 11:
                pt8 pt8Var = (pt8) this.l;
                p6 p6Var = (p6) this.m;
                f8 f8Var = (f8) this.n;
                if (!pt8Var.d) {
                    if (pt8Var.e()) {
                        p6Var.A(pt8Var.c());
                    } else {
                        f8Var.a();
                    }
                }
                return nm6.a;
            case lo8.c /* 12 */:
                Object obj = this.l;
                Object obj2 = this.m;
                fr2 fr2Var = (fr2) this.n;
                StringBuilder sb = new StringBuilder("Attempting to assign conflicting values '");
                sb.append(obj);
                sb.append("' and '");
                sb.append(obj2);
                sb.append("' to field '");
                return l8.j(sb, ((jv3) fr2Var.l).c, '\'');
            case 13:
                z72 z72Var = (z72) this.l;
                ku3 ku3Var2 = (ku3) this.n;
                ku3 ku3Var3 = (ku3) this.m;
                Boolean bool = Boolean.FALSE;
                ku3Var2.setValue(bool);
                ku3Var3.setValue(bool);
                z72Var.a();
                return nm6.a;
            case 14:
                ((k82) this.l).A(nj5.a((nj5) this.m, (vv) this.n, false, false, null, false, false, false, null, null, false, false, null, false, false, false, false, false, null, null, 1048574));
                return nm6.a;
            case xb8.e /* 15 */:
                ((k82) this.l).A(nj5.a((nj5) this.m, null, false, false, null, false, false, false, (mr) this.n, null, false, false, null, false, false, false, false, false, null, null, 1048447));
                return nm6.a;
            case 16:
                ((k82) this.l).A(nj5.a((nj5) this.m, null, false, false, (ue6) this.n, false, false, false, null, null, false, false, null, false, false, false, false, false, null, null, 1048567));
                return nm6.a;
            case 17:
                String str2 = (String) this.l;
                k82 k82Var = (k82) this.m;
                nj5 nj5Var = (nj5) this.n;
                if (str2 != null) {
                    k82Var.A(nj5.a(nj5Var, null, false, false, null, false, false, false, null, null, false, false, null, false, false, false, false, false, str2, null, 786431));
                }
                return nm6.a;
            case 18:
                k82 k82Var2 = (k82) this.l;
                nj5 nj5Var2 = (nj5) this.m;
                ((ku3) this.n).setValue("");
                k82Var2.A(nj5.a(nj5Var2, null, false, false, null, false, false, false, null, null, false, false, null, false, false, false, false, false, "", null, 786431));
                return nm6.a;
            default:
                ((k82) this.l).A(nj5.a((nj5) this.m, null, false, false, null, false, false, false, null, null, false, false, (p11) this.n, false, false, false, false, false, null, null, 1046527));
                return nm6.a;
        }
    }

    public /* synthetic */ f30(z92 z92Var, an0 an0Var, au5 au5Var, as3 as3Var) {
        this.k = (byte) 7;
        this.l = z92Var;
        this.m = an0Var;
        this.n = au5Var;
    }

    public /* synthetic */ f30(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }
}
