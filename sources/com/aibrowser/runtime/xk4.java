package com.aibrowser.runtime;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aibrowser/runtime/xk4;", "Lcom/aibrowser/runtime/gs6;", "pdf"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class xk4 extends gs6 {
    public final yk4 b;

    public xk4(yk4 yk4Var) {
        yk4Var.getClass();
        this.b = yk4Var;
    }

    public final String e(x80 x80Var) {
        yk4 yk4Var = this.b;
        yk4Var.getClass();
        kl4 kl4Var = new kl4(x80Var);
        ConcurrentHashMap concurrentHashMap = yk4Var.a;
        if (concurrentHashMap.size() >= 8) {
            concurrentHashMap.clear();
        }
        String string = UUID.randomUUID().toString();
        concurrentHashMap.put(string, kl4Var);
        string.getClass();
        return string;
    }
}
