package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y42 implements a01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y42(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // com.aibrowser.runtime.a01
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                z42 z42Var = (z42) obj;
                if (z42Var == null) {
                    z42Var = new z42(-3);
                }
                ((eh0) this.b).X(z42Var);
                return;
            default:
                z42 z42Var2 = (z42) obj;
                synchronized (a52.c) {
                    try {
                        tr5 tr5Var = a52.d;
                        ArrayList arrayList = (ArrayList) tr5Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        tr5Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((a01) arrayList.get(i)).accept(z42Var2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
