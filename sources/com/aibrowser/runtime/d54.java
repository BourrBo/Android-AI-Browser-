package com.aibrowser.runtime;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d54 extends ci6 {
    public boolean q;

    @Override // com.aibrowser.runtime.ci6
    public final void T(float f) {
        this.q = Float.floatToIntBits(f) == 1184802985;
    }

    public final gh0 X() {
        if (this.q) {
            return (gh0) D("CFF ");
        }
        lw.w("TTF fonts do not have a CFF table");
        return null;
    }

    @Override // com.aibrowser.runtime.ci6
    public final fc2 a() {
        if (!this.q) {
            return super.a();
        }
        lw.w("OTF fonts do not have a glyf table");
        return null;
    }

    @Override // com.aibrowser.runtime.ci6, com.aibrowser.runtime.e42
    public final Path w(String str) {
        return X().f.c(P(str)).a();
    }
}
