package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kx implements Iterable, az2 {
    public final /* synthetic */ byte k;
    public final Object l;

    public kx() {
        this.k = (byte) 1;
        this.l = new CopyOnWriteArrayList();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return new x0(objArr);
            case 1:
                Iterator it = ((CopyOnWriteArrayList) obj).iterator();
                it.getClass();
                return it;
            case 2:
                return ((fn5) obj).iterator();
            default:
                return new qn5((tt1) obj);
        }
    }

    public /* synthetic */ kx(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }
}
