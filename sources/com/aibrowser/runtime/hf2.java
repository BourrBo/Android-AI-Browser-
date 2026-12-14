package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hf2 {
    public final k82 a;
    public final z72 b;
    public final z72 c;
    public final z72 d;
    public final z72 e;
    public final k82 f;
    public final z72 g;
    public final z72 h;

    public hf2(k82 k82Var, z72 z72Var, z72 z72Var2, z72 z72Var3, z72 z72Var4, k82 k82Var2, z72 z72Var5, z72 z72Var6) {
        k82Var.getClass();
        z72Var.getClass();
        z72Var2.getClass();
        z72Var3.getClass();
        z72Var4.getClass();
        k82Var2.getClass();
        z72Var5.getClass();
        z72Var6.getClass();
        this.a = k82Var;
        this.b = z72Var;
        this.c = z72Var2;
        this.d = z72Var3;
        this.e = z72Var4;
        this.f = k82Var2;
        this.g = z72Var5;
        this.h = z72Var6;
    }

    public final k82 a() {
        return this.a;
    }

    public final z72 b() {
        return this.b;
    }

    public final z72 c() {
        return this.e;
    }

    public final z72 d() {
        return this.h;
    }

    public final k82 e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf2)) {
            return false;
        }
        hf2 hf2Var = (hf2) obj;
        return qp2.o(this.a, hf2Var.a) && qp2.o(this.b, hf2Var.b) && qp2.o(this.c, hf2Var.c) && qp2.o(this.d, hf2Var.d) && qp2.o(this.e, hf2Var.e) && qp2.o(this.f, hf2Var.f) && qp2.o(this.g, hf2Var.g) && qp2.o(this.h, hf2Var.h);
    }

    public final z72 f() {
        return this.d;
    }

    public final z72 g() {
        return this.c;
    }

    public final int hashCode() {
        return this.h.hashCode() + l8.d(this.g, l8.c(l8.d(this.e, l8.d(this.d, l8.d(this.c, l8.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31, this.f), 31);
    }

    public final String toString() {
        return "HomeActions(onAddressChanged=" + this.a + ", onBrowse=" + this.b + ", onVoiceSearch=" + this.c + ", onScanQr=" + this.d + ", onImageSearch=" + this.e + ", onOpenShortcut=" + this.f + ", onDismissPrivacyNotice=" + this.g + ", onOpenSettings=" + this.h + ")";
    }
}
