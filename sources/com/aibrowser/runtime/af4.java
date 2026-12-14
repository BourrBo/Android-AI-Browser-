package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class af4 extends ef4 {
    public final ng3 a;
    public final List b;
    public final int c;
    public final int d;
    public final mg3 e;
    public final mg3 f;

    public af4(ng3 ng3Var, List list, int i, int i2, mg3 mg3Var, mg3 mg3Var2) {
        this.a = ng3Var;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = mg3Var;
        this.f = mg3Var2;
        if (ng3Var != ng3.m && i < 0) {
            lw.e(ps4.h(i, "Prepend insert defining placeholdersBefore must be > 0, but was "));
            throw null;
        }
        if (ng3Var != ng3.l && i2 < 0) {
            lw.e(ps4.h(i2, "Append insert defining placeholdersAfter must be > 0, but was "));
            throw null;
        }
        if (ng3Var == ng3.k && list.isEmpty()) {
            lw.n("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:20:0x009a  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0073 -> B:18:0x0094). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00c8 -> B:24:0x00cc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.ef4
    public final java.lang.Object a(com.aibrowser.runtime.o82 r14, com.aibrowser.runtime.g11 r15) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.af4.a(com.aibrowser.runtime.o82, com.aibrowser.runtime.g11):java.lang.Object");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof af4)) {
            return false;
        }
        af4 af4Var = (af4) obj;
        return this.a == af4Var.a && qp2.o(this.b, af4Var.b) && this.c == af4Var.c && this.d == af4Var.d && this.e.equals(af4Var.e) && qp2.o(this.f, af4Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ps4.b(this.d, ps4.b(this.c, gt2.e(this.a.hashCode() * 31, 31, this.b), 31), 31)) * 31;
        mg3 mg3Var = this.f;
        return iHashCode + (mg3Var == null ? 0 : mg3Var.hashCode());
    }

    public final String toString() {
        List list;
        List list2;
        List list3 = this.b;
        Iterator it = list3.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((xf6) it.next()).b.size();
        }
        int i = this.c;
        String strValueOf = i != -1 ? String.valueOf(i) : "none";
        int i2 = this.d;
        String strValueOf2 = i2 != -1 ? String.valueOf(i2) : "none";
        StringBuilder sb = new StringBuilder("PageEvent.Insert for ");
        sb.append(this.a);
        sb.append(", with ");
        sb.append(size);
        sb.append(" items (\n                    |   first item: ");
        xf6 xf6Var = (xf6) is0.F0(list3);
        Object objO0 = null;
        sb.append((xf6Var == null || (list2 = xf6Var.b) == null) ? null : is0.F0(list2));
        sb.append("\n                    |   last item: ");
        xf6 xf6Var2 = (xf6) is0.O0(list3);
        if (xf6Var2 != null && (list = xf6Var2.b) != null) {
            objO0 = is0.O0(list);
        }
        sb.append(objO0);
        sb.append("\n                    |   placeholdersBefore: ");
        sb.append(strValueOf);
        sb.append("\n                    |   placeholdersAfter: ");
        sb.append(strValueOf2);
        sb.append("\n                    |   sourceLoadStates: ");
        sb.append(this.e);
        sb.append("\n                    ");
        String string = sb.toString();
        mg3 mg3Var = this.f;
        if (mg3Var != null) {
            string = string + "|   mediatorLoadStates: " + mg3Var + '\n';
        }
        return k06.O(string.concat("|)"));
    }
}
