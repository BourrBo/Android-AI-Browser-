package com.aibrowser.runtime;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class de0 extends dr1 {
    public final /* synthetic */ byte m;

    public de0(r42 r42Var) {
        this.m = (byte) 1;
        for (zn0 zn0Var : Collections.unmodifiableList(r42Var.l)) {
            c(zn0Var.a, zn0Var.c);
        }
    }

    public static de0 g(v2 v2Var) {
        Map mapUnmodifiableMap = Collections.unmodifiableMap((HashMap) v2Var.a);
        de0 de0Var = new de0((byte) 1);
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            de0Var.c(((Integer) entry.getKey()).intValue(), (String) entry.getValue());
        }
        return de0Var;
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        switch (this.m) {
            case 0:
                throw new UnsupportedOperationException("Built-in encodings cannot be serialized");
            default:
                return null;
        }
    }

    @Override // com.aibrowser.runtime.dr1
    public final String d() {
        switch (this.m) {
            case 0:
                return "built-in (TTF)";
            default:
                return "built-in (Type 1)";
        }
    }

    public /* synthetic */ de0(byte b) {
        this.m = b;
    }
}
