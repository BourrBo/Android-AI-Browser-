package com.aibrowser.runtime;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gr6 {
    public PointF a;
    public float[] b;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (float f : this.b) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(String.format("%3.2f", Float.valueOf(f)));
        }
        return "Vertex{ " + this.a + ", colors=[" + ((Object) sb) + "] }";
    }
}
