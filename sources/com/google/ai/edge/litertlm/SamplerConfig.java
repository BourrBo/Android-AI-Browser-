package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.gt2;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.ps4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/google/ai/edge/litertlm/SamplerConfig;", "", "topK", "", "topP", "", "temperature", "seed", "<init>", "(IDDI)V", "getTopK", "()I", "getTopP", "()D", "getTemperature", "getSeed", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class SamplerConfig {
    private final int seed;
    private final double temperature;
    private final int topK;
    private final double topP;

    public SamplerConfig(int i, double d, double d2, int i2) {
        this.topK = i;
        this.topP = d;
        this.temperature = d2;
        this.seed = i2;
        if (i <= 0) {
            lw.e(ps4.i("topK should be positive, but got ", i, "."));
            throw null;
        }
        if (d < 0.0d || d > 1.0d) {
            throw new IllegalArgumentException(("topP should between 0 and 1 inclusively, but got " + d + ".").toString());
        }
        if (d2 >= 0.0d) {
            return;
        }
        throw new IllegalArgumentException(("temperature should be non-negative, but got " + d2 + ".").toString());
    }

    public static /* synthetic */ SamplerConfig copy$default(SamplerConfig samplerConfig, int i, double d, double d2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = samplerConfig.topK;
        }
        if ((i3 & 2) != 0) {
            d = samplerConfig.topP;
        }
        if ((i3 & 4) != 0) {
            d2 = samplerConfig.temperature;
        }
        if ((i3 & 8) != 0) {
            i2 = samplerConfig.seed;
        }
        int i4 = i2;
        return samplerConfig.copy(i, d, d2, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTopK() {
        return this.topK;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getTopP() {
        return this.topP;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTemperature() {
        return this.temperature;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSeed() {
        return this.seed;
    }

    public final SamplerConfig copy(int topK, double topP, double temperature, int seed) {
        return new SamplerConfig(topK, topP, temperature, seed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SamplerConfig)) {
            return false;
        }
        SamplerConfig samplerConfig = (SamplerConfig) other;
        return this.topK == samplerConfig.topK && Double.compare(this.topP, samplerConfig.topP) == 0 && Double.compare(this.temperature, samplerConfig.temperature) == 0 && this.seed == samplerConfig.seed;
    }

    public final int getSeed() {
        return this.seed;
    }

    public final double getTemperature() {
        return this.temperature;
    }

    public final int getTopK() {
        return this.topK;
    }

    public final double getTopP() {
        return this.topP;
    }

    public int hashCode() {
        return Integer.hashCode(this.seed) + ((Double.hashCode(this.temperature) + ((Double.hashCode(this.topP) + (Integer.hashCode(this.topK) * 31)) * 31)) * 31);
    }

    public String toString() {
        int i = this.topK;
        double d = this.topP;
        double d2 = this.temperature;
        int i2 = this.seed;
        StringBuilder sb = new StringBuilder("SamplerConfig(topK=");
        sb.append(i);
        sb.append(", topP=");
        sb.append(d);
        sb.append(", temperature=");
        sb.append(d2);
        sb.append(", seed=");
        return gt2.k(sb, i2, ")");
    }

    public /* synthetic */ SamplerConfig(int i, double d, double d2, int i2, int i3, ea1 ea1Var) {
        this(i, d, d2, (i3 & 8) != 0 ? 0 : i2);
    }
}
