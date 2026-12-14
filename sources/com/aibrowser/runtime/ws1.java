package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ws1 implements jn {
    public static final ws1 a = new ws1();

    @Override // com.aibrowser.runtime.jn
    public final qw5 d() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // com.aibrowser.runtime.jn
    public final c62 e() {
        uq3 uq3VarD = tf1.d(this);
        if (uq3VarD != null) {
            if (xu1.f(uq3VarD)) {
                uq3VarD = null;
            }
            if (uq3VarD != null) {
                return tf1.c(uq3VarD);
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.jn
    public final Map f() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // com.aibrowser.runtime.jn
    public final s43 getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    public final String toString() {
        return "[EnhancedType]";
    }
}
