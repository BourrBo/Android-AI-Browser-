package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ng extends j92 implements k82 {
    public final /* synthetic */ lc3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng(lc3 lc3Var) {
        super(1, pp2.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.r = lc3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        float[] fArr = ((tl3) obj).a;
        o53 o53Var = (o53) this.r.B.getValue();
        if (o53Var != null) {
            if (!o53Var.s()) {
                o53Var = null;
            }
            if (o53Var != null) {
                o53Var.l(fArr);
            }
        }
        return nm6.a;
    }
}
