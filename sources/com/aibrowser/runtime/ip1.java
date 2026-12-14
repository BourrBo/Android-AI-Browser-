package com.aibrowser.runtime;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ip1 extends qp2 {
    public final /* synthetic */ qp2 i;
    public final /* synthetic */ ThreadPoolExecutor j;

    public ip1(qp2 qp2Var, ThreadPoolExecutor threadPoolExecutor) {
        this.i = qp2Var;
        this.j = threadPoolExecutor;
    }

    @Override // com.aibrowser.runtime.qp2
    public final void Z(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.j;
        try {
            this.i.Z(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // com.aibrowser.runtime.qp2
    public final void c0(u51 u51Var) {
        ThreadPoolExecutor threadPoolExecutor = this.j;
        try {
            this.i.c0(u51Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
