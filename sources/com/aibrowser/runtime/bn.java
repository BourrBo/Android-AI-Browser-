package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bn {
    public static final an a = new an("");

    public static final List a(an anVar, int i, int i2, t4 t4Var) {
        List list;
        if (i == i2 || (list = anVar.k) == null) {
            return null;
        }
        int i3 = 0;
        if (i == 0 && i2 >= anVar.l.length()) {
            if (t4Var == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            while (i3 < size) {
                Object obj = list.get(i3);
                if (((Boolean) t4Var.A(((zm) obj).a)).booleanValue()) {
                    arrayList.add(obj);
                }
                i3++;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        while (i3 < size2) {
            zm zmVar = (zm) list.get(i3);
            if (t4Var != null ? ((Boolean) t4Var.A(zmVar.a)).booleanValue() : true) {
                int i4 = zmVar.b;
                int i5 = zmVar.c;
                if (b(i, i2, i4, i5)) {
                    arrayList2.add(new zm((wm) zmVar.a, et2.o(zmVar.b, i, i2) - i, et2.o(i5, i, i2) - i, zmVar.d));
                }
            }
            i3++;
        }
        return arrayList2;
    }

    public static final boolean b(int i, int i2, int i3, int i4) {
        return ((i < i4) & (i3 < i2)) | (((i == i2) | (i3 == i4)) & (i == i3));
    }
}
