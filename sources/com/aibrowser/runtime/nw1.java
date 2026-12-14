package com.aibrowser.runtime;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nw1 {
    public static final nw1 b = new nw1(0);
    public final Map a;

    public nw1(nw1 nw1Var) {
        if (nw1Var == b) {
            this.a = Collections.EMPTY_MAP;
        } else {
            this.a = Collections.unmodifiableMap(nw1Var.a);
        }
    }

    public final void a(pa2 pa2Var) {
        this.a.put(new mw1(pa2Var.d.k, pa2Var.a), pa2Var);
    }

    public nw1() {
        this.a = new HashMap();
    }

    public nw1(int i) {
        this.a = Collections.EMPTY_MAP;
    }
}
