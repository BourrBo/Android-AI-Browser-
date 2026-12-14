package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b10 implements dj1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b10(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.aibrowser.runtime.dj1
    public final void a() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                x00 x00Var = (x00) obj2;
                ew0 ew0Var = (ew0) obj;
                if (x00Var.a != null) {
                    ew0Var.b.e();
                } else if (x00Var.b == null) {
                    lw.r("Unreachable");
                } else {
                    ew0Var.a.e();
                }
                break;
            case 1:
                ((pv3) obj2).u.f((ih1) obj);
                break;
            case 2:
                Iterator it = ((List) ((uy5) obj2).getValue()).iterator();
                while (it.hasNext()) {
                    ((kw0) obj).b().c((pv3) it.next());
                }
                break;
            case 3:
                ((rd3) obj2).f((kc) obj);
                break;
            default:
                em5 em5Var = (em5) obj2;
                if (em5Var.b == ((rl5) obj)) {
                    em5Var.b = null;
                    em5Var.a.setValue(null);
                }
                break;
        }
    }
}
