package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yp0 {
    public static final Set c;
    public final wf1 a;
    public final el1 b;

    static {
        c62 c62VarI = dy5.c.i();
        c = hw2.w(new aq0(c62VarI.b(), c62VarI.a.g()));
    }

    public yp0(wf1 wf1Var) {
        this.a = wf1Var;
        this.b = wf1Var.a.c(new m(this, (byte) 12));
    }

    public final uq3 a(aq0 aq0Var, rp0 rp0Var) {
        aq0Var.getClass();
        return (uq3) this.b.A(new xp0(aq0Var, rp0Var));
    }
}
