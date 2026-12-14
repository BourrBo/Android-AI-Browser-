package com.aibrowser.runtime;

import android.text.InputFilter;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xp1 extends yg8 {
    public final wp1 a;

    public xp1(TextView textView) {
        this.a = new wp1(textView);
    }

    @Override // com.aibrowser.runtime.yg8
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !fp1.d() ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // com.aibrowser.runtime.yg8
    public final void b(boolean z) {
        if (fp1.d()) {
            this.a.b(z);
        }
    }

    @Override // com.aibrowser.runtime.yg8
    public final void c(boolean z) {
        boolean zD = fp1.d();
        wp1 wp1Var = this.a;
        if (zD) {
            wp1Var.c(z);
        } else {
            wp1Var.c = z;
        }
    }
}
