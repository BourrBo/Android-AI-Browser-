package com.aibrowser.runtime;

import com.aibrowser.app.MainActivity;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g8 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ g8(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        wz7 wz7Var = dx0.a;
        boolean z = false;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.n;
        Object obj4 = this.m;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                x8.b((y8) obj5, (String) obj4, (v7) obj3, (z92) obj, hw2.z(9));
                break;
            case 1:
                ((Integer) obj2).getClass();
                t68.a((z72) obj5, (nh1) obj4, (mv0) obj3, (z92) obj, hw2.z(385));
                break;
            case 2:
                lq3 lq3Var = (lq3) obj5;
                ku3 ku3Var = (ku3) obj4;
                mv0 mv0Var = (mv0) obj3;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    Object objK = z92Var.K();
                    if (objK == wz7Var) {
                        objK = new e8(ku3Var, (byte) 1);
                        z92Var.g0(objK);
                    }
                    lq3 lq3VarA0 = qp2.a0(lq3Var, (k82) objK);
                    am3 am3VarC = g70.c(lr0.l, true);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarA0);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(i63.c0);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(wz7.p, z92Var, am3VarC);
                    qu2.M(wz7.o, z92Var, zl4VarL);
                    qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
                    qu2.F(z92Var);
                    qu2.M(wz7.n, z92Var, lq3VarD0);
                    mv0Var.invoke(z92Var, 0);
                    z92Var.p(true);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                qk7.a((o50) obj5, (k82) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                qk7.b((z72) obj5, (k82) obj4, (a60) obj3, (z92) obj, hw2.z(1));
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ti tiVar = (ti) obj5;
                u95 u95Var = (u95) obj4;
                oz5 oz5Var = (oz5) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue() && u95Var == ((u95) oz5Var.m) && ((ga0) u95Var.l).a()) {
                    z = true;
                }
                tiVar.d(str, z);
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                uc0.H((hj2) obj5, (String) obj4, (String) obj3, (z92) obj, hw2.z(1));
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                uk ukVar = (uk) obj5;
                zs5 zs5Var = (zs5) obj4;
                r46 r46Var = (r46) obj3;
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    boolean zH = z92Var2.h(ukVar) | z92Var2.h(zs5Var) | z92Var2.h(r46Var);
                    Object objK2 = z92Var2.K();
                    if (zH || objK2 == wz7Var) {
                        objK2 = new zb0(ukVar, zs5Var, r46Var, (byte) 1);
                        z92Var2.g0(objK2);
                    }
                    y75.l((z72) objK2, null, false, null, null, null, fl7.g, z92Var2, 805306368, 510);
                }
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                jm7.b((jk1) obj5, (k82) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case lo8.a /* 9 */:
                ((Integer) obj2).getClass();
                jm7.c((z72) obj5, (o82) obj4, (tk1) obj3, (z92) obj, hw2.z(1));
                break;
            case lo8.b /* 10 */:
                ((Integer) obj2).getClass();
                xm7.c((af2) obj5, (k82) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                xm7.b((z72) obj5, (k82) obj4, (cf2) obj3, (z92) obj, hw2.z(1));
                break;
            case lo8.c /* 12 */:
                MainActivity mainActivity = (MainActivity) obj5;
                ku3 ku3Var2 = (ku3) obj4;
                uy5 uy5Var = (uy5) obj3;
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i = MainActivity.Z;
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z92Var3.Q();
                } else {
                    lv lvVar = (lv) ku3Var2.getValue();
                    tv tvVarS = mainActivity.s();
                    boolean zBooleanValue = ((Boolean) uy5Var.getValue()).booleanValue();
                    boolean zH2 = z92Var3.h(mainActivity);
                    Object objK3 = z92Var3.K();
                    if (zH2 || objK3 == wz7Var) {
                        objK3 = new dk3(mainActivity, (byte) 0);
                        z92Var3.g0(objK3);
                    }
                    pj6.H(lvVar, tvVarS, zBooleanValue, (z72) objK3, z92Var3, 72, 0);
                }
                break;
            case 13:
                ((Integer) obj2).getClass();
                pj6.G((lv) obj5, (ga0) obj4, (mv0) obj3, (z92) obj, hw2.z(393));
                break;
            case 14:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                qp2.U((d31) obj5, null, null, new uw3(fFloatValue, (wj5) obj4, (pv3) obj3, null), 3);
                break;
            case xb8.e /* 15 */:
                ((Integer) obj2).getClass();
                gs8.a((z72) obj5, (z72) obj4, (j24) obj3, (z92) obj, hw2.z(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                y24.d((z72) obj5, (k82) obj4, (z24) obj3, (z92) obj, hw2.z(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                y24.c((l24) obj5, (k82) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                lr7.e((ml4) obj5, (k82) obj4, (z72) obj3, (z92) obj, hw2.z(1));
                break;
            case 19:
                j15 j15Var = (j15) obj5;
                hf5 hf5Var = (hf5) obj4;
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                long jI = hf5Var.i(hf5Var.e(fFloatValue2 - j15Var.k));
                hf5 hf5Var2 = ((ff5) obj3).a;
                j15Var.k += hf5Var.e(hf5Var.h(hf5Var2.d(hf5Var2.k, jI, 1)));
                break;
            case 20:
                ((Integer) obj2).getClass();
                bt7.h((t7) obj5, (k82) obj4, (lq3) obj3, (z92) obj, hw2.z(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                bt7.t((mf5) obj5, (Set) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                bt7.c((ki5) obj5, (g53) obj4, (lf5) obj3, (z92) obj, hw2.z(9));
                break;
            case 23:
                ((Integer) obj2).getClass();
                bt7.G((List) obj5, (k82) obj4, (lq3) obj3, (z92) obj, hw2.z(385));
                break;
            case 24:
                ((Integer) obj2).getClass();
                bt7.E((ki5) obj5, (z72) obj4, (z72) obj3, (z92) obj, hw2.z(9));
                break;
            case 25:
                ((Integer) obj2).getClass();
                bt7.s((zb5) obj5, (k82) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                bt7.y((String) obj4, (k82) obj5, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            case 27:
                ((Integer) obj2).getClass();
                bt7.K((String) obj4, (k82) obj5, (z72) obj3, (z92) obj, hw2.z(1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                ds3.v((z72) obj5, (z72) obj4, (up5) obj3, (z92) obj, hw2.z(1));
                break;
            default:
                ((Integer) obj2).getClass();
                ds3.b((k10) obj5, (z72) obj4, (k82) obj3, (z92) obj, hw2.z(49));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ g8(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    public /* synthetic */ g8(String str, k82 k82Var, w82 w82Var, int i, byte b) {
        this.k = b;
        this.m = str;
        this.l = k82Var;
        this.n = w82Var;
    }
}
