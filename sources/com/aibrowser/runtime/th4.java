package com.aibrowser.runtime;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class th4 extends uk7 {
    public final /* synthetic */ byte e;
    public final Method f;
    public final int g;

    public /* synthetic */ th4(Method method, int i, byte b) {
        this.e = b;
        this.f = method;
        this.g = i;
    }

    @Override // com.aibrowser.runtime.uk7
    public final void a(y45 y45Var, Object obj) {
        byte b = this.e;
        int i = this.g;
        Method method = this.f;
        switch (b) {
            case 0:
                he2 he2Var = (he2) obj;
                if (he2Var == null) {
                    throw mu7.k(method, i, "Headers parameter must not be null.", new Object[0]);
                }
                fe2 fe2Var = y45Var.f;
                fe2Var.getClass();
                int size = he2Var.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ki6.a(fe2Var, ki6.c(he2Var, i2), ki6.e(he2Var, i2));
                }
                return;
            default:
                if (obj == null) {
                    throw mu7.k(method, i, "@Url parameter is null.", new Object[0]);
                }
                y45Var.c = obj.toString();
                return;
        }
    }
}
