package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h2 implements z72 {
    public final /* synthetic */ byte k;
    public final Object l;
    public final Object m;

    public h2(c93 c93Var, g25 g25Var, m15 m15Var) {
        this.k = (byte) 20;
        this.m = c93Var;
        this.l = m15Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() throws Throwable {
        f03 f03VarA;
        f03 f03Var;
        ju1 ju1Var;
        byte b = this.k;
        List list = lq1.k;
        byte b2 = 0;
        nm6 nm6Var = nm6.a;
        IOException iOException = null;
        iOException = null;
        Object obj = this.m;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new i2((j2) obj2, (ci3) obj);
            case 1:
                ui6.l.getClass();
                ui6 ui6Var = ui6.m;
                zi6 zi6VarM = ((j2) obj2).m();
                List list2 = Collections.EMPTY_LIST;
                d2 d2Var = new d2(this, (byte) 2);
                uh3 uh3Var = ci3.e;
                uh3Var.getClass();
                return yo8.d(new xb3(uh3Var, d2Var), ui6Var, zi6VarM, list2, false);
            case 2:
                ((k82) obj).A(((zx6) obj2).a);
                return nm6Var;
            case 3:
                StringBuilder sb = new StringBuilder();
                sb.append('@');
                sb.append(((Class) obj).getCanonicalName());
                is0.K0(((Map) obj2).entrySet(), sb, ", ", "(", ")", th.m, 48);
                return sb.toString();
            case 4:
                o oVar = (o) obj;
                wn annotations = ((fq0) obj2).getAnnotations();
                oVar.getClass();
                annotations.getClass();
                return qn.b(((is2) oVar.l).j, (vs2) ((b73) oVar.n).getValue(), annotations);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                o oVar2 = (o) obj;
                wn wnVar = (wn) obj2;
                oVar2.getClass();
                wnVar.getClass();
                return qn.b(((is2) oVar2.l).j, (vs2) ((b73) oVar2.n).getValue(), wnVar);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                wd1 wd1Var = (wd1) obj;
                String str = (String) obj2;
                yy2 yy2Var = wd1Var.r;
                String str2 = wd1Var.s;
                yy2Var.getClass();
                str2.getClass();
                Collection collectionJ1 = str.equals("<init>") ? is0.j1(yy2Var.W()) : yy2Var.Y(cv3.e(str));
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : collectionJ1) {
                    if (qp2.o(ua5.c((e92) obj3).a(), str2)) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.size() == 1) {
                    return (e92) is0.Z0(arrayList);
                }
                String strL0 = is0.L0(collectionJ1, "\n", null, null, lf1.D, 30);
                StringBuilder sbR = ps4.r("Function '", str, "' (JVM signature: ", str2, ") not resolved in ");
                sbR.append(yy2Var);
                sbR.append(':');
                sbR.append(strL0.length() == 0 ? " no members found" : "\n".concat(strL0));
                throw new h31(sbR.toString());
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                cf1 cf1Var = (cf1) obj;
                z72 z72Var = (z72) obj2;
                List listM0 = cf1Var.l.m0();
                if (listM0.isEmpty()) {
                    return list;
                }
                ArrayList arrayList2 = new ArrayList(js0.p0(listM0, 10));
                int i = 0;
                for (Object obj4 : listM0) {
                    int i2 = i + 1;
                    if (i < 0) {
                        qp2.l0();
                        throw null;
                    }
                    zj6 zj6Var = (zj6) obj4;
                    l11 l11Var = z72Var == null ? null : new l11(new af1(cf1Var, (byte) 1), i, b2);
                    if (zj6Var.c()) {
                        f03VarA = f03.c;
                    } else {
                        s43 s43VarB = zj6Var.b();
                        s43VarB.getClass();
                        cf1 cf1Var2 = new cf1(s43VarB, l11Var, false);
                        int iOrdinal = zj6Var.a().ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                f03Var = new f03(cf1Var2, j03.l);
                            } else {
                                if (iOrdinal != 2) {
                                    bv1.p();
                                    return null;
                                }
                                f03Var = new f03(cf1Var2, j03.m);
                            }
                            f03VarA = f03Var;
                        } else {
                            f03 f03Var2 = f03.c;
                            f03VarA = co8.a(cf1Var2);
                        }
                    }
                    arrayList2.add(f03VarA);
                    i = i2;
                }
                return arrayList2;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                hg1 hg1Var = (hg1) obj;
                return is0.j1(hg1Var.v.a.e.f(hg1Var.E, (uv4) obj2));
            case lo8.a /* 9 */:
                qu5 qu5Var = new qu5();
                Iterator it = ((g92) obj2).r().iterator();
                while (it.hasNext()) {
                    qu5Var.add(((e92) it.next()).g((gk6) obj));
                }
                return qu5Var;
            case lo8.b /* 10 */:
                ((k82) obj).A(((yf2) obj2).c);
                return nm6Var;
            case 11:
                lh2 lh2Var = (lh2) obj2;
                oh2 oh2Var = (oh2) obj;
                ju1 ju1Var2 = ju1.INTERNAL_ERROR;
                try {
                    if (!oh2Var.a(true, this)) {
                        throw new IOException("Required SETTINGS preface not received");
                    }
                    while (oh2Var.a(false, this)) {
                    }
                    ju1Var = ju1.NO_ERROR;
                    try {
                        try {
                            lh2Var.a(ju1Var, ju1.CANCEL, null);
                        } catch (IOException e) {
                            iOException = e;
                            ju1 ju1Var3 = ju1.PROTOCOL_ERROR;
                            lh2Var.a(ju1Var3, ju1Var3, iOException);
                        }
                        kz6.c(oh2Var);
                        return nm6Var;
                    } catch (Throwable th) {
                        th = th;
                        lh2Var.a(ju1Var, ju1Var2, iOException);
                        kz6.c(oh2Var);
                        throw th;
                    }
                } catch (IOException e2) {
                    iOException = e2;
                    ju1Var = ju1Var2;
                } catch (Throwable th2) {
                    th = th2;
                    ju1Var = ju1Var2;
                    lh2Var.a(ju1Var, ju1Var2, iOException);
                    kz6.c(oh2Var);
                    throw th;
                }
                break;
            case lo8.c /* 12 */:
                return ((is2) ((o) obj).l).h.n.j(((vq2) obj2).a).Z();
            case 13:
                wv2 wv2Var = (wv2) obj2;
                ci3 ci3Var = (ci3) obj;
                k82 k82Var = wv2Var.b;
                yq3 yq3Var = wv2Var.a;
                wp0 wp0Var = new wp0((f91) k82Var.A(yq3Var), wv2.g, fq3.o, cq0.l, qp2.V(yq3Var.n.e()), ci3Var);
                wp0Var.B0(new kr0(ci3Var, wp0Var), sq1.k, null);
                return wp0Var;
            case 14:
                zv2 zv2Var = (zv2) obj2;
                yq3 yq3VarL = zv2Var.l();
                yq3VarL.getClass();
                return new cw2(yq3VarL, (ci3) obj, new d2(zv2Var, (byte) 28));
            case xb8.e /* 15 */:
                cw2 cw2Var = (cw2) obj2;
                yq3 yq3Var2 = cw2Var.b().a;
                wv2.d.getClass();
                return yi8.c(yq3Var2, wv2.h, new o((ci3) obj, cw2Var.b().a)).Z();
            case 16:
                m83 m83Var = (m83) obj;
                o oVar3 = m83Var.t;
                is2 is2Var = (is2) oVar3.l;
                o oVar4 = new o(new is2(is2Var.a, is2Var.b, is2Var.c, is2Var.d, is2Var.e, is2Var.f, is2Var.g, is2Var.h, is2Var.i, is2Var.j, is2Var.k, is2Var.l, is2Var.m, is2Var.n), (wj6) oVar3.m, (b73) oVar3.n);
                f91 f91VarQ = m83Var.q();
                f91VarQ.getClass();
                return new m83(oVar4, f91VarQ, m83Var.r, (uq3) obj2);
            case 17:
                oy2 oy2Var = (oy2) obj2;
                pq0 pq0VarA = ((s43) obj).o0().A();
                if (!(pq0VarA instanceof uq3)) {
                    bv1.y("Supertype not a class: ", pq0VarA);
                    return null;
                }
                Class clsQ = uo6.q((uq3) pq0VarA);
                if (clsQ == null) {
                    bv1.s("Unsupported superclass of ", oy2Var, ": ", pq0VarA);
                    return null;
                }
                Class cls = oy2Var.l;
                if (qp2.o(cls.getSuperclass(), clsQ)) {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    genericSuperclass.getClass();
                    return genericSuperclass;
                }
                Class<?>[] interfaces = cls.getInterfaces();
                interfaces.getClass();
                int iP0 = ix.P0(clsQ, interfaces);
                if (iP0 < 0) {
                    bv1.s("No superclass of ", oy2Var, " in Java reflection for ", pq0VarA);
                    return null;
                }
                Type type = cls.getGenericInterfaces()[iP0];
                type.getClass();
                return type;
            case 18:
                a43 a43Var = (a43) obj;
                xj6 xj6Var = (xj6) obj2;
                n23 n23Var = a43Var.m.c;
                if (n23Var != null) {
                    return wd8.g(n23Var, p15.d(a43Var.l.D().a()), xj6Var, new nz2(a43Var, (byte) 5), 4);
                }
                qp2.m0("type");
                throw null;
            case 19:
                return new s83(((t83) obj).a, (k25) obj2);
            case 20:
                Object obj5 = ((c93) obj).b.l;
                ((su4) ((m15) obj2).k).getClass();
                return null;
            case 21:
                x43 x43Var = (x43) obj2;
                List list3 = (List) ((wy3) obj).o.getValue();
                if (list3 != null) {
                    list = list3;
                }
                ArrayList arrayList3 = new ArrayList(js0.p0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((pn6) it2.next()).q0(x43Var));
                }
                return arrayList3;
            case 22:
                ((k82) obj).A(Long.valueOf(((yb5) obj2).a));
                return nm6Var;
            case 23:
                bj5 bj5Var = (bj5) obj;
                u95 u95Var = bj5Var.e;
                eh0 eh0Var = bj5Var.f.c;
                lv3 lv3Var = (lv3) obj2;
                String str3 = lv3Var.a;
                String str4 = lv3Var.g;
                String str5 = lv3Var.b;
                if (str4 != null) {
                    str5 = "site:" + str4 + " " + str5;
                }
                return new s7(u95Var, eh0Var, new ux1(str3, str5, lv3Var.c, lv3Var.d, yg5.a(lv3Var.e), lv3Var.h, lv3Var.f));
            case 24:
                qi6 qi6Var = (qi6) obj;
                qp0 qp0Var = (qp0) obj2;
                ci3 ci3Var2 = qi6Var.N;
                vg1 vg1Var = qi6Var.O;
                wn annotations2 = qp0Var.getAnnotations();
                int iH = qp0Var.h();
                if (iH == 0) {
                    throw null;
                }
                vg1 vg1Var2 = qi6Var.O;
                qw5 qw5VarD = vg1Var2.d();
                qw5VarD.getClass();
                qi6 qi6Var2 = new qi6(ci3Var2, vg1Var, qp0Var, qi6Var, annotations2, iH, qw5VarD);
                qi6.Q.getClass();
                gk6 gk6VarD = vg1Var2.t0() == null ? null : gk6.d(vg1Var2.u0());
                if (gk6VarD == null) {
                    return null;
                }
                e73 e73Var = qp0Var.t;
                e73 e73VarG = e73Var != null ? e73Var.g(gk6VarD) : null;
                List listA0 = qp0Var.a0();
                listA0.getClass();
                ArrayList arrayList4 = new ArrayList(js0.p0(listA0, 10));
                Iterator it3 = listA0.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((e73) it3.next()).g(gk6VarD));
                }
                List listL0 = vg1Var2.l0();
                List listK = qi6Var.K();
                s43 s43Var = qi6Var.q;
                s43Var.getClass();
                qi6Var2.x0(null, e73VarG, arrayList4, listL0, listK, s43Var, fq3.l, vg1Var2.p);
                return qi6Var2;
            default:
                xf1 xf1Var = (xf1) ((zz) obj).l;
                return xf1Var.a.e.m((rw4) obj2, xf1Var.b);
        }
    }

    public /* synthetic */ h2(byte b, Object obj, Object obj2, boolean z) {
        this.k = b;
        this.m = obj;
        this.l = obj2;
    }

    public /* synthetic */ h2(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }
}
