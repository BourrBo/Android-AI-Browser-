package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fm extends a53 implements p82 {
    public final /* synthetic */ k82 l;
    public final /* synthetic */ rg6 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm(k82 k82Var, rg6 rg6Var) {
        super(3);
        this.l = k82Var;
        this.m = rg6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0032  */
    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        long j;
        cm3 cm3Var = (cm3) obj;
        um4 um4VarF = ((vl3) obj2).F(((tz0) obj3).a);
        if (cm3Var.i0()) {
            if (((Boolean) this.l.A(this.m.d.getValue())).booleanValue()) {
                j = (((long) um4VarF.k) << 32) | (((long) um4VarF.l) & 4294967295L);
            } else {
                j = 0;
            }
        } else {
            j = (((long) um4VarF.k) << 32) | (((long) um4VarF.l) & 4294967295L);
        }
        return cm3Var.Z((int) (j >> 32), (int) (4294967295L & j), mq1.k, new yl(um4VarF, (byte) 1));
    }
}
