package com.aibrowser.runtime;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ul6 extends dx3 {
    public static final ul6 r = new ul6((byte) 0, false);
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ul6(byte b, boolean z) {
        super(z);
        this.q = b;
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object a(String str, Bundle bundle) {
        switch (this.q) {
            case 0:
                bundle.getClass();
                str.getClass();
                return null;
            case 1:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                boolean z = bundle.getBoolean(str, false);
                if (z || !bundle.getBoolean(str, true)) {
                    return Boolean.valueOf(z);
                }
                gs7.c(str);
                throw null;
            case 2:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                double d = bundle.getDouble(str, Double.MIN_VALUE);
                if (d != Double.MIN_VALUE || bundle.getDouble(str, Double.MAX_VALUE) != Double.MAX_VALUE) {
                    return Double.valueOf(d);
                }
                gs7.c(str);
                throw null;
            case 3:
                bundle.getClass();
                str.getClass();
                double d2 = bundle.getDouble(str, Double.MIN_VALUE);
                if (d2 != Double.MIN_VALUE || bundle.getDouble(str, Double.MAX_VALUE) != Double.MAX_VALUE) {
                    return Double.valueOf(d2);
                }
                gs7.c(str);
                throw null;
            case 4:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                float f = bundle.getFloat(str, Float.MIN_VALUE);
                if (f != Float.MIN_VALUE || bundle.getFloat(str, Float.MAX_VALUE) != Float.MAX_VALUE) {
                    return Float.valueOf(f);
                }
                gs7.c(str);
                throw null;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                return Integer.valueOf(et2.u(str, bundle));
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                long j = bundle.getLong(str, Long.MIN_VALUE);
                if (j != Long.MIN_VALUE || bundle.getLong(str, Long.MAX_VALUE) != Long.MAX_VALUE) {
                    return Long.valueOf(j);
                }
                gs7.c(str);
                throw null;
            default:
                return (!l8.x(str, str, bundle) || et2.G(str, bundle)) ? "null" : et2.A(str, bundle);
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public final String b() {
        switch (this.q) {
            case 0:
                return "unknown";
            case 1:
                return "boolean_nullable";
            case 2:
                return "double_nullable";
            case 3:
                return "double";
            case 4:
                return "float_nullable";
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return "integer_nullable";
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return "long_nullable";
            default:
                return "string_non_nullable";
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object c(String str) {
        switch (this.q) {
            case 0:
                return "null";
            case 1:
                if (str.equals("null")) {
                    return null;
                }
                return (Boolean) dx3.k.c(str);
            case 2:
                if (str.equals("null")) {
                    return null;
                }
                return Double.valueOf(Double.parseDouble(str));
            case 3:
                return Double.valueOf(Double.parseDouble(str));
            case 4:
                if (str.equals("null")) {
                    return null;
                }
                return Float.valueOf(Float.parseFloat(str));
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                if (str.equals("null")) {
                    return null;
                }
                return (Integer) dx3.b.c(str);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                if (str.equals("null")) {
                    return null;
                }
                return (Long) dx3.e.c(str);
            default:
                return str;
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public final void e(Bundle bundle, String str, Object obj) {
        switch (this.q) {
            case 0:
                str.getClass();
                ((String) obj).getClass();
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                str.getClass();
                if (bool != null) {
                    dx3.k.e(bundle, str, bool);
                } else {
                    bundle.putString(str, null);
                }
                break;
            case 2:
                Double d = (Double) obj;
                str.getClass();
                if (d != null) {
                    bundle.putDouble(str, d.doubleValue());
                } else {
                    bundle.putString(str, null);
                }
                break;
            case 3:
                double dDoubleValue = ((Number) obj).doubleValue();
                str.getClass();
                bundle.putDouble(str, dDoubleValue);
                break;
            case 4:
                Float f = (Float) obj;
                str.getClass();
                if (f != null) {
                    dx3.h.e(bundle, str, f);
                } else {
                    bundle.putString(str, null);
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                Integer num = (Integer) obj;
                str.getClass();
                if (num != null) {
                    dx3.b.e(bundle, str, num);
                } else {
                    bundle.putString(str, null);
                }
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                Long l = (Long) obj;
                str.getClass();
                if (l != null) {
                    dx3.e.e(bundle, str, l);
                } else {
                    bundle.putString(str, null);
                }
                break;
            default:
                String str2 = (String) obj;
                str.getClass();
                str2.getClass();
                bundle.putString(str, str2);
                break;
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public String f(Object obj) {
        switch (this.q) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                String str = (String) obj;
                str.getClass();
                String strEncode = Uri.encode(str, null);
                strEncode.getClass();
                return strEncode;
            default:
                return super.f(obj);
        }
    }
}
