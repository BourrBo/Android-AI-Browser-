package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y86 extends dz5 {
    public CharSequence c;
    public List d;
    public zb6 e;
    public jc6 f;
    public boolean g;
    public boolean h;
    public float i;
    public float j;
    public p53 k;
    public g42 l;
    public long m;
    public pb6 n;

    public y86() {
        super(sv5.h().g());
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.m = uz0.b(0, 0, 0, 0, 15);
    }

    @Override // com.aibrowser.runtime.dz5
    public final void a(dz5 dz5Var) {
        dz5Var.getClass();
        y86 y86Var = (y86) dz5Var;
        this.c = y86Var.c;
        this.d = y86Var.d;
        this.e = y86Var.e;
        this.f = y86Var.f;
        this.g = y86Var.g;
        this.h = y86Var.h;
        this.i = y86Var.i;
        this.j = y86Var.j;
        this.k = y86Var.k;
        this.l = y86Var.l;
        this.m = y86Var.m;
        this.n = y86Var.n;
    }

    @Override // com.aibrowser.runtime.dz5
    public final dz5 b() {
        return new y86();
    }

    public final String toString() {
        CharSequence charSequence = this.c;
        return "CacheRecord(visualText=" + ((Object) charSequence) + ", annotations=" + this.d + ", composition=" + this.e + ", textStyle=" + this.f + ", singleLine=" + this.g + ", softWrap=" + this.h + ", densityValue=" + this.i + ", fontScale=" + this.j + ", layoutDirection=" + this.k + ", fontFamilyResolver=" + this.l + ", constraints=" + tz0.l(this.m) + ", layoutResult=" + this.n + ")";
    }
}
