package com.aibrowser.runtime;

import java.security.AccessControlException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dz4 implements m33 {
    public static final boolean r;
    public static final HashMap s;
    public int[] k;
    public String l;
    public int m;
    public String[] n;
    public String[] o;
    public String[] p;
    public z23 q;

    static {
        try {
            r = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            r = false;
        }
        HashMap map = new HashMap();
        s = map;
        map.put(sc8.b(new c62("kotlin.jvm.internal.KotlinClass")), z23.CLASS);
        map.put(sc8.b(new c62("kotlin.jvm.internal.KotlinFileFacade")), z23.FILE_FACADE);
        map.put(sc8.b(new c62("kotlin.jvm.internal.KotlinMultifileClass")), z23.MULTIFILE_CLASS);
        map.put(sc8.b(new c62("kotlin.jvm.internal.KotlinMultifileClassPart")), z23.MULTIFILE_CLASS_PART);
        map.put(sc8.b(new c62("kotlin.jvm.internal.KotlinSyntheticClass")), z23.SYNTHETIC_CLASS);
    }

    @Override // com.aibrowser.runtime.m33
    public final k33 a(aq0 aq0Var, o15 o15Var) {
        z23 z23Var;
        if (aq0Var.a().equals(sv2.a)) {
            return new fr2((Object) this, (byte) 15);
        }
        if (r || this.q != null || (z23Var = (z23) s.get(aq0Var)) == null) {
            return null;
        }
        this.q = z23Var;
        return new ln3((Object) this, (byte) 6);
    }
}
