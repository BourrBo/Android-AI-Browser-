package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class in6 extends j14 {
    public final Integer c;
    public final Integer d;
    public final sx e;
    public final boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public in6(Integer num, Integer num2, sx sxVar, String str, boolean z) {
        Integer num3 = qp2.o(num, num2) ? num : null;
        super(num3, str);
        this.c = num;
        this.d = num2;
        this.e = sxVar;
        this.f = z;
        if (num3 == null || new yn2(1, 9, 1).a(num3.intValue())) {
            return;
        }
        zu3.t("Invalid length for field ", str, ": ", num3);
        throw null;
    }

    @Override // com.aibrowser.runtime.j14
    public final k14 a(Object obj, CharSequence charSequence, int i, int i2) {
        Integer numValueOf;
        charSequence.getClass();
        Integer num = this.d;
        if (num != null && i2 - i > num.intValue()) {
            return new f14(num.intValue(), (byte) 2);
        }
        Integer num2 = this.c;
        if (num2 != null && i2 - i < num2.intValue()) {
            return new f14(num2.intValue(), (byte) 1);
        }
        int iCharAt = 0;
        while (true) {
            if (i >= i2) {
                numValueOf = Integer.valueOf(iCharAt);
                break;
            }
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i) - '0');
            if (iCharAt < 0) {
                numValueOf = null;
                break;
            }
            i++;
        }
        if (numValueOf == null) {
            return qe0.r;
        }
        boolean z = this.f;
        int iIntValue = numValueOf.intValue();
        if (z) {
            iIntValue = -iIntValue;
        }
        Object objO = this.e.o(obj, Integer.valueOf(iIntValue));
        if (objO == null) {
            return null;
        }
        return new j3(objO);
    }
}
