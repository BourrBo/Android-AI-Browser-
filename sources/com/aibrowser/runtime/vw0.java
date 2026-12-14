package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vw0 implements l33 {
    public final ArrayList k;

    public vw0(byte b) {
        switch (b) {
            case 1:
                this.k = new ArrayList();
                break;
            default:
                this.k = new ArrayList();
                break;
        }
    }

    public void a(int i, ba2 ba2Var, Object obj) {
        this.k.add(new ww0(i, null, null));
    }

    @Override // com.aibrowser.runtime.l33
    public void b() {
        d((String[]) this.k.toArray(new String[0]));
    }

    public void c(int i, Object obj, ba2 ba2Var, Object obj2) {
        if (qp2.o(obj, dx0.a)) {
            a(i, ba2Var, null);
        }
    }

    public abstract void d(String[] strArr);

    @Override // com.aibrowser.runtime.l33
    public void e(Object obj) {
        if (obj instanceof String) {
            this.k.add((String) obj);
        }
    }

    @Override // com.aibrowser.runtime.l33
    public k33 i(aq0 aq0Var) {
        return null;
    }

    @Override // com.aibrowser.runtime.l33
    public void g(dq0 dq0Var) {
    }

    @Override // com.aibrowser.runtime.l33
    public void j(aq0 aq0Var, cv3 cv3Var) {
    }
}
