package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vr5 extends kq3 implements z53, km5 {
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public long I;
    public bq5 J;
    public boolean K;
    public long L;
    public long M;
    public int N;
    public int O;
    public g50 P;
    public k53 Q;
    public cl5 R;
    public float y;
    public float z;

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        if (this.K) {
            sm5.o(um5Var, this.J);
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        um4 um4VarF = vl3Var.F(j);
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new i50(um4VarF, this, (byte) 12));
    }

    @Override // com.aibrowser.runtime.km5
    public final boolean k() {
        return false;
    }

    public final String toString() {
        float f = this.y;
        float f2 = this.z;
        float f3 = this.A;
        float f4 = this.B;
        float f5 = this.C;
        float f6 = this.D;
        float f7 = this.E;
        float f8 = this.F;
        float f9 = this.G;
        float f10 = this.H;
        String strB = wf6.b(this.I);
        bq5 bq5Var = this.J;
        boolean z = this.K;
        String strH = ps0.h(this.L);
        String strH2 = ps0.h(this.M);
        String strI = ps4.i("CompositingStrategy(value=", this.N, ")");
        String strK0 = ds3.k0(this.O);
        g50 g50Var = this.P;
        k53 k53Var = this.Q;
        StringBuilder sbO = ps4.o("SimpleGraphicsLayerModifier(scaleX=", f, ", scaleY=", f2, ", alpha = ");
        sbO.append(f3);
        sbO.append(", translationX=");
        sbO.append(f4);
        sbO.append(", translationY=");
        sbO.append(f5);
        sbO.append(", shadowElevation=");
        sbO.append(f6);
        sbO.append(", rotationX=");
        sbO.append(f7);
        sbO.append(", rotationY=");
        sbO.append(f8);
        sbO.append(", rotationZ=");
        sbO.append(f9);
        sbO.append(", cameraDistance=");
        sbO.append(f10);
        sbO.append(", transformOrigin=");
        sbO.append(strB);
        sbO.append(", shape=");
        sbO.append(bq5Var);
        sbO.append(", clip=");
        sbO.append(z);
        sbO.append(", renderEffect=null, ambientShadowColor=");
        sbO.append(strH);
        sbO.append(", spotShadowColor=");
        l8.o(sbO, strH2, ", compositingStrategy=", strI, ", blendMode=");
        sbO.append(strK0);
        sbO.append(", colorFilter=");
        sbO.append(g50Var);
        sbO.append("outsets=");
        sbO.append(k53Var);
        sbO.append(")");
        return sbO.toString();
    }
}
