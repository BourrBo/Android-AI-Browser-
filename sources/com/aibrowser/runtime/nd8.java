package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nd8 {
    public static final float a(long j, long j2) {
        return Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public static boolean b(ij7 ij7Var, Collection collection) {
        collection.getClass();
        if (collection instanceof no7) {
            collection = ((no7) collection).zza();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= ij7Var.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= ij7Var.remove(it.next());
            }
            return zRemove;
        }
        Iterator<E> it2 = ij7Var.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                zRemove = true;
            }
        }
        return zRemove;
    }
}
