package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface am3 {
    default int a(jp2 jp2Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new pa1((vl3) list.get(i2), kp2.l, np2.k, b));
        }
        return i(new xp2(jp2Var, jp2Var.getLayoutDirection()), arrayList, uz0.b(0, 0, 0, i, 7)).b();
    }

    default int c(jp2 jp2Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new pa1((vl3) list.get(i2), kp2.k, np2.k, b));
        }
        return i(new xp2(jp2Var, jp2Var.getLayoutDirection()), arrayList, uz0.b(0, 0, 0, i, 7)).b();
    }

    default int d(jp2 jp2Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new pa1((vl3) list.get(i2), kp2.l, np2.l, b));
        }
        return i(new xp2(jp2Var, jp2Var.getLayoutDirection()), arrayList, uz0.b(0, i, 0, 0, 13)).a();
    }

    default int g(jp2 jp2Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new pa1((vl3) list.get(i2), kp2.k, np2.l, b));
        }
        return i(new xp2(jp2Var, jp2Var.getLayoutDirection()), arrayList, uz0.b(0, i, 0, 0, 13)).a();
    }

    bm3 i(cm3 cm3Var, List list, long j);
}
