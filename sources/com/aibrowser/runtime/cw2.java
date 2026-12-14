package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cw2 implements e6, rn4 {
    public static final /* synthetic */ yz2[] r = {new xu4(cw2.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0), new xu4(cw2.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0), new xu4(cw2.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0)};
    public final yq3 k;
    public final ai3 l;
    public final zr5 m;
    public final ai3 n;
    public final xh3 o;
    public final ai3 p;
    public final xh3 q;

    public cw2(yq3 yq3Var, ci3 ci3Var, d2 d2Var) {
        this.k = yq3Var;
        this.l = new ai3(ci3Var, d2Var);
        wp0 wp0Var = new wp0(new oq1(yq3Var, new c62("java.io"), (byte) 1), cv3.e("Serializable"), fq3.o, cq0.l, qp2.V(new ic3(ci3Var, new aw2(this, (byte) 1))), ci3Var);
        wp0Var.B0(tm3.b, sq1.k, null);
        this.m = wp0Var.Z();
        this.n = new ai3(ci3Var, new h2(this, ci3Var, (byte) 15));
        this.o = new xh3(ci3Var, new ConcurrentHashMap(3, 1.0f, 2), new dj6((byte) 14), (byte) 0);
        this.p = new ai3(ci3Var, new aw2(this, (byte) 0));
        this.q = ci3Var.b(new m(this, (byte) 17));
    }

    public final m83 a(uq3 uq3Var) {
        c62 c62VarA;
        if (uq3Var == null) {
            y23.a(108);
            throw null;
        }
        if (!y23.b(uq3Var, dy5.a) && y23.J(uq3Var)) {
            int i = tf1.a;
            d62 d62VarF = rf1.f(uq3Var);
            d62VarF.getClass();
            if (d62VarF.d()) {
                String str = os2.a;
                aq0 aq0VarH = os2.h(d62VarF);
                if (aq0VarH != null && (c62VarA = aq0VarH.a()) != null) {
                    uq3 uq3VarB = rf8.b(b().a, c62VarA);
                    if (uq3VarB instanceof m83) {
                        return (m83) uq3VarB;
                    }
                }
            }
        }
        return null;
    }

    public final yv2 b() {
        return (yv2) c48.a(this.l, r[0]);
    }

    @Override // com.aibrowser.runtime.e6
    public final Collection f(uq3 uq3Var) {
        Set setA;
        uq3Var.getClass();
        b().getClass();
        m83 m83VarA = a(uq3Var);
        if (m83VarA == null || (setA = m83VarA.B0().a()) == null) {
            setA = sq1.k;
        }
        return setA;
    }

    @Override // com.aibrowser.runtime.e6
    public final Collection g(uq3 uq3Var) {
        int i = tf1.a;
        d62 d62VarF = rf1.f(uq3Var);
        d62VarF.getClass();
        LinkedHashSet linkedHashSet = fw2.a;
        d62 d62Var = dy5.g;
        boolean zEquals = d62VarF.equals(d62Var);
        boolean zIsAssignableFrom = false;
        zr5 zr5Var = this.m;
        if (!zEquals) {
            HashMap map = dy5.g0;
            if (map.get(d62VarF) == null) {
                if (d62VarF.equals(d62Var) || map.get(d62VarF) != null) {
                    zIsAssignableFrom = true;
                } else {
                    String str = os2.a;
                    aq0 aq0VarH = os2.h(d62VarF);
                    if (aq0VarH != null) {
                        try {
                            zIsAssignableFrom = Serializable.class.isAssignableFrom(Class.forName(aq0VarH.a().a.a));
                        } catch (ClassNotFoundException unused) {
                        }
                    }
                }
                return zIsAssignableFrom ? qp2.V(zr5Var) : lq1.k;
            }
        }
        return qp2.W((zr5) c48.a(this.n, r[1]), zr5Var);
    }

    @Override // com.aibrowser.runtime.e6
    public final Collection i(uq3 uq3Var) throws fk6 {
        d62 d62VarF;
        vj8 vj8Var = vj8.y;
        if (uq3Var.f0() == cq0.k) {
            b().getClass();
            m83 m83VarA = a(uq3Var);
            if (m83VarA != null) {
                c62 c62VarG = tf1.g(m83VarA);
                lx1 lx1Var = lx1.f;
                lx1Var.getClass();
                String str = os2.a;
                aq0 aq0VarG = os2.g(c62VarG);
                uq3 uq3VarJ = aq0VarG != null ? lx1Var.j(aq0VarG.a()) : null;
                if (uq3VarJ != null) {
                    gk6 gk6Var = new gk6(iq8.a(uq3VarJ, m83VarA));
                    List list = (List) m83VarA.A.q.a();
                    ArrayList<qp0> arrayList = new ArrayList();
                    for (Object obj : list) {
                        qp0 qp0Var = (qp0) obj;
                        if (qp0Var.e().a.l) {
                            Collection collectionB = uq3VarJ.B();
                            collectionB.getClass();
                            Collection collection = collectionB;
                            if (!(collection instanceof Collection) || !collection.isEmpty()) {
                                Iterator it = collection.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        qp0 qp0Var2 = (qp0) it.next();
                                        qp0Var2.getClass();
                                        if (y74.j(qp0Var2, qp0Var.g(gk6Var)) == 1) {
                                        }
                                    }
                                }
                            }
                            if (qp0Var.K().size() == 1) {
                                List listK = qp0Var.K();
                                listK.getClass();
                                pq0 pq0VarA = ((up6) is0.Z0(listK)).getType().o0().A();
                                if (pq0VarA != null) {
                                    int i = tf1.a;
                                    d62VarF = rf1.f(pq0VarA);
                                    d62VarF.getClass();
                                } else {
                                    d62VarF = null;
                                }
                                d62 d62VarF2 = rf1.f(uq3Var);
                                d62VarF2.getClass();
                                if (qp2.o(d62VarF, d62VarF2)) {
                                }
                            }
                            if (!y23.D(qp0Var)) {
                                LinkedHashSet linkedHashSet = fw2.f;
                                String strA = tq8.a(qp0Var, 3);
                                String str2 = os2.a;
                                aq0 aq0VarH = os2.h(tf1.g(m83VarA).a);
                                if (!linkedHashSet.contains((aq0VarH != null ? iw2.c(aq0VarH) : kf8.a(m83VarA, vj8Var)) + '.' + strA)) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
                    for (qp0 qp0Var3 : arrayList) {
                        qp0Var3.getClass();
                        f92 f92VarY0 = qp0Var3.y0(gk6.b);
                        f92VarY0.l = uq3Var;
                        f92VarY0.n(uq3Var.Z());
                        f92VarY0.y = true;
                        f92VarY0.k = gk6Var.a;
                        LinkedHashSet linkedHashSet2 = fw2.g;
                        String strA2 = tq8.a(qp0Var3, 3);
                        String str3 = os2.a;
                        aq0 aq0VarH2 = os2.h(tf1.g(m83VarA).a);
                        if (!linkedHashSet2.contains((aq0VarH2 != null ? iw2.c(aq0VarH2) : kf8.a(m83VarA, vj8Var)) + '.' + strA2)) {
                            f92VarY0.r((wn) c48.a(this.p, r[2]));
                        }
                        g92 g92VarV0 = f92VarY0.H.v0(f92VarY0);
                        g92VarV0.getClass();
                        arrayList2.add((qp0) g92VarV0);
                    }
                    return arrayList2;
                }
            }
        }
        return lq1.k;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00f9  */
    @Override // com.aibrowser.runtime.e6
    public final Collection j(cv3 cv3Var, uq3 uq3Var) throws Throwable {
        ur5 ur5Var;
        wn wnVar;
        Set setW;
        Object obj;
        boolean zBooleanValue;
        uq3Var.getClass();
        boolean zEquals = cv3Var.equals(kr0.e);
        ez3 ez3Var = ez3.k;
        yz2[] yz2VarArr = r;
        List<ur5> list = lq1.k;
        if (zEquals && (uq3Var instanceof hg1) && (y23.b(uq3Var, dy5.g) || y23.s(uq3Var) != null)) {
            hg1 hg1Var = (hg1) uq3Var;
            List list2 = hg1Var.o.A;
            list2.getClass();
            if (!list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (or8.b(hg1Var.v.b, ((zv4) it.next()).p).equals(kr0.e)) {
                        return list;
                    }
                }
            }
            d92 d92VarI0 = ((ur5) is0.Y0(((zr5) c48.a(this.n, yz2VarArr[1])).J().g(cv3Var, ez3Var))).i0();
            d92VarI0.y(hg1Var);
            d92VarI0.f(vf1.e);
            d92VarI0.n(hg1Var.Z());
            d92VarI0.A(hg1Var.p0());
            e92 e92VarBuild = d92VarI0.build();
            e92VarBuild.getClass();
            return qp2.V((ur5) e92VarBuild);
        }
        b().getClass();
        m83 m83VarA = a(uq3Var);
        if (m83VarA != null) {
            c62 c62VarG = tf1.g(m83VarA);
            lx1 lx1Var = lx1.f;
            lx1Var.getClass();
            String str = os2.a;
            aq0 aq0VarG = os2.g(c62VarG);
            uq3 uq3VarJ = aq0VarG != null ? lx1Var.j(aq0VarG.a()) : null;
            if (uq3VarJ == null) {
                setW = sq1.k;
            } else {
                d62 d62VarF = rf1.f(uq3VarJ);
                d62VarF.getClass();
                c62 c62VarI = os2.i(d62VarF);
                setW = c62VarI == null ? hw2.w(uq3VarJ) : qp2.W(uq3VarJ, lx1Var.j(c62VarI));
            }
            Iterable iterable = setW;
            if (iterable instanceof List) {
                List list3 = (List) iterable;
                if (list3.isEmpty()) {
                    obj = null;
                } else {
                    obj = list3.get(list3.size() - 1);
                }
            } else {
                Iterator it2 = iterable.iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    while (it2.hasNext()) {
                        next = it2.next();
                    }
                    obj = next;
                } else {
                    obj = null;
                }
            }
            uq3 uq3Var2 = (uq3) obj;
            if (uq3Var2 != null) {
                int i = ru5.m;
                ArrayList arrayList = new ArrayList(js0.p0(iterable, 10));
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    arrayList.add(tf1.g((uq3) it3.next()));
                }
                ru5 ru5Var = new ru5();
                ru5Var.addAll(arrayList);
                String str2 = os2.a;
                boolean zContainsKey = os2.j.containsKey(rf1.f(uq3Var));
                c62 c62VarG2 = tf1.g(m83VarA);
                h2 h2Var = new h2((byte) 16, m83VarA, uq3Var2, false);
                xh3 xh3Var = this.o;
                xh3Var.getClass();
                Object objA = xh3Var.A(new yh3(c62VarG2, h2Var));
                if (objA == null) {
                    xh3.d(3);
                    throw null;
                }
                um3 um3VarR0 = ((uq3) objA).r0();
                um3VarR0.getClass();
                Collection collectionG = um3VarR0.g(cv3Var, ez3Var);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : collectionG) {
                    ur5 ur5Var2 = (ur5) obj2;
                    if (ur5Var2.h() == 1 && ur5Var2.e().a.l && !y23.D(ur5Var2)) {
                        Collection collectionR = ur5Var2.r();
                        if (!(collectionR instanceof Collection) || !collectionR.isEmpty()) {
                            Iterator it4 = collectionR.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    f91 f91VarQ = ((e92) it4.next()).q();
                                    f91VarQ.getClass();
                                    if (ru5Var.contains(tf1.g(f91VarQ))) {
                                    }
                                }
                            }
                        }
                        f91 f91VarQ2 = ur5Var2.q();
                        f91VarQ2.getClass();
                        uq3 uq3Var3 = (uq3) f91VarQ2;
                        String strA = tq8.a(ur5Var2, 3);
                        LinkedHashSet linkedHashSet = fw2.e;
                        String str3 = os2.a;
                        aq0 aq0VarH = os2.h(tf1.g(uq3Var3).a);
                        if (linkedHashSet.contains((aq0VarH != null ? iw2.c(aq0VarH) : kf8.a(uq3Var3, vj8.y)) + '.' + strA) ^ zContainsKey) {
                            zBooleanValue = true;
                        } else {
                            Boolean boolC = qe8.c(qp2.V(ur5Var2), sr8.r, new dj6(this, (byte) 13));
                            boolC.getClass();
                            zBooleanValue = boolC.booleanValue();
                        }
                        if (!zBooleanValue) {
                            arrayList2.add(obj2);
                        }
                    }
                }
                list = arrayList2;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (ur5 ur5Var3 : list) {
            f91 f91VarQ3 = ur5Var3.q();
            f91VarQ3.getClass();
            e92 e92VarG = ur5Var3.g(new gk6(iq8.a((uq3) f91VarQ3, uq3Var)));
            e92VarG.getClass();
            d92 d92VarI1 = ((ur5) e92VarG).i0();
            d92VarI1.y(uq3Var);
            d92VarI1.A(uq3Var.p0());
            d92VarI1.q();
            f91 f91VarQ4 = ur5Var3.q();
            f91VarQ4.getClass();
            Object objA2 = qe8.a(qp2.V((uq3) f91VarQ4), new sj3(this, (byte) 28), new s41(tq8.a(ur5Var3, 3), new m15(), (byte) 2));
            objA2.getClass();
            int iOrdinal = ((bw2) objA2).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        cv3 name = ur5Var3.getName();
                        boolean zO = qp2.o(name, dw2.a);
                        xh3 xh3Var2 = this.q;
                        if (zO) {
                            wnVar = (wn) xh3Var2.A(new gh4(ur5Var3.getName().b(), "first"));
                        } else {
                            if (!qp2.o(name, dw2.b)) {
                                zu3.s("Unexpected name: ", ur5Var3.getName());
                                return null;
                            }
                            wnVar = (wn) xh3Var2.A(new gh4(ur5Var3.getName().b(), "last"));
                        }
                        d92VarI1.r(wnVar);
                    } else if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            bv1.p();
                            return null;
                        }
                        ur5Var = null;
                    } else {
                        d92VarI1.r((wn) c48.a(this.p, yz2VarArr[2]));
                    }
                }
                e92 e92VarBuild2 = d92VarI1.build();
                e92VarBuild2.getClass();
                ur5Var = (ur5) e92VarBuild2;
            } else if (uq3Var.n() != fq3.l || uq3Var.f0() == cq0.m) {
                d92VarI1.v();
                e92 e92VarBuild3 = d92VarI1.build();
                e92VarBuild3.getClass();
                ur5Var = (ur5) e92VarBuild3;
            } else {
                ur5Var = null;
            }
            if (ur5Var != null) {
                arrayList3.add(ur5Var);
            }
        }
        return arrayList3;
    }

    @Override // com.aibrowser.runtime.rn4
    public final boolean x(uq3 uq3Var, ug1 ug1Var) {
        uq3Var.getClass();
        m83 m83VarA = a(uq3Var);
        if (m83VarA == null || !ug1Var.getAnnotations().J(sn4.a)) {
            return true;
        }
        b().getClass();
        String strA = tq8.a(ug1Var, 3);
        q83 q83VarB0 = m83VarA.B0();
        cv3 name = ug1Var.getName();
        name.getClass();
        Collection collectionG = q83VarB0.g(name, ez3.k);
        if ((collectionG instanceof Collection) && collectionG.isEmpty()) {
            return false;
        }
        Iterator it = collectionG.iterator();
        while (it.hasNext()) {
            if (tq8.a((ur5) it.next(), 3).equals(strA)) {
                return true;
            }
        }
        return false;
    }
}
