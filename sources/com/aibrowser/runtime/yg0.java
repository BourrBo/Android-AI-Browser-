package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yg0 extends tg0 {
    public int g;
    public ArrayList h;

    @Override // com.aibrowser.runtime.eg0
    public final int c(int i) {
        int i2;
        if (this.a) {
            for (dh0 dh0Var : this.h) {
                int i3 = dh0Var.c;
                if (i >= i3 && i <= (i2 = dh0Var.d)) {
                    if (i < i3 || i > i2) {
                        return 0;
                    }
                    return (i - i3) + dh0Var.a;
                }
            }
        }
        return super.c(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(yg0.class.getName());
        sb.append("[format=");
        return gt2.k(sb, this.g, "]");
    }
}
