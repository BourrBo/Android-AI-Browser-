package com.aibrowser.runtime;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kq0 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public kq0(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            bd3 bd3Var = (bd3) entry.getValue();
            List arrayList = (List) this.a.get(bd3Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(bd3Var, arrayList);
            }
            arrayList.add((lq0) entry.getKey());
        }
    }

    public static void a(List list, od3 od3Var, bd3 bd3Var, nd3 nd3Var) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                lq0 lq0Var = (lq0) list.get(size);
                Method method = lq0Var.b;
                try {
                    int i = lq0Var.a;
                    if (i == 0) {
                        method.invoke(nd3Var, null);
                    } else if (i == 1) {
                        method.invoke(nd3Var, od3Var);
                    } else if (i == 2) {
                        method.invoke(nd3Var, od3Var, bd3Var);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    zu3.l("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
