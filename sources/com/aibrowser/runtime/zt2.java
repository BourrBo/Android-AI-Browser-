package com.aibrowser.runtime;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zt2 implements br1 {
    public static final yt2 e = new yt2();
    public final HashMap a;
    public final HashMap b;
    public final wt2 c;
    public boolean d;

    public zt2() {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        this.b = map2;
        this.c = wt2.b;
        this.d = false;
        map2.put(String.class, xt2.b);
        map.remove(String.class);
        map2.put(Boolean.class, xt2.c);
        map.remove(Boolean.class);
        map2.put(Date.class, e);
        map.remove(Date.class);
    }

    @Override // com.aibrowser.runtime.br1
    public final br1 a(Class cls, r14 r14Var) {
        this.a.put(cls, r14Var);
        this.b.remove(cls);
        return this;
    }
}
