package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uh4 extends uk7 {
    public final /* synthetic */ byte e = 0;
    public final Method f;
    public final int g;
    public final m11 h;
    public final Object i;

    public uh4(Method method, int i, m11 m11Var, String str) {
        this.f = method;
        this.g = i;
        this.h = m11Var;
        this.i = str;
    }

    @Override // com.aibrowser.runtime.uk7
    public final void a(y45 y45Var, Object obj) {
        byte b = this.e;
        m11 m11Var = this.h;
        Object obj2 = this.i;
        Method method = this.f;
        int i = this.g;
        switch (b) {
            case 0:
                if (obj == null) {
                    return;
                }
                try {
                    y45Var.c((he2) obj2, (w45) m11Var.e(obj));
                    return;
                } catch (IOException e) {
                    throw mu7.k(method, i, "Unable to convert " + obj + " to RequestBody", e);
                }
            default:
                Map map = (Map) obj;
                if (map == null) {
                    throw mu7.k(method, i, "Part map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw mu7.k(method, i, "Part map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw mu7.k(method, i, ps4.l("Part map contained null value for key '", str, "'."), new Object[0]);
                    }
                    String[] strArr = {"Content-Disposition", ps4.l("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", (String) obj2};
                    he2 he2Var = he2.l;
                    y45Var.c(pk8.a(strArr), (w45) m11Var.e(value));
                }
                return;
        }
    }

    public uh4(Method method, int i, he2 he2Var, m11 m11Var) {
        this.f = method;
        this.g = i;
        this.i = he2Var;
        this.h = m11Var;
    }
}
