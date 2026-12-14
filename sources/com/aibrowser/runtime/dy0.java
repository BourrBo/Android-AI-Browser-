package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class dy0 implements u52 {
    public final ArrayList a;

    public dy0(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // com.aibrowser.runtime.u52
    public ey0 a() {
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((xz3) it.next()).a());
        }
        return arrayList2.size() == 1 ? (ey0) is0.Z0(arrayList2) : new ey0();
    }

    @Override // com.aibrowser.runtime.u52
    public qi4 b() {
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((xz3) it.next()).b());
        }
        return xk7.a(arrayList2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dy0) {
            return this.a.equals(((dy0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return l8.j(new StringBuilder("ConcatenatedFormatStructure("), is0.L0(this.a, ", ", null, null, null, 62), ')');
    }
}
