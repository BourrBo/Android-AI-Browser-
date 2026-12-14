package com.aibrowser.runtime;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sc3 implements ld3 {
    public final /* synthetic */ byte k = 0;
    public final Object l;
    public final Object m;

    public sc3(nd3 nd3Var) {
        this.l = nd3Var;
        mq0 mq0Var = mq0.c;
        Class<?> cls = nd3Var.getClass();
        kq0 kq0Var = (kq0) mq0Var.a.get(cls);
        this.m = kq0Var == null ? mq0Var.a(cls, null) : kq0Var;
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) {
        byte b = this.k;
        Object obj = this.l;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                if (bd3Var == bd3.ON_START) {
                    ((rd3) obj).f(this);
                    ((gm2) obj2).L();
                }
                break;
            default:
                nd3 nd3Var = (nd3) obj;
                HashMap map = ((kq0) obj2).a;
                kq0.a((List) map.get(bd3Var), od3Var, bd3Var, nd3Var);
                kq0.a((List) map.get(bd3.ON_ANY), od3Var, bd3Var, nd3Var);
                break;
        }
    }

    public sc3(gm2 gm2Var, rd3 rd3Var) {
        this.l = rd3Var;
        this.m = gm2Var;
    }
}
