package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ax3 extends cx3 {
    public final Class r;

    public ax3(Class cls) {
        super(cls, 0);
        if (cls.isEnum()) {
            this.r = cls;
        } else {
            bv1.q(cls, " is not an Enum type.");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.cx3, com.aibrowser.runtime.dx3
    public final String b() {
        return this.r.getName();
    }

    @Override // com.aibrowser.runtime.cx3
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Enum c(String str) {
        Object obj;
        Class cls = this.r;
        Object[] enumConstants = cls.getEnumConstants();
        enumConstants.getClass();
        int length = enumConstants.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i];
            if (q06.V(((Enum) obj).name(), str, true)) {
                break;
            }
            i++;
        }
        Enum r4 = (Enum) obj;
        if (r4 != null) {
            return r4;
        }
        lw.n(ps4.m("Enum value ", str, " not found for type ", cls.getName(), "."));
        return null;
    }
}
