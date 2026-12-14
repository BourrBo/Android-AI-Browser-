package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hx0 extends ex0 {
    public final boolean c;

    public hx0(ho2 ho2Var, boolean z) {
        super(ho2Var);
        this.c = z;
    }

    @Override // com.aibrowser.runtime.ex0
    public final void b(byte b) {
        if (this.c) {
            g(String.valueOf(b & 255));
            return;
        }
        String strValueOf = String.valueOf(b & 255);
        strValueOf.getClass();
        ((ho2) this.b).j(strValueOf);
    }

    @Override // com.aibrowser.runtime.ex0
    public final void d(int i) {
        boolean z = this.c;
        String unsignedString = Integer.toUnsignedString(i);
        if (z) {
            g(unsignedString);
        } else {
            unsignedString.getClass();
            ((ho2) this.b).j(unsignedString);
        }
    }

    @Override // com.aibrowser.runtime.ex0
    public final void e(long j) {
        boolean z = this.c;
        String unsignedString = Long.toUnsignedString(j);
        if (z) {
            g(unsignedString);
        } else {
            unsignedString.getClass();
            ((ho2) this.b).j(unsignedString);
        }
    }

    @Override // com.aibrowser.runtime.ex0
    public final void f(short s) {
        if (this.c) {
            g(String.valueOf(s & 65535));
            return;
        }
        String strValueOf = String.valueOf(s & 65535);
        strValueOf.getClass();
        ((ho2) this.b).j(strValueOf);
    }
}
