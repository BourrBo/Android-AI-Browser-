package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oa4 extends u10 {
    public final ArrayList e;
    public final byte[] f;

    public oa4(byte[] bArr) {
        oy4 oy4Var = new oy4();
        oy4Var.k = 1024;
        oy4Var.l = null;
        ArrayList arrayList = new ArrayList(1);
        oy4Var.l = arrayList;
        int length = bArr.length;
        oy4Var.k = length;
        oy4Var.m = bArr;
        arrayList.add(bArr);
        oy4Var.n = 0L;
        oy4Var.o = 0;
        oy4Var.p = length;
        oy4Var.q = 0;
        oy4Var.r = 0;
        super(new uy4(oy4Var));
        this.e = new ArrayList(100);
        this.f = new byte[10];
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0188  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e9 A[PHI: r7
  0x01e9: PHI (r7v3 int) = (r7v2 int), (r7v2 int), (r7v4 int), (r7v2 int) binds: [B:82:0x0129, B:83:0x012b, B:150:0x01e7, B:87:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:153:0x01ef A[LOOP:1: B:81:0x0127->B:153:0x01ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:223:0x01fe A[EDGE_INSN: B:223:0x01fe->B:154:0x01fe BREAK  A[LOOP:1: B:81:0x0127->B:153:0x01ef], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x02cb, code lost:
    
        r16 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object w() {
        /*
            Method dump skipped, instruction units count: 792
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.oa4.w():java.lang.Object");
    }

    public oa4(z94 z94Var) {
        super(new nm2(z94Var.e()));
        this.e = new ArrayList(100);
        this.f = new byte[10];
    }
}
