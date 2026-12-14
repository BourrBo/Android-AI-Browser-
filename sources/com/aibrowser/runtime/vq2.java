package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class vq2 implements nr4 {
    public static final /* synthetic */ yz2[] e = {new xu4(vq2.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)};
    public final c62 a;
    public final qw5 b;
    public final ai3 c;
    public final r15 d;

    public vq2(o oVar, q15 q15Var, c62 c62Var) {
        oVar.getClass();
        is2 is2Var = (is2) oVar.l;
        c62Var.getClass();
        this.a = c62Var;
        this.b = q15Var != null ? qe0.v(q15Var) : qw5.h;
        this.c = new ai3(is2Var.a, new h2((byte) 12, oVar, this, false));
        this.d = q15Var != null ? (r15) is0.E0(q15Var.b()) : null;
    }

    @Override // com.aibrowser.runtime.jn
    public final qw5 d() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.jn
    public final c62 e() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.jn
    public Map f() {
        return mq1.k;
    }

    @Override // com.aibrowser.runtime.jn
    public final s43 getType() {
        Object objA = c48.a(this.c, e[0]);
        objA.getClass();
        return (zr5) objA;
    }
}
