package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class f70 implements am3 {
    public static final f70 b = new f70(0);
    public static final f70 c = new f70(1);
    public static final t4 d = new t4(21);
    public static final f70 e = new f70(2);
    public static final f70 f = new f70(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ f70(byte b2) {
        this.a = b2;
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        byte b2 = this.a;
        mq1 mq1Var = mq1.k;
        switch (b2) {
            case 0:
                return cm3Var.Z(tz0.j(j), tz0.i(j), mq1Var, new t4((byte) 10));
            case 1:
                return cm3Var.Z(tz0.h(j), tz0.g(j), mq1Var, d);
            case 2:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size; i++) {
                    um4 um4VarF = ((vl3) list.get(i)).F(j);
                    iMax = Math.max(iMax, um4VarF.k);
                    iMax2 = Math.max(iMax2, um4VarF.l);
                    arrayList.add(um4VarF);
                }
                return cm3Var.Z(iMax, iMax2, mq1Var, new s95(arrayList, (byte) 1));
            default:
                return cm3Var.Z(tz0.f(j) ? tz0.h(j) : 0, tz0.e(j) ? tz0.g(j) : 0, mq1Var, new so5((byte) 3));
        }
    }
}
