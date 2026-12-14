package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class js2 extends vq2 {
    public static final /* synthetic */ yz2[] g = {new xu4(js2.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0)};
    public final ai3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js2(q15 q15Var, o oVar) {
        super(oVar, q15Var, dy5.w);
        oVar.getClass();
        this.f = new ai3(((is2) oVar.l).a, new d2(this, (byte) 25));
    }

    @Override // com.aibrowser.runtime.vq2, com.aibrowser.runtime.jn
    public final Map f() {
        return (Map) c48.a(this.f, g[0]);
    }
}
