package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wm5 {
    public static final Comparator[] a;
    public static final tc5 b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (true) {
            byte b2 = 8;
            if (i >= 2) {
                a = comparatorArr;
                b = new tc5(b2);
                return;
            } else {
                comparatorArr[i] = new ix1(new ix1(i == 0 ? j31.f : j31.d, b2), (byte) 9);
                i++;
            }
        }
    }

    public static final void a(nm5 nm5Var, ArrayList arrayList, f0 f0Var, f0 f0Var2, et3 et3Var) {
        hm5 hm5Var = nm5Var.d;
        Object objG = hm5Var.k.g(rm5.n);
        if (objG == null) {
            objG = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        if ((zBooleanValue || ((Boolean) f0Var2.A(nm5Var)).booleanValue()) && ((Boolean) f0Var.A(nm5Var)).booleanValue()) {
            arrayList.add(nm5Var);
        }
        if (zBooleanValue) {
            et3Var.h(nm5Var.f, b(nm5Var, f0Var, f0Var2, nm5Var.i((4 & 1) != 0 ? !nm5Var.b : false, (4 & 2) == 0)));
            return;
        }
        List listI = nm5Var.i((4 & 1) != 0 ? !nm5Var.b : false, (4 & 2) == 0);
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            a((nm5) listI.get(i), arrayList, f0Var, f0Var2, et3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    public static final ArrayList b(nm5 nm5Var, f0 f0Var, f0 f0Var2, List list) {
        int i;
        et3 et3Var = un2.a;
        et3 et3Var2 = new et3();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a((nm5) list.get(i2), arrayList, f0Var, f0Var2, et3Var2);
        }
        int i3 = 1;
        char c = nm5Var.c.J == p53.l ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int size2 = arrayList.size() - 1;
        if (size2 >= 0) {
            int i4 = 0;
            while (true) {
                nm5 nm5Var2 = (nm5) arrayList.get(i4);
                if (i4 == 0) {
                    i = i3;
                    arrayList2.add(new gh4(nm5Var2.h(), qp2.Y(nm5Var2)));
                    break;
                }
                float f = nm5Var2.h().b;
                float f2 = nm5Var2.h().d;
                int i5 = f >= f2 ? i3 : 0;
                int size3 = arrayList2.size() - i3;
                if (size3 >= 0) {
                    int i6 = 0;
                    while (true) {
                        c15 c15Var = (c15) ((gh4) arrayList2.get(i6)).k;
                        float f3 = c15Var.b;
                        i = i3;
                        float f4 = c15Var.d;
                        int i7 = f3 >= f4 ? i : 0;
                        if (i5 == 0 && i7 == 0 && Math.max(f, f3) < Math.min(f2, f4)) {
                            arrayList2.set(i6, new gh4(new c15(Math.max(c15Var.a, 0.0f), Math.max(c15Var.b, f), Math.min(c15Var.c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((gh4) arrayList2.get(i6)).l));
                            ((List) ((gh4) arrayList2.get(i6)).l).add(nm5Var2);
                            break;
                        }
                        if (i6 != size3) {
                            i6++;
                            i3 = i;
                        }
                    }
                } else {
                    i = i3;
                }
                arrayList2.add(new gh4(nm5Var2.h(), qp2.Y(nm5Var2)));
                break;
                if (i4 == size2) {
                    break;
                }
                i4++;
                i3 = i;
            }
        }
        ms0.r0(arrayList2, j31.g);
        ArrayList arrayList3 = new ArrayList();
        Comparator comparator = a[c ^ 1];
        int size4 = arrayList2.size();
        for (int i8 = 0; i8 < size4; i8++) {
            gh4 gh4Var = (gh4) arrayList2.get(i8);
            ms0.r0((List) gh4Var.l, comparator);
            arrayList3.addAll((Collection) gh4Var.l);
        }
        ms0.r0(arrayList3, new vm5());
        int size5 = 0;
        while (size5 <= arrayList3.size() - 1) {
            List list2 = (List) et3Var2.b(((nm5) arrayList3.get(size5)).f);
            if (list2 != null) {
                if (((Boolean) f0Var2.A(arrayList3.get(size5))).booleanValue()) {
                    size5++;
                } else {
                    arrayList3.remove(size5);
                }
                arrayList3.addAll(size5, list2);
                size5 += list2.size();
            } else {
                size5++;
            }
        }
        return arrayList3;
    }
}
