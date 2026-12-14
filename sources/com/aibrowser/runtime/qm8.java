package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qm8 {
    public static lu2 a(Number number) {
        return new lu2(k(number, null), "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
    }

    public static final lu2 b(nn5 nn5Var) {
        String str = "Value of type '" + nn5Var.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + nn5Var.h() + '\'';
        nn5Var.a();
        return new lu2(str, "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final cu2 d(t0 t0Var, String str, int i, String str2, String str3, CharSequence charSequence) {
        charSequence.getClass();
        return new cu2(f(i, str, str2, str3, t0Var.a.h ? i(i, charSequence).toString() : null));
    }

    public static final cu2 e(String str) {
        return new cu2(f(-1, str, null, null, null));
    }

    public static final String f(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        if (i >= 0) {
            sb.append("Unexpected JSON token at offset " + i + ": ");
        }
        sb.append(str);
        if (str2 != null && !j06.o0(str2)) {
            sb.append(" at path: ");
            sb.append(str2);
        }
        if (str3 != null && !j06.o0(str3)) {
            sb.append("\n".concat(str3));
        }
        if (str4 != null) {
            sb.append("\nJSON input: ");
            sb.append(str4);
        }
        return sb.toString();
    }

    public static final void g(t0 t0Var, String str) {
        t0Var.o("Trailing comma before the end of JSON ".concat(str), t0Var.b - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static /* synthetic */ void h(t0 t0Var) {
        g(t0Var, "object");
        throw null;
    }

    public static final CharSequence i(int i, CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i != -1) {
                int i2 = i - 30;
                int i3 = i + 30;
                String str = i2 <= 0 ? "" : ".....";
                String str2 = i3 >= charSequence.length() ? "" : ".....";
                StringBuilder sb = new StringBuilder(str);
                if (i2 < 0) {
                    i2 = 0;
                }
                int length = charSequence.length();
                if (i3 > length) {
                    i3 = length;
                }
                sb.append(charSequence.subSequence(i2, i3).toString());
                sb.append(str2);
                return sb.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static final String k(Number number, String str) {
        StringBuilder sb = new StringBuilder("Unexpected special floating-point value ");
        sb.append(number);
        return ps4.n(sb, str != null ? ps4.l(" with key ", str, ". ") : ". ", "By default, non-finite floating point values are prohibited because they do not conform JSON specification.");
    }

    public static final void l(t0 t0Var, Number number) {
        t0.p(t0Var, k(number, null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }
}
