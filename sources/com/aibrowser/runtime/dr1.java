package com.aibrowser.runtime;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dr1 implements hi0 {
    public final HashMap k = new HashMap(250);
    public final HashMap l = new HashMap(250);

    public static dr1 e(ci0 ci0Var) {
        if (ci0.F4.equals(ci0Var)) {
            return zx5.n;
        }
        if (ci0.o5.equals(ci0Var)) {
            return zu6.n;
        }
        if (ci0.Z2.equals(ci0Var)) {
            return vj3.n;
        }
        if (ci0.Y2.equals(ci0Var)) {
            return tj3.n;
        }
        return null;
    }

    public final void c(int i, String str) {
        this.k.put(Integer.valueOf(i), str);
        HashMap map = this.l;
        if (map.containsKey(str)) {
            return;
        }
        map.put(str, Integer.valueOf(i));
    }

    public String d() {
        return "MacExpertEncoding";
    }

    public final String f(int i) {
        String str = (String) this.k.get(Integer.valueOf(i));
        return str != null ? str : ".notdef";
    }
}
