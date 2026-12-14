package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sh4 extends uk7 {
    public final /* synthetic */ byte e;
    public final Method f;
    public final int g;
    public final boolean h;

    public /* synthetic */ sh4(byte b, int i, Method method, boolean z) {
        this.e = b;
        this.f = method;
        this.g = i;
        this.h = z;
    }

    @Override // com.aibrowser.runtime.uk7
    public final void a(y45 y45Var, Object obj) {
        byte b = this.e;
        boolean z = this.h;
        Method method = this.f;
        int i = this.g;
        switch (b) {
            case 0:
                Map map = (Map) obj;
                if (map == null) {
                    throw mu7.k(method, i, "Field map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw mu7.k(method, i, "Field map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw mu7.k(method, i, ps4.l("Field map contained null value for key '", str, "'."), new Object[0]);
                    }
                    String string = value.toString();
                    if (string == null) {
                        throw mu7.k(method, i, "Field map value '" + value + "' converted to null by " + be0.class.getName() + " for key '" + str + "'.", new Object[0]);
                    }
                    y45Var.a(str, string, z);
                }
                return;
            case 1:
                Map map2 = (Map) obj;
                if (map2 == null) {
                    throw mu7.k(method, i, "Header map was null.", new Object[0]);
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    if (str2 == null) {
                        throw mu7.k(method, i, "Header map contained null key.", new Object[0]);
                    }
                    Object value2 = entry2.getValue();
                    if (value2 == null) {
                        throw mu7.k(method, i, ps4.l("Header map contained null value for key '", str2, "'."), new Object[0]);
                    }
                    y45Var.b(str2, value2.toString(), z);
                }
                return;
            default:
                Map map3 = (Map) obj;
                if (map3 == null) {
                    throw mu7.k(method, i, "Query map was null", new Object[0]);
                }
                for (Map.Entry entry3 : map3.entrySet()) {
                    String str3 = (String) entry3.getKey();
                    if (str3 == null) {
                        throw mu7.k(method, i, "Query map contained null key.", new Object[0]);
                    }
                    Object value3 = entry3.getValue();
                    if (value3 == null) {
                        throw mu7.k(method, i, ps4.l("Query map contained null value for key '", str3, "'."), new Object[0]);
                    }
                    String string2 = value3.toString();
                    if (string2 == null) {
                        throw mu7.k(method, i, "Query map value '" + value3 + "' converted to null by " + be0.class.getName() + " for key '" + str3 + "'.", new Object[0]);
                    }
                    y45Var.d(str3, string2, z);
                }
                return;
        }
    }
}
