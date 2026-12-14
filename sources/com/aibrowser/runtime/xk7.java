package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xk7 {
    public static final mv0 a = new mv0(1156528278, false, new gk((byte) 10));
    public static final mv0 b = new mv0(-2138334785, false, new gk((byte) 11));
    public static final mv0 c = new mv0(29410647, false, new qv0(4));
    public static final mv0 d = new mv0(-1243635532, false, new gk((byte) 12));
    public static final mv0 e = new mv0(453744627, false, new gk((byte) 13));

    public static final qi4 a(List list) {
        lq1 lq1Var = lq1.k;
        qi4 qi4Var = new qi4(lq1Var, lq1Var);
        if (!list.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                qi4Var = b((qi4) listIterator.previous(), qi4Var);
            }
        }
        return c(qi4Var, lq1Var);
    }

    public static final qi4 b(qi4 qi4Var, qi4 qi4Var2) {
        boolean zIsEmpty = qi4Var.b.isEmpty();
        List list = qi4Var.a;
        if (zIsEmpty) {
            return new qi4(is0.T0(list, qi4Var2.a), qi4Var2.b);
        }
        List list2 = qi4Var.b;
        ArrayList arrayList = new ArrayList(js0.p0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((qi4) it.next(), qi4Var2));
        }
        return new qi4(list, arrayList);
    }

    public static final qi4 c(qi4 qi4Var, List list) {
        List listV;
        List listV2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list);
        ArrayList arrayList3 = null;
        for (pi4 pi4Var : qi4Var.a) {
            if (pi4Var instanceof n14) {
                if (arrayList3 != null) {
                    arrayList3.addAll(((n14) pi4Var).a);
                } else {
                    arrayList3 = new ArrayList(((n14) pi4Var).a);
                }
            } else if (pi4Var instanceof em6) {
                arrayList2.add(pi4Var);
            } else {
                if (arrayList3 != null) {
                    arrayList.add(new n14(arrayList3));
                    arrayList3 = null;
                }
                arrayList.add(pi4Var);
            }
        }
        List list2 = qi4Var.b;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            qi4 qi4VarC = c((qi4) it.next(), arrayList2);
            if (qi4VarC.a.isEmpty()) {
                listV2 = qi4VarC.b;
                if (listV2.isEmpty()) {
                    listV2 = qp2.V(qi4VarC);
                }
            } else {
                listV2 = qp2.V(qi4VarC);
            }
            ns0.s0(arrayList4, listV2);
        }
        boolean zIsEmpty = arrayList4.isEmpty();
        List<qi4> list3 = arrayList4;
        if (zIsEmpty) {
            listV = qp2.V(new qi4(arrayList2, lq1.k));
        }
        if (arrayList3 == null) {
            list3 = listV;
            return new qi4(arrayList, list3);
        }
        if (!list3.isEmpty()) {
            list3 = listV;
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                pi4 pi4Var2 = (pi4) is0.F0(((qi4) it2.next()).a);
                if (pi4Var2 != null && (pi4Var2 instanceof n14)) {
                    ArrayList arrayList5 = new ArrayList(js0.p0(list3, 10));
                    for (qi4 qi4Var2 : list3) {
                        List list4 = qi4Var2.a;
                        List list5 = qi4Var2.b;
                        pi4 pi4Var3 = (pi4) is0.F0(list4);
                        arrayList5.add(pi4Var3 instanceof n14 ? new qi4(is0.T0(qp2.V(new n14(is0.T0(arrayList3, ((n14) pi4Var3).a))), is0.A0(1, list4)), list5) : pi4Var3 == null ? new qi4(qp2.V(new n14(arrayList3)), list5) : new qi4(is0.T0(qp2.V(new n14(arrayList3)), list4), list5));
                    }
                    return new qi4(arrayList, arrayList5);
                }
            }
        }
        list3 = listV;
        arrayList.add(new n14(arrayList3));
        return new qi4(arrayList, list3);
    }
}
