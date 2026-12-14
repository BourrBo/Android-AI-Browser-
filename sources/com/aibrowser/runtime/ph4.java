package com.aibrowser.runtime;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ph4 extends uk7 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ uk7 f;

    public /* synthetic */ ph4(uk7 uk7Var, byte b) {
        this.e = b;
        this.f = uk7Var;
    }

    @Override // com.aibrowser.runtime.uk7
    public final void a(y45 y45Var, Object obj) {
        byte b = this.e;
        uk7 uk7Var = this.f;
        switch (b) {
            case 0:
                Iterable iterable = (Iterable) obj;
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        uk7Var.a(y45Var, it.next());
                    }
                    break;
                }
                break;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i = 0; i < length; i++) {
                        uk7Var.a(y45Var, Array.get(obj, i));
                    }
                    break;
                }
                break;
        }
    }
}
