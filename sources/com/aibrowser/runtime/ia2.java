package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ia2 implements io3 {
    public static final ia2 b = new ia2(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ia2(byte b2) {
        this.a = b2;
    }

    @Override // com.aibrowser.runtime.io3
    public final wy4 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!ra2.class.isAssignableFrom(cls)) {
                    lw.n("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (wy4) ra2.d(cls.asSubclass(ra2.class)).c(3);
                } catch (Exception e) {
                    zu3.l("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.aibrowser.runtime.io3
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return ra2.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
