/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceStreamManager
 *  com.facebook.business.audience.infra.AudienceStreamResponseStatus
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.managers.impls;

import com.facebook.business.audience.daos.interfaces.AudienceDao;
import com.facebook.business.audience.daos.interfaces.AudienceRuleDao;
import com.facebook.business.audience.dos.AudienceDataDO;
import com.facebook.business.audience.dos.AudienceRecordDO;
import com.facebook.business.audience.dos.AudienceRuleDO;
import com.facebook.business.audience.infra.AudienceStreamManager;
import com.facebook.business.audience.infra.AudienceStreamResponseStatus;
import com.facebook.business.audience.managers.impls.AudienceIngestionHelper;
import com.facebook.business.audience.managers.impls.AudienceRuleManagerImpl;
import com.facebook.business.audience.managers.impls.AudienceRuleMatcher;
import com.facebook.business.audience.managers.interfaces.AudienceRuleManager;
import com.facebook.business.audience.mapping.AudienceDataObjectMapper;
import java.util.ArrayDeque;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0002J&\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/audience/managers/impls/AudienceRuleManagerImpl;", "Lcom/facebook/business/audience/managers/interfaces/AudienceRuleManager;", "dataObjectMapper", "Lcom/facebook/business/audience/mapping/AudienceDataObjectMapper;", "audienceDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceDao;", "audienceRuleDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceRuleDao;", "ruleMatcher", "Lcom/facebook/business/audience/managers/impls/AudienceRuleMatcher;", "audienceStreamManager", "Lcom/facebook/business/audience/infra/AudienceStreamManager;", "audienceIngestionHelper", "Lcom/facebook/business/audience/managers/impls/AudienceIngestionHelper;", "(Lcom/facebook/business/audience/mapping/AudienceDataObjectMapper;Lcom/facebook/business/audience/daos/interfaces/AudienceDao;Lcom/facebook/business/audience/daos/interfaces/AudienceRuleDao;Lcom/facebook/business/audience/managers/impls/AudienceRuleMatcher;Lcom/facebook/business/audience/infra/AudienceStreamManager;Lcom/facebook/business/audience/managers/impls/AudienceIngestionHelper;)V", "audienceCache", "Ljava/util/ArrayDeque;", "", "logger", "Lmu/KLogger;", "onAudiencesUpdate", "", "storeId", "audiences", "", "Lcom/facebook/business/audience/dos/AudienceDataDO;", "processAudienceIngestion", "processAudienceUpdate", "rule", "Lcom/facebook/business/audience/dos/AudienceRuleDO;", "Companion", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceRuleManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceRuleManagerImpl.kt\ncom/facebook/business/audience/managers/impls/AudienceRuleManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1863#2,2:123\n1863#2,2:125\n1#3:127\n*S KotlinDebug\n*F\n+ 1 AudienceRuleManagerImpl.kt\ncom/facebook/business/audience/managers/impls/AudienceRuleManagerImpl\n*L\n41#1:123,2\n73#1:125,2\n*E\n"})
public final class AudienceRuleManagerImpl
implements AudienceRuleManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceDataObjectMapper dataObjectMapper;
    @NotNull
    private final AudienceDao audienceDao;
    @NotNull
    private final AudienceRuleDao audienceRuleDao;
    @NotNull
    private final AudienceRuleMatcher ruleMatcher;
    @NotNull
    private final AudienceStreamManager audienceStreamManager;
    @NotNull
    private final AudienceIngestionHelper audienceIngestionHelper;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final ArrayDeque<String> audienceCache;
    private static final int AUDIENCE_CACHE_SIZE = 100000;
    private static final int MIN_BATCH_SIZE = 2;
    private static final int MAX_BATCH_SIZE = 900;

    @Inject
    public AudienceRuleManagerImpl(@NotNull AudienceDataObjectMapper dataObjectMapper, @NotNull AudienceDao audienceDao, @NotNull AudienceRuleDao audienceRuleDao, @NotNull AudienceRuleMatcher ruleMatcher, @NotNull AudienceStreamManager audienceStreamManager, @NotNull AudienceIngestionHelper audienceIngestionHelper) {
        Intrinsics.checkNotNullParameter((Object)dataObjectMapper, (String)"dataObjectMapper");
        Intrinsics.checkNotNullParameter((Object)audienceDao, (String)"audienceDao");
        Intrinsics.checkNotNullParameter((Object)audienceRuleDao, (String)"audienceRuleDao");
        Intrinsics.checkNotNullParameter((Object)ruleMatcher, (String)"ruleMatcher");
        Intrinsics.checkNotNullParameter((Object)audienceStreamManager, (String)"audienceStreamManager");
        Intrinsics.checkNotNullParameter((Object)audienceIngestionHelper, (String)"audienceIngestionHelper");
        this.dataObjectMapper = dataObjectMapper;
        this.audienceDao = audienceDao;
        this.audienceRuleDao = audienceRuleDao;
        this.ruleMatcher = ruleMatcher;
        this.audienceStreamManager = audienceStreamManager;
        this.audienceIngestionHelper = audienceIngestionHelper;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.audienceCache = new ArrayDeque();
    }

    @Override
    public void onAudiencesUpdate(@NotNull String storeId, @NotNull List<AudienceDataDO> audiences) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter(audiences, (String)"audiences");
        List<AudienceRuleDO> ruleList = this.audienceRuleDao.findAllByStoreId(storeId);
        Iterable $this$forEach$iv = ruleList;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            AudienceRuleDO rule = (AudienceRuleDO)element$iv;
            boolean bl = false;
            CharSequence charSequence = rule.getId();
            if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
                this.logger.warn((Function0)new Function0<Object>(rule){
                    final /* synthetic */ AudienceRuleDO $rule;
                    {
                        this.$rule = $rule;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Invalid AudienceRuleDO ID: " + this.$rule.getId();
                    }
                });
                continue;
            }
            this.processAudienceUpdate(storeId, rule, audiences);
        }
    }

    private final void processAudienceUpdate(String storeId, AudienceRuleDO rule, List<AudienceDataDO> audiences) {
        Iterable $this$forEach$iv = audiences;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            AudienceDataDO audience = (AudienceDataDO)element$iv;
            boolean bl = false;
            AudienceRecordDO incoming = AudienceDataObjectMapper.toPersistenceRecordEntity$default(this.dataObjectMapper, audience, null, 2, null);
            if (!AudienceRuleMatcher.isMatchedByRule$default(this.ruleMatcher, rule, incoming, null, 4, null) || rule.getId() == null) continue;
            if (this.audienceCache.size() >= 100000) {
                this.logger.warn((Function0)processAudienceUpdate.1.1.INSTANCE);
                this.audienceCache.removeFirst();
            }
            this.audienceCache.add(this.audienceIngestionHelper.stringifyAudienceJson(storeId, rule.getId(), incoming));
            this.processAudienceIngestion();
        }
    }

    private final void processAudienceIngestion() {
        if (this.audienceCache.size() >= 2) {
            int currentCacheSize = this.audienceCache.size();
            int batchSize = Math.min(900, currentCacheSize);
            List audienceBatch = CollectionsKt.take((Iterable)this.audienceCache, (int)batchSize);
            Ref.ObjectRef ingestionResult = new Ref.ObjectRef();
            BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Ref.ObjectRef<AudienceStreamResponseStatus>)ingestionResult, this, (List<String>)audienceBatch, null){
                Object L$0;
                int label;
                final /* synthetic */ Ref.ObjectRef<AudienceStreamResponseStatus> $ingestionResult;
                final /* synthetic */ AudienceRuleManagerImpl this$0;
                final /* synthetic */ List<String> $audienceBatch;
                {
                    this.$ingestionResult = $ingestionResult;
                    this.this$0 = $receiver;
                    this.$audienceBatch = $audienceBatch;
                    super(2, $completion);
                }

                /*
                 * Unable to fully structure code
                 */
                public final Object invokeSuspend(Object var1_1) {
                    var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)var1_1);
                            this.L$0 = var2_3 = this.$ingestionResult;
                            this.label = 1;
                            v0 = AudienceRuleManagerImpl.access$getAudienceStreamManager$p(this.this$0).ingestAudience(AudienceRuleManagerImpl.access$getAudienceIngestionHelper$p(this.this$0).combineAudienceList(this.$audienceBatch), (Continuation)this);
                            if (v0 == var3_2) {
                                return var3_2;
                            }
                            ** GOTO lbl15
                        }
                        case 1: {
                            var2_3 = (Ref.ObjectRef<AudienceStreamResponseStatus>)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl15:
                            // 2 sources

                            var2_3.element = v0;
                            return Unit.INSTANCE;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                }

                public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
            if (ingestionResult.element == AudienceStreamResponseStatus.SUCCESS) {
                int n = 0;
                while (n < batchSize) {
                    int it = n++;
                    boolean bl = false;
                    this.audienceCache.removeFirst();
                }
            }
        }
    }

    public static final /* synthetic */ AudienceStreamManager access$getAudienceStreamManager$p(AudienceRuleManagerImpl $this) {
        return $this.audienceStreamManager;
    }

    public static final /* synthetic */ AudienceIngestionHelper access$getAudienceIngestionHelper$p(AudienceRuleManagerImpl $this) {
        return $this.audienceIngestionHelper;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/audience/managers/impls/AudienceRuleManagerImpl$Companion;", "", "()V", "AUDIENCE_CACHE_SIZE", "", "MAX_BATCH_SIZE", "MIN_BATCH_SIZE", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

