package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a73 extends Number {
    public final String k;

    public a73(String str) {
        this.k = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a73) {
            return this.k.equals(((a73) obj).k);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.k);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.k;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(str);
            }
        } catch (NumberFormatException unused2) {
            return ds8.b(str).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.k;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return ds8.b(str).longValue();
        }
    }

    public final String toString() {
        return this.k;
    }
}
