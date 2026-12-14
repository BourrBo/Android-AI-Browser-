package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kx1 {
    public static final LinkedHashMap a;
    public static final Map b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = linkedHashMap;
        b(xx5.x, a("java.util.ArrayList", "java.util.LinkedList"));
        b(xx5.y, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b(xx5.z, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        c62 c62Var = new c62("java.util.function.Function");
        b(new aq0(c62Var.b(), c62Var.a.g()), a("java.util.function.UnaryOperator"));
        c62 c62Var2 = new c62("java.util.function.BiFunction");
        b(new aq0(c62Var2.b(), c62Var2.a.g()), a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new gh4(((aq0) entry.getKey()).a(), ((aq0) entry.getValue()).a()));
        }
        b = il3.X(arrayList);
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            c62 c62Var = new c62(str);
            arrayList.add(new aq0(c62Var.b(), c62Var.a.g()));
        }
        return arrayList;
    }

    public static void b(aq0 aq0Var, ArrayList arrayList) {
        for (Object obj : arrayList) {
            a.put(obj, aq0Var);
        }
    }
}
