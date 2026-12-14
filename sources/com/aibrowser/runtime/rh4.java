package com.aibrowser.runtime;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rh4 extends uk7 {
    public final /* synthetic */ byte e;
    public final String f;
    public final boolean g;

    public rh4(String str, boolean z, byte b) {
        this.e = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(str, "name == null");
                this.f = str;
                this.g = z;
                break;
            case 2:
                Objects.requireNonNull(str, "name == null");
                this.f = str;
                this.g = z;
                break;
            default:
                Objects.requireNonNull(str, "name == null");
                this.f = str;
                this.g = z;
                break;
        }
    }

    @Override // com.aibrowser.runtime.uk7
    public final void a(y45 y45Var, Object obj) {
        String string;
        String string2;
        String string3;
        byte b = this.e;
        boolean z = this.g;
        String str = this.f;
        switch (b) {
            case 0:
                if (obj != null && (string = obj.toString()) != null) {
                    y45Var.a(str, string, z);
                }
                break;
            case 1:
                if (obj != null && (string2 = obj.toString()) != null) {
                    y45Var.b(str, string2, z);
                }
                break;
            default:
                if (obj != null && (string3 = obj.toString()) != null) {
                    y45Var.d(str, string3, z);
                }
                break;
        }
    }
}
