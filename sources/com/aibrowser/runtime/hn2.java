package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hn2 implements k82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ hn2(int i, fb3 fb3Var) {
        this.k = (byte) 11;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        Context context = null;
        boolean z = false;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 1:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 2:
                char cCharValue = ((Character) obj).charValue();
                if ('0' <= cCharValue && cCharValue < ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                hq0 hq0Var = (hq0) obj;
                hq0Var.getClass();
                hq0Var.a("JsonPrimitive", new ju2(new si2((byte) 2)));
                hq0Var.a("JsonNull", new ju2(new si2((byte) 3)));
                hq0Var.a("JsonLiteral", new ju2(new si2((byte) 4)));
                hq0Var.a("JsonObject", new ju2(new si2((byte) 5)));
                hq0Var.a("JsonArray", new ju2(new si2((byte) 6)));
                return nm6Var;
            case 4:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                eu2 eu2Var = (eu2) entry.getValue();
                StringBuilder sb = new StringBuilder();
                d06.a(sb, str);
                sb.append(':');
                sb.append(eu2Var);
                return sb.toString();
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                tt2 tt2Var = (tt2) obj;
                tt2Var.getClass();
                tt2Var.b = false;
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                List list = (List) obj;
                return new d83(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj).getClass();
                return lq1.k;
            case lo8.a /* 9 */:
                ((Integer) obj).getClass();
                return -1;
            case lo8.b /* 10 */:
                return nm6Var;
            case 11:
                return nm6Var;
            case lo8.c /* 12 */:
                return nm6Var;
            case 13:
                return nm6Var;
            case 14:
                we3 we3Var = (we3) obj;
                we3Var.getClass();
                j58 j58Var = we3Var.c;
                if (j58Var instanceof we3) {
                    return (we3) j58Var;
                }
                return null;
            case xb8.e /* 15 */:
                we3 we3Var2 = (we3) obj;
                we3Var2.getClass();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(we3Var2.a);
                sb2.append('=');
                sb2.append(we3Var2.b);
                return sb2.toString();
            case 16:
                return nm6Var;
            case 17:
                zl4 zl4Var = (zl4) obj;
                zn1 zn1Var = ie.b;
                zl4Var.getClass();
                for (Context baseContext = (Context) qp2.g0(zl4Var, zn1Var); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                    if (baseContext instanceof Activity) {
                        context = baseContext;
                        return (Activity) context;
                    }
                }
                return (Activity) context;
            case 18:
                ((d81) obj).getClass();
                return nm6Var;
            case 19:
                d81 d81Var = (d81) obj;
                d81Var.getClass();
                se8.b(d81Var, ':');
                d81.i(d81Var);
                se8.c(d81Var, "", new hn2((byte) 20));
                return nm6Var;
            case 20:
                d81 d81Var2 = (d81) obj;
                d81Var2.getClass();
                se8.b(d81Var2, '.');
                ((o2) d81Var2).e(new c20(new e62()));
                return nm6Var;
            case 21:
                ((Long) obj).getClass();
                return nm6Var;
            case 22:
                ((um5) obj).getClass();
                return nm6Var;
            case 23:
                return Boolean.TRUE;
            case 24:
                sm5.r((um5) obj);
                return nm6Var;
            case 25:
                yz2[] yz2VarArr = sm5.a;
                ((um5) obj).a(rm5.y, nm6Var);
                return nm6Var;
            case 26:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b2}, 1));
            case 27:
                ih4 ih4Var = (ih4) obj;
                return ps4.j("[", ih4Var.b, ", ", ih4Var.c, ")");
            case 28:
                return Long.valueOf(((jk5) obj).a);
            default:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                Object value = entry2.getValue();
                return "  " + ((gs4) entry2.getKey()).a + " = " + (value instanceof byte[] ? ix.R0((byte[]) value, ", ", null, 56) : String.valueOf(entry2.getValue()));
        }
    }

    public /* synthetic */ hn2(byte b) {
        this.k = b;
    }
}
