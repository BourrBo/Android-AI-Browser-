package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jd3 implements dj1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jd3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // com.aibrowser.runtime.dj1
    public final void a() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((od3) obj3).m().f((id3) obj2);
                xd3 xd3Var = (xd3) ((m15) obj).k;
                if (xd3Var != null) {
                    xd3Var.a();
                }
                break;
            default:
                sb5 sb5Var = (sb5) obj3;
                xb5 xb5Var = (xb5) obj;
                if (sb5Var.l.l(obj2) == xb5Var) {
                    Map map = sb5Var.k;
                    Map mapD = xb5Var.d();
                    if (!mapD.isEmpty()) {
                        map.put(obj2, mapD);
                    } else {
                        map.remove(obj2);
                    }
                }
                break;
        }
    }
}
