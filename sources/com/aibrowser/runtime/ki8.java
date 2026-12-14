package com.aibrowser.runtime;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ki8 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ki8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return yc3.c.a(((si8) obj).g);
            case 1:
                return yc3.c.a(((yl8) obj).g);
            case 2:
                return yc3.c.a(((er8) obj).a);
            default:
                return yc3.c.a(((ws8) obj).g);
        }
    }
}
