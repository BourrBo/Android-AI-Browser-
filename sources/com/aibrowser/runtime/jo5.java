package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jo5 extends go5 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jo5(byte b) {
        super((byte) 1);
        this.c = b;
    }

    @Override // com.aibrowser.runtime.go5, com.aibrowser.runtime.s64
    public final String b() {
        switch (this.c) {
            case 0:
                return "SCN";
            case 1:
                return "K";
            case 2:
                return "G";
            default:
                return "RG";
        }
    }

    @Override // com.aibrowser.runtime.go5, com.aibrowser.runtime.s64
    public void c(p64 p64Var, List list) throws gp3 {
        switch (this.c) {
            case 1:
                this.a.g().q = this.a.e.e(ci0.g1, false);
                super.c(p64Var, list);
                break;
            case 2:
                this.a.g().q = this.a.e.e(ci0.h1, false);
                super.c(p64Var, list);
                break;
            case 3:
                this.a.g().q = this.a.e.e(ci0.j1, false);
                super.c(p64Var, list);
                break;
            default:
                super.c(p64Var, list);
                break;
        }
    }
}
