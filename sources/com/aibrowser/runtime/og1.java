package com.aibrowser.runtime;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class og1 implements k82 {
    public final /* synthetic */ byte k;
    public final qg1 l;

    public /* synthetic */ og1(qg1 qg1Var, byte b) {
        this.k = b;
        this.l = qg1Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        uf1 uf1Var;
        byte b = this.k;
        Collection<gw4> collectionQ = lq1.k;
        byte b2 = 1;
        qg1 qg1Var = this.l;
        switch (b) {
            case 0:
                cv3 cv3Var = (cv3) obj;
                cv3Var.getClass();
                LinkedHashMap linkedHashMap = qg1Var.a;
                ix2 ix2Var = zv4.J;
                ix2Var.getClass();
                rg1 rg1Var = qg1Var.i;
                byte[] bArr = (byte[]) linkedHashMap.get(cv3Var);
                if (bArr != null) {
                    collectionQ = hn5.Q(hn5.K(new r8(ix2Var, new ByteArrayInputStream(bArr), rg1Var, b2)));
                }
                ArrayList arrayList = new ArrayList(collectionQ.size());
                for (zv4 zv4Var : collectionQ) {
                    pm3 pm3Var = rg1Var.b.i;
                    zv4Var.getClass();
                    ug1 ug1VarF = pm3Var.f(zv4Var);
                    if (!rg1Var.r(ug1VarF)) {
                        ug1VarF = null;
                    }
                    if (ug1VarF != null) {
                        arrayList.add(ug1VarF);
                    }
                }
                rg1Var.j(cv3Var, arrayList);
                return ed8.a(arrayList);
            case 1:
                cv3 cv3Var2 = (cv3) obj;
                cv3Var2.getClass();
                LinkedHashMap linkedHashMap2 = qg1Var.b;
                ix2 ix2Var2 = gw4.P;
                ix2Var2.getClass();
                rg1 rg1Var2 = qg1Var.i;
                byte[] bArr2 = (byte[]) linkedHashMap2.get(cv3Var2);
                if (bArr2 != null) {
                    collectionQ = hn5.Q(hn5.K(new r8(ix2Var2, new ByteArrayInputStream(bArr2), rg1Var2, b2)));
                }
                ArrayList arrayList2 = new ArrayList(collectionQ.size());
                for (gw4 gw4Var : collectionQ) {
                    pm3 pm3Var2 = rg1Var2.b.i;
                    gw4Var.getClass();
                    arrayList2.add(pm3Var2.g(gw4Var, false));
                }
                rg1Var2.k(cv3Var2, arrayList2);
                return ed8.a(arrayList2);
            default:
                cv3 cv3Var3 = (cv3) obj;
                cv3Var3.getClass();
                xf1 xf1Var = qg1Var.i.b;
                byte[] bArr3 = (byte[]) qg1Var.c.get(cv3Var3);
                if (bArr3 == null) {
                    return null;
                }
                tw4 tw4Var = (tw4) tw4.A.a(new ByteArrayInputStream(bArr3), xf1Var.a.p);
                if (tw4Var == null) {
                    return null;
                }
                pm3 pm3Var3 = xf1Var.i;
                xf1 xf1Var2 = pm3Var3.a;
                ev3 ev3Var = xf1Var2.b;
                ri1 ri1Var = xf1Var2.d;
                List<gv4> list = tw4Var.u;
                list.getClass();
                ArrayList arrayList3 = new ArrayList(js0.p0(list, 10));
                for (gv4 gv4Var : list) {
                    eh0 eh0Var = pm3Var3.b;
                    gv4Var.getClass();
                    arrayList3.add(eh0Var.z(gv4Var, ev3Var));
                }
                wn ynVar = arrayList3.isEmpty() ? pm8.m : new yn(arrayList3, (byte) 0);
                fx4 fx4Var = (fx4) d02.d.d(tw4Var.n);
                switch (fx4Var == null ? -1 : kx4.b[fx4Var.ordinal()]) {
                    case 1:
                        uf1Var = vf1.d;
                        uf1Var.getClass();
                        break;
                    case 2:
                        uf1Var = vf1.a;
                        uf1Var.getClass();
                        break;
                    case 3:
                        uf1Var = vf1.b;
                        uf1Var.getClass();
                        break;
                    case 4:
                        uf1Var = vf1.c;
                        uf1Var.getClass();
                        break;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        uf1Var = vf1.e;
                        uf1Var.getClass();
                        break;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        uf1Var = vf1.f;
                        uf1Var.getClass();
                        break;
                    default:
                        uf1Var = vf1.a;
                        uf1Var.getClass();
                        break;
                }
                vg1 vg1Var = new vg1(xf1Var2.a.a, xf1Var2.c, ynVar, or8.b(ev3Var, tw4Var.o), uf1Var, tw4Var, xf1Var2.b, ri1Var, xf1Var2.e, xf1Var2.g);
                List list2 = tw4Var.p;
                list2.getClass();
                zz zzVar = xf1Var2.a(vg1Var, list2, xf1Var2.b, xf1Var2.d, xf1Var2.e, xf1Var2.f).h;
                vg1Var.w0(zzVar.c(), zzVar.g(hm7.m(tw4Var, ri1Var), false), zzVar.g(hm7.e(tw4Var, ri1Var), false));
                return vg1Var;
        }
    }
}
