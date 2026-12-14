package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w23 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ y23 l;

    public /* synthetic */ w23(y23 y23Var, byte b) {
        this.k = b;
        this.l = y23Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        y23 y23Var = this.l;
        switch (b) {
            case 0:
                return Arrays.asList(y23Var.l().N(ey5.k), y23Var.l().N(ey5.m), y23Var.l().N(ey5.n), y23Var.l().N(ey5.l));
            default:
                EnumMap enumMap = new EnumMap(mt4.class);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                for (mt4 mt4Var : mt4.values()) {
                    String strB = mt4Var.k.b();
                    if (strB == null) {
                        y23.a(47);
                        throw null;
                    }
                    zr5 zr5VarZ = y23Var.k(strB).Z();
                    if (zr5VarZ == null) {
                        y23.a(48);
                        throw null;
                    }
                    String strB2 = mt4Var.l.b();
                    if (strB2 == null) {
                        y23.a(47);
                        throw null;
                    }
                    zr5 zr5VarZ2 = y23Var.k(strB2).Z();
                    if (zr5VarZ2 == null) {
                        y23.a(48);
                        throw null;
                    }
                    enumMap.put(mt4Var, zr5VarZ2);
                    map.put(zr5VarZ, zr5VarZ2);
                    map2.put(zr5VarZ2, zr5VarZ);
                }
                return new x23(enumMap, map, map2);
        }
    }
}
