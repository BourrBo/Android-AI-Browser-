package com.aibrowser.runtime;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class ak7 {
    public static final void a(int i, Runnable runnable) {
        ((z07) sj3.s().l).post(runnable);
    }

    public static ay1 b(int i, ba1 ba1Var) {
        yp7 yp7Var = new yp7(i);
        HashMap map = (HashMap) ba1Var.m;
        if (map == null) {
            map = new HashMap();
            ba1Var.m = map;
        }
        map.put(lq7.class, yp7Var);
        return new ay1((String) ba1Var.l, ((HashMap) ba1Var.m) == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap((HashMap) ba1Var.m)));
    }

    public static kj7 c(HashMap map, int i) {
        Collections.unmodifiableMap(new HashMap(map));
        return new kj7(i);
    }

    public static mj7 d(HashMap map, int i) {
        Collections.unmodifiableMap(new HashMap(map));
        return new mj7(i);
    }

    public static yp7 e(HashMap map, int i) {
        Collections.unmodifiableMap(new HashMap(map));
        return new yp7(i);
    }

    public static HashMap f(Class cls, kj7 kj7Var) {
        HashMap map = new HashMap();
        map.put(cls, kj7Var);
        return map;
    }

    public static HashMap g(Class cls, mj7 mj7Var) {
        HashMap map = new HashMap();
        map.put(cls, mj7Var);
        return map;
    }

    public static HashMap h(Class cls, yp7 yp7Var) {
        HashMap map = new HashMap();
        map.put(cls, yp7Var);
        return map;
    }

    public static Map i(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static void j(HashMap map) {
        Collections.unmodifiableMap(new HashMap(map));
    }
}
