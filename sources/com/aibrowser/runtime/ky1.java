package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ky1 {
    public final boolean a;
    public final boolean b;
    public final pj4 c;
    public final Long d;
    public final Long e;
    public final Long f;
    public final Long g;
    public final Map h;

    public ky1(boolean z, boolean z2, pj4 pj4Var, Long l, Long l2, Long l3, Long l4, Map map) {
        map.getClass();
        this.a = z;
        this.b = z2;
        this.c = pj4Var;
        this.d = l;
        this.e = l2;
        this.f = l3;
        this.g = l4;
        this.h = il3.Y(map);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.a) {
            arrayList.add("isRegularFile");
        }
        if (this.b) {
            arrayList.add("isDirectory");
        }
        Long l = this.d;
        if (l != null) {
            arrayList.add("byteCount=" + l.longValue());
        }
        Long l2 = this.e;
        if (l2 != null) {
            arrayList.add("createdAt=" + l2.longValue());
        }
        Long l3 = this.f;
        if (l3 != null) {
            arrayList.add("lastModifiedAt=" + l3.longValue());
        }
        Long l4 = this.g;
        if (l4 != null) {
            arrayList.add("lastAccessedAt=" + l4.longValue());
        }
        Map map = this.h;
        if (!map.isEmpty()) {
            arrayList.add("extras=" + map);
        }
        return is0.L0(arrayList, ", ", "FileMetadata(", ")", null, 56);
    }

    public /* synthetic */ ky1(boolean z, boolean z2, pj4 pj4Var, Long l, Long l2, Long l3, Long l4) {
        this(z, z2, pj4Var, l, l2, l3, l4, mq1.k);
    }
}
