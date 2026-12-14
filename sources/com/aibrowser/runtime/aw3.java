package com.aibrowser.runtime;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class aw3 implements Comparable {
    public final bw3 k;
    public final Bundle l;
    public final boolean m;
    public final int n;
    public final boolean o;

    public aw3(bw3 bw3Var, Bundle bundle, boolean z, int i, boolean z2) {
        this.k = bw3Var;
        this.l = bundle;
        this.m = z;
        this.n = i;
        this.o = z2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(aw3 aw3Var) {
        aw3Var.getClass();
        boolean z = aw3Var.o;
        boolean z2 = aw3Var.m;
        Bundle bundle = aw3Var.l;
        boolean z3 = this.m;
        if (z3 && !z2) {
            return 1;
        }
        if (!z3 && z2) {
            return -1;
        }
        int i = this.n - aw3Var.n;
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        Bundle bundle2 = this.l;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size();
            bundle.getClass();
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z4 = this.o;
        if (!z4 || z) {
            return (z4 || !z) ? 0 : -1;
        }
        return 1;
    }
}
