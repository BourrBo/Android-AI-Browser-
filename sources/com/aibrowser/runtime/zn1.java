package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zn1 extends ox4 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zn1(z72 z72Var, byte b) {
        super(z72Var);
        this.b = b;
    }

    @Override // com.aibrowser.runtime.ox4
    public final rx4 a(Object obj) {
        switch (this.b) {
            case 0:
                return new rx4(this, obj, obj == null, hq3.q, null, true);
            default:
                return new rx4(this, obj, obj == null, null, null, false);
        }
    }
}
