package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lk7 implements op6 {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public ay1 d;
    public final s14 e;

    public /* synthetic */ lk7(s14 s14Var, byte b) {
        this.a = b;
        this.e = s14Var;
    }

    @Override // com.aibrowser.runtime.op6
    public final op6 b(String str) {
        byte b = this.a;
        s14 s14Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new er1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((bk7) s14Var).b(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new er1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ek7) s14Var).b(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new er1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qq7) s14Var).b(this.d, str, this.c);
                return this;
        }
    }

    @Override // com.aibrowser.runtime.op6
    public final op6 c(boolean z) {
        byte b = this.a;
        s14 s14Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new er1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((bk7) s14Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new er1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ek7) s14Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new er1("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qq7) s14Var).c(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
