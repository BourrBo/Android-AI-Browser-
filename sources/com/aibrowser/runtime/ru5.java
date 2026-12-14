package com.aibrowser.runtime;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ru5 extends g1 {
    public static final /* synthetic */ int m = 0;
    public Object k;
    public int l;

    @Override // com.aibrowser.runtime.g1
    public final int a() {
        return this.l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (com.aibrowser.runtime.pj6.R(r2).add(r7) == false) goto L26;
     */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean add(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.l
            r1 = 1
            if (r0 != 0) goto L8
            r6.k = r7
            goto L69
        L8:
            java.lang.Object r2 = r6.k
            r3 = 0
            if (r0 != r1) goto L1d
            boolean r0 = com.aibrowser.runtime.qp2.o(r2, r7)
            if (r0 == 0) goto L14
            goto L68
        L14:
            java.lang.Object r0 = r6.k
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r7}
            r6.k = r7
            goto L69
        L1d:
            r4 = 5
            if (r0 >= r4) goto L5b
            r2.getClass()
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            boolean r0 = com.aibrowser.runtime.ix.s0(r7, r2)
            if (r0 == 0) goto L2c
            goto L68
        L2c:
            int r0 = r6.l
            r4 = 4
            if (r0 != r4) goto L4f
            int r0 = r2.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r0)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            int r4 = r0.length
            int r4 = com.aibrowser.runtime.il3.T(r4)
            r2.<init>(r4)
            int r4 = r0.length
        L41:
            if (r3 >= r4) goto L4b
            r5 = r0[r3]
            r2.add(r5)
            int r3 = r3 + 1
            goto L41
        L4b:
            r2.add(r7)
            goto L58
        L4f:
            int r0 = r0 + r1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
            int r0 = r2.length
            int r0 = r0 - r1
            r2[r0] = r7
        L58:
            r6.k = r2
            goto L69
        L5b:
            r2.getClass()
            java.util.Set r0 = com.aibrowser.runtime.pj6.R(r2)
            boolean r7 = r0.add(r7)
            if (r7 != 0) goto L69
        L68:
            return r3
        L69:
            int r7 = r6.l
            int r7 = r7 + r1
            r6.l = r7
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.ru5.add(java.lang.Object):boolean");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.k = null;
        this.l = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (a() == 0) {
            return false;
        }
        if (a() == 1) {
            return qp2.o(this.k, obj);
        }
        int iA = a();
        Object obj2 = this.k;
        if (iA < 5) {
            obj2.getClass();
            return ix.s0(obj, (Object[]) obj2);
        }
        obj2.getClass();
        return ((Set) obj2).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.l;
        if (i == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        Object obj = this.k;
        if (i == 1) {
            return new jn5(obj, (byte) 1);
        }
        if (i < 5) {
            obj.getClass();
            return new em4((Object[]) obj);
        }
        obj.getClass();
        return pj6.R(obj).iterator();
    }
}
