package com.aibrowser.runtime;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ip5 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ ip5(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        iq3 iq3Var = iq3.k;
        wz7 wz7Var = dx0.a;
        nm6 nm6Var = nm6.a;
        Object obj4 = this.m;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                String str = (String) obj5;
                mv0 mv0Var = (mv0) obj4;
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    lq3 lq3VarW = ds3.W(qt5.a, 16.0f);
                    gt0 gt0VarA = et0.a(new pw(8.0f, new lw((byte) 0)), lr0.x, z92Var, 6);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarW);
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
                    Object objK = z92Var.K();
                    if (objK == wz7Var) {
                        objK = new so5((byte) 0);
                        z92Var.g0(objK);
                    }
                    mb6.b(str, jm5.a(iq3Var, false, (k82) objK), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).g, z92Var, 0, 0, 131068);
                    mv0Var.f(ht0.a, z92Var, 6);
                    z92Var.p(true);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                u51 u51Var = (u51) obj4;
                int iIntValue2 = ((Integer) obj).intValue();
                String str2 = (String) obj2;
                dx3 dx3Var = (dx3) obj3;
                str2.getClass();
                dx3Var.getClass();
                Object obj6 = ((Map) obj5).get(str2);
                obj6.getClass();
                List list = (List) obj6;
                int iOrdinal = (((dx3Var instanceof hs0) || ((zz2) u51Var.k).d().k(iIntValue2)) ? da5.l : da5.k).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        lw.q();
                        return null;
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        u51Var.l(str2, (String) it.next());
                    }
                } else {
                    if (list.size() != 1) {
                        throw new IllegalArgumentException(("Expected one value for argument " + str2 + ", found " + list.size() + "values instead.").toString());
                    }
                    u51Var.m = ps4.l((String) u51Var.m, "/", (String) is0.D0(list));
                }
                return nm6Var;
            case 2:
                nj5 nj5Var = (nj5) obj5;
                k82 k82Var = (k82) obj4;
                z92 z92Var2 = (z92) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var2.N(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ds3.x(nj5Var, k82Var, z92Var2, 0);
                    ds3.i(nj5Var, k82Var, z92Var2, 0);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case 3:
                Spannable spannable = (Spannable) obj5;
                eh ehVar = (eh) obj4;
                ww5 ww5Var = (ww5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int iIntValue5 = ((Integer) obj3).intValue();
                h42 h42Var = ww5Var.f;
                k52 k52Var = ww5Var.c;
                if (k52Var == null) {
                    k52Var = k52.m;
                }
                i52 i52Var = ww5Var.d;
                i52 i52Var2 = new i52(i52Var != null ? i52Var.a : 0);
                j52 j52Var = ww5Var.e;
                spannable.setSpan(new k42((Typeface) ehVar.F(h42Var, k52Var, i52Var2, new j52(j52Var != null ? j52Var.a : 65535)), (byte) 1), iIntValue4, iIntValue5, 33);
                return nm6Var;
            default:
                h96 h96Var = (h96) obj5;
                gt3 gt3Var = (gt3) obj4;
                z92 z92Var3 = (z92) obj2;
                ((Integer) obj3).getClass();
                z92Var3.W(-102778667);
                Object objK2 = z92Var3.K();
                if (objK2 == wz7Var) {
                    objK2 = rl3.A(z92Var3);
                    z92Var3.g0(objK2);
                }
                d31 d31Var = (d31) objK2;
                Object objK3 = z92Var3.K();
                if (objK3 == wz7Var) {
                    objK3 = ip2.A(null);
                    z92Var3.g0(objK3);
                }
                ku3 ku3Var = (ku3) objK3;
                ku3 ku3VarE = ip2.E(h96Var, z92Var3);
                boolean zF = z92Var3.f(gt3Var);
                Object objK4 = z92Var3.K();
                if (zF || objK4 == wz7Var) {
                    objK4 = new i50(ku3Var, gt3Var, (byte) 16);
                    z92Var3.g0(objK4);
                }
                rl3.f(gt3Var, (k82) objK4, z92Var3);
                boolean zH = z92Var3.h(d31Var) | z92Var3.f(gt3Var) | z92Var3.f(ku3VarE);
                Object objK5 = z92Var3.K();
                if (zH || objK5 == wz7Var) {
                    objK5 = new l96(d31Var, ku3Var, gt3Var, ku3VarE);
                    z92Var3.g0(objK5);
                }
                lq3 lq3VarA = z26.a(iq3Var, gt3Var, (PointerInputEventHandler) objK5);
                z92Var3.p(false);
                return lq3VarA;
        }
    }
}
