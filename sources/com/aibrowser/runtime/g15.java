package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g15 extends j14 {
    public final pu4 c;
    public final int d;
    public final int e;
    public final int f;

    public g15(pu4 pu4Var, String str) {
        super(2, str);
        this.c = pu4Var;
        int i = ln7.a[2];
        this.d = i;
        int i2 = 1970 % i;
        this.e = i2;
        this.f = 1970 - i2;
    }

    @Override // com.aibrowser.runtime.j14
    public final k14 a(Object obj, CharSequence charSequence, int i, int i2) {
        charSequence.getClass();
        int iCharAt = 0;
        while (i < i2) {
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i) - '0');
            i++;
        }
        int i3 = this.e;
        int i4 = this.f;
        if (iCharAt < i3) {
            i4 += this.d;
        }
        Object objO = this.c.o(obj, Integer.valueOf(i4 + iCharAt));
        if (objO == null) {
            return null;
        }
        return new j3(objO);
    }

    @Override // com.aibrowser.runtime.j14
    public final Integer b() {
        return 2;
    }
}
