package com.aibrowser.runtime;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class d2 implements z72 {
    public final /* synthetic */ byte k;
    public final Object l;

    public /* synthetic */ d2(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    /* JADX WARN: Code duplicated, block: B:230:0x09d5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.aibrowser.runtime.e73] */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r22v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.aibrowser.runtime.ak0, com.aibrowser.runtime.e92, com.aibrowser.runtime.g92, com.aibrowser.runtime.qi6] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    @Override // com.aibrowser.runtime.z72
    public final Object a() throws fk6 {
        gk6 gk6VarD;
        gk6 gk6Var;
        List list;
        gk6 gk6Var2;
        Iterator it;
        gk6 gk6Var3;
        ?? r9;
        int iHashCode;
        Collection collection;
        bu1 bu1Var;
        q43 q43Var;
        hx hxVarA;
        byte b = this.k;
        lq1 lq1Var = lq1.k;
        mq1 mq1Var = mq1.k;
        int i = 10;
        int iHashCode2 = 0;
        gk6 gk6Var4 = null;
        Map mapSingletonMap = null;
        Map mapSingletonMap2 = null;
        Object obj = this.l;
        switch (b) {
            case 0:
                vg1 vg1Var = (vg1) obj;
                uq3 uq3VarT0 = vg1Var.t0();
                if (uq3VarT0 == null) {
                    return lq1Var;
                }
                Collection collectionB = uq3VarT0.B();
                collectionB.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = collectionB.iterator();
                while (it2.hasNext()) {
                    qp0 qp0Var = (qp0) it2.next();
                    nr5 nr5Var = qi6.Q;
                    ci3 ci3Var = vg1Var.o;
                    qp0Var.getClass();
                    nr5Var.getClass();
                    vn vnVar = pm8.m;
                    ci3Var.getClass();
                    if (vg1Var.t0() == null) {
                        gk6Var = gk6Var4;
                    } else {
                        gk6VarD = gk6.d(vg1Var.u0());
                    }
                    if (gk6Var == null) {
                        gk6Var = gk6VarD;
                        it = it2;
                        gk6 gk6Var5 = gk6Var4;
                        gk6Var3 = gk6Var5;
                        r9 = gk6Var5;
                    } else {
                        gk6Var = gk6VarD;
                        qp0 qp0VarG = qp0Var.g(gk6Var);
                        if (qp0VarG == null) {
                            gk6Var = gk6VarD;
                            it = it2;
                            gk6 gk6Var6 = gk6Var4;
                            gk6Var3 = gk6Var6;
                            r9 = gk6Var6;
                        } else {
                            wn annotations = qp0Var.getAnnotations();
                            int iH = qp0Var.h();
                            if (iH == 0) {
                                throw gk6Var4;
                            }
                            qw5 qw5VarD = vg1Var.d();
                            qw5VarD.getClass();
                            ?? qi6Var = new qi6(ci3Var, vg1Var, qp0VarG, null, annotations, iH, qw5VarD);
                            List listK = qp0Var.K();
                            if (listK == null) {
                                ?? r22 = gk6Var4;
                                g92.B(28);
                                throw r22;
                            }
                            gk6 gk6Var7 = gk6Var;
                            ArrayList arrayListW0 = g92.w0(qi6Var, listK, gk6Var7, false, false, null);
                            if (arrayListW0 == null) {
                                gk6Var = gk6VarD;
                                it = it2;
                                gk6 gk6Var8 = gk6Var4;
                                gk6Var3 = gk6Var8;
                                r9 = gk6Var8;
                            } else {
                                zr5 zr5VarD = kw7.d(dj8.a(qp0VarG.q.r0()), vg1Var.Z());
                                e73 e73Var = qp0Var.t;
                                yp6 yp6Var = yp6.m;
                                Object objH = e73Var != null ? lf8.h(qi6Var, gk6Var7.f(e73Var.getType(), yp6Var), vnVar) : gk6Var4;
                                uq3 uq3VarT1 = vg1Var.t0();
                                if (uq3VarT1 != null) {
                                    List listA0 = qp0Var.a0();
                                    listA0.getClass();
                                    ArrayList arrayList2 = new ArrayList(js0.p0(listA0, i));
                                    int i2 = iHashCode2;
                                    gk6 gk6Var9 = gk6Var4;
                                    for (Object obj2 : listA0) {
                                        int i3 = i2 + 1;
                                        if (i2 < 0) {
                                            ?? r23 = gk6Var9;
                                            qp2.l0();
                                            throw r23;
                                        }
                                        e73 e73Var2 = (e73) obj2;
                                        s43 s43VarF = gk6Var7.f(e73Var2.getType(), yp6Var);
                                        n05 n05VarT0 = e73Var2.t0();
                                        n05VarT0.getClass();
                                        Iterator it3 = it2;
                                        x01 x01Var = new x01(uq3VarT1, s43VarF, ((x01) n05VarT0).r0());
                                        m35 m35Var = gv3.a;
                                        arrayList2.add(new e73(uq3VarT1, x01Var, vnVar, cv3.e(gv3.b + '_' + i2)));
                                        it2 = it3;
                                        i2 = i3;
                                        gk6Var9 = gk6Var9;
                                    }
                                    list = arrayList2;
                                    gk6Var2 = gk6Var9;
                                } else {
                                    list = lq1Var;
                                    gk6Var2 = gk6Var4;
                                }
                                it = it2;
                                gk6Var3 = gk6Var2;
                                qi6Var.x0(objH, null, list, vg1Var.l0(), arrayListW0, zr5VarD, fq3.l, vg1Var.p);
                                r9 = qi6Var;
                            }
                        }
                    }
                    if (r9 != 0) {
                        arrayList.add(r9);
                    }
                    it2 = it;
                    gk6Var4 = gk6Var3;
                    i = 10;
                    iHashCode2 = 0;
                }
                return arrayList;
            case 1:
                return new f2(((g2) obj).a());
            case 2:
                StringBuilder sb = new StringBuilder("Scope for type parameter ");
                h2 h2Var = (h2) obj;
                sb.append(((cv3) h2Var.m).b());
                return j98.a(sb.toString(), ((j2) h2Var.l).getUpperBounds());
            case 3:
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof boolean[]) {
                        iHashCode = Arrays.hashCode((boolean[]) value);
                    } else if (value instanceof char[]) {
                        iHashCode = Arrays.hashCode((char[]) value);
                    } else if (value instanceof byte[]) {
                        iHashCode = Arrays.hashCode((byte[]) value);
                    } else if (value instanceof short[]) {
                        iHashCode = Arrays.hashCode((short[]) value);
                    } else if (value instanceof int[]) {
                        iHashCode = Arrays.hashCode((int[]) value);
                    } else if (value instanceof float[]) {
                        iHashCode = Arrays.hashCode((float[]) value);
                    } else if (value instanceof long[]) {
                        iHashCode = Arrays.hashCode((long[]) value);
                    } else if (value instanceof double[]) {
                        iHashCode = Arrays.hashCode((double[]) value);
                    } else {
                        iHashCode = value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode();
                    }
                    iHashCode2 += iHashCode ^ (str.hashCode() * 127);
                }
                return Integer.valueOf(iHashCode2);
            case 4:
                ae0 ae0Var = (ae0) obj;
                return ae0Var.a.j(ae0Var.b).Z();
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                s43 s43VarB = ((zj6) obj).b();
                s43VarB.getClass();
                return s43VarB;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return (Class) obj;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                Object obj3 = ((m15) obj).k;
                if (obj3 != null) {
                    return (wr5) obj3;
                }
                qp2.m0("result");
                throw null;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                a35 a35Var = ((v0) obj).k;
                Type type = a35Var != null ? (Type) a35Var.a() : null;
                type.getClass();
                return p15.c(type);
            case lo8.a /* 9 */:
                gf6 gf6Var = ((ks5) obj).i;
                return new ps0(rl3.Q(ho1.b.a(0.0f), gf6Var.a, gf6Var.b));
            case lo8.b /* 10 */:
                return new xd1((yd1) obj);
            case 11:
                return new zd1((ae1) obj);
            case lo8.c /* 12 */:
                return new be1((ce1) obj);
            case 13:
                return new de1((ee1) obj);
            case 14:
                return new ye1((ze1) obj);
            case xb8.e /* 15 */:
                pf1 pf1Var = ((mf1) obj).a;
                pf1 pf1Var2 = new pf1();
                ba1 ba1Var = pf1Var.s;
                yz2[] yz2VarArr = pf1.Z;
                yz2 yz2Var = yz2VarArr[17];
                ba1Var.getClass();
                yz2Var.getClass();
                Boolean bool = (Boolean) ba1Var.l;
                bool.booleanValue();
                pf1Var2.s.D(yz2VarArr[17], bool);
                pf1Var2.O.D(yz2VarArr[39], Boolean.valueOf(pf1Var.l()));
                dn dnVarM = pf1Var.m();
                dnVarM.getClass();
                pf1Var2.N.D(yz2VarArr[38], dnVarM);
                ba1 ba1Var2 = pf1Var.M;
                yz2 yz2Var2 = yz2VarArr[37];
                ba1Var2.getClass();
                yz2Var2.getClass();
                pf1Var2.M.D(yz2VarArr[37], (k82) ba1Var2.l);
                pf1Var2.X.D(yz2VarArr[48], Boolean.valueOf(pf1Var.n()));
                ba1 ba1Var3 = pf1Var.i;
                yz2 yz2Var3 = yz2VarArr[7];
                ba1Var3.getClass();
                yz2Var3.getClass();
                Boolean bool2 = (Boolean) ba1Var3.l;
                bool2.booleanValue();
                pf1Var2.i.D(yz2VarArr[7], bool2);
                pf1Var2.g(pf1Var.o());
                pf1Var2.f(pf1Var.p());
                pf1Var2.z.D(yz2VarArr[24], pf1Var.q());
                ba1 ba1Var4 = pf1Var.J;
                yz2 yz2Var4 = yz2VarArr[34];
                ba1Var4.getClass();
                yz2Var4.getClass();
                Boolean bool3 = (Boolean) ba1Var4.l;
                bool3.booleanValue();
                pf1Var2.J.D(yz2VarArr[34], bool3);
                pf1Var2.m.D(yz2VarArr[11], Boolean.valueOf(pf1Var.r()));
                ba1 ba1Var5 = pf1Var.K;
                yz2 yz2Var5 = yz2VarArr[35];
                ba1Var5.getClass();
                yz2Var5.getClass();
                Set set = (Set) ba1Var5.l;
                set.getClass();
                pf1Var2.K.D(yz2VarArr[35], set);
                pf1Var2.F(pf1Var.s());
                pf1Var2.T.D(yz2VarArr[44], Boolean.valueOf(pf1Var.t()));
                ba1 ba1Var6 = pf1Var.u;
                yz2 yz2Var6 = yz2VarArr[19];
                ba1Var6.getClass();
                yz2Var6.getClass();
                Boolean bool4 = (Boolean) ba1Var6.l;
                bool4.booleanValue();
                pf1Var2.u.D(yz2VarArr[19], bool4);
                ba1 ba1Var7 = pf1Var.Y;
                yz2 yz2Var7 = yz2VarArr[49];
                ba1Var7.getClass();
                yz2Var7.getClass();
                Boolean bool5 = (Boolean) ba1Var7.l;
                bool5.booleanValue();
                pf1Var2.Y.D(yz2VarArr[49], bool5);
                pf1Var2.b(pf1Var.u());
                ba1 ba1Var8 = pf1Var.n;
                yz2 yz2Var8 = yz2VarArr[12];
                ba1Var8.getClass();
                yz2Var8.getClass();
                Boolean bool6 = (Boolean) ba1Var8.l;
                bool6.booleanValue();
                pf1Var2.n.D(yz2VarArr[12], bool6);
                w74 w74VarV = pf1Var.v();
                w74VarV.getClass();
                pf1Var2.B.D(yz2VarArr[26], w74VarV);
                ba1 ba1Var9 = pf1Var.E;
                yz2 yz2Var9 = yz2VarArr[29];
                ba1Var9.getClass();
                yz2Var9.getClass();
                pf1Var2.j((zh4) ba1Var9.l);
                ba1 ba1Var10 = pf1Var.U;
                yz2 yz2Var10 = yz2VarArr[45];
                ba1Var10.getClass();
                yz2Var10.getClass();
                Boolean bool7 = (Boolean) ba1Var10.l;
                bool7.booleanValue();
                pf1Var2.U.D(yz2VarArr[45], bool7);
                ba1 ba1Var11 = pf1Var.W;
                yz2 yz2Var11 = yz2VarArr[47];
                ba1Var11.getClass();
                yz2Var11.getClass();
                Boolean bool8 = (Boolean) ba1Var11.l;
                bool8.booleanValue();
                pf1Var2.W.D(yz2VarArr[47], bool8);
                ru4 ru4VarW = pf1Var.w();
                ru4VarW.getClass();
                pf1Var2.H.D(yz2VarArr[32], ru4VarW);
                ba1 ba1Var12 = pf1Var.v;
                yz2 yz2Var12 = yz2VarArr[20];
                ba1Var12.getClass();
                yz2Var12.getClass();
                pf1Var2.v.D(yz2VarArr[20], (k82) ba1Var12.l);
                ba1 ba1Var13 = pf1Var.F;
                yz2 yz2Var13 = yz2VarArr[30];
                ba1Var13.getClass();
                yz2Var13.getClass();
                pf1Var2.i(((Boolean) ba1Var13.l).booleanValue());
                ba1 ba1Var14 = pf1Var.S;
                yz2 yz2Var14 = yz2VarArr[43];
                ba1Var14.getClass();
                yz2Var14.getClass();
                Boolean bool9 = (Boolean) ba1Var14.l;
                bool9.booleanValue();
                pf1Var2.S.D(yz2VarArr[43], bool9);
                ba1 ba1Var15 = pf1Var.G;
                yz2 yz2Var15 = yz2VarArr[31];
                ba1Var15.getClass();
                yz2Var15.getClass();
                pf1Var2.h(((Boolean) ba1Var15.l).booleanValue());
                ba1 ba1Var16 = pf1Var.q;
                yz2 yz2Var16 = yz2VarArr[15];
                ba1Var16.getClass();
                yz2Var16.getClass();
                Boolean bool10 = (Boolean) ba1Var16.l;
                bool10.booleanValue();
                pf1Var2.q.D(yz2VarArr[15], bool10);
                ba1 ba1Var17 = pf1Var.P;
                yz2 yz2Var17 = yz2VarArr[40];
                ba1Var17.getClass();
                yz2Var17.getClass();
                Boolean bool11 = (Boolean) ba1Var17.l;
                bool11.booleanValue();
                pf1Var2.P.D(yz2VarArr[40], bool11);
                ba1 ba1Var18 = pf1Var.I;
                yz2 yz2Var18 = yz2VarArr[33];
                ba1Var18.getClass();
                yz2Var18.getClass();
                Boolean bool12 = (Boolean) ba1Var18.l;
                bool12.booleanValue();
                pf1Var2.I.D(yz2VarArr[33], bool12);
                ba1 ba1Var19 = pf1Var.p;
                yz2 yz2Var19 = yz2VarArr[14];
                ba1Var19.getClass();
                yz2Var19.getClass();
                Boolean bool13 = (Boolean) ba1Var19.l;
                bool13.booleanValue();
                pf1Var2.p.D(yz2VarArr[14], bool13);
                pf1Var2.o.D(yz2VarArr[13], Boolean.valueOf(pf1Var.x()));
                ba1 ba1Var20 = pf1Var.V;
                yz2 yz2Var20 = yz2VarArr[46];
                ba1Var20.getClass();
                yz2Var20.getClass();
                Boolean bool14 = (Boolean) ba1Var20.l;
                bool14.getClass();
                pf1Var2.V.D(yz2VarArr[46], bool14);
                ba1 ba1Var21 = pf1Var.r;
                yz2 yz2Var21 = yz2VarArr[16];
                ba1Var21.getClass();
                yz2Var21.getClass();
                Boolean bool15 = (Boolean) ba1Var21.l;
                bool15.booleanValue();
                pf1Var2.r.D(yz2VarArr[16], bool15);
                ba1 ba1Var22 = pf1Var.R;
                yz2 yz2Var22 = yz2VarArr[42];
                ba1Var22.getClass();
                yz2Var22.getClass();
                Boolean bool16 = (Boolean) ba1Var22.l;
                bool16.booleanValue();
                pf1Var2.R.D(yz2VarArr[42], bool16);
                ba1 ba1Var23 = pf1Var.Q;
                yz2 yz2Var23 = yz2VarArr[41];
                ba1Var23.getClass();
                yz2Var23.getClass();
                Boolean bool17 = (Boolean) ba1Var23.l;
                bool17.booleanValue();
                pf1Var2.Q.D(yz2VarArr[41], bool17);
                pf1Var2.A.D(yz2VarArr[25], Boolean.valueOf(pf1Var.y()));
                pf1Var2.g.D(yz2VarArr[5], Boolean.valueOf(pf1Var.z()));
                pf1Var2.a(pf1Var.A());
                pf1Var2.d(pf1Var.B());
                ba1 ba1Var24 = pf1Var.y;
                yz2 yz2Var24 = yz2VarArr[23];
                ba1Var24.getClass();
                yz2Var24.getClass();
                k82 k82Var = (k82) ba1Var24.l;
                k82Var.getClass();
                pf1Var2.y.D(yz2VarArr[23], k82Var);
                ba1 ba1Var25 = pf1Var.t;
                yz2 yz2Var25 = yz2VarArr[18];
                ba1Var25.getClass();
                yz2Var25.getClass();
                Boolean bool18 = (Boolean) ba1Var25.l;
                bool18.booleanValue();
                pf1Var2.t.D(yz2VarArr[18], bool18);
                ba1 ba1Var26 = pf1Var.k;
                yz2 yz2Var26 = yz2VarArr[9];
                ba1Var26.getClass();
                yz2Var26.getClass();
                Boolean bool19 = (Boolean) ba1Var26.l;
                bool19.booleanValue();
                pf1Var2.k.D(yz2VarArr[9], bool19);
                if1 if1VarC = pf1Var.C();
                if1VarC.getClass();
                pf1Var2.C.D(yz2VarArr[27], if1VarC);
                pf1Var2.j.D(yz2VarArr[8], Boolean.valueOf(pf1Var.D()));
                ba1 ba1Var27 = pf1Var.c;
                yz2VarArr[1].getClass();
                pf1Var2.c(((Boolean) ba1Var27.l).booleanValue());
                ba1 ba1Var28 = pf1Var.d;
                yz2VarArr[2].getClass();
                Boolean bool20 = (Boolean) ba1Var28.l;
                bool20.booleanValue();
                pf1Var2.d.D(yz2VarArr[2], bool20);
                ba1 ba1Var29 = pf1Var.l;
                yz2 yz2Var27 = yz2VarArr[10];
                ba1Var29.getClass();
                yz2Var27.getClass();
                Boolean bool21 = (Boolean) ba1Var29.l;
                bool21.booleanValue();
                pf1Var2.l.D(yz2VarArr[10], bool21);
                ba1 ba1Var30 = pf1Var.x;
                yz2 yz2Var28 = yz2VarArr[22];
                ba1Var30.getClass();
                yz2Var28.getClass();
                pf1Var2.e(((Boolean) ba1Var30.l).booleanValue());
                pf1Var2.k(pf1Var.E());
                mf1 mf1Var = mf1.c;
                pf1Var2.F(ko5.C(pf1Var2.s(), qp2.W(dy5.p, dy5.q)));
                pf1Var2.a = true;
                return new mf1(pf1Var2);
            case 16:
                HashSet hashSet = new HashSet();
                hg1 hg1Var = (hg1) ((o) obj).o;
                gg1 gg1Var = hg1Var.x;
                xf1 xf1Var = hg1Var.v;
                jv4 jv4Var = hg1Var.o;
                Iterator it4 = gg1Var.d().iterator();
                while (it4.hasNext()) {
                    for (f91 f91Var : ln7.a(((s43) it4.next()).J(), null, 3)) {
                        if ((f91Var instanceof ur5) || (f91Var instanceof su4)) {
                            hashSet.add(((ck0) f91Var).getName());
                        }
                    }
                }
                List list2 = jv4Var.A;
                list2.getClass();
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    hashSet.add(or8.b(xf1Var.b, ((zv4) it5.next()).p));
                }
                List list3 = jv4Var.B;
                list3.getClass();
                Iterator it6 = list3.iterator();
                while (it6.hasNext()) {
                    hashSet.add(or8.b(xf1Var.b, ((gw4) it6.next()).p));
                }
                return ko5.C(hashSet, hashSet);
            case 17:
                rg1 rg1Var = (rg1) obj;
                Set setN = rg1Var.n();
                if (setN == null) {
                    return null;
                }
                return ko5.C(ko5.C(rg1Var.m(), rg1Var.c.c.keySet()), setN);
            case 18:
                Set setKeySet = ((LinkedHashMap) ((oe0) obj).s.o).keySet();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : setKeySet) {
                    aq0 aq0Var = (aq0) obj4;
                    if (!aq0Var.g() && !yp0.c.contains(aq0Var)) {
                        arrayList3.add(obj4);
                    }
                }
                ArrayList arrayList4 = new ArrayList(js0.p0(arrayList3, 10));
                Iterator it7 = arrayList3.iterator();
                while (it7.hasNext()) {
                    arrayList4.add(((aq0) it7.next()).f());
                }
                return arrayList4;
            case 19:
                wg1 wg1Var = (wg1) obj;
                xf1 xf1Var2 = wg1Var.u;
                return is0.j1(xf1Var2.a.e.p(wg1Var.v, xf1Var2.b));
            case 20:
                yt1 yt1Var = (yt1) obj;
                HashSet hashSet2 = new HashSet();
                for (cv3 cv3Var : (Set) yt1Var.e.s.a()) {
                    ez3 ez3Var = ez3.p;
                    hashSet2.addAll(yt1Var.g(cv3Var, ez3Var));
                    hashSet2.addAll(yt1Var.e(cv3Var, ez3Var));
                }
                return hashSet2;
            case 21:
                hb2 hb2Var = (hb2) obj;
                List listH = hb2Var.h();
                ArrayList arrayList5 = new ArrayList(3);
                s sVar = hb2Var.b;
                Collection collectionD = sVar.m().d();
                collectionD.getClass();
                ArrayList arrayList6 = new ArrayList();
                Iterator it8 = collectionD.iterator();
                while (it8.hasNext()) {
                    ns0.s0(arrayList6, ln7.a(((s43) it8.next()).J(), null, 3));
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj5 : arrayList6) {
                    if (obj5 instanceof ck0) {
                        arrayList7.add(obj5);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj6 : arrayList7) {
                    cv3 name = ((ck0) obj6).getName();
                    Object arrayList8 = linkedHashMap.get(name);
                    if (arrayList8 == null) {
                        arrayList8 = new ArrayList();
                        linkedHashMap.put(name, arrayList8);
                    }
                    ((List) arrayList8).add(obj6);
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    Object key = entry2.getKey();
                    key.getClass();
                    cv3 cv3Var2 = (cv3) key;
                    List list4 = (List) entry2.getValue();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj7 : list4) {
                        Boolean boolValueOf = Boolean.valueOf(((ck0) obj7) instanceof e92);
                        Object arrayList9 = linkedHashMap2.get(boolValueOf);
                        if (arrayList9 == null) {
                            arrayList9 = new ArrayList();
                            linkedHashMap2.put(boolValueOf, arrayList9);
                        }
                        ((List) arrayList9).add(obj7);
                    }
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        boolean zBooleanValue = ((Boolean) entry3.getKey()).booleanValue();
                        List list5 = (List) entry3.getValue();
                        y74 y74Var = y74.c;
                        if (zBooleanValue) {
                            ArrayList arrayList10 = new ArrayList();
                            for (Object obj8 : listH) {
                                if (qp2.o(((g91) ((e92) obj8)).getName(), cv3Var2)) {
                                    arrayList10.add(obj8);
                                }
                            }
                            collection = arrayList10;
                        } else {
                            collection = lq1Var;
                        }
                        y74Var.h(cv3Var2, list5, collection, sVar, new gb2(arrayList5, hb2Var));
                    }
                }
                return is0.T0(listH, ed8.a(arrayList5));
            case 22:
                Type genericReturnType = ((uq2) obj).m.getGenericReturnType();
                genericReturnType.getClass();
                return vd8.g(genericReturnType, mq1.k, sj6.k, true, false, null, 24);
            case 23:
                return new ur2((vr2) obj);
            case 24:
                return jm8.a((cs2) obj, true);
            case 25:
                Map map = yq2.a;
                r15 r15Var = ((js2) obj).d;
                f25 f25Var = r15Var instanceof f25 ? (f25) r15Var : null;
                if (f25Var == null || (q43Var = (q43) yq2.b.get(cv3.e(f25Var.b.name()).b())) == null) {
                    bu1Var = null;
                } else {
                    c62 c62Var = dy5.v;
                    c62Var.getClass();
                    bu1Var = new bu1(new aq0(c62Var.b(), c62Var.a.g()), cv3.e(q43Var.name()));
                }
                if (bu1Var != null) {
                    mapSingletonMap2 = Collections.singletonMap(wq2.c, bu1Var);
                    mapSingletonMap2.getClass();
                }
                return mapSingletonMap2 == null ? mq1Var : mapSingletonMap2;
            case 26:
                r15 r15Var2 = ((ms2) obj).d;
                if (r15Var2 instanceof t15) {
                    Map map2 = yq2.a;
                    hxVarA = yq2.a(((t15) r15Var2).a());
                } else if (r15Var2 instanceof f25) {
                    Map map3 = yq2.a;
                    hxVarA = yq2.a(qp2.V(r15Var2));
                } else {
                    hxVarA = null;
                }
                if (hxVarA != null) {
                    mapSingletonMap = Collections.singletonMap(wq2.b, hxVarA);
                    mapSingletonMap.getClass();
                }
                return mapSingletonMap == null ? mq1Var : mapSingletonMap;
            case 27:
                qv2 qv2Var = (qv2) obj;
                df3 df3VarF = qp2.F();
                df3VarF.add(qv2Var.a.k);
                s45 s45Var = qv2Var.b;
                if (s45Var != null) {
                    df3VarF.add("under-migration:".concat(s45Var.k));
                }
                for (Map.Entry entry4 : qv2Var.c.entrySet()) {
                    df3VarF.add("@" + entry4.getKey() + ':' + ((s45) entry4.getValue()).k);
                }
                return (String[]) qp2.t(df3VarF).toArray(new String[0]);
            case 28:
                zv2 zv2Var = (zv2) obj;
                xv2 xv2Var = zv2Var.f;
                if (xv2Var == null) {
                    throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                }
                yv2 yv2Var = (yv2) xv2Var.a();
                zv2Var.f = null;
                return yv2Var;
            default:
                bx2 bx2Var = (bx2) obj;
                s83 s83Var = bx2Var.c;
                Collection collectionValues = ((Map) c48.a(s83Var.s, s83.w[0])).values();
                ArrayList arrayList11 = new ArrayList();
                Iterator it9 = collectionValues.iterator();
                while (it9.hasNext()) {
                    sg1 sg1VarA = ((is2) bx2Var.b.l).d.a(s83Var, (x25) it9.next());
                    if (sg1VarA != null) {
                        arrayList11.add(sg1VarA);
                    }
                }
                return (um3[]) ss7.b(arrayList11).toArray(new um3[0]);
        }
    }
}
