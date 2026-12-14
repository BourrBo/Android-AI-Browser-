package com.aibrowser.runtime;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oj6 {
    public static final oj6 a = new oj6();

    public static ArrayList a(AbstractCollection abstractCollection, o82 o82Var) {
        ArrayList<zr5> arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            zr5 zr5Var = (zr5) it.next();
            if (!arrayList.isEmpty()) {
                for (zr5 zr5Var2 : arrayList) {
                    if (zr5Var2 != zr5Var) {
                        zr5Var2.getClass();
                        zr5Var.getClass();
                        if (((Boolean) o82Var.invoke(zr5Var2, zr5Var)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.aibrowser.runtime.ui6] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.aibrowser.runtime.ui6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v17, types: [com.aibrowser.runtime.zr5] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.aibrowser.runtime.s43, com.aibrowser.runtime.zr5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.Set] */
    public final zr5 b(ArrayList arrayList) {
        zr5 zr5VarA;
        arrayList.size();
        ArrayList<zr5> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zr5 zr5Var = (zr5) it.next();
            if (zr5Var.o0() instanceof gp2) {
                Collection collectionD = zr5Var.o0().d();
                collectionD.getClass();
                Collection<s43> collection = collectionD;
                ArrayList arrayList3 = new ArrayList(js0.p0(collection, 10));
                for (s43 s43Var : collection) {
                    s43Var.getClass();
                    zr5 zr5VarB = dj8.b(s43Var);
                    if (zr5Var.p0()) {
                        zr5VarB = zr5VarB.s0(true);
                    }
                    arrayList3.add(zr5VarB);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(zr5Var);
            }
        }
        Iterator it2 = arrayList2.iterator();
        nj6 nj6VarA = nj6.k;
        while (it2.hasNext()) {
            nj6VarA = nj6VarA.a((pn6) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (zr5 zr5VarS0 : arrayList2) {
            if (nj6VarA == nj6.n) {
                if (zr5VarS0 instanceof vy3) {
                    vy3 vy3Var = (vy3) zr5VarS0;
                    zr5VarS0 = new vy3(vy3Var.l, vy3Var.m, vy3Var.n, vy3Var.o, vy3Var.p, true);
                }
                zr5VarS0.getClass();
                zr5 zr5VarI0 = pm8.I0(zr5VarS0, false);
                zr5VarS0 = (zr5VarI0 == null && (zr5VarI0 = kw7.c(zr5VarS0)) == null) ? zr5VarS0.s0(false) : zr5VarI0;
            }
            linkedHashSet.add(zr5VarS0);
        }
        ArrayList arrayList4 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((zr5) it3.next()).n0());
        }
        Iterator it4 = arrayList4.iterator();
        zr5 zr5Var2 = null;
        if (!it4.hasNext()) {
            lw.w("Empty collection can't be reduced.");
            return null;
        }
        ?? next = it4.next();
        while (it4.hasNext()) {
            ui6 ui6Var = (ui6) it4.next();
            next = (ui6) next;
            next.getClass();
            d14 d14Var = ui6.l;
            ui6Var.getClass();
            if (!next.isEmpty() || !ui6Var.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection collectionValues = ((ConcurrentHashMap) d14Var.l).values();
                collectionValues.getClass();
                Iterator it5 = collectionValues.iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    zn znVar = (zn) next.k.get(iIntValue);
                    zn znVar2 = (zn) ui6Var.k.get(iIntValue);
                    if (znVar != null) {
                        if (!qp2.o(znVar2, znVar)) {
                            znVar = null;
                        }
                        znVar2 = znVar;
                    } else if (znVar2 == null || !qp2.o(znVar, znVar2)) {
                        znVar2 = null;
                    }
                    if (znVar2 != null) {
                        arrayList5.add(znVar2);
                    }
                }
                next = d14.B0(arrayList5);
            }
        }
        ui6 ui6Var2 = (ui6) next;
        if (linkedHashSet.size() == 1) {
            zr5VarA = (zr5) is0.Y0(linkedHashSet);
        } else {
            ArrayList arrayListA = a(linkedHashSet, new uw1(2, this, oj6.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z", 0, (byte) 6));
            arrayListA.isEmpty();
            if (!arrayListA.isEmpty()) {
                Iterator it6 = arrayListA.iterator();
                if (!it6.hasNext()) {
                    lw.w("Empty collection can't be reduced.");
                    return null;
                }
                ?? next2 = it6.next();
                while (it6.hasNext()) {
                    zr5 zr5Var3 = (zr5) it6.next();
                    next2 = (zr5) next2;
                    if (next2 != 0 && zr5Var3 != null) {
                        zi6 zi6VarO0 = next2.o0();
                        zi6 zi6VarO1 = zr5Var3.o0();
                        boolean z = zi6VarO0 instanceof jo2;
                        if (z && (zi6VarO1 instanceof jo2)) {
                            Set set = ((jo2) zi6VarO0).k;
                            Set set2 = ((jo2) zi6VarO1).k;
                            set.getClass();
                            set2.getClass();
                            Set setM1 = is0.m1(set);
                            ns0.s0(setM1, set2);
                            jo2 jo2Var = new jo2(setM1);
                            ui6.l.getClass();
                            ui6 ui6Var3 = ui6.m;
                            ui6Var3.getClass();
                            next2 = yo8.d(xu1.a(su1.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), ui6Var3, jo2Var, lq1.k, false);
                        } else if (z) {
                            if (((jo2) zi6VarO0).k.contains(zr5Var3)) {
                                next2 = zr5Var3;
                            }
                        } else if (!(zi6VarO1 instanceof jo2) || !((jo2) zi6VarO1).k.contains(next2)) {
                        }
                    }
                    next2 = 0;
                }
                zr5Var2 = (zr5) next2;
            }
            if (zr5Var2 != null) {
                zr5VarA = zr5Var2;
            } else {
                az3.b.getClass();
                ArrayList arrayListA2 = a(arrayListA, new uw1(2, zy3.b, bz3.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z", 0, (byte) 7));
                arrayListA2.isEmpty();
                zr5VarA = arrayListA2.size() < 2 ? (zr5) is0.Y0(arrayListA2) : new gp2(linkedHashSet).a();
            }
        }
        return zr5VarA.u0(ui6Var2);
    }
}
