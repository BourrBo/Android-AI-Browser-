package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qa2 extends d1 implements Serializable {
    public static pa2 g(d1 d1Var, d1 d1Var2, int i, rx6 rx6Var, Class cls) {
        return new pa2(d1Var, Collections.EMPTY_LIST, d1Var2, new oa2(i, rx6Var, true), cls);
    }

    public static pa2 h(d1 d1Var, Object obj, d1 d1Var2, int i, rx6 rx6Var, Class cls) {
        return new pa2(d1Var, obj, d1Var2, new oa2(i, rx6Var, false), cls);
    }
}
