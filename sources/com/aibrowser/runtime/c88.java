package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c88 {
    public static final void a(ct[] ctVarArr, z92 z92Var, int i) {
        z92Var.X(-1295455224);
        z92Var.U(608046604, Integer.valueOf(ctVarArr.length));
        int i2 = (z92Var.d(ctVarArr.length) ? 4 : 0) | i;
        for (ct ctVar : ctVarArr) {
            i2 |= z92Var.f(ctVar) ? 4 : 0;
        }
        z92Var.p(false);
        if ((i2 & 14) == 0) {
            i2 |= 2;
        }
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            od3 od3Var = (od3) z92Var.j(ch3.a);
            fe2 fe2Var = new fe2(2);
            fe2Var.a(od3Var);
            fe2Var.d(ctVarArr);
            ArrayList arrayList = fe2Var.a;
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zH = z92Var.h(ctVarArr) | z92Var.h(od3Var);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                objK = new v(od3Var, ctVarArr, (byte) 9);
                z92Var.g0(objK);
            }
            rl3.h(array, (k82) objK, z92Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ik3(ctVarArr, i, (byte) 7);
        }
    }

    public static final void b(ct ctVar, String str, boolean z, z92 z92Var, int i) {
        int i2;
        z92Var.X(-78319044);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(ctVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.g(z) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            lq3 lq3VarN0 = he.n0(qt5.f(iq3.k, 48.0f, 2), str.concat("_visibility"));
            boolean z2 = (i2 & 14) == 4;
            Object objK = z92Var.K();
            if (z2 || objK == dx0.a) {
                objK = new s6(ctVar, (byte) 3);
                z92Var.g0(objK);
            }
            y75.l((z72) objK, lq3VarN0, z, null, null, null, ds3.e0(863007097, new z50(ctVar, (byte) 6), z92Var), z92Var, (i2 & 896) | 805306368, 504);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new kt(ctVar, str, z, i);
        }
    }

    public static final void c(final ct ctVar, final String str, String str2, boolean z, o32 o32Var, final z72 z72Var, z92 z92Var, final int i, final int i2) {
        int i3;
        o32 o32Var2;
        int i4;
        String str3;
        z92 z92Var2;
        final o32 o32Var3;
        o32 o32Var4;
        final boolean z2 = z;
        ctVar.getClass();
        str.getClass();
        z72Var.getClass();
        z92Var.X(1650920981);
        if ((i & 6) == 0) {
            i3 = i | (z92Var.f(ctVar) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i3 | (z92Var.f(str) ? 32 : 16) | (z92Var.g(z2) ? 2048 : 1024);
        int i6 = i2 & 16;
        if (i6 != 0) {
            i4 = i5 | 24576;
            o32Var2 = o32Var;
        } else {
            o32Var2 = o32Var;
            i4 = i5 | (z92Var.f(o32Var2) ? 16384 : 8192);
        }
        int i7 = i4 | (z92Var.h(z72Var) ? 131072 : 65536);
        if (z92Var.N(i7 & 1, (i7 & 74899) != 74898)) {
            wz7 wz7Var = dx0.a;
            if (i6 != 0) {
                Object objK = z92Var.K();
                if (objK == wz7Var) {
                    objK = new o32();
                    z92Var.g0(objK);
                }
                o32Var4 = (o32) objK;
            } else {
                o32Var4 = o32Var2;
            }
            gr0 gr0Var = (gr0) z92Var.j(ay0.e);
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = ip2.A(Boolean.FALSE);
                z92Var.g0(objK2);
            }
            ku3 ku3Var = (ku3) objK2;
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, iq3.k);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, gt0VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            int i8 = i7 >> 3;
            mb6.b(str, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).m, z92Var, i8 & 14, 0, 131070);
            z92Var2 = z92Var;
            rx4 rx4VarA = ay0.d.a(null);
            dt dtVar = new dt(ctVar, str2, o32Var4, str, z2, gr0Var, z72Var, ku3Var);
            z2 = z2;
            b91.f(rx4VarA, ds3.e0(200753695, dtVar, z92Var2), z92Var2, 56);
            str3 = str2;
            b(ctVar, str3, z2, z92Var2, (i7 & 14) | 48 | (i8 & 896));
            z92Var2.p(true);
            o32Var3 = o32Var4;
        } else {
            str3 = str2;
            z92Var2 = z92Var;
            z92Var2.Q();
            o32Var3 = o32Var2;
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            final String str4 = str3;
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.gt
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    c88.c(ctVar, str, str4, z2, o32Var3, z72Var, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void d(CharSequence charSequence, char[] cArr, int i, int i2, int i3) {
        if (charSequence instanceof l76) {
            d(((l76) charSequence).m, cArr, i, i2, i3);
            return;
        }
        while (i2 < i3) {
            cArr[i] = charSequence.charAt(i2);
            i2++;
            i++;
        }
    }
}
