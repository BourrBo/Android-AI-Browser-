package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.qt2;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \"2\u00060\u0001j\u0002`\u0002:\u0001\"B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/google/ai/edge/litertlm/Engine;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/google/ai/edge/litertlm/EngineConfig;", "engineConfig", "<init>", "(Lcom/google/ai/edge/litertlm/EngineConfig;)V", "Lcom/aibrowser/runtime/nm6;", "checkInitialized", "()V", "", "isInitialized", "()Z", "initialize", "close", "Lcom/google/ai/edge/litertlm/ConversationConfig;", "conversationConfig", "Lcom/google/ai/edge/litertlm/Conversation;", "createConversation", "(Lcom/google/ai/edge/litertlm/ConversationConfig;)Lcom/google/ai/edge/litertlm/Conversation;", "Lcom/google/ai/edge/litertlm/SessionConfig;", "sessionConfig", "Lcom/google/ai/edge/litertlm/Session;", "createSession", "(Lcom/google/ai/edge/litertlm/SessionConfig;)Lcom/google/ai/edge/litertlm/Session;", "Lcom/google/ai/edge/litertlm/EngineConfig;", "getEngineConfig", "()Lcom/google/ai/edge/litertlm/EngineConfig;", "", "lock", "Ljava/lang/Object;", "", "handle", "Ljava/lang/Long;", "Companion", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class Engine implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final EngineConfig engineConfig;
    private volatile Long handle;
    private final Object lock;

    public Engine(EngineConfig engineConfig) {
        engineConfig.getClass();
        this.engineConfig = engineConfig;
        this.lock = new Object();
    }

    private final void checkInitialized() {
        if (isInitialized()) {
            return;
        }
        lw.r("Engine is not initialized.");
    }

    public static /* synthetic */ Conversation createConversation$default(Engine engine, ConversationConfig conversationConfig, int i, Object obj) {
        ConversationConfig conversationConfig2;
        if ((i & 1) != 0) {
            conversationConfig2 = new ConversationConfig(null, null, null, null, false, null, null, null, false, null, null, false, 4095, null);
        } else {
            conversationConfig2 = conversationConfig;
        }
        return engine.createConversation(conversationConfig2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Session createSession$default(Engine engine, SessionConfig sessionConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            sessionConfig = new SessionConfig(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
        return engine.createSession(sessionConfig);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            checkInitialized();
            LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
            Long l = this.handle;
            l.getClass();
            liteRtLmJni.nativeDeleteEngine(l.longValue());
            this.handle = null;
        }
    }

    public final Conversation createConversation(ConversationConfig conversationConfig) {
        qt2 qt2Var;
        Conversation conversation;
        conversationConfig.getClass();
        synchronized (this.lock) {
            try {
                checkInitialized();
                ToolManager toolManager = new ToolManager(conversationConfig.getTools());
                qt2 qt2Var2 = new qt2();
                Contents systemInstruction = conversationConfig.getSystemInstruction();
                if (systemInstruction != null) {
                    qt2Var2.c(new Message(Role.SYSTEM, systemInstruction, null, null, 12, null).toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android());
                }
                Iterator<Message> it = conversationConfig.getInitialMessages().iterator();
                while (it.hasNext()) {
                    qt2Var2.c(it.next().toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android());
                }
                List<Channel> channels = conversationConfig.getChannels();
                if (channels != null) {
                    qt2Var = new qt2();
                    Iterator<Channel> it2 = channels.iterator();
                    while (it2.hasNext()) {
                        qt2Var.c(it2.next().toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android());
                    }
                } else {
                    qt2Var = null;
                }
                LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
                Long l = this.handle;
                l.getClass();
                long jLongValue = l.longValue();
                SamplerConfig samplerConfig = conversationConfig.getSamplerConfig();
                String string = qt2Var2.toString();
                String string2 = toolManager.getToolsDescription().toString();
                String string3 = qt2Var != null ? qt2Var.toString() : null;
                String string4 = JsonConvertersKt.toJsonObject(conversationConfig.getExtraContext()).toString();
                ExperimentalFlags experimentalFlags = ExperimentalFlags.INSTANCE;
                boolean enableConversationConstrainedDecoding = experimentalFlags.getEnableConversationConstrainedDecoding();
                Boolean filterChannelContentFromKvCache = experimentalFlags.getFilterChannelContentFromKvCache();
                String overwritePromptTemplate = experimentalFlags.getOverwritePromptTemplate();
                LoraConfig loraConfig = conversationConfig.getLoraConfig();
                String loraPath = loraConfig != null ? loraConfig.getLoraPath() : null;
                LoraConfig loraConfig2 = conversationConfig.getLoraConfig();
                String audioLoraPath = loraConfig2 != null ? loraConfig2.getAudioLoraPath() : null;
                boolean prefillPrefaceOnInit = conversationConfig.getPrefillPrefaceOnInit();
                Integer maxOutputToken = conversationConfig.getMaxOutputToken();
                conversation = new Conversation(liteRtLmJni.nativeCreateConversation(jLongValue, samplerConfig, string, string2, string3, string4, enableConversationConstrainedDecoding, filterChannelContentFromKvCache, overwritePromptTemplate, loraPath, audioLoraPath, prefillPrefaceOnInit, maxOutputToken != null ? maxOutputToken.intValue() : -1, conversationConfig.getThinkingConfig(), conversationConfig.getEnableResponseFormat()), toolManager, conversationConfig.getAutomaticToolCalling(), conversationConfig.getEnableResponseFormat());
            } catch (Throwable th) {
                throw th;
            }
        }
        return conversation;
    }

    public final Session createSession(SessionConfig sessionConfig) {
        Session session;
        sessionConfig.getClass();
        synchronized (this.lock) {
            try {
                checkInitialized();
                LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
                Long l = this.handle;
                l.getClass();
                long jLongValue = l.longValue();
                SamplerConfig samplerConfig = sessionConfig.getSamplerConfig();
                LoraConfig loraConfig = sessionConfig.getLoraConfig();
                String loraPath = loraConfig != null ? loraConfig.getLoraPath() : null;
                LoraConfig loraConfig2 = sessionConfig.getLoraConfig();
                session = new Session(liteRtLmJni.nativeCreateSession(jLongValue, samplerConfig, loraPath, loraConfig2 != null ? loraConfig2.getAudioLoraPath() : null));
            } catch (Throwable th) {
                throw th;
            }
        }
        return session;
    }

    public final EngineConfig getEngineConfig() {
        return this.engineConfig;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0037  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    public final void initialize() {
        int i;
        int i2;
        int i3;
        String name;
        String name2;
        String nativeLibraryDir;
        String nativeLibraryDir2;
        String nativeLibraryDir3;
        synchronized (this.lock) {
            try {
                if (isInitialized()) {
                    throw new IllegalStateException("Engine is already initialized.");
                }
                Backend backend = this.engineConfig.getBackend();
                Backend.CPU cpu = backend instanceof Backend.CPU ? (Backend.CPU) backend : null;
                if (cpu == null) {
                    i = -1;
                } else {
                    Integer threadCount = cpu.getThreadCount();
                    if (threadCount == null) {
                        threadCount = cpu.getNumOfThreads();
                    }
                    if (threadCount != null) {
                        int iIntValue = threadCount.intValue();
                        if (iIntValue <= 0) {
                            iIntValue = -1;
                        }
                        i = iIntValue;
                    } else {
                        i = -1;
                    }
                }
                Backend audioBackend = this.engineConfig.getAudioBackend();
                Backend.CPU cpu2 = audioBackend instanceof Backend.CPU ? (Backend.CPU) audioBackend : null;
                if (cpu2 == null) {
                    i2 = -1;
                    i3 = -1;
                } else {
                    Integer threadCount2 = cpu2.getThreadCount();
                    if (threadCount2 == null) {
                        threadCount2 = cpu2.getNumOfThreads();
                    }
                    if (threadCount2 != null) {
                        int iIntValue2 = threadCount2.intValue();
                        if (iIntValue2 <= 0) {
                            iIntValue2 = -1;
                        }
                        i3 = iIntValue2;
                        i2 = -1;
                    } else {
                        i2 = -1;
                        i3 = -1;
                    }
                }
                LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
                String modelPath = this.engineConfig.getModelPath();
                String name3 = this.engineConfig.getBackend().getName();
                Backend visionBackend = this.engineConfig.getVisionBackend();
                if (visionBackend == null || (name = visionBackend.getName()) == null) {
                    name = "";
                }
                Backend audioBackend2 = this.engineConfig.getAudioBackend();
                if (audioBackend2 == null || (name2 = audioBackend2.getName()) == null) {
                    name2 = "";
                }
                Integer maxNumTokens = this.engineConfig.getMaxNumTokens();
                int iIntValue3 = maxNumTokens != null ? maxNumTokens.intValue() : i2;
                Integer maxNumImages = this.engineConfig.getMaxNumImages();
                int iIntValue4 = maxNumImages != null ? maxNumImages.intValue() : i2;
                String cacheDir = this.engineConfig.getCacheDir();
                if (cacheDir == null) {
                    cacheDir = "";
                }
                ExperimentalFlags experimentalFlags = ExperimentalFlags.INSTANCE;
                String str = name;
                String str2 = name2;
                int i4 = iIntValue3;
                int i5 = iIntValue4;
                String str3 = cacheDir;
                boolean enableBenchmark = experimentalFlags.getEnableBenchmark();
                Boolean enableSpeculativeDecoding = experimentalFlags.getEnableSpeculativeDecoding();
                Backend backend2 = this.engineConfig.getBackend();
                Backend.NPU npu = backend2 instanceof Backend.NPU ? (Backend.NPU) backend2 : null;
                if (npu == null || (nativeLibraryDir = npu.getNativeLibraryDir()) == null) {
                    nativeLibraryDir = "";
                }
                Backend visionBackend2 = this.engineConfig.getVisionBackend();
                Backend.NPU npu2 = visionBackend2 instanceof Backend.NPU ? (Backend.NPU) visionBackend2 : null;
                if (npu2 == null || (nativeLibraryDir2 = npu2.getNativeLibraryDir()) == null) {
                    nativeLibraryDir2 = "";
                }
                Backend audioBackend3 = this.engineConfig.getAudioBackend();
                String str4 = nativeLibraryDir;
                Backend.NPU npu3 = audioBackend3 instanceof Backend.NPU ? (Backend.NPU) audioBackend3 : null;
                if (npu3 == null || (nativeLibraryDir3 = npu3.getNativeLibraryDir()) == null) {
                    nativeLibraryDir3 = "";
                }
                String str5 = nativeLibraryDir3;
                Integer visualTokenBudget = experimentalFlags.getVisualTokenBudget();
                this.handle = Long.valueOf(liteRtLmJni.nativeCreateEngine(modelPath, name3, str, str2, i4, i5, str3, enableBenchmark, enableSpeculativeDecoding, str4, nativeLibraryDir2, str5, i, i3, visualTokenBudget != null ? visualTokenBudget.intValue() : -1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isInitialized() {
        return this.handle != null;
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/google/ai/edge/litertlm/Engine$Companion;", "", "<init>", "()V", "Lcom/google/ai/edge/litertlm/LogSeverity;", "level", "Lcom/aibrowser/runtime/nm6;", "setNativeMinLogSeverity", "(Lcom/google/ai/edge/litertlm/LogSeverity;)V", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(ea1 ea1Var) {
            this();
        }

        public final void setNativeMinLogSeverity(LogSeverity level) {
            level.getClass();
            LiteRtLmJni.INSTANCE.nativeSetMinLogSeverity(level.getSeverity());
        }

        private Companion() {
        }
    }
}
