package com.aibrowser.runtime;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fn1 implements ni2 {
    public final Drawable a;

    public fn1(Drawable drawable) {
        this.a = drawable;
    }

    @Override // com.aibrowser.runtime.ni2
    public final int a() {
        return dp6.a(this.a);
    }

    @Override // com.aibrowser.runtime.ni2
    public final int b() {
        return dp6.b(this.a);
    }

    @Override // com.aibrowser.runtime.ni2
    public final long c() {
        Drawable drawable = this.a;
        long jB = ((long) dp6.b(drawable)) * 4 * ((long) dp6.a(drawable));
        if (jB < 0) {
            return 0L;
        }
        return jB;
    }

    @Override // com.aibrowser.runtime.ni2
    public final boolean d() {
        return false;
    }

    @Override // com.aibrowser.runtime.ni2
    public final void e(Canvas canvas) {
        this.a.draw(canvas);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fn1) && qp2.o(this.a, ((fn1) obj).a);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DrawableImage(drawable=" + this.a + ", shareable=false)";
    }
}
