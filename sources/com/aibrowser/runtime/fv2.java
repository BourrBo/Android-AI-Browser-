package com.aibrowser.runtime;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fv2 extends fu2 {
    public final Serializable k;

    public fv2(String str) {
        Objects.requireNonNull(str);
        this.k = str;
    }

    public static boolean h(fv2 fv2Var) {
        Serializable serializable = fv2Var.k;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.aibrowser.runtime.fu2
    public final String b() {
        Serializable serializable = this.k;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return g().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        bv1.k("Unexpected value type: ", serializable.getClass());
        return null;
    }

    public final BigInteger c() {
        Serializable serializable = this.k;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (h(this)) {
            return BigInteger.valueOf(g().longValue());
        }
        String strB = b();
        ds8.a(strB);
        return new BigInteger(strB);
    }

    public final boolean e() {
        Serializable serializable = this.k;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(b());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fv2.class != obj.getClass()) {
            return false;
        }
        fv2 fv2Var = (fv2) obj;
        Serializable serializable = fv2Var.k;
        Serializable serializable2 = this.k;
        if (serializable2 == null) {
            return serializable == null;
        }
        if (h(this) && h(fv2Var)) {
            if ((serializable2 instanceof BigInteger) || (serializable instanceof BigInteger)) {
                return c().equals(fv2Var.c());
            }
            return g().longValue() == fv2Var.g().longValue();
        }
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        if ((serializable2 instanceof BigDecimal) && (serializable instanceof BigDecimal)) {
            return (serializable2 instanceof BigDecimal ? (BigDecimal) serializable2 : ds8.b(b())).compareTo(serializable instanceof BigDecimal ? (BigDecimal) serializable : ds8.b(fv2Var.b())) == 0;
        }
        double dF = f();
        double dF2 = fv2Var.f();
        if (dF != dF2) {
            return Double.isNaN(dF) && Double.isNaN(dF2);
        }
        return true;
    }

    public final double f() {
        return this.k instanceof Number ? g().doubleValue() : Double.parseDouble(b());
    }

    public final Number g() {
        Serializable serializable = this.k;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new a73((String) serializable);
        }
        lw.w("Primitive is neither a number nor a string");
        return null;
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        Serializable serializable = this.k;
        if (serializable == null) {
            return 31;
        }
        if (h(this)) {
            jDoubleToLongBits = g().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(g().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public fv2(Number number) {
        this.k = number;
    }

    public fv2(Boolean bool) {
        this.k = bool;
    }
}
