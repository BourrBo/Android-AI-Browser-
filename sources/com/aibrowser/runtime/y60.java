package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y60 {
    public float a;
    public float b;
    public float c;
    public float d;

    public y60(List list) {
        this.a = ((Number) list.get(0)).floatValue();
        this.b = ((Number) list.get(1)).floatValue();
        this.c = ((Number) list.get(2)).floatValue();
        this.d = ((Number) list.get(3)).floatValue();
    }

    public final float a() {
        return this.d - this.b;
    }

    public final String toString() {
        return "[" + this.a + "," + this.b + "," + this.c + "," + this.d + "]";
    }

    public y60(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }
}
