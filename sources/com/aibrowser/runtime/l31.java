package com.aibrowser.runtime;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l31 implements tx4 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ l31(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // com.aibrowser.runtime.tx4
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new oz5(((l31) obj).b, (Object) new nr5(), (Object) new qd5((byte) 3), (byte) 11);
            case 1:
                return obj;
            case 2:
                return new za5(new nr5(), new qd5((byte) 3), yz.f, (nd5) ((l31) obj).get());
            default:
                Context context = (Context) ((tx4) obj).get();
                List list = nd5.m;
                return new nd5(4, context, "com.google.android.datatransport.events");
        }
    }
}
