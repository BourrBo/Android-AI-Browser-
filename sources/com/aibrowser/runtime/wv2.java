package com.aibrowser.runtime;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wv2 implements vp0 {
    public static final cv3 g;
    public static final aq0 h;
    public final yq3 a;
    public final k82 b;
    public final ai3 c;
    public static final /* synthetic */ yz2[] e = {new xu4(wv2.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0)};
    public static final qe0 d = new qe0((byte) 25);
    public static final c62 f = ey5.k;

    static {
        d62 d62Var = dy5.c;
        g = d62Var.g();
        c62 c62VarI = d62Var.i();
        h = new aq0(c62VarI.b(), c62VarI.a.g());
    }

    public wv2(ci3 ci3Var, yq3 yq3Var) {
        lf1 lf1Var = lf1.y;
        this.a = yq3Var;
        this.b = lf1Var;
        this.c = new ai3(ci3Var, new h2(this, ci3Var, (byte) 13));
    }

    @Override // com.aibrowser.runtime.vp0
    public final boolean a(c62 c62Var, cv3 cv3Var) {
        c62Var.getClass();
        cv3Var.getClass();
        return cv3Var.equals(g) && c62Var.equals(f);
    }

    @Override // com.aibrowser.runtime.vp0
    public final Collection b(c62 c62Var) {
        c62Var.getClass();
        if (!c62Var.equals(f)) {
            return sq1.k;
        }
        return hw2.w((wp0) c48.a(this.c, e[0]));
    }

    @Override // com.aibrowser.runtime.vp0
    public final uq3 c(aq0 aq0Var) {
        aq0Var.getClass();
        if (!aq0Var.equals(h)) {
            return null;
        }
        return (wp0) c48.a(this.c, e[0]);
    }
}
