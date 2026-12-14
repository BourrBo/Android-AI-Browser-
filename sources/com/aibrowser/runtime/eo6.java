package com.aibrowser.runtime;

import java.io.Serializable;
import java.time.ZoneOffset;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5(with = oo6.class)
public final class eo6 implements Serializable {
    public static final do6 Companion = new do6();
    public final ZoneOffset k;

    static {
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        zoneOffset.getClass();
        new eo6(zoneOffset);
    }

    public eo6(ZoneOffset zoneOffset) {
        zoneOffset.getClass();
        this.k = zoneOffset;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eo6) {
            return qp2.o(this.k, ((eo6) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        String string = this.k.toString();
        string.getClass();
        return string;
    }
}
