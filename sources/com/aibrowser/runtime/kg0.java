package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kg0 implements e42 {
    public String k;
    public final LinkedHashMap l = new LinkedHashMap();
    public eg0 m;
    public byte[][] n;
    public byte[][] o;

    public final void b(String str, Object obj) {
        if (obj != null) {
            this.l.put(str, obj);
        }
    }

    public abstract pi6 c(int i);

    @Override // com.aibrowser.runtime.e42
    public final String getName() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.e42
    public final y60 j() {
        return new y60((List) this.l.get("FontBBox"));
    }

    public final String toString() {
        return getClass().getSimpleName() + "[name=" + this.k + ", topDict=" + this.l + ", charset=" + this.m + ", charStrings=" + Arrays.deepToString(this.n) + "]";
    }
}
