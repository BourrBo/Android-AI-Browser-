package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sm3 implements jo0 {
    public final /* synthetic */ byte a;
    public final String b;

    public /* synthetic */ sm3(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // com.aibrowser.runtime.jo0
    public final /* bridge */ String b(es2 es2Var) {
        switch (this.a) {
            case 0:
                break;
        }
        return oc8.a(this, es2Var);
    }

    @Override // com.aibrowser.runtime.jo0
    public final String getDescription() {
        byte b = this.a;
        return this.b;
    }
}
