package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ky5 extends bj6 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ky5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // com.aibrowser.runtime.ek6
    public boolean a() {
        switch (this.c) {
            case 1:
                return false;
            default:
                return super.a();
        }
    }

    @Override // com.aibrowser.runtime.ek6
    public boolean e() {
        switch (this.c) {
            case 1:
                return ((Map) this.d).isEmpty();
            default:
                return super.e();
        }
    }

    @Override // com.aibrowser.runtime.bj6
    public final zj6 g(zi6 zi6Var) {
        byte b = this.c;
        Object obj = this.d;
        zi6Var.getClass();
        switch (b) {
            case 0:
                if (!((ArrayList) obj).contains(zi6Var)) {
                    return null;
                }
                pq0 pq0VarA = zi6Var.A();
                pq0VarA.getClass();
                return lk6.j((tj6) pq0VarA);
            default:
                return (zj6) ((Map) obj).get(zi6Var);
        }
    }
}
