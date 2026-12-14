package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class do1 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public int d;

    public do1(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                break;
            default:
                this.b = 0;
                this.c = 0;
                this.d = 0;
                break;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return String.format("RangeRecord[startGlyphID=%d,endGlyphID=%d,startCoverageIndex=%d]", Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d));
            default:
                return super.toString();
        }
    }
}
