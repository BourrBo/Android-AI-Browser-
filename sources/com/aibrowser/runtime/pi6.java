package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class pi6 extends li6 {
    public final float l;
    public final float m;
    public int n;
    public final int o;

    public pi6(mi6 mi6Var, String str, String str2, int i, List list, int i2, int i3) {
        super(mi6Var, str, str2);
        this.n = 0;
        this.o = i;
        this.l = i2;
        this.m = i3;
        this.j = new ArrayList();
        this.n = 0;
        new ki6(this, (byte) 1).f(list);
    }

    public static ArrayList n(int i, List list) {
        int size = list.size() / i;
        ArrayList arrayList = new ArrayList(size);
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 * i;
            i2++;
            arrayList.add(list.subList(i3, i2 * i));
        }
        return arrayList;
    }

    public final void g(List list, do0 do0Var) {
        this.j.addAll(list);
        this.j.add(do0Var);
    }

    public final void h(List list, do0 do0Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g((List) it.next(), do0Var);
        }
    }

    public final List i(ArrayList arrayList, boolean z) {
        Float fValueOf = Float.valueOf(0.0f);
        if (this.j.isEmpty()) {
            if (z) {
                g(Arrays.asList(fValueOf, Float.valueOf(((Number) arrayList.get(0)).floatValue() + this.m)), new do0(13));
                return arrayList.subList(1, arrayList.size());
            }
            g(Arrays.asList(fValueOf, Float.valueOf(this.l)), new do0(13));
        }
        return arrayList;
    }

    public final void j() {
        do0 do0Var = this.n > 0 ? (do0) ps4.e(1, this.j) : null;
        do0 do0Var2 = new do0(9);
        if (do0Var == null || do0Var2.equals(do0Var)) {
            return;
        }
        g(Collections.EMPTY_LIST, do0Var2);
    }

    public final void k(ArrayList arrayList, boolean z) {
        List listSubList = arrayList;
        boolean z2 = z;
        while (true) {
            int i = 4;
            if (listSubList.size() < 4) {
                return;
            }
            boolean z3 = listSubList.size() == 5;
            if (z2) {
                g(Arrays.asList((Number) listSubList.get(0), 0, (Number) listSubList.get(1), (Number) listSubList.get(2), z3 ? (Number) listSubList.get(4) : 0, (Number) listSubList.get(3)), new do0(8));
            } else {
                g(Arrays.asList(0, (Number) listSubList.get(0), (Number) listSubList.get(1), (Number) listSubList.get(2), (Number) listSubList.get(3), z3 ? (Number) listSubList.get(4) : 0), new do0(8));
            }
            if (z3) {
                i = 5;
            }
            listSubList = listSubList.subList(i, listSubList.size());
            z2 = !z2;
        }
    }

    public final void l(ArrayList arrayList, boolean z) {
        for (List listSubList = arrayList; !listSubList.isEmpty(); listSubList = listSubList.subList(1, listSubList.size())) {
            g(listSubList.subList(0, 1), new do0(z ? 6 : 7));
            z = !z;
        }
    }

    public final void m(ArrayList arrayList, boolean z) {
        int i;
        List listSubList = arrayList;
        while (true) {
            if (listSubList.size() < 4) {
                return;
            }
            int i2 = listSubList.size() % 4 == 1 ? 1 : 0;
            if (z) {
                i = 4;
                g(Arrays.asList((Number) listSubList.get(i2), i2 != 0 ? (Number) listSubList.get(0) : 0, (Number) listSubList.get(i2 != 0 ? 2 : 1), (Number) listSubList.get(i2 != 0 ? 3 : 2), (Number) listSubList.get(i2 == 0 ? 3 : 4), 0), new do0(8));
            } else {
                i = 4;
                g(Arrays.asList(i2 != 0 ? (Number) listSubList.get(0) : 0, (Number) listSubList.get(i2), (Number) listSubList.get(i2 != 0 ? 2 : 1), (Number) listSubList.get(i2 != 0 ? 3 : 2), 0, (Number) listSubList.get(i2 != 0 ? 4 : 3)), new do0(8));
            }
            listSubList = listSubList.subList(i2 != 0 ? 5 : i, listSubList.size());
        }
    }
}
