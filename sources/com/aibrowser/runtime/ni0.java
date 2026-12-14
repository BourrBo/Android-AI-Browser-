package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ni0 extends v55 {
    public final gi1 l;
    public final String m;
    public final String n;
    public final oz4 o;

    public ni0(gi1 gi1Var, String str, String str2) {
        this.l = gi1Var;
        this.m = str;
        this.n = str2;
        this.o = new oz4(new u40((ow5) gi1Var.m.get(1), this));
    }

    @Override // com.aibrowser.runtime.v55
    public final wd0 W() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.v55
    public final long a() {
        String str = this.n;
        if (str == null) {
            return -1L;
        }
        byte[] bArr = kz6.a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // com.aibrowser.runtime.v55
    public final im3 b() {
        String str = this.m;
        if (str != null) {
            m35 m35Var = im3.d;
            try {
                return oq8.a(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
