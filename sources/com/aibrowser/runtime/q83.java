package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q83 extends c93 {
    public static final /* synthetic */ int v = 0;
    public final uq3 n;
    public final a25 o;
    public final boolean p;
    public final ai3 q;
    public final ai3 r;
    public final ai3 s;
    public final ai3 t;
    public final el1 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q83(o oVar, uq3 uq3Var, a25 a25Var, boolean z, q83 q83Var) {
        super(oVar, q83Var);
        oVar.getClass();
        a25Var.getClass();
        this.n = uq3Var;
        this.o = a25Var;
        this.p = z;
        ci3 ci3Var = ((is2) oVar.l).a;
        this.q = new ai3(ci3Var, new n83(this, oVar));
        this.r = new ai3(ci3Var, new o83(this, (byte) 0));
        this.s = new ai3(ci3Var, new n83(oVar, this));
        this.t = new ai3(ci3Var, new o83(this, (byte) 1));
        this.u = ci3Var.c(new a2(this, oVar, (byte) 8));
    }

    public static ur5 A(ur5 ur5Var, e92 e92Var, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return ur5Var;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            ur5 ur5Var2 = (ur5) it.next();
            if (!ur5Var.equals(ur5Var2) && ur5Var2.L == null && D(ur5Var2, e92Var)) {
                e92 e92VarBuild = ur5Var.i0().H().build();
                e92VarBuild.getClass();
                return (ur5) e92VarBuild;
            }
        }
        return ur5Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    public static ur5 B(ur5 ur5Var) {
        c62 c62VarI;
        List listK = ur5Var.K();
        listK.getClass();
        up6 up6Var = (up6) is0.O0(listK);
        if (up6Var != null) {
            pq0 pq0VarA = up6Var.getType().o0().A();
            if (pq0VarA != null) {
                int i = tf1.a;
                d62 d62VarF = rf1.f(pq0VarA);
                d62VarF.getClass();
                if (!d62VarF.d()) {
                    d62VarF = null;
                }
                if (d62VarF != null) {
                    c62VarI = d62VarF.i();
                } else {
                    c62VarI = null;
                }
            } else {
                c62VarI = null;
            }
            if (!qp2.o(c62VarI, ey5.g)) {
                up6Var = null;
            }
            if (up6Var != null) {
                d92 d92VarI0 = ur5Var.i0();
                List listK2 = ur5Var.K();
                listK2.getClass();
                ur5 ur5Var2 = (ur5) d92VarI0.b(is0.B0(1, listK2)).n(((zj6) up6Var.getType().m0().get(0)).b()).build();
                if (ur5Var2 != null) {
                    ur5Var2.E = true;
                }
                return ur5Var2;
            }
        }
        return null;
    }

    public static boolean D(e92 e92Var, e92 e92Var2) {
        int iB = y74.c.n(e92Var2, e92Var, true).b();
        if (iB != 0) {
            return iB == 1 && !zl8.a(e92Var2, e92Var);
        }
        throw null;
    }

    public static boolean E(ur5 ur5Var, ur5 ur5Var2) {
        int i = re0.l;
        ur5Var.getClass();
        if (qp2.o(ur5Var.getName().b(), "removeAt") && qp2.o(tq8.b(ur5Var), ix5.g.e)) {
            ur5Var2 = ur5Var2.a();
        }
        ur5Var2.getClass();
        return D(ur5Var2, ur5Var);
    }

    public static ur5 F(su4 su4Var, String str, k82 k82Var) {
        ur5 ur5Var;
        Iterator it = ((Iterable) k82Var.A(cv3.e(str))).iterator();
        do {
            ur5Var = null;
            if (!it.hasNext()) {
                break;
            }
            ur5 ur5Var2 = (ur5) it.next();
            if (ur5Var2.K().size() == 0) {
                bz3 bz3Var = u43.a;
                s43 s43Var = ur5Var2.q;
                if (s43Var == null ? false : bz3Var.b(s43Var, su4Var.getType())) {
                    ur5Var = ur5Var2;
                }
            }
        } while (ur5Var == null);
        return ur5Var;
    }

    public static ur5 H(su4 su4Var, k82 k82Var) {
        ur5 ur5Var;
        s43 s43Var;
        String strB = su4Var.getName().b();
        strB.getClass();
        Iterator it = ((Iterable) k82Var.A(cv3.e("set".concat(rv2.b(strB) ? strB.substring(2) : tb8.a(strB))))).iterator();
        do {
            ur5Var = null;
            if (!it.hasNext()) {
                break;
            }
            ur5 ur5Var2 = (ur5) it.next();
            if (ur5Var2.K().size() == 1 && (s43Var = ur5Var2.q) != null) {
                cv3 cv3Var = y23.e;
                if (y23.E(s43Var, dy5.d)) {
                    bz3 bz3Var = u43.a;
                    List listK = ur5Var2.K();
                    listK.getClass();
                    if (bz3Var.a(((up6) is0.Z0(listK)).getType(), su4Var.getType())) {
                        ur5Var = ur5Var2;
                    }
                }
            }
        } while (ur5Var == null);
        return ur5Var;
    }

    public static boolean K(ur5 ur5Var, e92 e92Var) {
        String strA = tq8.a(ur5Var, 2);
        e92 e92VarS0 = e92Var.s0();
        e92VarS0.getClass();
        return strA.equals(tq8.a(e92VarS0, 2)) && !D(ur5Var, e92Var);
    }

    public final boolean C(su4 su4Var, k82 k82Var) {
        if (xl8.a(su4Var)) {
            return false;
        }
        ur5 ur5VarG = G(su4Var, k82Var);
        ur5 ur5VarH = H(su4Var, k82Var);
        if (ur5VarG == null) {
            return false;
        }
        if (su4Var.T()) {
            return ur5VarH != null && ur5VarH.n() == ur5VarG.n();
        }
        return true;
    }

    public final ur5 G(su4 su4Var, k82 k82Var) {
        cv3 cv3Var;
        vu4 vu4VarB = su4Var.b();
        String strB = null;
        vu4 vu4Var = vu4VarB != null ? (vu4) hw7.d(vu4VarB) : null;
        if (vu4Var != null) {
            y23.A(vu4Var);
            ck0 ck0VarB = tf1.b(tf1.i(vu4Var), th.C);
            if (ck0VarB != null && (cv3Var = (cv3) te0.a.get(tf1.g(ck0VarB))) != null) {
                strB = cv3Var.b();
            }
        }
        if (strB != null && !hw7.f(this.n, vu4Var)) {
            return F(su4Var, strB, k82Var);
        }
        String strB2 = su4Var.getName().b();
        strB2.getClass();
        return F(su4Var, rv2.a(strB2), k82Var);
    }

    public final LinkedHashSet I(cv3 cv3Var) {
        Collection collectionZ = z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionZ.iterator();
        while (it.hasNext()) {
            ns0.s0(linkedHashSet, ((s43) it.next()).J().g(cv3Var, ez3.o));
        }
        return linkedHashSet;
    }

    public final Set J(cv3 cv3Var) {
        Collection collectionZ = z();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionZ.iterator();
        while (it.hasNext()) {
            Collection collectionE = ((s43) it.next()).J().e(cv3Var, ez3.o);
            ArrayList arrayList2 = new ArrayList(js0.p0(collectionE, 10));
            Iterator it2 = collectionE.iterator();
            while (it2.hasNext()) {
                arrayList2.add((su4) it2.next());
            }
            ns0.s0(arrayList, arrayList2);
        }
        return is0.n1(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[LOOP:3: B:54:0x0120->B:112:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[LOOP:5: B:72:0x017b->B:120:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x01ab A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:53:0x011c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:62:0x0146  */
    /* JADX WARN: Code duplicated, block: B:65:0x0160  */
    /* JADX WARN: Code duplicated, block: B:71:0x0177  */
    /* JADX WARN: Code duplicated, block: B:74:0x0181  */
    /* JADX WARN: Code duplicated, block: B:77:0x018e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0195  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c4 A[ORIG_RETURN, RETURN] */
    public final boolean L(ur5 ur5Var) {
        Collection collectionX;
        cv3 cv3Var;
        cv3 name;
        ur5 ur5VarB;
        LinkedHashSet<ur5> linkedHashSetI;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        e92 e92VarA;
        ArrayList arrayList2;
        ur5 ur5Var2;
        Iterator it3;
        ur5 ur5Var3;
        cv3 name2 = ur5Var.getName();
        name2.getClass();
        String strB = name2.b();
        strB.getClass();
        c62 c62Var = rv2.a;
        if (q06.c0(strB, "get", false) || q06.c0(strB, "is", false)) {
            cv3 cv3VarA = dm7.a(name2, "get", null, 12);
            if (cv3VarA == null) {
                cv3VarA = dm7.a(name2, "is", null, 8);
            }
            collectionX = qp2.X(cv3VarA);
        } else if (q06.c0(strB, "set", false)) {
            collectionX = ix.I0(new cv3[]{dm7.a(name2, "set", null, 4), dm7.a(name2, "set", "is", 4)});
        } else {
            collectionX = (List) te0.b.get(name2);
            if (collectionX == null) {
                collectionX = lq1.k;
            }
        }
        if (collectionX.isEmpty()) {
            ArrayList arrayList3 = ix5.a;
            cv3 name3 = ur5Var.getName();
            name3.getClass();
            cv3Var = (cv3) ix5.k.get(name3);
            if (cv3Var == null) {
                int i = se0.l;
                name = ur5Var.getName();
                name.getClass();
                if (!ix5.e.contains(name)) {
                    ur5VarB = B(ur5Var);
                    if (ur5VarB == null) {
                        return true;
                    }
                    cv3 name4 = ur5Var.getName();
                    name4.getClass();
                    linkedHashSetI = I(name4);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    for (ur5 ur5Var4 : linkedHashSetI) {
                        if (ur5Var4.i() || !D(ur5VarB, ur5Var4)) {
                        }
                    }
                    return true;
                }
                cv3 name5 = ur5Var.getName();
                name5.getClass();
                LinkedHashSet linkedHashSetI2 = I(name5);
                arrayList = new ArrayList();
                it = linkedHashSetI2.iterator();
                while (it.hasNext()) {
                    e92VarA = se0.a((ur5) it.next());
                    if (e92VarA != null) {
                        arrayList.add(e92VarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    ur5VarB = B(ur5Var);
                    if (ur5VarB == null) {
                        return true;
                    }
                    cv3 name6 = ur5Var.getName();
                    name6.getClass();
                    linkedHashSetI = I(name6);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r8.hasNext()) {
                        if (ur5Var4.i()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(ur5Var, (e92) it2.next())) {
                    }
                }
                ur5VarB = B(ur5Var);
                if (ur5VarB == null) {
                    return true;
                }
                cv3 name7 = ur5Var.getName();
                name7.getClass();
                linkedHashSetI = I(name7);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r8.hasNext()) {
                    if (ur5Var4.i()) {
                    }
                }
                return true;
            }
            LinkedHashSet linkedHashSetI3 = I(cv3Var);
            arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetI3) {
                ur5Var3 = (ur5) obj;
                ur5Var3.getClass();
                if (hw7.d(ur5Var3) != null) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                int i2 = se0.l;
                name = ur5Var.getName();
                name.getClass();
                if (!ix5.e.contains(name)) {
                    ur5VarB = B(ur5Var);
                    if (ur5VarB == null) {
                        return true;
                    }
                    cv3 name8 = ur5Var.getName();
                    name8.getClass();
                    linkedHashSetI = I(name8);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r8.hasNext()) {
                        if (ur5Var4.i()) {
                        }
                    }
                    return true;
                }
                cv3 name9 = ur5Var.getName();
                name9.getClass();
                LinkedHashSet linkedHashSetI4 = I(name9);
                arrayList = new ArrayList();
                it = linkedHashSetI4.iterator();
                while (it.hasNext()) {
                    e92VarA = se0.a((ur5) it.next());
                    if (e92VarA != null) {
                        arrayList.add(e92VarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    ur5VarB = B(ur5Var);
                    if (ur5VarB == null) {
                        return true;
                    }
                    cv3 name10 = ur5Var.getName();
                    name10.getClass();
                    linkedHashSetI = I(name10);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r8.hasNext()) {
                        if (ur5Var4.i()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(ur5Var, (e92) it2.next())) {
                    }
                }
                ur5VarB = B(ur5Var);
                if (ur5VarB == null) {
                    return true;
                }
                cv3 name11 = ur5Var.getName();
                name11.getClass();
                linkedHashSetI = I(name11);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r8.hasNext()) {
                    if (ur5Var4.i()) {
                    }
                }
                return true;
            }
            d92 d92VarI0 = ur5Var.i0();
            d92VarI0.E(cv3Var);
            d92VarI0.P();
            d92VarI0.q();
            e92 e92VarBuild = d92VarI0.build();
            e92VarBuild.getClass();
            ur5Var2 = (ur5) e92VarBuild;
            if (arrayList2.isEmpty()) {
                int i3 = se0.l;
                name = ur5Var.getName();
                name.getClass();
                if (!ix5.e.contains(name)) {
                    ur5VarB = B(ur5Var);
                    if (ur5VarB == null) {
                        return true;
                    }
                    cv3 name12 = ur5Var.getName();
                    name12.getClass();
                    linkedHashSetI = I(name12);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r8.hasNext()) {
                        if (ur5Var4.i()) {
                        }
                    }
                    return true;
                }
                cv3 name13 = ur5Var.getName();
                name13.getClass();
                LinkedHashSet linkedHashSetI5 = I(name13);
                arrayList = new ArrayList();
                it = linkedHashSetI5.iterator();
                while (it.hasNext()) {
                    e92VarA = se0.a((ur5) it.next());
                    if (e92VarA != null) {
                        arrayList.add(e92VarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    ur5VarB = B(ur5Var);
                    if (ur5VarB == null) {
                        return true;
                    }
                    cv3 name14 = ur5Var.getName();
                    name14.getClass();
                    linkedHashSetI = I(name14);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r8.hasNext()) {
                        if (ur5Var4.i()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(ur5Var, (e92) it2.next())) {
                    }
                }
                ur5VarB = B(ur5Var);
                if (ur5VarB == null) {
                    return true;
                }
                cv3 name15 = ur5Var.getName();
                name15.getClass();
                linkedHashSetI = I(name15);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r8.hasNext()) {
                    if (ur5Var4.i()) {
                    }
                }
                return true;
            }
            it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (E((ur5) it3.next(), ur5Var2)) {
                }
            }
            int i4 = se0.l;
            name = ur5Var.getName();
            name.getClass();
            if (!ix5.e.contains(name)) {
                ur5VarB = B(ur5Var);
                if (ur5VarB == null) {
                    return true;
                }
                cv3 name16 = ur5Var.getName();
                name16.getClass();
                linkedHashSetI = I(name16);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r8.hasNext()) {
                    if (ur5Var4.i()) {
                    }
                }
                return true;
            }
            cv3 name17 = ur5Var.getName();
            name17.getClass();
            LinkedHashSet linkedHashSetI6 = I(name17);
            arrayList = new ArrayList();
            it = linkedHashSetI6.iterator();
            while (it.hasNext()) {
                e92VarA = se0.a((ur5) it.next());
                if (e92VarA != null) {
                    arrayList.add(e92VarA);
                }
            }
            if (arrayList.isEmpty()) {
                ur5VarB = B(ur5Var);
                if (ur5VarB == null) {
                    return true;
                }
                cv3 name18 = ur5Var.getName();
                name18.getClass();
                linkedHashSetI = I(name18);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r8.hasNext()) {
                    if (ur5Var4.i()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(ur5Var, (e92) it2.next())) {
                }
            }
            ur5VarB = B(ur5Var);
            if (ur5VarB == null) {
                return true;
            }
            cv3 name19 = ur5Var.getName();
            name19.getClass();
            linkedHashSetI = I(name19);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r8.hasNext()) {
                if (ur5Var4.i()) {
                }
            }
            return true;
        }
        Iterator it4 = collectionX.iterator();
        while (it4.hasNext()) {
            Set<su4> setJ = J((cv3) it4.next());
            if (!(setJ instanceof Collection) || !setJ.isEmpty()) {
                for (su4 su4Var : setJ) {
                    if (C(su4Var, new a2(ur5Var, this, (byte) 9))) {
                        if (!su4Var.T()) {
                            String strB2 = ur5Var.getName().b();
                            strB2.getClass();
                            if (!q06.c0(strB2, "set", false)) {
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList4 = ix5.a;
        cv3 name20 = ur5Var.getName();
        name20.getClass();
        cv3Var = (cv3) ix5.k.get(name20);
        if (cv3Var == null) {
            int i5 = se0.l;
            name = ur5Var.getName();
            name.getClass();
            if (!ix5.e.contains(name)) {
                ur5VarB = B(ur5Var);
                if (ur5VarB == null) {
                    return true;
                }
                cv3 name110 = ur5Var.getName();
                name110.getClass();
                linkedHashSetI = I(name110);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r8.hasNext()) {
                    if (ur5Var4.i()) {
                    }
                }
                return true;
            }
            cv3 name111 = ur5Var.getName();
            name111.getClass();
            LinkedHashSet linkedHashSetI7 = I(name111);
            arrayList = new ArrayList();
            it = linkedHashSetI7.iterator();
            while (it.hasNext()) {
                e92VarA = se0.a((ur5) it.next());
                if (e92VarA != null) {
                    arrayList.add(e92VarA);
                }
            }
            if (arrayList.isEmpty()) {
                ur5VarB = B(ur5Var);
                if (ur5VarB == null) {
                    return true;
                }
                cv3 name112 = ur5Var.getName();
                name112.getClass();
                linkedHashSetI = I(name112);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r8.hasNext()) {
                    if (ur5Var4.i()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(ur5Var, (e92) it2.next())) {
                }
            }
            ur5VarB = B(ur5Var);
            if (ur5VarB == null) {
                return true;
            }
            cv3 name113 = ur5Var.getName();
            name113.getClass();
            linkedHashSetI = I(name113);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r8.hasNext()) {
                if (ur5Var4.i()) {
                }
            }
            return true;
        }
        LinkedHashSet linkedHashSetI8 = I(cv3Var);
        arrayList2 = new ArrayList();
        while (r1.hasNext()) {
            ur5Var3 = (ur5) obj;
            ur5Var3.getClass();
            if (hw7.d(ur5Var3) != null) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            int i6 = se0.l;
            name = ur5Var.getName();
            name.getClass();
            if (!ix5.e.contains(name)) {
                ur5VarB = B(ur5Var);
                if (ur5VarB == null) {
                    return true;
                }
                cv3 name114 = ur5Var.getName();
                name114.getClass();
                linkedHashSetI = I(name114);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r8.hasNext()) {
                    if (ur5Var4.i()) {
                    }
                }
                return true;
            }
            cv3 name115 = ur5Var.getName();
            name115.getClass();
            LinkedHashSet linkedHashSetI9 = I(name115);
            arrayList = new ArrayList();
            it = linkedHashSetI9.iterator();
            while (it.hasNext()) {
                e92VarA = se0.a((ur5) it.next());
                if (e92VarA != null) {
                    arrayList.add(e92VarA);
                }
            }
            if (arrayList.isEmpty()) {
                ur5VarB = B(ur5Var);
                if (ur5VarB == null) {
                    return true;
                }
                cv3 name116 = ur5Var.getName();
                name116.getClass();
                linkedHashSetI = I(name116);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r8.hasNext()) {
                    if (ur5Var4.i()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(ur5Var, (e92) it2.next())) {
                }
            }
            ur5VarB = B(ur5Var);
            if (ur5VarB == null) {
                return true;
            }
            cv3 name117 = ur5Var.getName();
            name117.getClass();
            linkedHashSetI = I(name117);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r8.hasNext()) {
                if (ur5Var4.i()) {
                }
            }
            return true;
        }
        d92 d92VarI1 = ur5Var.i0();
        d92VarI1.E(cv3Var);
        d92VarI1.P();
        d92VarI1.q();
        e92 e92VarBuild2 = d92VarI1.build();
        e92VarBuild2.getClass();
        ur5Var2 = (ur5) e92VarBuild2;
        if (arrayList2.isEmpty()) {
            int i7 = se0.l;
            name = ur5Var.getName();
            name.getClass();
            if (!ix5.e.contains(name)) {
                ur5VarB = B(ur5Var);
                if (ur5VarB == null) {
                    return true;
                }
                cv3 name118 = ur5Var.getName();
                name118.getClass();
                linkedHashSetI = I(name118);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r8.hasNext()) {
                    if (ur5Var4.i()) {
                    }
                }
                return true;
            }
            cv3 name119 = ur5Var.getName();
            name119.getClass();
            LinkedHashSet linkedHashSetI10 = I(name119);
            arrayList = new ArrayList();
            it = linkedHashSetI10.iterator();
            while (it.hasNext()) {
                e92VarA = se0.a((ur5) it.next());
                if (e92VarA != null) {
                    arrayList.add(e92VarA);
                }
            }
            if (arrayList.isEmpty()) {
                ur5VarB = B(ur5Var);
                if (ur5VarB == null) {
                    return true;
                }
                cv3 name1110 = ur5Var.getName();
                name1110.getClass();
                linkedHashSetI = I(name1110);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r8.hasNext()) {
                    if (ur5Var4.i()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(ur5Var, (e92) it2.next())) {
                }
            }
            ur5VarB = B(ur5Var);
            if (ur5VarB == null) {
                return true;
            }
            cv3 name1111 = ur5Var.getName();
            name1111.getClass();
            linkedHashSetI = I(name1111);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r8.hasNext()) {
                if (ur5Var4.i()) {
                }
            }
            return true;
        }
        it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            if (E((ur5) it3.next(), ur5Var2)) {
            }
        }
        int i8 = se0.l;
        name = ur5Var.getName();
        name.getClass();
        if (!ix5.e.contains(name)) {
            ur5VarB = B(ur5Var);
            if (ur5VarB == null) {
                return true;
            }
            cv3 name1112 = ur5Var.getName();
            name1112.getClass();
            linkedHashSetI = I(name1112);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r8.hasNext()) {
                if (ur5Var4.i()) {
                }
            }
            return true;
        }
        cv3 name1113 = ur5Var.getName();
        name1113.getClass();
        LinkedHashSet linkedHashSetI11 = I(name1113);
        arrayList = new ArrayList();
        it = linkedHashSetI11.iterator();
        while (it.hasNext()) {
            e92VarA = se0.a((ur5) it.next());
            if (e92VarA != null) {
                arrayList.add(e92VarA);
            }
        }
        if (arrayList.isEmpty()) {
            ur5VarB = B(ur5Var);
            if (ur5VarB == null) {
                return true;
            }
            cv3 name1114 = ur5Var.getName();
            name1114.getClass();
            linkedHashSetI = I(name1114);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r8.hasNext()) {
                if (ur5Var4.i()) {
                }
            }
            return true;
        }
        it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (K(ur5Var, (e92) it2.next())) {
            }
        }
        ur5VarB = B(ur5Var);
        if (ur5VarB == null) {
            return true;
        }
        cv3 name1115 = ur5Var.getName();
        name1115.getClass();
        linkedHashSetI = I(name1115);
        if (linkedHashSetI.isEmpty()) {
            return true;
        }
        while (r8.hasNext()) {
            if (ur5Var4.i()) {
            }
        }
        return true;
        return false;
    }

    public final void M(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        Object obj = this.b.l;
        this.n.getClass();
    }

    public final ArrayList N(cv3 cv3Var) {
        Collection collectionD = ((m91) this.e.a()).d(cv3Var);
        ArrayList arrayList = new ArrayList(js0.p0(collectionD, 10));
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            arrayList.add(t((j25) it.next()));
        }
        return arrayList;
    }

    public final ArrayList O(cv3 cv3Var) {
        LinkedHashSet linkedHashSetI = I(cv3Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetI) {
            ur5 ur5Var = (ur5) obj;
            ur5Var.getClass();
            if (hw7.d(ur5Var) == null && se0.a(ur5Var) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        el1 el1Var;
        uq3 uq3Var;
        cv3Var.getClass();
        ez3Var.getClass();
        M(cv3Var, ez3Var);
        q83 q83Var = (q83) this.c;
        return (q83Var == null || (el1Var = q83Var.u) == null || (uq3Var = (uq3) el1Var.A(cv3Var)) == null) ? (pq0) this.u.A(cv3Var) : uq3Var;
    }

    @Override // com.aibrowser.runtime.c93, com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        M(cv3Var, ez3Var);
        return super.e(cv3Var, ez3Var);
    }

    @Override // com.aibrowser.runtime.c93, com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        M(cv3Var, ez3Var);
        return super.g(cv3Var, ez3Var);
    }

    @Override // com.aibrowser.runtime.c93
    public final Set h(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        return ko5.C((Set) this.r.a(), ((Map) this.t.a()).keySet());
    }

    @Override // com.aibrowser.runtime.c93
    public final Set i(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        uq3 uq3Var = this.n;
        Collection collectionD = uq3Var.m().d();
        collectionD.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            ns0.s0(linkedHashSet, ((s43) it.next()).J().a());
        }
        ai3 ai3Var = this.e;
        linkedHashSet.addAll(((m91) ai3Var.a()).a());
        linkedHashSet.addAll(((m91) ai3Var.a()).c());
        linkedHashSet.addAll(h(hf1Var, k82Var));
        o oVar = this.b;
        uq3Var.getClass();
        oVar.getClass();
        linkedHashSet.addAll(new ArrayList());
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.c93
    public final void j(cv3 cv3Var, ArrayList arrayList) throws IllegalAccessException, InvocationTargetException {
        boolean zG = this.o.g();
        uq3 uq3Var = this.n;
        o oVar = this.b;
        if (zG) {
            ai3 ai3Var = this.e;
            if (((m91) ai3Var.a()).b(cv3Var) != null) {
                if (arrayList.isEmpty()) {
                    m25 m25VarB = ((m91) ai3Var.a()).b(cv3Var);
                    m25VarB.getClass();
                    es2 es2VarH0 = es2.H0(uq3Var, kp8.a(oVar, m25VarB), m25VarB.c(), qe0.v(m25VarB), true);
                    s43 s43VarO = ((oz5) oVar.o).O(m25VarB.f(), nm8.a(ik6.l, false, null, 6));
                    e73 e73VarP = p();
                    fq3.k.getClass();
                    uf1 uf1Var = vf1.e;
                    lq1 lq1Var = lq1.k;
                    es2VarH0.G0(null, e73VarP, lq1Var, lq1Var, lq1Var, s43VarO, fq3.n, uf1Var, null);
                    es2VarH0.N = 1;
                    arrayList.add(es2VarH0);
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((ur5) it.next()).K().isEmpty()) {
                        }
                    }
                    m25 m25VarB2 = ((m91) ai3Var.a()).b(cv3Var);
                    m25VarB2.getClass();
                    es2 es2VarH1 = es2.H0(uq3Var, kp8.a(oVar, m25VarB2), m25VarB2.c(), qe0.v(m25VarB2), true);
                    s43 s43VarO2 = ((oz5) oVar.o).O(m25VarB2.f(), nm8.a(ik6.l, false, null, 6));
                    e73 e73VarP2 = p();
                    fq3.k.getClass();
                    uf1 uf1Var2 = vf1.e;
                    lq1 lq1Var2 = lq1.k;
                    es2VarH1.G0(null, e73VarP2, lq1Var2, lq1Var2, lq1Var2, s43VarO2, fq3.n, uf1Var2, null);
                    es2VarH1.N = 1;
                    arrayList.add(es2VarH1);
                }
            }
        }
        uq3Var.getClass();
        oVar.getClass();
    }

    @Override // com.aibrowser.runtime.c93
    public final m91 k() {
        return new tp0(this.o, lf1.K);
    }

    @Override // com.aibrowser.runtime.c93
    public final void m(LinkedHashSet linkedHashSet, cv3 cv3Var) {
        LinkedHashSet linkedHashSetI = I(cv3Var);
        ArrayList arrayList = ix5.a;
        if (!ix5.j.contains(cv3Var)) {
            int i = se0.l;
            if (!ix5.e.contains(cv3Var)) {
                if (!linkedHashSetI.isEmpty()) {
                    Iterator it = linkedHashSetI.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((e92) it.next()).i()) {
                            }
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : linkedHashSetI) {
                    if (L((ur5) obj)) {
                        arrayList2.add(obj);
                    }
                }
                w(linkedHashSet, cv3Var, arrayList2, false);
                return;
            }
        }
        ru5 ru5Var = new ru5();
        LinkedHashSet linkedHashSetD = of8.d(cv3Var, linkedHashSetI, lq1.k, this.n, pu1.e, ((bz3) ((is2) this.b.l).l).d);
        x(cv3Var, linkedHashSet, linkedHashSetD, linkedHashSet, new m8(1, this, q83.class, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0, (byte) 19));
        x(cv3Var, linkedHashSet, linkedHashSetD, ru5Var, new m8(1, this, q83.class, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0, (byte) 20));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : linkedHashSetI) {
            if (L((ur5) obj2)) {
                arrayList3.add(obj2);
            }
        }
        w(linkedHashSet, cv3Var, is0.T0(arrayList3, ru5Var), true);
    }

    @Override // com.aibrowser.runtime.c93
    public final void n(cv3 cv3Var, ArrayList arrayList) {
        cv3 cv3Var2;
        Set setN1;
        boolean zIsAnnotation = this.o.a.isAnnotation();
        o oVar = this.b;
        if (zIsAnnotation) {
            cv3Var2 = cv3Var;
            j25 j25Var = (j25) is0.a1(((m91) this.e.a()).d(cv3Var2));
            if (j25Var != null) {
                hs2 hs2VarB0 = hs2.B0(this.n, kp8.a(oVar, j25Var), qa8.b(j25Var.e()), false, j25Var.c(), qe0.v(j25Var), false);
                vu4 vu4VarC = lf8.c(hs2VarB0, pm8.m);
                hs2VarB0.x0(vu4VarC, null, null, null);
                oVar.getClass();
                s43 s43VarL = c93.l(j25Var, new o((is2) oVar.l, new h93(oVar, hs2VarB0, j25Var, 0), (b73) oVar.n));
                e73 e73VarP = p();
                lq1 lq1Var = lq1.k;
                hs2VarB0.A0(s43VarL, lq1Var, e73VarP, null, lq1Var);
                vu4VarC.w = s43VarL;
                arrayList.add(hs2VarB0);
            }
        } else {
            cv3Var2 = cv3Var;
        }
        Set setJ = J(cv3Var);
        if (setJ.isEmpty()) {
            return;
        }
        ru5 ru5Var = new ru5();
        AbstractCollection ru5Var2 = new ru5();
        y(setJ, arrayList, ru5Var, new p83(this, (byte) 0));
        if (ru5Var.isEmpty()) {
            setN1 = is0.n1(setJ);
        } else if (ru5Var instanceof Set) {
            Set linkedHashSet = new LinkedHashSet();
            for (Object obj : setJ) {
                if (!ru5Var.contains(obj)) {
                    linkedHashSet.add(obj);
                }
            }
            setN1 = linkedHashSet;
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(setJ);
            linkedHashSet2.removeAll(ru5Var);
            setN1 = linkedHashSet2;
        }
        y(setN1, ru5Var2, null, new p83(this, (byte) 1));
        LinkedHashSet linkedHashSetC = ko5.C(setJ, ru5Var2);
        is2 is2Var = (is2) oVar.l;
        cv3 cv3Var3 = cv3Var2;
        arrayList.addAll(of8.d(cv3Var3, linkedHashSetC, arrayList, this.n, zs8.u, ((bz3) is2Var.l).d));
    }

    @Override // com.aibrowser.runtime.c93
    public final Set o(hf1 hf1Var) {
        hf1Var.getClass();
        if (this.o.a.isAnnotation()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((m91) this.e.a()).e());
        Collection collectionD = this.n.m().d();
        collectionD.getClass();
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            ns0.s0(linkedHashSet, ((s43) it.next()).J().f());
        }
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.c93
    public final e73 p() {
        uq3 uq3Var = this.n;
        if (uq3Var != null) {
            int i = rf1.a;
            return uq3Var.p0();
        }
        rf1.a(0);
        throw null;
    }

    @Override // com.aibrowser.runtime.c93
    public final f91 q() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.c93
    public final boolean r(es2 es2Var) {
        if (this.o.a.isAnnotation()) {
            return false;
        }
        return L(es2Var);
    }

    @Override // com.aibrowser.runtime.c93
    public final b93 s(j25 j25Var, ArrayList arrayList, s43 s43Var, List list) {
        j25Var.getClass();
        Object obj = this.b.l;
        if (this.n != null) {
            List list2 = Collections.EMPTY_LIST;
            if (list2 != null) {
                return new b93(s43Var, list, arrayList, list2);
            }
            bv1.n("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"signatureErrors", "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature", "<init>"});
            return null;
        }
        Object[] objArr = new Object[3];
        switch (1) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "returnType";
                break;
            case 3:
                objArr[0] = "valueParameters";
                break;
            case 4:
                objArr[0] = "typeParameters";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "descriptor";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "signatureErrors";
                break;
            default:
                objArr[0] = "method";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
        objArr[2] = "resolvePropagatedSignature";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // com.aibrowser.runtime.c93
    public final String toString() {
        return "Lazy Java member scope for " + this.o.c();
    }

    public final void v(ArrayList arrayList, ar2 ar2Var, int i, j25 j25Var, s43 s43Var, s43 s43Var2) {
        Object b25Var;
        vn vnVar = pm8.m;
        cv3 cv3VarC = j25Var.c();
        if (s43Var == null) {
            lk6.a(2);
            throw null;
        }
        pn6 pn6VarG = lk6.g(s43Var, false);
        Object defaultValue = j25Var.a.getDefaultValue();
        if (defaultValue != null) {
            Class<?> cls = defaultValue.getClass();
            List list = p15.a;
            if (Enum.class.isAssignableFrom(cls)) {
                b25Var = new f25(null, (Enum) defaultValue);
            } else if (defaultValue instanceof Annotation) {
                b25Var = new s15(null, (Annotation) defaultValue);
            } else if (defaultValue instanceof Object[]) {
                b25Var = new t15(null, (Object[]) defaultValue);
            } else {
                b25Var = defaultValue instanceof Class ? new b25(null, (Class) defaultValue) : new h25(null, defaultValue);
            }
        } else {
            b25Var = null;
        }
        boolean z = b25Var != null;
        pn6 pn6VarG2 = s43Var2 != null ? lk6.g(s43Var2, false) : null;
        Object obj = this.b.l;
        arrayList.add(new up6(ar2Var, null, i, vnVar, cv3VarC, pn6VarG, z, false, false, pn6VarG2, qe0.v(j25Var)));
    }

    public final void w(LinkedHashSet linkedHashSet, cv3 cv3Var, ArrayList arrayList, boolean z) {
        is2 is2Var = (is2) this.b.l;
        LinkedHashSet<ur5> linkedHashSetD = of8.d(cv3Var, arrayList, linkedHashSet, this.n, zs8.u, ((bz3) is2Var.l).d);
        if (!z) {
            linkedHashSet.addAll(linkedHashSetD);
            return;
        }
        ArrayList arrayListT0 = is0.T0(linkedHashSet, linkedHashSetD);
        ArrayList arrayList2 = new ArrayList(js0.p0(linkedHashSetD, 10));
        for (ur5 ur5VarA : linkedHashSetD) {
            ur5 ur5Var = (ur5) hw7.e(ur5VarA);
            if (ur5Var != null) {
                ur5VarA = A(ur5VarA, ur5Var, arrayListT0);
            }
            arrayList2.add(ur5VarA);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void x(cv3 cv3Var, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, AbstractSet abstractSet, k82 k82Var) {
        ur5 ur5VarA;
        Object next;
        ur5 ur5Var;
        ur5 ur5VarA2;
        Iterator it = linkedHashSet2.iterator();
        while (it.hasNext()) {
            ur5 ur5Var2 = (ur5) it.next();
            ur5 ur5Var3 = (ur5) hw7.d(ur5Var2);
            ur5 ur5Var4 = null;
            if (ur5Var3 != null) {
                String strC = hw7.c(ur5Var3);
                strC.getClass();
                Iterator it2 = ((Collection) k82Var.A(cv3.e(strC))).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        ur5VarA = null;
                        break;
                    }
                    d92 d92VarI0 = ((ur5) it2.next()).i0();
                    d92VarI0.E(cv3Var);
                    d92VarI0.P();
                    d92VarI0.q();
                    e92 e92VarBuild = d92VarI0.build();
                    e92VarBuild.getClass();
                    ur5 ur5Var5 = (ur5) e92VarBuild;
                    if (E(ur5Var3, ur5Var5)) {
                        ur5VarA = A(ur5Var5, ur5Var3, linkedHashSet);
                        break;
                    }
                }
            } else {
                ur5VarA = null;
                break;
            }
            if (ur5VarA != null) {
                abstractSet.add(ur5VarA);
            }
            e92 e92VarA = se0.a(ur5Var2);
            if (e92VarA == 0) {
                ur5VarA2 = null;
            } else {
                cv3 name = ((g91) e92VarA).getName();
                name.getClass();
                Iterator it3 = ((Iterable) k82Var.A(name)).iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!K((ur5) next, e92VarA));
                ur5 ur5Var6 = (ur5) next;
                if (ur5Var6 != null) {
                    d92 d92VarI1 = ur5Var6.i0();
                    List listK = e92VarA.K();
                    listK.getClass();
                    ArrayList arrayList = new ArrayList(js0.p0(listK, 10));
                    Iterator it4 = listK.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((up6) it4.next()).getType());
                    }
                    List listK2 = ur5Var6.K();
                    listK2.getClass();
                    d92VarI1.b(ja8.a(arrayList, listK2, e92VarA));
                    d92VarI1.P();
                    d92VarI1.q();
                    d92VarI1.t();
                    ur5Var = (ur5) d92VarI1.build();
                } else {
                    ur5Var = null;
                }
                if (ur5Var == null) {
                    ur5VarA2 = null;
                } else {
                    if (!L(ur5Var)) {
                        ur5Var = null;
                    }
                    if (ur5Var != null) {
                        ur5VarA2 = A(ur5Var, e92VarA, linkedHashSet);
                    } else {
                        ur5VarA2 = null;
                    }
                }
            }
            if (ur5VarA2 != null) {
                abstractSet.add(ur5VarA2);
            }
            if (ur5Var2.i()) {
                cv3 name2 = ur5Var2.getName();
                name2.getClass();
                Iterator it5 = ((Iterable) k82Var.A(name2)).iterator();
                while (it5.hasNext()) {
                    ur5 ur5VarB = B((ur5) it5.next());
                    if (ur5VarB == null || !D(ur5VarB, ur5Var2)) {
                        ur5VarB = null;
                    }
                    if (ur5VarB != null) {
                        ur5Var4 = ur5VarB;
                        break;
                    }
                }
            }
            if (ur5Var4 != null) {
                abstractSet.add(ur5Var4);
            }
        }
    }

    public final void y(Set set, AbstractCollection abstractCollection, ru5 ru5Var, k82 k82Var) {
        ur5 ur5VarH;
        zu4 zu4VarJ;
        mr2 mr2Var;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            su4 su4Var = (su4) it.next();
            if (C(su4Var, k82Var)) {
                ur5 ur5VarG = G(su4Var, k82Var);
                ur5VarG.getClass();
                if (su4Var.T()) {
                    ur5VarH = H(su4Var, k82Var);
                    ur5VarH.getClass();
                } else {
                    ur5VarH = null;
                }
                if (ur5VarH != null) {
                    ur5VarH.n();
                    ur5VarG.n();
                }
                uq3 uq3Var = this.n;
                uq3Var.getClass();
                mr2 mr2Var2 = new mr2(uq3Var, pm8.m, ur5VarG.n(), ur5VarG.e(), ur5VarH != null, su4Var.getName(), ur5VarG.d(), null, 1, false, null);
                s43 s43Var = ur5VarG.q;
                s43Var.getClass();
                e73 e73VarP = p();
                lq1 lq1Var = lq1.k;
                mr2Var2.A0(s43Var, lq1Var, e73VarP, null, lq1Var);
                vu4 vu4VarI = lf8.i(mr2Var2, ur5VarG.getAnnotations(), false, ur5VarG.d());
                vu4VarI.v = ur5VarG;
                vu4VarI.v0(mr2Var2.getType());
                if (ur5VarH != null) {
                    List listK = ur5VarH.K();
                    listK.getClass();
                    up6 up6Var = (up6) is0.F0(listK);
                    if (up6Var == null) {
                        bv1.z("No parameter found for ", ur5VarH);
                        return;
                    } else {
                        zu4VarJ = lf8.j(mr2Var2, ur5VarH.getAnnotations(), up6Var.getAnnotations(), false, ur5VarH.e(), ur5VarH.d());
                        zu4VarJ.v = ur5VarH;
                    }
                } else {
                    zu4VarJ = null;
                }
                mr2Var2.x0(vu4VarI, zu4VarJ, null, null);
                mr2Var = mr2Var2;
            } else {
                mr2Var = null;
            }
            if (mr2Var != null) {
                abstractCollection.add(mr2Var);
                if (ru5Var != null) {
                    ru5Var.add(su4Var);
                    return;
                }
                return;
            }
        }
    }

    public final Collection z() {
        boolean z = this.p;
        uq3 uq3Var = this.n;
        if (z) {
            Collection collectionD = uq3Var.m().d();
            collectionD.getClass();
            return collectionD;
        }
        Object obj = this.b.l;
        uq3Var.getClass();
        Collection collectionD2 = uq3Var.m().d();
        collectionD2.getClass();
        return collectionD2;
    }
}
