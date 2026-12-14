package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rv1 implements tx4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rv1(byte b) {
        this.a = b;
    }

    @Override // com.aibrowser.runtime.tx4
    public final Object get() {
        switch (this.a) {
            case 0:
                return new rg(Executors.newSingleThreadExecutor(), (byte) 5);
            default:
                nr5 nr5Var = new nr5();
                HashMap map = new HashMap();
                Set set = Collections.EMPTY_SET;
                if (set == null) {
                    zu3.f("Null flags");
                    return null;
                }
                map.put(ot4.k, new g00(30000L, 86400000L, set));
                if (set == null) {
                    zu3.f("Null flags");
                    return null;
                }
                map.put(ot4.m, new g00(1000L, 86400000L, set));
                if (set == null) {
                    zu3.f("Null flags");
                    return null;
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(jd5.k, jd5.l)));
                if (setUnmodifiableSet == null) {
                    zu3.f("Null flags");
                    return null;
                }
                map.put(ot4.l, new g00(86400000L, 86400000L, setUnmodifiableSet));
                if (map.keySet().size() >= ot4.values().length) {
                    new HashMap();
                    return new f00(nr5Var, map);
                }
                lw.r("Not all priorities have been configured");
                return null;
        }
    }
}
