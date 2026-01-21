/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.random.Random
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.services.impls;

import com.facebook.business.audience.consumer.client.AudienceConsumerApiResponse;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerDAO;
import com.facebook.business.audience.consumer.dos.AudienceConsumerDO;
import com.facebook.business.audience.consumer.managers.impls.AudienceConsumerPublishManagerImpl;
import com.facebook.business.audience.consumer.managers.impls.MetaAudienceConsumerPublishManagerImpl;
import com.facebook.business.audience.consumer.managers.interfaces.AudienceConsumerPublishManager;
import com.facebook.business.audience.consumer.managers.interfaces.AudienceConsumerSyncManager;
import com.facebook.business.audience.consumer.mapping.AudienceConsumerObjectMapper;
import com.facebook.business.audience.consumer.services.impls.AudienceConsumerServiceImpl;
import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.audience.consumer.vos.AudienceConsumerTypeVO;
import com.facebook.business.audience.consumer.vos.AudienceConsumerVO;
import com.facebook.business.audience.consumer.vos.AudienceOperationType;
import com.facebook.business.audience.consumer.vos.ConsumerJobSourceTypeVO;
import com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.audience.vos.AudienceConsumerConfig;
import com.facebook.business.audience.vos.AudienceRecordVO;
import com.facebook.business.audience.vos.CustomAudienceConsumerConfig;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 @2\u00020\u0001:\u0001@B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0014J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u001a\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\"2\u0006\u0010\u0018\u001a\u00020\u0012H\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u0012H\u0002J&\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010'\u001a\u00020(H\u0082@\u00a2\u0006\u0002\u0010)J\u0018\u0010*\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J&\u0010+\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010,\u001a\u00020 H\u0096@\u00a2\u0006\u0002\u0010-JB\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100/2\u0006\u0010\u0013\u001a\u00020\u00122\f\u00100\u001a\b\u0012\u0004\u0012\u0002010\"2\u0006\u0010,\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0096@\u00a2\u0006\u0002\u00107J(\u00108\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010'\u001a\u00020(H\u0096@\u00a2\u0006\u0002\u00109J\"\u0010:\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010;\u001a\u00020\u0010H\u0002J*\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00122\u000e\u00100\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\"2\b\u0010?\u001a\u0004\u0018\u000104H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006A"}, d2={"Lcom/facebook/business/audience/consumer/services/impls/AudienceConsumerServiceImpl;", "Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;", "audienceConsumerDAO", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerDAO;", "audienceConsumerSyncManager", "Lcom/facebook/business/audience/consumer/managers/interfaces/AudienceConsumerSyncManager;", "metaConsumerPublishManager", "Lcom/facebook/business/audience/consumer/managers/impls/MetaAudienceConsumerPublishManagerImpl;", "customConsumerPublishManager", "Lcom/facebook/business/audience/consumer/managers/impls/AudienceConsumerPublishManagerImpl;", "audienceConsumerObjectMapper", "Lcom/facebook/business/audience/consumer/mapping/AudienceConsumerObjectMapper;", "audienceService", "Lcom/facebook/business/audience/services/interfaces/AudienceService;", "(Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerDAO;Lcom/facebook/business/audience/consumer/managers/interfaces/AudienceConsumerSyncManager;Lcom/facebook/business/audience/consumer/managers/impls/MetaAudienceConsumerPublishManagerImpl;Lcom/facebook/business/audience/consumer/managers/impls/AudienceConsumerPublishManagerImpl;Lcom/facebook/business/audience/consumer/mapping/AudienceConsumerObjectMapper;Lcom/facebook/business/audience/services/interfaces/AudienceService;)V", "addRule", "", "ruleId", "", "consumerId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkHealth", "createConsumer", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerVO;", "tenantId", "consumerName", "consumerType", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;", "deleteConsumerById", "", "getConsumerById", "getConsumerConfig", "Lcom/facebook/business/audience/vos/AudienceConsumerConfig;", "getConsumersByTenantId", "", "getManager", "Lcom/facebook/business/audience/consumer/managers/interfaces/AudienceConsumerPublishManager;", "processRuleForConsumer", "consumer", "source", "Lcom/facebook/business/audience/consumer/vos/ConsumerJobSourceTypeVO;", "(Lcom/facebook/business/audience/consumer/vos/AudienceConsumerVO;Ljava/lang/String;Lcom/facebook/business/audience/consumer/vos/ConsumerJobSourceTypeVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeRule", "setupConsumer", "audienceConsumerConfig", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/vos/AudienceConsumerConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testConnection", "Lcom/facebook/business/audience/consumer/client/AudienceConsumerApiResponse;", "audienceRecords", "Lcom/facebook/business/audience/vos/AudienceRecordVO;", "Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;", "publisherConfig", "Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "type", "Lcom/facebook/business/audience/consumer/vos/AudienceOperationType;", "(Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;Lcom/facebook/business/audience/consumer/vos/AudienceOperationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "triggerConsumerJob", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/consumer/vos/ConsumerJobSourceTypeVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRule", "isAdding", "validateCustomSchema", "Lio/vertx/core/json/JsonObject;", "schema", "params", "Companion", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceConsumerServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceConsumerServiceImpl.kt\ncom/facebook/business/audience/consumer/services/impls/AudienceConsumerServiceImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,249:1\n1#2:250\n774#3:251\n865#3,2:252\n1368#3:254\n1454#3,2:255\n1557#3:257\n1628#3,3:258\n1456#3,3:261\n1863#3,2:264\n*S KotlinDebug\n*F\n+ 1 AudienceConsumerServiceImpl.kt\ncom/facebook/business/audience/consumer/services/impls/AudienceConsumerServiceImpl\n*L\n144#1:251\n144#1:252,2\n148#1:254\n148#1:255,2\n148#1:257\n148#1:258,3\n148#1:261,3\n149#1:264,2\n*E\n"})
public final class AudienceConsumerServiceImpl
implements AudienceConsumerService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceConsumerDAO audienceConsumerDAO;
    @NotNull
    private final AudienceConsumerSyncManager audienceConsumerSyncManager;
    @NotNull
    private final MetaAudienceConsumerPublishManagerImpl metaConsumerPublishManager;
    @NotNull
    private final AudienceConsumerPublishManagerImpl customConsumerPublishManager;
    @NotNull
    private final AudienceConsumerObjectMapper audienceConsumerObjectMapper;
    @NotNull
    private final AudienceService audienceService;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AudienceConsumerServiceImpl(@NotNull AudienceConsumerDAO audienceConsumerDAO, @NotNull AudienceConsumerSyncManager audienceConsumerSyncManager, @NotNull MetaAudienceConsumerPublishManagerImpl metaConsumerPublishManager, @NotNull AudienceConsumerPublishManagerImpl customConsumerPublishManager, @NotNull AudienceConsumerObjectMapper audienceConsumerObjectMapper, @NotNull AudienceService audienceService) {
        Intrinsics.checkNotNullParameter((Object)audienceConsumerDAO, (String)"audienceConsumerDAO");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerSyncManager, (String)"audienceConsumerSyncManager");
        Intrinsics.checkNotNullParameter((Object)metaConsumerPublishManager, (String)"metaConsumerPublishManager");
        Intrinsics.checkNotNullParameter((Object)customConsumerPublishManager, (String)"customConsumerPublishManager");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerObjectMapper, (String)"audienceConsumerObjectMapper");
        Intrinsics.checkNotNullParameter((Object)audienceService, (String)"audienceService");
        this.audienceConsumerDAO = audienceConsumerDAO;
        this.audienceConsumerSyncManager = audienceConsumerSyncManager;
        this.metaConsumerPublishManager = metaConsumerPublishManager;
        this.customConsumerPublishManager = customConsumerPublishManager;
        this.audienceConsumerObjectMapper = audienceConsumerObjectMapper;
        this.audienceService = audienceService;
    }

    private final AudienceConsumerPublishManager getManager(String consumerType) {
        AudienceConsumerPublishManager audienceConsumerPublishManager;
        String string = consumerType;
        if (Intrinsics.areEqual((Object)string, (Object)AudienceConsumerTypeVO.META.toString())) {
            audienceConsumerPublishManager = this.metaConsumerPublishManager;
        } else if (Intrinsics.areEqual((Object)string, (Object)AudienceConsumerTypeVO.CUSTOM.toString())) {
            audienceConsumerPublishManager = this.customConsumerPublishManager;
        } else {
            throw new IllegalArgumentSGException("Unknown consumer type: " + consumerType, null, 2, null);
        }
        return audienceConsumerPublishManager;
    }

    @Override
    @NotNull
    public AudienceConsumerVO createConsumer(@NotNull String tenantId, @NotNull String consumerName, @NotNull AudienceConsumerTypeVO consumerType) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)consumerName, (String)"consumerName");
        Intrinsics.checkNotNullParameter((Object)((Object)consumerType), (String)"consumerType");
        AudienceConsumerDO audienceConsumerDO = this.audienceConsumerDAO.createOrUpdate(new AudienceConsumerDO(null, consumerName, tenantId, CollectionsKt.emptyList(), consumerType.toString()));
        return this.audienceConsumerObjectMapper.fromPersistenceEntity(audienceConsumerDO);
    }

    @Override
    public void deleteConsumerById(@NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceConsumerDO consumerDO = this.audienceConsumerDAO.getById(consumerId);
        if (consumerDO == null) {
            logger.info((Function0)new Function0<Object>(consumerId){
                final /* synthetic */ String $consumerId;
                {
                    this.$consumerId = $consumerId;
                    super(0);
                }

                public final Object invoke() {
                    return "Consumer doesn't exist for consumerId: " + this.$consumerId;
                }
            });
            return;
        }
        List<String> ruleIds = consumerDO.getRuleIds();
        AudienceConsumerPublishManager publishManager = this.getManager(consumerDO.getConsumerType());
        for (String ruleId : ruleIds) {
            this.audienceService.removeConsumerIdFromRule(ruleId, consumerId);
            publishManager.onRuleDeletion(ruleId, consumerId);
            this.audienceConsumerSyncManager.onRuleDeletion(ruleId, consumerId);
        }
        this.audienceConsumerDAO.delete(consumerId);
    }

    @Override
    @Nullable
    public Object addRule(@NotNull String ruleId, @NotNull String consumerId, @NotNull Continuation<? super Boolean> $completion) {
        this.updateRule(ruleId, consumerId, true);
        this.audienceService.addConsumerIdToRule(ruleId, consumerId);
        return Boxing.boxBoolean((boolean)true);
    }

    @Override
    public void removeRule(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceConsumerDO consumerDO = this.audienceConsumerDAO.getById(consumerId);
        if (consumerDO == null) {
            logger.info((Function0)new Function0<Object>(consumerId){
                final /* synthetic */ String $consumerId;
                {
                    this.$consumerId = $consumerId;
                    super(0);
                }

                public final Object invoke() {
                    return "Consumer doesn't exist for consumerId: " + this.$consumerId;
                }
            });
            return;
        }
        this.updateRule(ruleId, consumerId, false);
        AudienceConsumerPublishManager publishManager = this.getManager(consumerDO.getConsumerType());
        publishManager.onRuleDeletion(ruleId, consumerId);
        this.audienceConsumerSyncManager.onRuleDeletion(ruleId, consumerId);
        this.audienceService.removeConsumerIdFromRule(ruleId, consumerId);
    }

    private final void updateRule(String ruleId, String consumerId, boolean isAdding) {
        Set set;
        AudienceConsumerDO consumer = this.audienceConsumerDAO.getById(consumerId);
        if (consumer == null) {
            logger.error("Consumer doesn't exist: " + consumerId + " to updateRule");
            return;
        }
        List<String> rules = consumer.getRuleIds();
        if (!isAdding && !rules.contains(ruleId)) {
            logger.error("Rule ID doesn't exist: " + ruleId);
            return;
        }
        if (isAdding && rules.contains(ruleId)) {
            logger.error("Rule ID already exists: " + ruleId);
            return;
        }
        Set $this$updateRule_u24lambda_u240 = set = CollectionsKt.toMutableSet((Iterable)rules);
        boolean bl = false;
        if (isAdding) {
            $this$updateRule_u24lambda_u240.add(ruleId);
        } else {
            $this$updateRule_u24lambda_u240.remove(ruleId);
        }
        Set updatedRules = set;
        AudienceConsumerDO updatedConsumer = AudienceConsumerDO.copy$default(consumer, null, null, null, CollectionsKt.toList((Iterable)updatedRules), null, 23, null);
        this.audienceConsumerDAO.createOrUpdate(updatedConsumer);
    }

    static /* synthetic */ void updateRule$default(AudienceConsumerServiceImpl audienceConsumerServiceImpl, String string, String string2, boolean bl, int n, Object object) {
        if ((n & 4) != 0) {
            bl = true;
        }
        audienceConsumerServiceImpl.updateRule(string, string2, bl);
    }

    @Override
    @Nullable
    public List<AudienceConsumerVO> getConsumersByTenantId(@NotNull String tenantId) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        List<AudienceConsumerDO> consumerList = this.audienceConsumerDAO.getByTenantId(tenantId);
        if (consumerList.isEmpty()) {
            logger.debug("No consumer in tenant : " + tenantId);
            return null;
        }
        return this.audienceConsumerObjectMapper.fromPersistenceEntityList(consumerList);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object triggerConsumerJob(@NotNull String var1_1, @Nullable String var2_2, @NotNull ConsumerJobSourceTypeVO var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof triggerConsumerJob.1)) ** GOTO lbl-1000
        var27_5 = $completion;
        if ((var27_5.label & -2147483648) != 0) {
            var27_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AudienceConsumerServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.triggerConsumerJob(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var28_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.getConsumersByTenantId((String)tenantId);
                if (v0 == null) {
                    return Unit.INSTANCE;
                }
                consumers = v0;
                if (consumerId == null) {
                    v1 = consumers;
                } else {
                    $this$filter$iv = consumers;
                    $i$f$filter = false;
                    var9_11 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (AudienceConsumerVO)element$iv$iv;
                        $i$a$-filter-AudienceConsumerServiceImpl$triggerConsumerJob$targetConsumers$1 = false;
                        if (!Intrinsics.areEqual((Object)it.getId(), (Object)consumerId)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    v1 = (List)destination$iv$iv;
                }
                targetConsumers = v1;
                $this$flatMap$iv = targetConsumers;
                $i$f$flatMap = false;
                $this$filterTo$iv$iv = $this$flatMap$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$flatMapTo = false;
                for (T element$iv$iv : $this$flatMapTo$iv$iv) {
                    consumer = (AudienceConsumerVO)element$iv$iv;
                    $i$a$-flatMap-AudienceConsumerServiceImpl$triggerConsumerJob$2 = false;
                    $this$map$iv = consumer.getRuleIds();
                    $i$f$map = false;
                    var18_23 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var23_28 = (String)item$iv$iv;
                        var24_29 = destination$iv$iv;
                        $i$a$-map-AudienceConsumerServiceImpl$triggerConsumerJob$2$1 = false;
                        var24_29.add(TuplesKt.to((Object)consumer, (Object)ruleId));
                    }
                    list$iv$iv = (List)destination$iv$iv;
                    CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                }
                $this$forEach$iv = (List)destination$iv$iv;
                $i$f$forEach = false;
                var9_11 = $this$forEach$iv.iterator();
lbl61:
                // 3 sources

                while (var9_11.hasNext()) {
                    element$iv = var9_11.next();
                    var11_14 = (Pair)element$iv;
                    $i$a$-forEach-AudienceConsumerServiceImpl$triggerConsumerJob$3 = false;
                    consumer = (AudienceConsumerVO)var11_14.component1();
                    ruleId = (String)var11_14.component2();
                    $continuation.L$0 = this;
                    $continuation.L$1 = source;
                    $continuation.L$2 = var9_11;
                    $continuation.label = 1;
                    v2 = this.processRuleForConsumer(consumer, ruleId, source, (Continuation<? super Unit>)$continuation);
                    if (v2 != var28_7) continue;
                    return var28_7;
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-AudienceConsumerServiceImpl$triggerConsumerJob$3 = false;
                var9_11 = (Iterator)$continuation.L$2;
                source = (ConsumerJobSourceTypeVO)$continuation.L$1;
                this = (AudienceConsumerServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
                ** GOTO lbl61
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public AudienceConsumerVO getConsumerById(@NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceConsumerDO audienceConsumerDO = this.audienceConsumerDAO.getById(consumerId);
        if (audienceConsumerDO == null) {
            return null;
        }
        AudienceConsumerDO audienceConsumerDO2 = audienceConsumerDO;
        return this.audienceConsumerObjectMapper.fromPersistenceEntity(audienceConsumerDO2);
    }

    /*
     * Unable to fully structure code
     */
    private final Object processRuleForConsumer(AudienceConsumerVO var1_1, String var2_2, ConsumerJobSourceTypeVO var3_3, Continuation<? super Unit> $completion) {
        if (!($completion instanceof processRuleForConsumer.1)) ** GOTO lbl-1000
        var14_5 = $completion;
        if ((var14_5.label & -2147483648) != 0) {
            var14_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                long J$0;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ AudienceConsumerServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AudienceConsumerServiceImpl.access$processRuleForConsumer(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var15_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                publishManager = this.getManager(consumer.getType().toString());
                sessionId = Random.Default.nextLong(0x7FFFFFFFFFFFFFFFL);
                shouldFetch = source == ConsumerJobSourceTypeVO.MANUAL || this.audienceConsumerSyncManager.shouldTriggerInitialFetch(ruleId, consumer.getId()) != false;
                firstFetch = true;
lbl16:
                // 2 sources

                while (shouldFetch) {
                    audienceList = this.audienceConsumerSyncManager.fetchAudience(ruleId, consumer.getId());
                    hasFetchedAll = this.audienceConsumerSyncManager.hasFetchedAllAudience(ruleId, consumer.getId());
                    if (firstFetch) {
                        if (hasFetchedAll) {
                            publishManager.initJobSession(ruleId, consumer.getId(), sessionId, false);
                        } else {
                            publishManager.initJobSession(ruleId, consumer.getId(), sessionId, true);
                        }
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = consumer;
                    $continuation.L$2 = ruleId;
                    $continuation.L$3 = publishManager;
                    $continuation.J$0 = sessionId;
                    $continuation.Z$0 = hasFetchedAll;
                    $continuation.label = 1;
                    v0 = publishManager.publishAudience(ruleId, consumer.getId(), audienceList, (Continuation<? super Boolean>)$continuation);
                    if (v0 == var15_7) {
                        return var15_7;
                    }
                    ** GOTO lbl45
                }
                ** GOTO lbl51
            }
            case 1: {
                hasFetchedAll = $continuation.Z$0;
                sessionId = $continuation.J$0;
                publishManager = (AudienceConsumerPublishManager)$continuation.L$3;
                ruleId = (String)$continuation.L$2;
                consumer = (AudienceConsumerVO)$continuation.L$1;
                this = (AudienceConsumerServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl45:
                // 2 sources

                if (publishSuccess = ((Boolean)v0).booleanValue()) ** GOTO lbl48
                this.audienceConsumerSyncManager.resetFetchStatus(ruleId, consumer.getId());
                ** GOTO lbl51
lbl48:
                // 1 sources

                shouldFetch = hasFetchedAll == false;
                firstFetch = false;
                ** GOTO lbl16
lbl51:
                // 2 sources

                this.audienceConsumerSyncManager.onFinishBatchFetch(ruleId, consumer.getId());
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object checkHealth(@NotNull String ruleId, @NotNull String consumerId, @NotNull Continuation<? super Boolean> $completion) {
        AudienceConsumerDO consumerDO = this.audienceConsumerDAO.getById(consumerId);
        if (consumerDO == null) {
            logger.error((Function0)new Function0<Object>(consumerId){
                final /* synthetic */ String $consumerId;
                {
                    this.$consumerId = $consumerId;
                    super(0);
                }

                public final Object invoke() {
                    return "Consumer doesn't exist for consumerId: " + this.$consumerId;
                }
            });
            throw new BadRequestSGException("Consumer doesn't exist: " + consumerId, null, 2, null);
        }
        AudienceConsumerPublishManager publishManager = this.getManager(consumerDO.getConsumerType());
        return publishManager.validateSetup(ruleId, consumerId, $completion);
    }

    @Override
    @Nullable
    public Object setupConsumer(@NotNull String ruleId, @NotNull String consumerId, @NotNull AudienceConsumerConfig audienceConsumerConfig, @NotNull Continuation<? super Boolean> $completion) {
        AudienceConsumerDO audienceConsumerDO = this.audienceConsumerDAO.getById(consumerId);
        if (audienceConsumerDO == null) {
            throw new BadRequestSGException("Cannot update consumer because it doesn't exist", null, 2, null);
        }
        AudienceConsumerDO consumer = audienceConsumerDO;
        AudienceConsumerPublishManager publishManager = this.getManager(consumer.getConsumerType());
        return publishManager.setupConsumerDestination(ruleId, consumerId, audienceConsumerConfig, $completion);
    }

    @Override
    @Nullable
    public AudienceConsumerConfig getConsumerConfig(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceConsumerDO consumer = this.audienceConsumerDAO.getById(consumerId);
        if (consumer == null) {
            logger.error("Consumer doesn't exist: " + consumerId);
            throw new BadRequestSGException("Consumer doesn't exist: " + consumerId, null, 2, null);
        }
        AudienceConsumerPublishManager publishManager = this.getManager(consumer.getConsumerType());
        return publishManager.fetchConsumerConfig(ruleId, consumerId);
    }

    @Override
    @NotNull
    public JsonObject validateCustomSchema(@NotNull String schema, @Nullable List<AudienceRecordVO> audienceRecords, @Nullable CustomPublisherStatusConfig params) {
        Intrinsics.checkNotNullParameter((Object)schema, (String)"schema");
        return this.customConsumerPublishManager.validateSchema(schema, audienceRecords, params);
    }

    @Override
    @Nullable
    public Object testConnection(@NotNull String consumerId, @NotNull List<AudienceRecordVO> audienceRecords, @NotNull CustomAudienceConsumerConfig audienceConsumerConfig, @NotNull CustomPublisherStatusConfig publisherConfig, @NotNull AudienceOperationType type, @NotNull Continuation<? super AudienceConsumerApiResponse<Boolean>> $completion) {
        return this.customConsumerPublishManager.testPublishMockAudience(consumerId, audienceRecords, audienceConsumerConfig, publisherConfig, type, $completion);
    }

    public static final /* synthetic */ Object access$processRuleForConsumer(AudienceConsumerServiceImpl $this, AudienceConsumerVO consumer, String ruleId, ConsumerJobSourceTypeVO source, Continuation $completion) {
        return $this.processRuleForConsumer(consumer, ruleId, source, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/audience/consumer/services/impls/AudienceConsumerServiceImpl$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

