package com.aibrowser.runtime;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kv3 extends b46 {
    public ArrayList f;
    public HashMap g;
    public String h;

    @Override // com.aibrowser.runtime.b46
    public final void a(ci6 ci6Var, y36 y36Var) {
        y36Var.J();
        int iJ = y36Var.J();
        y36Var.J();
        this.f = new ArrayList(iJ);
        for (int i = 0; i < iJ; i++) {
            dv3 dv3Var = new dv3();
            dv3Var.a = y36Var.J();
            dv3Var.b = y36Var.J();
            dv3Var.c = y36Var.J();
            dv3Var.d = y36Var.J();
            dv3Var.e = y36Var.J();
            dv3Var.f = y36Var.J();
            this.f.add(dv3Var);
        }
        for (dv3 dv3Var2 : this.f) {
            long j = dv3Var2.f;
            if (j > this.c) {
                dv3Var2.g = null;
            } else {
                y36Var.seek(this.b + 6 + ((long) (iJ * 12)) + j);
                int i2 = dv3Var2.a;
                int i3 = dv3Var2.b;
                Charset charset = io0.a;
                if ((i2 == 3 && (i3 == 0 || i3 == 1)) || i2 == 0) {
                    charset = io0.b;
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        charset = io0.d;
                    } else if (i3 == 1) {
                        charset = io0.e;
                    }
                }
                dv3Var2.g = y36Var.D(dv3Var2.e, charset);
            }
        }
        this.g = new HashMap(this.f.size());
        for (dv3 dv3Var3 : this.f) {
            Map map = (Map) this.g.get(Integer.valueOf(dv3Var3.d));
            if (map == null) {
                map = new HashMap();
                this.g.put(Integer.valueOf(dv3Var3.d), map);
            }
            Map map2 = (Map) map.get(Integer.valueOf(dv3Var3.a));
            if (map2 == null) {
                map2 = new HashMap();
                map.put(Integer.valueOf(dv3Var3.a), map2);
            }
            Map map3 = (Map) map2.get(Integer.valueOf(dv3Var3.b));
            if (map3 == null) {
                map3 = new HashMap();
                map2.put(Integer.valueOf(dv3Var3.b), map3);
            }
            map3.put(Integer.valueOf(dv3Var3.c), dv3Var3.g);
        }
        int i4 = 4;
        int i5 = 4;
        while (true) {
            if (i5 < 0) {
                if (b(1, 3, 1, 1033) != null) {
                    break;
                }
                b(1, 1, 0, 0);
                break;
            } else if (b(1, 0, i5, 0) != null) {
                break;
            } else {
                i5--;
            }
        }
        while (true) {
            if (i4 < 0) {
                if (b(2, 3, 1, 1033) != null) {
                    break;
                }
                b(2, 1, 0, 0);
                break;
            } else if (b(2, 0, i4, 0) != null) {
                break;
            } else {
                i4--;
            }
        }
        String strB = b(6, 1, 0, 0);
        this.h = strB;
        if (strB == null) {
            strB = b(6, 3, 1, 1033);
            this.h = strB;
        }
        if (strB != null) {
            this.h = strB.trim();
        }
        this.d = true;
    }

    public final String b(int i, int i2, int i3, int i4) {
        Map map;
        Map map2;
        Map map3 = (Map) this.g.get(Integer.valueOf(i));
        if (map3 == null || (map = (Map) map3.get(Integer.valueOf(i2))) == null || (map2 = (Map) map.get(Integer.valueOf(i3))) == null) {
            return null;
        }
        return (String) map2.get(Integer.valueOf(i4));
    }
}
