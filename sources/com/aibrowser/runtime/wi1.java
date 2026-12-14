package com.aibrowser.runtime;

import android.os.Build;
import android.view.DisplayCutout;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wi1 {
    public final DisplayCutout a;

    public wi1(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final qm2 a() {
        return Build.VERSION.SDK_INT >= 30 ? qm2.c(vi1.b(this.a)) : qm2.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wi1.class != obj.getClass()) {
            return false;
        }
        return fs8.a(this.a, ((wi1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
