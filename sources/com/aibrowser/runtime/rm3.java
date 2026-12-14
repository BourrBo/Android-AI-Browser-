package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rm3 extends sm3 {
    public static final rm3 d = new rm3("must be a member function", 0);
    public static final rm3 e = new rm3("must be a member or an extension function", 1);
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rm3(String str, byte b) {
        super(str, (byte) 0);
        this.c = b;
    }

    @Override // com.aibrowser.runtime.jo0
    public final boolean a(es2 es2Var) {
        switch (this.c) {
            case 0:
                return es2Var.t != null;
            default:
                return (es2Var.t == null && es2Var.s == null) ? false : true;
        }
    }
}
