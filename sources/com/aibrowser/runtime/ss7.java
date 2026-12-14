package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ss7 {
    public static final gm2 a = new gm2(new xv0((byte) 28), new ov3((byte) 28));
    public static final gm2 b = new gm2(new xv0((byte) 29), new ov3((byte) 29));
    public static final gm2 c = new gm2(new tc5((byte) 0), new uc5((byte) 0));
    public static final gm2 d = new gm2(new tc5((byte) 1), new uc5((byte) 1));
    public static final gm2 e = new gm2(new tc5((byte) 2), new uc5((byte) 2));

    public static final Collection a(Collection collection, Collection collection2) {
        collection2.getClass();
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    public static final qu5 b(ArrayList arrayList) {
        qu5 qu5Var = new qu5();
        for (Object obj : arrayList) {
            um3 um3Var = (um3) obj;
            if (um3Var != null && um3Var != tm3.b) {
                qu5Var.add(obj);
            }
        }
        return qu5Var;
    }
}
