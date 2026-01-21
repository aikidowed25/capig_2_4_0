/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType
 *  io.vertx.core.http.HttpMethod
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.NotImplementedError
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.IntRange
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Deferred
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.managers.impls;

import com.facebook.business.audience.consumer.client.AudienceConsumerApiClient;
import com.facebook.business.audience.consumer.client.AudienceConsumerApiResponse;
import com.facebook.business.audience.consumer.client.AudienceCustomSchemaParser;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerPublishDAO;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerSyncStatusDAO;
import com.facebook.business.audience.consumer.dos.AudienceConsumerPublishStatusDO;
import com.facebook.business.audience.consumer.dos.AudienceRuleSyncStatusDO;
import com.facebook.business.audience.consumer.managers.impls.AudienceConsumerPublishManagerImpl;
import com.facebook.business.audience.consumer.managers.interfaces.AudienceConsumerPublishManager;
import com.facebook.business.audience.consumer.vos.AudienceConsumerTypeVO;
import com.facebook.business.audience.consumer.vos.AudienceOperationType;
import com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig;
import com.facebook.business.audience.vos.AudienceConsumerConfig;
import com.facebook.business.audience.vos.AudienceRecordVO;
import com.facebook.business.audience.vos.CustomAudienceConsumerConfig;
import com.facebook.business.audience.vos.PaginatedAudienceVO;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J(\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u001e\u0010!\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J(\u0010$\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010&H\u0096@\u00a2\u0006\u0002\u0010'J&\u0010(\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010)\u001a\u00020*H\u0096@\u00a2\u0006\u0002\u0010+JB\u0010,\u001a\b\u0012\u0004\u0012\u00020 0-2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010)\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u000201H\u0096@\u00a2\u0006\u0002\u00102J \u00103\u001a\u00020\u001c2\u0006\u00104\u001a\u0002052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J*\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00142\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\b\u00109\u001a\u0004\u0018\u00010\u0010H\u0016J\u001e\u0010:\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006;"}, d2={"Lcom/facebook/business/audience/consumer/managers/impls/AudienceConsumerPublishManagerImpl;", "Lcom/facebook/business/audience/consumer/managers/interfaces/AudienceConsumerPublishManager;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "audienceConsumerApiClient", "Lcom/facebook/business/audience/consumer/client/AudienceConsumerApiClient;", "audienceConsumerPublishDAO", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerPublishDAO;", "schemaParser", "Lcom/facebook/business/audience/consumer/client/AudienceCustomSchemaParser;", "audienceConsumerSyncStatusDAO", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerSyncStatusDAO;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/audience/consumer/client/AudienceConsumerApiClient;Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerPublishDAO;Lcom/facebook/business/audience/consumer/client/AudienceCustomSchemaParser;Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerSyncStatusDAO;)V", "logger", "Lmu/KLogger;", "createMockCustomPublisherConfig", "Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "fetchConsumerConfig", "Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;", "ruleId", "", "consumerId", "generateMockAudienceRecords", "", "Lcom/facebook/business/audience/vos/AudienceRecordVO;", "numRecords", "", "initJobSession", "", "sessionId", "", "isBatchRequest", "", "onNewRuleAdd", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRuleDeletion", "publishAudience", "paginatedAudienceVO", "Lcom/facebook/business/audience/vos/PaginatedAudienceVO;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/vos/PaginatedAudienceVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setupConsumerDestination", "audienceConsumerConfig", "Lcom/facebook/business/audience/vos/AudienceConsumerConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/vos/AudienceConsumerConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testPublishMockAudience", "Lcom/facebook/business/audience/consumer/client/AudienceConsumerApiResponse;", "audienceRecords", "publisherConfig", "type", "Lcom/facebook/business/audience/consumer/vos/AudienceOperationType;", "(Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;Lcom/facebook/business/audience/consumer/vos/AudienceOperationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePublishStatus", "audienceConsumerPublishStatusDO", "Lcom/facebook/business/audience/consumer/dos/AudienceConsumerPublishStatusDO;", "validateSchema", "Lio/vertx/core/json/JsonObject;", "schema", "params", "validateSetup", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceConsumerPublishManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceConsumerPublishManagerImpl.kt\ncom/facebook/business/audience/consumer/managers/impls/AudienceConsumerPublishManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,298:1\n1557#2:299\n1628#2,3:300\n*S KotlinDebug\n*F\n+ 1 AudienceConsumerPublishManagerImpl.kt\ncom/facebook/business/audience/consumer/managers/impls/AudienceConsumerPublishManagerImpl\n*L\n245#1:299\n245#1:300,3\n*E\n"})
public final class AudienceConsumerPublishManagerImpl
implements AudienceConsumerPublishManager {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AudienceConsumerApiClient audienceConsumerApiClient;
    @NotNull
    private final AudienceConsumerPublishDAO audienceConsumerPublishDAO;
    @NotNull
    private final AudienceCustomSchemaParser schemaParser;
    @NotNull
    private final AudienceConsumerSyncStatusDAO audienceConsumerSyncStatusDAO;
    @NotNull
    private final KLogger logger;

    @Inject
    public AudienceConsumerPublishManagerImpl(@NotNull CloudBridgeScopes scopes, @NotNull AudienceConsumerApiClient audienceConsumerApiClient, @NotNull AudienceConsumerPublishDAO audienceConsumerPublishDAO, @NotNull AudienceCustomSchemaParser schemaParser, @NotNull AudienceConsumerSyncStatusDAO audienceConsumerSyncStatusDAO) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerApiClient, (String)"audienceConsumerApiClient");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerPublishDAO, (String)"audienceConsumerPublishDAO");
        Intrinsics.checkNotNullParameter((Object)schemaParser, (String)"schemaParser");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerSyncStatusDAO, (String)"audienceConsumerSyncStatusDAO");
        this.scopes = scopes;
        this.audienceConsumerApiClient = audienceConsumerApiClient;
        this.audienceConsumerPublishDAO = audienceConsumerPublishDAO;
        this.schemaParser = schemaParser;
        this.audienceConsumerSyncStatusDAO = audienceConsumerSyncStatusDAO;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object publishAudience(@NotNull String var1_1, @NotNull String var2_2, @Nullable PaginatedAudienceVO var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof publishAudience.1)) ** GOTO lbl-1000
        var19_5 = $completion;
        if ((var19_5.label & -2147483648) != 0) {
            var19_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ AudienceConsumerPublishManagerImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.publishAudience(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var20_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                publisherStatus = this.audienceConsumerPublishDAO.getById(ruleId, consumerId);
                v0 = this.audienceConsumerPublishDAO.getById(ruleId, consumerId);
                if (v0 == null) {
                    return Boxing.boxBoolean((boolean)false);
                }
                audienceConsumerPublishStatusDO = v0;
                if (!Intrinsics.areEqual((Object)audienceConsumerPublishStatusDO.getConsumerType(), (Object)AudienceConsumerTypeVO.CUSTOM.toString())) {
                    this.logger.error((Function0)new Function0<Object>(ruleId, consumerId){
                        final /* synthetic */ String $ruleId;
                        final /* synthetic */ String $consumerId;
                        {
                            this.$ruleId = $ruleId;
                            this.$consumerId = $consumerId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Consumer type not set up correctly for rule id " + this.$ruleId + " consumer id " + this.$consumerId;
                        }
                    });
                    return Boxing.boxBoolean((boolean)false);
                }
                consumerConfig = audienceConsumerPublishStatusDO.getCustomAudienceConsumerConfig();
                if (consumerConfig == null) {
                    this.logger.error((Function0)new Function0<Object>(ruleId, consumerId){
                        final /* synthetic */ String $ruleId;
                        final /* synthetic */ String $consumerId;
                        {
                            this.$ruleId = $ruleId;
                            this.$consumerId = $consumerId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Consumer configuration not set up for rule id " + this.$ruleId + " consumer id " + this.$consumerId;
                        }
                    });
                    return Boxing.boxBoolean((boolean)false);
                }
                addUserUrl = consumerConfig.getAddUserUrl();
                addUserHttpMethod = consumerConfig.getAddUserHttpMethod();
                deleteUserUrl = consumerConfig.getDeleteUserUrl();
                deleteUserHttpMethod = consumerConfig.getDeleteUserHttpMethod();
                addUserSchema = consumerConfig.getAddUserSchema();
                deleteUserSchema = consumerConfig.getDeleteUserSchema();
                v1 = this.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getSimpleName(...)");
                scope = this.scopes.newScope(v1);
                updateResultDeferred = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>((PaginatedAudienceVO)paginatedAudienceVO, this, consumerId, addUserUrl, addUserHttpMethod, addUserSchema, publisherStatus, consumerConfig, null){
                    int label;
                    final /* synthetic */ PaginatedAudienceVO $paginatedAudienceVO;
                    final /* synthetic */ AudienceConsumerPublishManagerImpl this$0;
                    final /* synthetic */ String $consumerId;
                    final /* synthetic */ String $addUserUrl;
                    final /* synthetic */ HttpMethod $addUserHttpMethod;
                    final /* synthetic */ String $addUserSchema;
                    final /* synthetic */ AudienceConsumerPublishStatusDO $publisherStatus;
                    final /* synthetic */ CustomAudienceConsumerConfig $consumerConfig;
                    {
                        this.$paginatedAudienceVO = $paginatedAudienceVO;
                        this.this$0 = $receiver;
                        this.$consumerId = $consumerId;
                        this.$addUserUrl = $addUserUrl;
                        this.$addUserHttpMethod = $addUserHttpMethod;
                        this.$addUserSchema = $addUserSchema;
                        this.$publisherStatus = $publisherStatus;
                        this.$consumerConfig = $consumerConfig;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                v0 = this.$paginatedAudienceVO;
                                if (v0 == null || (v0 = v0.getAddedRecords()) == null) ** GOTO lbl-1000
                                var2_3 = v0;
                                var3_4 = this.this$0;
                                var4_5 = this.$consumerId;
                                var5_6 = this.$addUserUrl;
                                var6_7 = this.$addUserHttpMethod;
                                var7_8 = this.$paginatedAudienceVO;
                                var8_9 = this.$addUserSchema;
                                var9_10 = this.$publisherStatus;
                                var10_11 = this.$consumerConfig;
                                $i$a$-let-AudienceConsumerPublishManagerImpl$publishAudience$updateResultDeferred$1$1 = false;
                                v1 = var9_10;
                                this.label = 1;
                                v2 = AudienceConsumerPublishManagerImpl.access$getAudienceConsumerApiClient$p(var3_4).updateAudience(var4_5, var5_6, var6_7, var7_8.getAddedRecords(), var8_9, v1 != null ? v1.getAudienceConsumerPublisherConfig() : null, var10_11.getAuthType(), var10_11.getAuthConfig(), (Continuation<? super AudienceConsumerApiResponse<Boolean>>)this);
                                if (v2 == var12_2) {
                                    return var12_2;
                                }
                                ** GOTO lbl27
                            }
                            case 1: {
                                $i$a$-let-AudienceConsumerPublishManagerImpl$publishAudience$updateResultDeferred$1$1 = false;
                                ResultKt.throwOnFailure((Object)$result);
                                v2 = $result;
lbl27:
                                // 2 sources

                                v3 = (Boolean)((AudienceConsumerApiResponse)v2).getSuccess();
                                v0 = v3;
                                if (v3 != null) {
                                    v4 = v0.booleanValue();
                                } else lbl-1000:
                                // 2 sources

                                {
                                    v4 = true;
                                }
                                return Boxing.boxBoolean((boolean)v4);
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)3, null);
                deleteResultDeferred = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>((PaginatedAudienceVO)paginatedAudienceVO, this, consumerId, deleteUserUrl, deleteUserHttpMethod, deleteUserSchema, publisherStatus, consumerConfig, null){
                    int label;
                    final /* synthetic */ PaginatedAudienceVO $paginatedAudienceVO;
                    final /* synthetic */ AudienceConsumerPublishManagerImpl this$0;
                    final /* synthetic */ String $consumerId;
                    final /* synthetic */ String $deleteUserUrl;
                    final /* synthetic */ HttpMethod $deleteUserHttpMethod;
                    final /* synthetic */ String $deleteUserSchema;
                    final /* synthetic */ AudienceConsumerPublishStatusDO $publisherStatus;
                    final /* synthetic */ CustomAudienceConsumerConfig $consumerConfig;
                    {
                        this.$paginatedAudienceVO = $paginatedAudienceVO;
                        this.this$0 = $receiver;
                        this.$consumerId = $consumerId;
                        this.$deleteUserUrl = $deleteUserUrl;
                        this.$deleteUserHttpMethod = $deleteUserHttpMethod;
                        this.$deleteUserSchema = $deleteUserSchema;
                        this.$publisherStatus = $publisherStatus;
                        this.$consumerConfig = $consumerConfig;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                v0 = this.$paginatedAudienceVO;
                                if (v0 == null || (v0 = v0.getRemovedRecords()) == null) ** GOTO lbl-1000
                                var2_3 = v0;
                                var3_4 = this.this$0;
                                var4_5 = this.$consumerId;
                                var5_6 = this.$deleteUserUrl;
                                var6_7 = this.$deleteUserHttpMethod;
                                var7_8 = this.$paginatedAudienceVO;
                                var8_9 = this.$deleteUserSchema;
                                var9_10 = this.$publisherStatus;
                                var10_11 = this.$consumerConfig;
                                $i$a$-let-AudienceConsumerPublishManagerImpl$publishAudience$deleteResultDeferred$1$1 = false;
                                v1 = var9_10;
                                this.label = 1;
                                v2 = AudienceConsumerPublishManagerImpl.access$getAudienceConsumerApiClient$p(var3_4).updateAudience(var4_5, var5_6, var6_7, var7_8.getRemovedRecords(), var8_9, v1 != null ? v1.getAudienceConsumerPublisherConfig() : null, var10_11.getAuthType(), var10_11.getAuthConfig(), (Continuation<? super AudienceConsumerApiResponse<Boolean>>)this);
                                if (v2 == var12_2) {
                                    return var12_2;
                                }
                                ** GOTO lbl27
                            }
                            case 1: {
                                $i$a$-let-AudienceConsumerPublishManagerImpl$publishAudience$deleteResultDeferred$1$1 = false;
                                ResultKt.throwOnFailure((Object)$result);
                                v2 = $result;
lbl27:
                                // 2 sources

                                v3 = (Boolean)((AudienceConsumerApiResponse)v2).getSuccess();
                                v0 = v3;
                                if (v3 != null) {
                                    v4 = v0.booleanValue();
                                } else lbl-1000:
                                // 2 sources

                                {
                                    v4 = true;
                                }
                                return Boxing.boxBoolean((boolean)v4);
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)3, null);
                $continuation.L$0 = this;
                $continuation.L$1 = ruleId;
                $continuation.L$2 = consumerId;
                $continuation.L$3 = audienceConsumerPublishStatusDO;
                $continuation.L$4 = deleteResultDeferred;
                $continuation.label = 1;
                v2 = updateResultDeferred.await((Continuation)$continuation);
                if (v2 == var20_7) {
                    return var20_7;
                }
                ** GOTO lbl53
            }
            case 1: {
                deleteResultDeferred = (Deferred)$continuation.L$4;
                audienceConsumerPublishStatusDO = (AudienceConsumerPublishStatusDO)$continuation.L$3;
                consumerId = (String)$continuation.L$2;
                ruleId = (String)$continuation.L$1;
                this = (AudienceConsumerPublishManagerImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl53:
                // 2 sources

                if (!((Boolean)v2).booleanValue()) ** GOTO lbl-1000
                $continuation.L$0 = this;
                $continuation.L$1 = ruleId;
                $continuation.L$2 = consumerId;
                $continuation.L$3 = audienceConsumerPublishStatusDO;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v3 = deleteResultDeferred.await((Continuation)$continuation);
                if (v3 == var20_7) {
                    return var20_7;
                }
                ** GOTO lbl71
            }
            case 2: {
                audienceConsumerPublishStatusDO = (AudienceConsumerPublishStatusDO)$continuation.L$3;
                consumerId = (String)$continuation.L$2;
                ruleId = (String)$continuation.L$1;
                this = (AudienceConsumerPublishManagerImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl71:
                // 2 sources

                if (((Boolean)v3).booleanValue()) {
                    v4 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v4 = publishStatus = false;
                }
                if (publishStatus) {
                    this.updatePublishStatus(audienceConsumerPublishStatusDO, ruleId, consumerId);
                }
                return Boxing.boxBoolean((boolean)(publishStatus != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void updatePublishStatus(AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO, String ruleId, String consumerId) {
        AudienceRuleSyncStatusDO audienceRuleSyncStatus2 = this.audienceConsumerSyncStatusDAO.getById(ruleId, consumerId);
        CustomPublisherStatusConfig publisherConfig = audienceConsumerPublishStatusDO.getAudienceConsumerPublisherConfig();
        if (publisherConfig == null) {
            this.logger.warn((Function0)new Function0<Object>(ruleId, consumerId){
                final /* synthetic */ String $ruleId;
                final /* synthetic */ String $consumerId;
                {
                    this.$ruleId = $ruleId;
                    this.$consumerId = $consumerId;
                    super(0);
                }

                public final Object invoke() {
                    return "Not able to find correct consumer publishing configuration for rule id: " + this.$ruleId + " consumer id: " + this.$consumerId;
                }
            });
            return;
        }
        AudienceRuleSyncStatusDO audienceRuleSyncStatusDO = audienceRuleSyncStatus2;
        Integer n = publisherConfig.getBatchSeq();
        AudienceRuleSyncStatusDO audienceRuleSyncStatusDO2 = audienceRuleSyncStatus2;
        AudienceConsumerPublishStatusDO updatedPublishStatus = AudienceConsumerPublishStatusDO.copy$default(audienceConsumerPublishStatusDO, null, null, null, audienceRuleSyncStatusDO != null ? audienceRuleSyncStatusDO.getLastSyncTimestamp() : null, null, null, new CustomPublisherStatusConfig(publisherConfig.getSessionId(), n != null ? Integer.valueOf(n + 1) : null, (audienceRuleSyncStatusDO2 != null ? audienceRuleSyncStatusDO2.getPageToken() : null) == null, null, 8, null), 55, null);
        this.audienceConsumerPublishDAO.saveOrUpdate(updatedPublishStatus);
    }

    @Override
    @Nullable
    public Object setupConsumerDestination(@NotNull String ruleId, @NotNull String consumerId, @NotNull AudienceConsumerConfig audienceConsumerConfig, @NotNull Continuation<? super Boolean> $completion) {
        if (!(audienceConsumerConfig instanceof CustomAudienceConsumerConfig)) {
            throw new BadRequestSGException("Wrong config type for custom audience.", null, 2, null);
        }
        String addUserUrl = ((CustomAudienceConsumerConfig)audienceConsumerConfig).getAddUserUrl();
        HttpMethod addUserHttpMethod = ((CustomAudienceConsumerConfig)audienceConsumerConfig).getAddUserHttpMethod();
        String deleteUserUrl = ((CustomAudienceConsumerConfig)audienceConsumerConfig).getDeleteUserUrl();
        HttpMethod deleteUserHttpMethod = ((CustomAudienceConsumerConfig)audienceConsumerConfig).getDeleteUserHttpMethod();
        String addUserSchema = ((CustomAudienceConsumerConfig)audienceConsumerConfig).getAddUserSchema();
        String deleteUserSchema = ((CustomAudienceConsumerConfig)audienceConsumerConfig).getDeleteUserSchema();
        AuthType authType = ((CustomAudienceConsumerConfig)audienceConsumerConfig).getAuthType();
        Map<String, String> authConfig = ((CustomAudienceConsumerConfig)audienceConsumerConfig).getAuthConfig();
        String string = AudienceConsumerTypeVO.CUSTOM.toString();
        CustomAudienceConsumerConfig customAudienceConsumerConfig = new CustomAudienceConsumerConfig(addUserUrl, addUserHttpMethod, deleteUserUrl, deleteUserHttpMethod, addUserSchema, deleteUserSchema, authType, MapsKt.toMutableMap(authConfig));
        CustomPublisherStatusConfig customPublisherStatusConfig = new CustomPublisherStatusConfig(null, null, null, null, 8, null);
        AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO = new AudienceConsumerPublishStatusDO(ruleId, consumerId, string, null, customAudienceConsumerConfig, null, customPublisherStatusConfig);
        this.audienceConsumerPublishDAO.saveOrUpdate(audienceConsumerPublishStatusDO);
        return Boxing.boxBoolean((boolean)true);
    }

    @Override
    @Nullable
    public Object validateSetup(@NotNull String ruleId, @NotNull String consumerId, @NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)true);
    }

    @Override
    public void initJobSession(@NotNull String ruleId, @NotNull String consumerId, long sessionId, boolean isBatchRequest) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO = this.audienceConsumerPublishDAO.getById(ruleId, consumerId);
        if (audienceConsumerPublishStatusDO == null) {
            return;
        }
        AudienceConsumerPublishStatusDO publisherStatus = audienceConsumerPublishStatusDO;
        CustomPublisherStatusConfig publisherConfig = publisherStatus.getAudienceConsumerPublisherConfig();
        if (publisherConfig == null) {
            this.logger.warn((Function0)new Function0<Object>(ruleId, consumerId){
                final /* synthetic */ String $ruleId;
                final /* synthetic */ String $consumerId;
                {
                    this.$ruleId = $ruleId;
                    this.$consumerId = $consumerId;
                    super(0);
                }

                public final Object invoke() {
                    return "Wrong publishing configuration for rule id: " + this.$ruleId + " consumer id: " + this.$consumerId;
                }
            });
            return;
        }
        AudienceConsumerPublishStatusDO updatedPublisherStatus = AudienceConsumerPublishStatusDO.copy$default(publisherStatus, null, null, null, null, null, null, new CustomPublisherStatusConfig(sessionId, 1, !isBatchRequest, null, 8, null), 63, null);
        this.audienceConsumerPublishDAO.saveOrUpdate(updatedPublisherStatus);
    }

    @Override
    @Nullable
    public Object onNewRuleAdd(@NotNull String ruleId, @NotNull String consumerId, @NotNull Continuation<? super Unit> $completion) {
        String string = "Not yet implemented";
        throw new NotImplementedError("An operation is not implemented: " + string);
    }

    @Override
    public void onRuleDeletion(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        this.audienceConsumerPublishDAO.remove(ruleId, consumerId);
    }

    @Override
    @Nullable
    public CustomAudienceConsumerConfig fetchConsumerConfig(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO = this.audienceConsumerPublishDAO.getById(ruleId, consumerId);
        if (audienceConsumerPublishStatusDO == null) {
            return null;
        }
        AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO2 = audienceConsumerPublishStatusDO;
        return audienceConsumerPublishStatusDO2.getCustomAudienceConsumerConfig();
    }

    @Override
    @NotNull
    public JsonObject validateSchema(@NotNull String schema, @Nullable List<AudienceRecordVO> audienceRecords, @Nullable CustomPublisherStatusConfig params) {
        CustomPublisherStatusConfig customPublisherStatusConfig;
        List<AudienceRecordVO> mockAudienceRecords;
        Intrinsics.checkNotNullParameter((Object)schema, (String)"schema");
        List<AudienceRecordVO> list = audienceRecords;
        if (list == null) {
            list = mockAudienceRecords = this.generateMockAudienceRecords(2);
        }
        if ((customPublisherStatusConfig = params) == null) {
            customPublisherStatusConfig = this.createMockCustomPublisherConfig();
        }
        CustomPublisherStatusConfig mockPublisherConfig = customPublisherStatusConfig;
        return this.schemaParser.traverseAndReplace(schema, mockPublisherConfig, mockAudienceRecords);
    }

    private final CustomPublisherStatusConfig createMockCustomPublisherConfig() {
        return new CustomPublisherStatusConfig(1234566L, 1, true, null, 8, null);
    }

    /*
     * WARNING - void declaration
     */
    private final List<AudienceRecordVO> generateMockAudienceRecords(int numRecords) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = (Iterable)new IntRange(1, numRecords);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        Iterator iterator = $this$mapTo$iv$iv.iterator();
        while (iterator.hasNext()) {
            void i;
            int item$iv$iv;
            int n = item$iv$iv = ((IntIterator)iterator).nextInt();
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(new AudienceRecordVO("key" + (int)i, "user" + (int)i + "@example.com", "123456789" + (int)i, "madid" + (int)i, "John" + (int)i, "Doe" + (int)i, "J" + (int)i, "9021" + (int)i, "City" + (int)i, "State" + (int)i, "Country" + (int)i, 1990 + i, 5 + i, 12 + i, i % 2 == false ? "M" : "F", "sgwEntityId" + (int)i, null, "externalId" + (int)i));
        }
        return (List)destination$iv$iv;
    }

    @Override
    @Nullable
    public Object testPublishMockAudience(@NotNull String consumerId, @NotNull List<AudienceRecordVO> audienceRecords, @NotNull CustomAudienceConsumerConfig audienceConsumerConfig, @NotNull CustomPublisherStatusConfig publisherConfig, @NotNull AudienceOperationType type, @NotNull Continuation<? super AudienceConsumerApiResponse<Boolean>> $completion) {
        String url = type == AudienceOperationType.ADD_AUDIENCE ? audienceConsumerConfig.getAddUserUrl() : audienceConsumerConfig.getDeleteUserUrl();
        HttpMethod httpMethod = type == AudienceOperationType.ADD_AUDIENCE ? audienceConsumerConfig.getAddUserHttpMethod() : audienceConsumerConfig.getDeleteUserHttpMethod();
        String schema = type == AudienceOperationType.ADD_AUDIENCE ? audienceConsumerConfig.getAddUserSchema() : audienceConsumerConfig.getDeleteUserSchema();
        return this.audienceConsumerApiClient.updateAudience(consumerId, url, httpMethod, audienceRecords, schema, publisherConfig, audienceConsumerConfig.getAuthType(), audienceConsumerConfig.getAuthConfig(), $completion);
    }

    public static final /* synthetic */ AudienceConsumerApiClient access$getAudienceConsumerApiClient$p(AudienceConsumerPublishManagerImpl $this) {
        return $this.audienceConsumerApiClient;
    }
}

