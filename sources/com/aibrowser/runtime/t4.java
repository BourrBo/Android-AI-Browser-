package com.aibrowser.runtime;

import android.content.Context;
import android.content.ContextWrapper;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t4 implements k82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ t4(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        switch (this.k) {
            case 0:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 1:
                return Integer.valueOf(((Integer) obj).intValue() / 12);
            case 2:
                return Boolean.valueOf(fo2.x((nm5) obj));
            case 3:
                return (oo4) obj;
            case 4:
                zl4 zl4Var = (zl4) obj;
                zn1 zn1Var = ie.a;
                zl4Var.getClass();
                qp2.g0(zl4Var, zn1Var);
                return ((Context) qp2.g0(zl4Var, ie.b)).getResources();
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b}, 1));
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return Boolean.valueOf(!(((wm) obj) instanceof mh4));
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                m10 m10Var = (m10) obj;
                m10Var.getClass();
                t60.D(m10Var);
                return nm6.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((m10) obj).g1();
                return nm6.a;
            case lo8.a /* 9 */:
                return nm6.a;
            case lo8.b /* 10 */:
                return nm6.a;
            case 11:
                return nm6.a;
            case lo8.c /* 12 */:
                sm5.n((um5) obj, 0);
                return nm6.a;
            case 13:
                return nm6.a;
            case 14:
                dh6 dh6Var = (dh6) obj;
                dh6Var.getClass();
                ((ji4) dh6Var).f1();
                return Boolean.FALSE;
            case xb8.e /* 15 */:
                sm5.n((um5) obj, 1);
                return nm6.a;
            case 16:
                xw0 xw0Var = (xw0) obj;
                i63 i63Var = xw0Var instanceof i63 ? (i63) xw0Var : null;
                if (i63Var != null && i63Var.a0) {
                    rl2.b("Apply is called on deactivated node " + xw0Var);
                }
                return nm6.a;
            case 17:
                return Boolean.valueOf(!(((jq3) obj) instanceof cx0));
            case 18:
                return nm6.a;
            case 19:
                s21 s21Var = (s21) obj;
                if (s21Var instanceof w21) {
                    return (w21) s21Var;
                }
                return null;
            case 20:
                return Boolean.valueOf(t60.n(obj));
            case 21:
                return nm6.a;
            case 22:
                tt2 tt2Var = (tt2) obj;
                tt2Var.getClass();
                tt2Var.a = true;
                tt2Var.b = false;
                return nm6.a;
            case 23:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new js5(absolutePath);
            case 24:
                return obj;
            case 25:
                synchronized (sv5.c) {
                    List list = sv5.i;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ((k82) list.get(i)).A(obj);
                    }
                }
                return nm6.a;
            case 26:
                um5 um5Var = (um5) obj;
                um5Var.getClass();
                sm5.b(um5Var);
                return nm6.a;
            case 27:
                um5 um5Var2 = (um5) obj;
                um5Var2.getClass();
                sm5.b(um5Var2);
                return nm6.a;
            case 28:
                ((Integer) obj).getClass();
                return null;
            default:
                List list2 = (List) obj;
                return new nb3(((Number) list2.get(0)).intValue(), ((Number) list2.get(1)).intValue());
        }
    }
}
