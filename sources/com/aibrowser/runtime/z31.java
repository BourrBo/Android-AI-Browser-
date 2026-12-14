package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class z31 implements k82 {
    public static final z31 l = new z31(0);
    public static final z31 m = new z31(1);
    public final /* synthetic */ byte k;

    public /* synthetic */ z31(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        switch (this.k) {
            case 0:
                float[] fArr = ((tl3) obj).a;
                return nm6.a;
            default:
                if (qp2.o(obj, Boolean.FALSE)) {
                    return new ps0(ps0.g);
                }
                obj.getClass();
                return new ps0(rl3.c(((Integer) obj).intValue()));
        }
    }
}
