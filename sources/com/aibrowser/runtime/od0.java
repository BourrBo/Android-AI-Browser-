package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class od0 extends j92 implements p82 {
    public static final od0 r = new od0(3, rd0.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        rd0 rd0Var = (rd0) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = rd0.l;
        rd0Var.getClass();
        if (obj3 == td0.l) {
            obj3 = new pn0(rd0Var.q());
        }
        return new rn0(obj3);
    }
}
