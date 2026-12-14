package com.aibrowser.runtime;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rk1 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ rk1(tv tvVar, ga0 ga0Var, String str, z72 z72Var, int i) {
        this.k = (byte) 6;
        this.m = tvVar;
        this.l = ga0Var;
        this.n = str;
        this.o = z72Var;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0259 A[Catch: all -> 0x0268, TryCatch #1 {all -> 0x0268, blocks: (B:77:0x0255, B:79:0x0259, B:82:0x026a, B:83:0x026d), top: B:125:0x0255 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x026a A[Catch: all -> 0x0268, TryCatch #1 {all -> 0x0268, blocks: (B:77:0x0255, B:79:0x0259, B:82:0x026a, B:83:0x026d), top: B:125:0x0255 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0279  */
    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        Object a65Var;
        Object obj3;
        Object a65Var2;
        Object a65Var3;
        byte b = this.k;
        wz7 wz7Var = dx0.a;
        byte b2 = 1;
        nm6 nm6Var = nm6.a;
        Object obj4 = this.o;
        Object obj5 = this.n;
        Object obj6 = this.m;
        Object obj7 = this.l;
        switch (b) {
            case 0:
                ga0 ga0Var = (ga0) obj7;
                ik1 ik1Var = (ik1) obj6;
                ku3 ku3Var = (ku3) obj5;
                ku3 ku3Var2 = (ku3) obj4;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zy1 zy1Var = qt5.a;
                    boolean zH = z92Var.h(ga0Var) | z92Var.h(ik1Var);
                    Object objK = z92Var.K();
                    if (zH || objK == wz7Var) {
                        objK = new wb0(ga0Var, ku3Var, ik1Var, ku3Var2);
                        z92Var.g0(objK);
                    }
                    fn2.b((k82) objK, zy1Var, null, z92Var, 48, 4);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                ((Integer) obj2).getClass();
                rl3.a((lq3) obj7, (String) obj6, (z72) obj5, (xk4) obj4, (z92) obj, hw2.z(1));
                return nm6Var;
            case 2:
                lq3 lq3Var = (lq3) obj7;
                ku3 ku3Var3 = (ku3) obj5;
                mv0 mv0Var = (mv0) obj6;
                l20 l20Var = (l20) obj4;
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objK2 = z92Var2.K();
                    if (objK2 == wz7Var) {
                        objK2 = new e8(ku3Var3, (byte) 6);
                        z92Var2.g0(objK2);
                    }
                    lq3 lq3VarA0 = qp2.a0(lq3Var, (k82) objK2);
                    am3 am3VarC = g70.c(lr0.l, true);
                    int iHashCode = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL = z92Var2.l();
                    lq3 lq3VarD0 = he.d0(z92Var2, lq3VarA0);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(i63.c0);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(wz7.p, z92Var2, am3VarC);
                    qu2.M(wz7.o, z92Var2, zl4VarL);
                    qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
                    qu2.F(z92Var2);
                    qu2.M(wz7.n, z92Var2, lq3VarD0);
                    mv0Var.invoke(z92Var2, 0);
                    Object objK3 = z92Var2.K();
                    if (objK3 == wz7Var) {
                        objK3 = new b8(ku3Var3, (byte) 5);
                        z92Var2.g0(objK3);
                    }
                    l20Var.b((z72) objK3, z92Var2, 6);
                    z92Var2.p(true);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case 3:
                m15 m15Var = (m15) obj7;
                ku3 ku3Var4 = (ku3) obj5;
                Context context = (Context) obj6;
                ku3 ku3Var5 = (ku3) obj4;
                uk ukVar = (uk) obj;
                v90 v90Var = (v90) obj2;
                ukVar.getClass();
                v90Var.getClass();
                List<String> list = v90Var.b;
                Object obj8 = m15Var.k;
                if (obj8 == null) {
                    qp2.m0("fileLaunchers");
                    throw null;
                }
                j84 j84Var = ((w90) obj8).d;
                i84 i84Var = j84Var.l;
                j84Var.l = null;
                if (i84Var != null) {
                    j84.j(i84Var);
                }
                uc0.n(ku3Var4, ku3Var5, (gh4) ku3Var4.getValue());
                gh4 gh4Var = new gh4(ukVar, v90Var);
                ku3Var4.setValue(gh4Var);
                if (!v90Var.d || list.isEmpty()) {
                    try {
                        obj3 = m15Var.k;
                        if (obj3 != null) {
                            qp2.m0("fileLaunchers");
                            throw null;
                        }
                        ((w90) obj3).a.a(list.toArray(new String[0]));
                        a65Var = nm6Var;
                        if (b65.a(a65Var) != null) {
                            uc0.n(ku3Var4, ku3Var5, gh4Var);
                        }
                    } catch (Throwable th) {
                        a65Var = new a65(th);
                    }
                } else {
                    for (String str : list) {
                        if (qp2.o(str, "*/*") || qp2.o(str, "image/*") || q06.c0(str, "image/", false)) {
                            if (g58.a(context, "android.permission.CAMERA") == 0) {
                                try {
                                    gh4 gh4VarR = uc0.R(context);
                                    File file = (File) gh4VarR.k;
                                    Uri uri = (Uri) gh4VarR.l;
                                    ku3Var5.setValue(file);
                                    Object obj9 = m15Var.k;
                                    if (obj9 == null) {
                                        qp2.m0("fileLaunchers");
                                        throw null;
                                    }
                                    ((w90) obj9).b.a(uri);
                                    a65Var2 = gh4VarR;
                                    if (b65.a(a65Var2) != null) {
                                        uc0.n(ku3Var4, ku3Var5, gh4Var);
                                    }
                                } catch (Throwable th2) {
                                    a65Var2 = new a65(th2);
                                }
                            } else {
                                try {
                                    Object obj10 = m15Var.k;
                                    if (obj10 == null) {
                                        qp2.m0("fileLaunchers");
                                        throw null;
                                    }
                                    ((w90) obj10).c.a("android.permission.CAMERA");
                                    a65Var3 = nm6Var;
                                    if (b65.a(a65Var3) != null) {
                                        uc0.n(ku3Var4, ku3Var5, gh4Var);
                                    }
                                } catch (Throwable th3) {
                                    a65Var3 = new a65(th3);
                                }
                            }
                        }
                    }
                    obj3 = m15Var.k;
                    if (obj3 != null) {
                        qp2.m0("fileLaunchers");
                        throw null;
                    }
                    ((w90) obj3).a.a(list.toArray(new String[0]));
                    a65Var = nm6Var;
                    if (b65.a(a65Var) != null) {
                        uc0.n(ku3Var4, ku3Var5, gh4Var);
                    }
                }
                return nm6Var;
            case 4:
                ((Integer) obj2).getClass();
                xf2.g((k82) obj7, (k82) obj6, (z72) obj5, (cg2) obj4, (z92) obj, hw2.z(1));
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ga0 ga0Var2 = (ga0) obj7;
                ku3 ku3Var6 = (ku3) obj5;
                String str2 = (String) obj6;
                z72 z72Var = (z72) obj4;
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    pj6.G((lv) ku3Var6.getValue(), ga0Var2, ds3.e0(-1297324347, new kk3(str2, z72Var), z92Var3), z92Var3, 392);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                pj6.F((tv) obj6, (ga0) obj7, (String) obj5, (z72) obj4, (z92) obj, hw2.z(9));
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                y24.e((String) obj7, (z72) obj6, (k82) obj5, (z24) obj4, (z92) obj, hw2.z(1));
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                lr7.c((String) obj7, (z72) obj6, (z72) obj5, (pl4) obj4, (z92) obj, hw2.z(1));
                return nm6Var;
            case lo8.a /* 9 */:
                ml4 ml4Var = (ml4) obj7;
                z72 z72Var2 = (z72) obj6;
                z72 z72Var3 = (z72) obj5;
                di4 di4Var = (di4) obj4;
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    xo.b(ds3.e0(-1987785995, new al4(ml4Var, b2), z92Var4), null, ds3.e0(2059213107, new j8(z72Var2, (byte) 6), z92Var4), ds3.e0(-289992278, new d8(z72Var3, ml4Var, di4Var, (byte) 9), z92Var4), 0.0f, null, null, z92Var4, 3462);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case lo8.b /* 10 */:
                ((Integer) obj2).getClass();
                bt7.D((ki5) obj7, (lf5) obj6, (tb3) obj5, (g53) obj4, (z92) obj, hw2.z(521));
                return nm6Var;
            case 11:
                ((Integer) obj2).getClass();
                bt7.f((xf5) obj7, (k82) obj6, (o82) obj5, (k82) obj4, (z92) obj, hw2.z(1));
                return nm6Var;
            default:
                ((Integer) obj2).getClass();
                ds3.m((nj5) obj7, (rt4) obj6, (k82) obj5, (z72) obj4, (z92) obj, hw2.z(1));
                return nm6Var;
        }
    }

    public /* synthetic */ rk1(Object obj, ku3 ku3Var, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.n = ku3Var;
        this.m = obj2;
        this.o = obj3;
    }

    public /* synthetic */ rk1(Object obj, Object obj2, Object obj3, ku3 ku3Var, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = ku3Var;
    }

    public /* synthetic */ rk1(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
    }
}
