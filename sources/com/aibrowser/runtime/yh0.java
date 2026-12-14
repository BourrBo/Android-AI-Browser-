package com.aibrowser.runtime;

import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yh0 extends ei0 {
    public BigDecimal k;
    public String l;

    public yh0(float f) {
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(f));
        this.k = bigDecimal;
        this.l = k0(bigDecimal.toPlainString());
    }

    public static String k0(String str) {
        if (str.indexOf(46) > -1 && !str.endsWith(".0")) {
            while (str.endsWith(sb4.R0) && !str.endsWith(".0")) {
                str = str.substring(0, str.length() - 1);
            }
        }
        return str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof yh0) && Float.floatToIntBits(((yh0) obj).k.floatValue()) == Float.floatToIntBits(this.k.floatValue());
    }

    @Override // com.aibrowser.runtime.ei0
    public final float f0() {
        return this.k.floatValue();
    }

    @Override // com.aibrowser.runtime.ei0
    public final int h0() {
        return this.k.intValue();
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    @Override // com.aibrowser.runtime.ei0
    public final long i0() {
        return this.k.longValue();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    public final void j0() {
        float fFloatValue = this.k.floatValue();
        double dDoubleValue = this.k.doubleValue();
        boolean z = true;
        if (fFloatValue == Float.NEGATIVE_INFINITY || fFloatValue == Float.POSITIVE_INFINITY) {
            if (Math.abs(dDoubleValue) > 3.4028234663852886E38d) {
                fFloatValue = (fFloatValue == Float.POSITIVE_INFINITY ? 1 : -1) * Float.MAX_VALUE;
            } else {
                z = false;
            }
        } else if (fFloatValue != 0.0f || dDoubleValue == 0.0d || Math.abs(dDoubleValue) >= 1.1754943508222875E-38d) {
            z = false;
        }
        if (z) {
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(fFloatValue);
            this.k = bigDecimalValueOf;
            this.l = k0(bigDecimalValueOf.toPlainString());
        }
    }

    public final String toString() {
        return ps4.n(new StringBuilder("COSFloat{"), this.l, "}");
    }
}
