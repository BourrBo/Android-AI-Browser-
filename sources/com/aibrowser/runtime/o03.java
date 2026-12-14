package com.aibrowser.runtime;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o03 {
    public final KeyEvent a;

    public /* synthetic */ o03(KeyEvent keyEvent) {
        this.a = keyEvent;
    }

    public static final /* synthetic */ o03 a(KeyEvent keyEvent) {
        return new o03(keyEvent);
    }

    public final /* synthetic */ KeyEvent b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o03) {
            return qp2.o(this.a, ((o03) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.a + ")";
    }
}
