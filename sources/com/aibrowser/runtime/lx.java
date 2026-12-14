package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lx implements fn5 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ lx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // com.aibrowser.runtime.fn5
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new x0((Object[]) obj);
            case 1:
                return new se3(this);
            case 2:
                return vp2.p((o82) obj);
            case 3:
                return new jn5(obj, (byte) 0);
            default:
                return new re3((CharSequence) obj);
        }
    }
}
