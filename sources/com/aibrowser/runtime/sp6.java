package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sp6 extends sm3 {
    public static final sp6 d = new sp6("must have no value parameters", 0);
    public static final sp6 e = new sp6("must have a single value parameter", 1);
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sp6(String str, byte b) {
        super(str, (byte) 1);
        this.c = b;
    }

    @Override // com.aibrowser.runtime.jo0
    public final boolean a(es2 es2Var) {
        switch (this.c) {
            case 0:
                return es2Var.K().isEmpty();
            case 1:
                return es2Var.K().size() == 1;
            default:
                return es2Var.K().size() == 2;
        }
    }
}
