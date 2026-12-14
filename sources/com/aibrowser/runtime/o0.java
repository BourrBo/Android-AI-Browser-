package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o0 {
    public abstract fj0 a();

    public s11 b() {
        return mh3.b;
    }

    public final Object c(CharSequence charSequence) {
        String str;
        charSequence.getClass();
        try {
            qi4 qi4Var = a().c;
            qi4Var.getClass();
            try {
                return d(vk7.e(qi4Var, charSequence, b()));
            } catch (IllegalArgumentException e) {
                String message = e.getMessage();
                if (message == null) {
                    str = "The value parsed from '" + ((Object) charSequence) + "' is invalid";
                } else {
                    str = message + " (when parsing '" + ((Object) charSequence) + "')";
                }
                throw new h81(str, e);
            }
        } catch (mi4 e2) {
            throw new h81("Failed to parse value from '" + ((Object) charSequence) + '\'', e2);
        }
    }

    public Object d(s11 s11Var) {
        ak2 ak2Var = (ak2) s11Var;
        ak2Var.getClass();
        return ak2Var.d();
    }
}
