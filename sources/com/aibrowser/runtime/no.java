package com.aibrowser.runtime;

import android.text.SegmentFinder;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class no extends SegmentFinder {
    public final /* synthetic */ wx6 a;

    public no(wx6 wx6Var) {
        this.a = wx6Var;
    }

    public final int nextEndBoundary(int i) {
        return this.a.i(i);
    }

    public final int nextStartBoundary(int i) {
        return this.a.b(i);
    }

    public final int previousEndBoundary(int i) {
        return this.a.f(i);
    }

    public final int previousStartBoundary(int i) {
        return this.a.h(i);
    }
}
