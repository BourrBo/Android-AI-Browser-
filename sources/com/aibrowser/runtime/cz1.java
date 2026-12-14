package com.aibrowser.runtime;

import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cz1 {
    public static final cz1 b = new cz1();
    public final HashMap a;

    public cz1() {
        HashMap map = new HashMap();
        this.a = map;
        f fVar = new f((byte) 5);
        f fVar2 = new f((byte) 4);
        f fVar3 = new f((byte) 2);
        f fVar4 = new f((byte) 6);
        f fVar5 = new f((byte) 0);
        f fVar6 = new f((byte) 1);
        f fVar7 = new f((byte) 7);
        f fVar8 = new f((byte) 3);
        qq2 qq2Var = new qq2();
        map.put(ci0.K1, fVar);
        map.put(ci0.L1, fVar);
        map.put(ci0.V0, fVar2);
        map.put(ci0.W0, fVar2);
        map.put(ci0.q0, fVar3);
        map.put(ci0.r0, fVar3);
        map.put(ci0.W2, fVar4);
        map.put(ci0.X2, fVar4);
        map.put(ci0.G, fVar5);
        map.put(ci0.H, fVar5);
        map.put(ci0.I, fVar6);
        map.put(ci0.J, fVar6);
        map.put(ci0.r4, fVar7);
        map.put(ci0.s4, fVar7);
        map.put(ci0.Q0, fVar8);
        map.put(ci0.C2, qq2Var);
    }

    public final bz1 a(ci0 ci0Var) throws IOException {
        bz1 bz1Var = (bz1) this.a.get(ci0Var);
        if (bz1Var != null) {
            return bz1Var;
        }
        zu3.w("Invalid filter: ", ci0Var);
        return null;
    }
}
