package com.aibrowser.runtime;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gg1 extends t {
    public final /* synthetic */ byte m = 0;
    public final ai3 n;
    public final /* synthetic */ s o;

    /* JADX WARN: Illegal instructions before constructor call */
    public gg1(m83 m83Var) {
        this.o = m83Var;
        o oVar = m83Var.t;
        super(((is2) oVar.l).a);
        this.n = new ai3(((is2) oVar.l).a, new l83(m83Var, (byte) 2));
    }

    @Override // com.aibrowser.runtime.zi6
    public final pq0 A() {
        byte b = this.m;
        s sVar = this.o;
        switch (b) {
            case 0:
                return (hg1) sVar;
            default:
                return (m83) sVar;
        }
    }

    @Override // com.aibrowser.runtime.zi6
    public final boolean F() {
        switch (this.m) {
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0245  */
    /* JADX WARN: Code duplicated, block: B:104:0x0257  */
    /* JADX WARN: Code duplicated, block: B:106:0x025a  */
    /* JADX WARN: Code duplicated, block: B:108:0x025f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0268  */
    /* JADX WARN: Code duplicated, block: B:114:0x027d A[LOOP:1: B:112:0x0277->B:114:0x027d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x029f  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:119:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:162:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:54:0x0100  */
    /* JADX WARN: Code duplicated, block: B:59:0x0115  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:87:0x0213  */
    /* JADX WARN: Code duplicated, block: B:90:0x0220  */
    /* JADX WARN: Code duplicated, block: B:93:0x0229  */
    /* JADX WARN: Code duplicated, block: B:94:0x022e  */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0086, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v28 */
    @Override // com.aibrowser.runtime.g2
    public final Collection a() throws fk6 {
        String strB;
        c62 c62VarA;
        ?? arrayList;
        String str;
        c62 c62Var;
        c62 c62Var2;
        ArrayList arrayList2;
        zr5 zr5VarB;
        uq3 uq3Var;
        s43 s43VarH;
        ArrayList arrayList3;
        s43 s43VarO;
        s43 s43VarE;
        zi6 zi6VarO0;
        zi6 zi6VarO1;
        byte b = this.m;
        s sVar = this.o;
        switch (b) {
            case 0:
                hg1 hg1Var = (hg1) sVar;
                jv4 jv4Var = hg1Var.o;
                xf1 xf1Var = hg1Var.v;
                List listK = hm7.k(jv4Var, xf1Var.d);
                ArrayList arrayList4 = new ArrayList(js0.p0(listK, 10));
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    arrayList4.add(xf1Var.h.m((rw4) it.next()));
                }
                ArrayList arrayListT0 = is0.T0(arrayList4, xf1Var.a.n.g(hg1Var));
                ArrayList<m04> arrayList5 = new ArrayList();
                Iterator it2 = arrayListT0.iterator();
                while (it2.hasNext()) {
                    pq0 pq0VarA = ((s43) it2.next()).o0().A();
                    m04 m04Var = pq0VarA instanceof m04 ? (m04) pq0VarA : null;
                    if (m04Var != null) {
                        arrayList5.add(m04Var);
                    }
                }
                if (!arrayList5.isEmpty()) {
                    pu1 pu1Var = xf1Var.a.h;
                    ArrayList arrayList6 = new ArrayList(js0.p0(arrayList5, 10));
                    for (m04 m04Var2 : arrayList5) {
                        aq0 aq0VarF = tf1.f(m04Var2);
                        if (aq0VarF == null || (c62VarA = aq0VarF.a()) == null || (strB = c62VarA.a.a) == null) {
                            strB = m04Var2.getName().b();
                            strB.getClass();
                        }
                        arrayList6.add(strB);
                    }
                    pu1Var.i0(hg1Var, arrayList6);
                }
                return is0.j1(arrayListT0);
            default:
                m83 m83Var = (m83) sVar;
                o oVar = m83Var.t;
                Class cls = m83Var.r.a;
                boolean zEquals = cls.equals(Object.class);
                lq1 lq1Var = lq1.k;
                if (zEquals) {
                    arrayList = lq1Var;
                } else {
                    fe2 fe2Var = new fe2(2);
                    Type genericSuperclass = cls.getGenericSuperclass();
                    fe2Var.a(genericSuperclass != null ? genericSuperclass : Object.class);
                    fe2Var.d(cls.getGenericInterfaces());
                    ArrayList arrayList7 = fe2Var.a;
                    List listW = qp2.W(arrayList7.toArray(new Type[arrayList7.size()]));
                    arrayList = new ArrayList(js0.p0(listW, 10));
                    Iterator it3 = listW.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(new c25((Type) it3.next()));
                    }
                }
                ArrayList arrayList8 = new ArrayList(arrayList.size());
                ArrayList<n25> arrayList9 = new ArrayList(0);
                k83 k83Var = m83Var.E;
                c62 c62Var3 = sv2.p;
                c62Var3.getClass();
                jn jnVarH = k83Var.H(c62Var3);
                if (jnVarH != null) {
                    Object objA1 = is0.a1(jnVarH.f().values());
                    i06 i06Var = objA1 instanceof i06 ? (i06) objA1 : null;
                    if (i06Var != null && (str = (String) i06Var.a) != null) {
                        int length = str.length();
                        ty5 ty5Var = ty5.k;
                        int i = 0;
                        while (true) {
                            ty5 ty5Var2 = ty5.m;
                            if (i < length) {
                                char cCharAt = str.charAt(i);
                                int iOrdinal = ty5Var.ordinal();
                                if (iOrdinal == 0) {
                                    if (!Character.isJavaIdentifierStart(cCharAt)) {
                                        ty5Var = ty5.l;
                                        i++;
                                    }
                                } else if (iOrdinal != 1) {
                                    if (iOrdinal != 2) {
                                        bv1.p();
                                        return null;
                                    }
                                    if (!Character.isJavaIdentifierStart(cCharAt)) {
                                        ty5Var = ty5.l;
                                        i++;
                                    }
                                } else {
                                    if (cCharAt == '.') {
                                        ty5Var = ty5Var2;
                                    } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                                    }
                                    i++;
                                }
                            } else {
                                c62Var = ty5Var != ty5Var2 ? new c62(str) : null;
                            }
                        }
                    }
                }
                if (c62Var != null) {
                    d62 d62Var = c62Var.a;
                    if (d62Var.c()) {
                        c62Var = null;
                    } else {
                        cv3 cv3Var = ey5.j;
                        cv3Var.getClass();
                        if (!d62Var.h(cv3Var)) {
                            c62Var = null;
                        }
                    }
                } else {
                    c62Var = null;
                }
                yp6 yp6Var = yp6.m;
                if (c62Var == null) {
                    LinkedHashMap linkedHashMap = kx1.a;
                    c62Var2 = (c62) kx1.b.get(tf1.g(m83Var));
                    if (c62Var2 == null) {
                        zr5VarB = null;
                    }
                    for (c25 c25Var : arrayList) {
                        s43VarO = ((oz5) oVar.o).O(c25Var, nm8.a(ik6.k, false, null, 7));
                        s43VarE = ((is2) oVar.l).k.e(new qr5(null, false, oVar, on.TYPE_USE, true), s43VarO, lq1Var, null, false);
                        if (s43VarE == null) {
                            s43VarE = s43VarO;
                        }
                        if (s43VarE.o0().A() instanceof m04) {
                            arrayList9.add(c25Var);
                        }
                        zi6VarO0 = s43VarE.o0();
                        if (zr5VarB != null) {
                            zi6VarO1 = zr5VarB.o0();
                        } else {
                            zi6VarO1 = null;
                        }
                        if (!qp2.o(zi6VarO0, zi6VarO1) && !y23.y(s43VarE)) {
                            arrayList8.add(s43VarE);
                        }
                    }
                    uq3Var = m83Var.s;
                    if (uq3Var != null) {
                        s43VarH = new gk6(iq8.a(uq3Var, m83Var)).h(uq3Var.Z(), yp6Var);
                    } else {
                        s43VarH = null;
                    }
                    if (s43VarH != null) {
                        arrayList8.add(s43VarH);
                    }
                    if (zr5VarB != null) {
                        arrayList8.add(zr5VarB);
                    }
                    if (!arrayList9.isEmpty()) {
                        return !arrayList8.isEmpty() ? is0.j1(arrayList8) : qp2.V(((is2) oVar.l).h.n.e());
                    }
                    Object obj = oVar.l;
                    arrayList3 = new ArrayList(js0.p0(arrayList9, 10));
                    for (n25 n25Var : arrayList9) {
                        n25Var.getClass();
                        arrayList3.add(((c25) n25Var).a.toString());
                    }
                    bv1.x("Incomplete hierarchy for class ", m83Var.getName(), ", unresolved classes ", arrayList3);
                    return null;
                }
                c62Var2 = c62Var;
                yq3 yq3Var = ((is2) oVar.l).h;
                int i2 = tf1.a;
                d62 d62Var2 = c62Var2.a;
                d62Var2.c();
                pq0 pq0VarB = yq3Var.N(c62Var2.b()).q.b(d62Var2.g(), ez3.r);
                uq3 uq3Var2 = pq0VarB instanceof uq3 ? (uq3) pq0VarB : null;
                if (uq3Var2 == null) {
                    zr5VarB = null;
                } else {
                    int size = uq3Var2.m().g().size();
                    List listG = m83Var.z.g();
                    listG.getClass();
                    int size2 = listG.size();
                    if (size2 == size) {
                        arrayList2 = new ArrayList(js0.p0(listG, 10));
                        Iterator it4 = listG.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(new jy5(((tj6) it4.next()).Z(), yp6Var));
                        }
                    } else if (size2 == 1 && size > 1 && c62Var == null) {
                        jy5 jy5Var = new jy5(((tj6) is0.Z0(listG)).Z(), yp6Var);
                        yn2 yn2Var = new yn2(1, size, 1);
                        ArrayList arrayList10 = new ArrayList(js0.p0(yn2Var, 10));
                        Iterator it5 = yn2Var.iterator();
                        while (((xn2) it5).m) {
                            ((rn2) it5).nextInt();
                            arrayList10.add(jy5Var);
                        }
                        arrayList2 = arrayList10;
                    } else {
                        zr5VarB = null;
                    }
                    ui6.l.getClass();
                    zr5VarB = yo8.b(ui6.m, uq3Var2, arrayList2);
                }
                while (r17.hasNext()) {
                    s43VarO = ((oz5) oVar.o).O(c25Var, nm8.a(ik6.k, false, null, 7));
                    s43VarE = ((is2) oVar.l).k.e(new qr5(null, false, oVar, on.TYPE_USE, true), s43VarO, lq1Var, null, false);
                    if (s43VarE == null) {
                        s43VarE = s43VarO;
                    }
                    if (s43VarE.o0().A() instanceof m04) {
                        arrayList9.add(c25Var);
                    }
                    zi6VarO0 = s43VarE.o0();
                    if (zr5VarB != null) {
                        zi6VarO1 = zr5VarB.o0();
                    } else {
                        zi6VarO1 = null;
                    }
                    if (!qp2.o(zi6VarO0, zi6VarO1)) {
                        arrayList8.add(s43VarE);
                    }
                }
                uq3Var = m83Var.s;
                if (uq3Var != null) {
                    s43VarH = new gk6(iq8.a(uq3Var, m83Var)).h(uq3Var.Z(), yp6Var);
                } else {
                    s43VarH = null;
                }
                if (s43VarH != null) {
                    arrayList8.add(s43VarH);
                }
                if (zr5VarB != null) {
                    arrayList8.add(zr5VarB);
                }
                if (!arrayList9.isEmpty()) {
                    if (!arrayList8.isEmpty()) {
                    }
                }
                Object obj2 = oVar.l;
                arrayList3 = new ArrayList(js0.p0(arrayList9, 10));
                while (r2.hasNext()) {
                    n25Var.getClass();
                    arrayList3.add(((c25) n25Var).a.toString());
                }
                bv1.x("Incomplete hierarchy for class ", m83Var.getName(), ", unresolved classes ", arrayList3);
                return null;
        }
    }

    @Override // com.aibrowser.runtime.g2
    public final pc2 c() {
        switch (this.m) {
            case 0:
                break;
            default:
                Object obj = ((m83) this.o).t.l;
                break;
        }
        return pc2.u;
    }

    @Override // com.aibrowser.runtime.zi6
    public final List g() {
        switch (this.m) {
            case 0:
                break;
        }
        return (List) this.n.a();
    }

    @Override // com.aibrowser.runtime.t
    /* JADX INFO: renamed from: k */
    public final uq3 A() {
        byte b = this.m;
        s sVar = this.o;
        switch (b) {
            case 0:
                return (hg1) sVar;
            default:
                return (m83) sVar;
        }
    }

    public final String toString() {
        byte b = this.m;
        s sVar = this.o;
        switch (b) {
            case 0:
                String str = ((hg1) sVar).getName().k;
                str.getClass();
                return str;
            default:
                String strB = ((m83) sVar).getName().b();
                strB.getClass();
                return strB;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public gg1(hg1 hg1Var) {
        this.o = hg1Var;
        xf1 xf1Var = hg1Var.v;
        super(xf1Var.a.a);
        ci3 ci3Var = xf1Var.a.a;
        bg1 bg1Var = new bg1(hg1Var, (byte) 6);
        ci3Var.getClass();
        this.n = new ai3(ci3Var, bg1Var);
    }
}
