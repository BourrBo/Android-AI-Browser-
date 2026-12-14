package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class r83 implements z72 {
    public final /* synthetic */ byte k;
    public final s83 l;

    public /* synthetic */ r83(s83 s83Var, byte b) {
        this.k = b;
        this.l = s83Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        s83 s83Var = this.l;
        switch (b) {
            case 0:
                Object obj = s83Var.r.l;
                s83Var.o.a.a.getClass();
                return il3.X(new ArrayList());
            case 1:
                s83Var.q.getClass();
                return new ArrayList(js0.p0(lq1.k, 10));
            default:
                HashMap map = new HashMap();
                for (Map.Entry entry : ((Map) c48.a(s83Var.s, s83.w[0])).entrySet()) {
                    String str = (String) entry.getKey();
                    x25 x25Var = (x25) entry.getValue();
                    iw2 iw2VarB = iw2.b(str);
                    a33 a33Var = x25Var.b;
                    z23 z23Var = a33Var.a;
                    int iOrdinal = z23Var.ordinal();
                    if (iOrdinal == 2) {
                        map.put(iw2VarB, iw2VarB);
                    } else if (iOrdinal == 5) {
                        String str2 = a33Var.f;
                        if (z23Var != z23.MULTIFILE_CLASS_PART) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            map.put(iw2VarB, iw2.b(str2));
                        }
                    }
                }
                return map;
        }
    }
}
