package com.aibrowser.runtime;

import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w94 {
    public final float[] a;
    public final ci0 b;
    public final x94 c;

    public w94(rh0 rh0Var, x94 x94Var) {
        ArrayList arrayList = rh0Var.k;
        ArrayList arrayList2 = rh0Var.k;
        if (arrayList.size() <= 0 || !(rh0Var.g0(arrayList2.size() - 1) instanceof ci0)) {
            this.a = new float[arrayList2.size()];
            b(rh0Var);
            this.b = null;
        } else {
            this.a = new float[arrayList2.size() - 1];
            b(rh0Var);
            th0 th0VarG0 = rh0Var.g0(arrayList2.size() - 1);
            if (th0VarG0 instanceof ci0) {
                this.b = (ci0) th0VarG0;
            } else {
                Log.w("PdfBox-Android", "pattern name in " + rh0Var + " isn't a name, ignored");
                this.b = ci0.f0("Unknown");
            }
        }
        this.c = x94Var;
    }

    public final float[] a() {
        x94 x94Var = this.c;
        float[] fArr = this.a;
        return x94Var == null ? (float[]) fArr.clone() : Arrays.copyOf(fArr, x94Var.g());
    }

    public final void b(rh0 rh0Var) {
        int i = 0;
        while (true) {
            float[] fArr = this.a;
            if (i >= fArr.length) {
                return;
            }
            th0 th0VarG0 = rh0Var.g0(i);
            if (th0VarG0 instanceof ei0) {
                fArr[i] = ((ei0) th0VarG0).f0();
            } else {
                Log.w("PdfBox-Android", "color component " + i + " in " + rh0Var + " isn't a number, ignored");
            }
            i++;
        }
    }

    public final String toString() {
        return "PDColor{components=" + Arrays.toString(this.a) + ", patternName=" + this.b + "}";
    }

    public w94(float[] fArr, x94 x94Var) {
        this.a = (float[]) fArr.clone();
        this.b = null;
        this.c = x94Var;
    }
}
