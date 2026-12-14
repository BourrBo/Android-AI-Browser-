package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fu2 {
    public final zu2 a() {
        if (this instanceof zu2) {
            return (zu2) this;
        }
        lw.o("Not a JSON Object: ", this);
        return null;
    }

    public String b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            pv2 pv2Var = new pv2(new zz5(sb));
            pv2Var.r = 1;
            ku2.a.getClass();
            ku2.d(pv2Var, this);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
