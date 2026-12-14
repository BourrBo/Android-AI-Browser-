package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.l8;
import com.aibrowser.runtime.ps4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/google/ai/edge/litertlm/SamplerParameters;", "", "type", "", "temperature", "", "topK", "topP", "<init>", "(IFIF)V", "getType", "()I", "getTemperature", "()F", "getTopK", "getTopP", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class SamplerParameters {
    private final float temperature;
    private final int topK;
    private final float topP;
    private final int type;

    public SamplerParameters(int i, float f, int i2, float f2) {
        this.type = i;
        this.temperature = f;
        this.topK = i2;
        this.topP = f2;
    }

    public static /* synthetic */ SamplerParameters copy$default(SamplerParameters samplerParameters, int i, float f, int i2, float f2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = samplerParameters.type;
        }
        if ((i3 & 2) != 0) {
            f = samplerParameters.temperature;
        }
        if ((i3 & 4) != 0) {
            i2 = samplerParameters.topK;
        }
        if ((i3 & 8) != 0) {
            f2 = samplerParameters.topP;
        }
        return samplerParameters.copy(i, f, i2, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTemperature() {
        return this.temperature;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTopK() {
        return this.topK;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTopP() {
        return this.topP;
    }

    public final SamplerParameters copy(int type, float temperature, int topK, float topP) {
        return new SamplerParameters(type, temperature, topK, topP);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SamplerParameters)) {
            return false;
        }
        SamplerParameters samplerParameters = (SamplerParameters) other;
        return this.type == samplerParameters.type && Float.compare(this.temperature, samplerParameters.temperature) == 0 && this.topK == samplerParameters.topK && Float.compare(this.topP, samplerParameters.topP) == 0;
    }

    public final float getTemperature() {
        return this.temperature;
    }

    public final int getTopK() {
        return this.topK;
    }

    public final float getTopP() {
        return this.topP;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Float.hashCode(this.topP) + ps4.b(this.topK, l8.b(this.temperature, Integer.hashCode(this.type) * 31, 31), 31);
    }

    public String toString() {
        return "SamplerParameters(type=" + this.type + ", temperature=" + this.temperature + ", topK=" + this.topK + ", topP=" + this.topP + ")";
    }
}
