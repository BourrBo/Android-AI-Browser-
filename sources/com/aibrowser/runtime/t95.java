package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class t95 extends f63 {
    public static final t95 c = new t95("Undefined intrinsics block and it is required", 0);
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t95(String str, byte b) {
        super(str);
        this.b = b;
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        switch (this.b) {
            case 0:
                int size = list.size();
                mq1 mq1Var = mq1.k;
                if (size == 0) {
                    return cm3Var.Z(tz0.j(j), tz0.i(j), mq1Var, new tc3((byte) 26));
                }
                if (size == 1) {
                    um4 um4VarF = ((vl3) list.get(0)).F(j);
                    return cm3Var.Z(uz0.g(j, um4VarF.k), uz0.f(j, um4VarF.l), mq1Var, new kd(um4VarF, (byte) 4));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size2; i++) {
                    um4 um4VarF2 = ((vl3) list.get(i)).F(j);
                    iMax = Math.max(um4VarF2.k, iMax);
                    iMax2 = Math.max(um4VarF2.l, iMax2);
                    arrayList.add(um4VarF2);
                }
                return cm3Var.Z(uz0.g(j, iMax), uz0.f(j, iMax2), mq1Var, new s95(arrayList, (byte) 0));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
