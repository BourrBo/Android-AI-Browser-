package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ac5 {
    public final LinkedHashMap a;
    public final s00 b;

    public ac5() {
        this.a = new LinkedHashMap();
        this.b = new s00(mq1.k);
    }

    public final Object a(String str) {
        Object value;
        s00 s00Var = this.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) s00Var.a;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) s00Var.d;
        try {
            xy5 xy5Var = (xy5) linkedHashMap2.get(str);
            if (xy5Var != null && (value = xy5Var.getValue()) != null) {
                return value;
            }
            return linkedHashMap.get(str);
        } catch (ClassCastException unused) {
            linkedHashMap.remove(str);
            ((LinkedHashMap) s00Var.c).remove(str);
            linkedHashMap2.remove(str);
            return null;
        }
    }

    public final mz4 b(String str, Object obj) {
        s00 s00Var = this.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) s00Var.d;
        boolean zContainsKey = linkedHashMap.containsKey(str);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) s00Var.a;
        if (zContainsKey) {
            Object objM = linkedHashMap.get(str);
            if (objM == null) {
                if (!linkedHashMap2.containsKey(str)) {
                    linkedHashMap2.put(str, obj);
                }
                objM = rl3.m(linkedHashMap2.get(str));
                linkedHashMap.put(str, objM);
            }
            return qp2.q((xy5) objM);
        }
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) s00Var.c;
        Object objM2 = linkedHashMap3.get(str);
        if (objM2 == null) {
            if (!linkedHashMap2.containsKey(str)) {
                linkedHashMap2.put(str, obj);
            }
            objM2 = rl3.m(linkedHashMap2.get(str));
            linkedHashMap3.put(str, objM2);
        }
        return qp2.q((xy5) objM2);
    }

    public final void c(String str, Object obj) {
        if (obj != null) {
            ArrayList arrayList = cc5.a;
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!((Class) it.next()).isInstance(obj));
            }
            zu3.h("Can't put value with type ", obj.getClass(), " into saved state");
            return;
        }
        ArrayList arrayList2 = cc5.a;
        Object obj2 = this.a.get(str);
        it3 it3Var = obj2 instanceof it3 ? (it3) obj2 : null;
        if (it3Var != null) {
            it3Var.e(obj);
        }
        this.b.l(str, obj);
    }

    public ac5(vk3 vk3Var) {
        this.a = new LinkedHashMap();
        this.b = new s00(vk3Var);
    }
}
