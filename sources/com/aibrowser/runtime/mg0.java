package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mg0 {
    public final int[] a;

    public mg0(int i) {
        this(new int[]{i});
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mg0) {
            return Arrays.equals(this.a, ((mg0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return Arrays.toString(this.a);
    }

    public mg0(int i, int i2) {
        this(new int[]{i, i2});
    }

    public mg0(int[] iArr) {
        this.a = iArr;
    }
}
