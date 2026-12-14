package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class il3 extends et2 {
    public static Object S(Object obj, Map map) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static int T(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map U(gh4... gh4VarArr) {
        if (gh4VarArr.length <= 0) {
            return mq1.k;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(T(gh4VarArr.length));
        W(linkedHashMap, gh4VarArr);
        return linkedHashMap;
    }

    public static LinkedHashMap V(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void W(HashMap map, gh4[] gh4VarArr) {
        for (gh4 gh4Var : gh4VarArr) {
            map.put(gh4Var.k, gh4Var.l);
        }
    }

    public static Map X(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return mq1.k;
        }
        if (size == 1) {
            gh4 gh4Var = (gh4) arrayList.get(0);
            gh4Var.getClass();
            Map mapSingletonMap = Collections.singletonMap(gh4Var.k, gh4Var.l);
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(T(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            gh4 gh4Var2 = (gh4) it.next();
            linkedHashMap.put(gh4Var2.k, gh4Var2.l);
        }
        return linkedHashMap;
    }

    public static Map Y(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return mq1.k;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }
}
