package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ix;
import com.aibrowser.runtime.js0;
import com.aibrowser.runtime.lw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\tJ'\u0010\u0014\u001a\u00020\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/google/ai/edge/litertlm/EmbeddingEngine;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/google/ai/edge/litertlm/EmbeddingEngineConfig;", "config", "<init>", "(Lcom/google/ai/edge/litertlm/EmbeddingEngineConfig;)V", "Lcom/aibrowser/runtime/nm6;", "checkInitialized", "()V", "", "isInitialized", "()Z", "initialize", "", "Lcom/google/ai/edge/litertlm/InputData;", "contents", "Lcom/google/ai/edge/litertlm/EmbeddingOptions;", "options", "Lcom/google/ai/edge/litertlm/EmbeddingResponse;", "computeEmbedding", "(Ljava/util/List;Lcom/google/ai/edge/litertlm/EmbeddingOptions;)Lcom/google/ai/edge/litertlm/EmbeddingResponse;", "contentsBatch", "computeEmbeddingBatch", "(Ljava/util/List;Lcom/google/ai/edge/litertlm/EmbeddingOptions;)Ljava/util/List;", "close", "Lcom/google/ai/edge/litertlm/EmbeddingEngineConfig;", "getConfig", "()Lcom/google/ai/edge/litertlm/EmbeddingEngineConfig;", "", "lock", "Ljava/lang/Object;", "", "handle", "Ljava/lang/Long;", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class EmbeddingEngine implements AutoCloseable {
    private final EmbeddingEngineConfig config;
    private volatile Long handle;
    private final Object lock;

    public EmbeddingEngine(EmbeddingEngineConfig embeddingEngineConfig) {
        embeddingEngineConfig.getClass();
        this.config = embeddingEngineConfig;
        this.lock = new Object();
    }

    private final void checkInitialized() {
        if (isInitialized()) {
            return;
        }
        lw.r("EmbeddingEngine is not initialized.");
    }

    public static /* synthetic */ EmbeddingResponse computeEmbedding$default(EmbeddingEngine embeddingEngine, List list, EmbeddingOptions embeddingOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            embeddingOptions = new EmbeddingOptions(null, null, null, null, 15, null);
        }
        return embeddingEngine.computeEmbedding(list, embeddingOptions);
    }

    public static /* synthetic */ List computeEmbeddingBatch$default(EmbeddingEngine embeddingEngine, List list, EmbeddingOptions embeddingOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            embeddingOptions = new EmbeddingOptions(null, null, null, null, 15, null);
        }
        return embeddingEngine.computeEmbeddingBatch(list, embeddingOptions);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            checkInitialized();
            LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
            Long l = this.handle;
            l.getClass();
            liteRtLmJni.nativeDeleteEmbeddingEngine(l.longValue());
            this.handle = null;
        }
    }

    public final EmbeddingResponse computeEmbedding(List<? extends InputData> contents, EmbeddingOptions options) {
        EmbeddingResponse embeddingResponseNativeComputeEmbedding;
        contents.getClass();
        options.getClass();
        synchronized (this.lock) {
            checkInitialized();
            LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
            Long l = this.handle;
            l.getClass();
            embeddingResponseNativeComputeEmbedding = liteRtLmJni.nativeComputeEmbedding(l.longValue(), (InputData[]) contents.toArray(new InputData[0]), options.getNormalize(), options.getInsertSpecialTokens(), options.getOutputSize(), options.getVisionTokensPerImage());
        }
        return embeddingResponseNativeComputeEmbedding;
    }

    public final List<EmbeddingResponse> computeEmbeddingBatch(List<? extends List<? extends InputData>> contentsBatch, EmbeddingOptions options) {
        List<EmbeddingResponse> listD1;
        contentsBatch.getClass();
        options.getClass();
        synchronized (this.lock) {
            try {
                checkInitialized();
                ArrayList arrayList = new ArrayList(js0.p0(contentsBatch, 10));
                Iterator<T> it = contentsBatch.iterator();
                while (it.hasNext()) {
                    arrayList.add((InputData[]) ((List) it.next()).toArray(new InputData[0]));
                }
                InputData[][] inputDataArr = (InputData[][]) arrayList.toArray(new InputData[0][]);
                LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
                Long l = this.handle;
                l.getClass();
                listD1 = ix.d1(liteRtLmJni.nativeComputeEmbeddingBatch(l.longValue(), inputDataArr, options.getNormalize(), options.getInsertSpecialTokens(), options.getOutputSize(), options.getVisionTokensPerImage()));
            } catch (Throwable th) {
                throw th;
            }
        }
        return listD1;
    }

    public final EmbeddingEngineConfig getConfig() {
        return this.config;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    /* JADX WARN: Code duplicated, block: B:35:0x005c  */
    public final void initialize() {
        int iIntValue;
        int iIntValue2;
        String name;
        String name2;
        String nativeLibraryDir;
        String nativeLibraryDir2;
        String nativeLibraryDir3;
        String str;
        String str2;
        int iIntValue3;
        Integer threadCount;
        Integer threadCount2;
        synchronized (this.lock) {
            try {
                if (isInitialized()) {
                    throw new IllegalStateException("EmbeddingEngine is already initialized.");
                }
                Backend backend = this.config.getBackend();
                Backend.CPU cpu = backend instanceof Backend.CPU ? (Backend.CPU) backend : null;
                if (cpu == null || (threadCount2 = cpu.getThreadCount()) == null) {
                    iIntValue = -1;
                } else {
                    if (threadCount2.intValue() <= 0) {
                        threadCount2 = null;
                    }
                    if (threadCount2 != null) {
                        iIntValue = threadCount2.intValue();
                    } else {
                        iIntValue = -1;
                    }
                }
                Backend audioBackend = this.config.getAudioBackend();
                Backend.CPU cpu2 = audioBackend instanceof Backend.CPU ? (Backend.CPU) audioBackend : null;
                if (cpu2 == null || (threadCount = cpu2.getThreadCount()) == null) {
                    iIntValue2 = -1;
                } else {
                    if (threadCount.intValue() <= 0) {
                        threadCount = null;
                    }
                    if (threadCount != null) {
                        iIntValue2 = threadCount.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                }
                LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
                Integer modelFd = this.config.getModelFd();
                int iIntValue4 = modelFd != null ? modelFd.intValue() : -1;
                String modelPath = this.config.getModelPath();
                if (modelPath == null) {
                    modelPath = "";
                }
                String name3 = this.config.getBackend().getName();
                Backend visionBackend = this.config.getVisionBackend();
                if (visionBackend == null || (name = visionBackend.getName()) == null) {
                    name = "";
                }
                Backend audioBackend2 = this.config.getAudioBackend();
                if (audioBackend2 == null || (name2 = audioBackend2.getName()) == null) {
                    name2 = "";
                }
                String cacheDir = this.config.getCacheDir();
                if (cacheDir == null) {
                    cacheDir = "";
                }
                Backend backend2 = this.config.getBackend();
                Backend.NPU npu = backend2 instanceof Backend.NPU ? (Backend.NPU) backend2 : null;
                if (npu == null || (nativeLibraryDir = npu.getNativeLibraryDir()) == null) {
                    nativeLibraryDir = "";
                }
                Backend visionBackend2 = this.config.getVisionBackend();
                Backend.NPU npu2 = visionBackend2 instanceof Backend.NPU ? (Backend.NPU) visionBackend2 : null;
                if (npu2 == null || (nativeLibraryDir2 = npu2.getNativeLibraryDir()) == null) {
                    nativeLibraryDir2 = "";
                }
                Backend audioBackend3 = this.config.getAudioBackend();
                Backend.NPU npu3 = audioBackend3 instanceof Backend.NPU ? (Backend.NPU) audioBackend3 : null;
                if (npu3 == null || (nativeLibraryDir3 = npu3.getNativeLibraryDir()) == null) {
                    nativeLibraryDir3 = "";
                }
                Integer maxInputLength = this.config.getMaxInputLength();
                int iIntValue5 = maxInputLength != null ? maxInputLength.intValue() : -1;
                Integer visionTokensPerImage = this.config.getVisionTokensPerImage();
                if (visionTokensPerImage != null) {
                    iIntValue3 = visionTokensPerImage.intValue();
                    str = nativeLibraryDir;
                    str2 = nativeLibraryDir2;
                } else {
                    str = nativeLibraryDir;
                    str2 = nativeLibraryDir2;
                    iIntValue3 = -1;
                }
                this.handle = Long.valueOf(liteRtLmJni.nativeCreateEmbeddingEngine(iIntValue4, modelPath, name3, name, name2, cacheDir, str, str2, nativeLibraryDir3, iIntValue, iIntValue2, iIntValue5, iIntValue3));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isInitialized() {
        return this.handle != null;
    }

    public final EmbeddingResponse computeEmbedding(List<? extends InputData> list) {
        list.getClass();
        return computeEmbedding$default(this, list, null, 2, null);
    }

    public final List<EmbeddingResponse> computeEmbeddingBatch(List<? extends List<? extends InputData>> list) {
        list.getClass();
        return computeEmbeddingBatch$default(this, list, null, 2, null);
    }
}
