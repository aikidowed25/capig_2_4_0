/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.NotImplementedError
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Deferred
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.managers.impls;

import com.facebook.business.audience.consumer.client.AudienceConsumerApiResponse;
import com.facebook.business.audience.consumer.client.DfcaApiClient;
import com.facebook.business.audience.consumer.client.DfcaApiResponse;
import com.facebook.business.audience.consumer.client.DfcaPublisherSession;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerPublishDAO;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerSyncStatusDAO;
import com.facebook.business.audience.consumer.dos.AudienceConsumerPublishStatusDO;
import com.facebook.business.audience.consumer.dos.AudienceRuleSyncStatusDO;
import com.facebook.business.audience.consumer.managers.impls.MetaAudienceConsumerPublishManagerImpl;
import com.facebook.business.audience.consumer.managers.interfaces.AudienceConsumerPublishManager;
import com.facebook.business.audience.consumer.vos.AudienceConsumerTypeVO;
import com.facebook.business.audience.consumer.vos.AudienceOperationType;
import com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig;
import com.facebook.business.audience.consumer.vos.MetaAudienceRecordVO;
import com.facebook.business.audience.consumer.vos.PublishAudienceVO;
import com.facebook.business.audience.vos.AudienceConsumerConfig;
import com.facebook.business.audience.vos.AudienceRecordVO;
import com.facebook.business.audience.vos.CustomAudienceConsumerConfig;
import com.facebook.business.audience.vos.MetaAudienceConsumerConfig;
import com.facebook.business.audience.vos.PaginatedAudienceVO;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import io.vertx.core.json.JsonObject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J6\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\u001fJ\u001a\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J(\u0010#\u001a\u00020$2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0012H\u0016J2\u0010(\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0002J\u0018\u0010+\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u001e\u0010,\u001a\u00020$2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u001fJ\u0018\u0010-\u001a\u00020$2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J(\u0010.\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010/\u001a\u0004\u0018\u00010\u0010H\u0096@\u00a2\u0006\u0002\u00100J&\u00101\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00102\u001a\u000203H\u0096@\u00a2\u0006\u0002\u00104JB\u00105\u001a\b\u0012\u0004\u0012\u00020\u0012062\u0006\u0010\u0015\u001a\u00020\u00142\f\u00107\u001a\b\u0012\u0004\u0012\u000209082\u0006\u00102\u001a\u00020:2\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020=H\u0096@\u00a2\u0006\u0002\u0010>J \u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J*\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00142\u000e\u00107\u001a\n\u0012\u0004\u0012\u000209\u0018\u0001082\b\u0010D\u001a\u0004\u0018\u00010\u001dH\u0016J\u001e\u0010E\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u001fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006F"}, d2={"Lcom/facebook/business/audience/consumer/managers/impls/MetaAudienceConsumerPublishManagerImpl;", "Lcom/facebook/business/audience/consumer/managers/interfaces/AudienceConsumerPublishManager;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "dfcaClient", "Lcom/facebook/business/audience/consumer/client/DfcaApiClient;", "audienceConsumerPublishDAO", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerPublishDAO;", "audienceConsumerSyncStatusDAO", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerSyncStatusDAO;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/audience/consumer/client/DfcaApiClient;Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerPublishDAO;Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerSyncStatusDAO;)V", "logger", "Lmu/KLogger;", "convertAudienceList", "Lcom/facebook/business/audience/consumer/vos/PublishAudienceVO;", "audienceList", "Lcom/facebook/business/audience/vos/PaginatedAudienceVO;", "createAndSaveCustomAudience", "", "ruleId", "", "consumerId", "audienceName", "accessToken", "adAccountId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDfcaPublisherSession", "Lcom/facebook/business/audience/consumer/client/DfcaPublisherSession;", "publishConfig", "Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "ensureCAToSAccepted", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchConsumerConfig", "Lcom/facebook/business/audience/vos/MetaAudienceConsumerConfig;", "genAudienceName", "initJobSession", "", "sessionId", "", "isBatchRequest", "initPublishStatusDO", "Lcom/facebook/business/audience/consumer/dos/AudienceConsumerPublishStatusDO;", "customAudienceId", "isCustomAudienceExists", "onNewRuleAdd", "onRuleDeletion", "publishAudience", "paginatedAudienceVO", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/vos/PaginatedAudienceVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setupConsumerDestination", "audienceConsumerConfig", "Lcom/facebook/business/audience/vos/AudienceConsumerConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/vos/AudienceConsumerConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testPublishMockAudience", "Lcom/facebook/business/audience/consumer/client/AudienceConsumerApiResponse;", "audienceRecords", "", "Lcom/facebook/business/audience/vos/AudienceRecordVO;", "Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;", "publisherConfig", "type", "Lcom/facebook/business/audience/consumer/vos/AudienceOperationType;", "(Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;Lcom/facebook/business/audience/consumer/vos/AudienceOperationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePublishStatus", "audienceConsumerPublishStatusDO", "validateSchema", "Lio/vertx/core/json/JsonObject;", "schema", "params", "validateSetup", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nMetaAudienceConsumerPublishManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaAudienceConsumerPublishManagerImpl.kt\ncom/facebook/business/audience/consumer/managers/impls/MetaAudienceConsumerPublishManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,375:1\n1#2:376\n1557#3:377\n1628#3,3:378\n1557#3:381\n1628#3,3:382\n*S KotlinDebug\n*F\n+ 1 MetaAudienceConsumerPublishManagerImpl.kt\ncom/facebook/business/audience/consumer/managers/impls/MetaAudienceConsumerPublishManagerImpl\n*L\n235#1:377\n235#1:378,3\n257#1:381\n257#1:382,3\n*E\n"})
public final class MetaAudienceConsumerPublishManagerImpl
implements AudienceConsumerPublishManager {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final DfcaApiClient dfcaClient;
    @NotNull
    private final AudienceConsumerPublishDAO audienceConsumerPublishDAO;
    @NotNull
    private final AudienceConsumerSyncStatusDAO audienceConsumerSyncStatusDAO;
    @NotNull
    private final KLogger logger;

    @Inject
    public MetaAudienceConsumerPublishManagerImpl(@NotNull CloudBridgeScopes scopes, @NotNull DfcaApiClient dfcaClient, @NotNull AudienceConsumerPublishDAO audienceConsumerPublishDAO, @NotNull AudienceConsumerSyncStatusDAO audienceConsumerSyncStatusDAO) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)dfcaClient, (String)"dfcaClient");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerPublishDAO, (String)"audienceConsumerPublishDAO");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerSyncStatusDAO, (String)"audienceConsumerSyncStatusDAO");
        this.scopes = scopes;
        this.dfcaClient = dfcaClient;
        this.audienceConsumerPublishDAO = audienceConsumerPublishDAO;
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
        var17_5 = $completion;
        if ((var17_5.label & -2147483648) != 0) {
            var17_5.label -= -2147483648;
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
                final /* synthetic */ MetaAudienceConsumerPublishManagerImpl this$0;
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
        var18_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.audienceConsumerPublishDAO.getById(ruleId, consumerId);
                if (v0 == null) {
                    return Boxing.boxBoolean((boolean)false);
                }
                audienceConsumerPublishStatusDO = v0;
                if (!Intrinsics.areEqual((Object)audienceConsumerPublishStatusDO.getConsumerType(), (Object)AudienceConsumerTypeVO.META.toString())) {
                    this.logger.error((Function0)new Function0<Object>(ruleId, consumerId){
                        final /* synthetic */ String $ruleId;
                        final /* synthetic */ String $consumerId;
                        {
                            this.$ruleId = $ruleId;
                            this.$consumerId = $consumerId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Wrong consumer type for rule id " + this.$ruleId + " consumer id " + this.$consumerId;
                        }
                    });
                    return Boxing.boxBoolean((boolean)false);
                }
                metaAudienceConsumerConfig = audienceConsumerPublishStatusDO.getMetaAudienceConsumerConfig();
                if (metaAudienceConsumerConfig == null) {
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
                customAudienceId = metaAudienceConsumerConfig.getCustomAudienceId();
                if (customAudienceId == null) {
                    this.logger.error((Function0)new Function0<Object>(ruleId, consumerId){
                        final /* synthetic */ String $ruleId;
                        final /* synthetic */ String $consumerId;
                        {
                            this.$ruleId = $ruleId;
                            this.$consumerId = $consumerId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Custom Audience not set up for rule id " + this.$ruleId + " consumer id " + this.$consumerId;
                        }
                    });
                    return Boxing.boxBoolean((boolean)false);
                }
                accessToken = metaAudienceConsumerConfig.getAccessToken();
                publishConfig = audienceConsumerPublishStatusDO.getAudienceConsumerPublisherConfig();
                if (publishConfig == null) {
                    this.logger.error((Function0)new Function0<Object>(ruleId, consumerId){
                        final /* synthetic */ String $ruleId;
                        final /* synthetic */ String $consumerId;
                        {
                            this.$ruleId = $ruleId;
                            this.$consumerId = $consumerId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Audience Consumer Publish status not set up for rule id " + this.$ruleId + " consumer id " + this.$consumerId;
                        }
                    });
                    return Boxing.boxBoolean((boolean)false);
                }
                v1 = this.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getSimpleName(...)");
                scope = this.scopes.newScope(v1);
                session = this.createDfcaPublisherSession(publishConfig);
                v2 = paginatedAudienceVO;
                if (v2 != null) {
                    it = v2;
                    $i$a$-let-MetaAudienceConsumerPublishManagerImpl$publishAudience$publishAudienceVO$1 = false;
                    v3 = this.convertAudienceList((PaginatedAudienceVO)it);
                } else {
                    v3 = null;
                }
                publishAudienceVO = v3;
                addResultDeferred = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(publishAudienceVO, this, accessToken, customAudienceId, session, null){
                    int label;
                    final /* synthetic */ PublishAudienceVO $publishAudienceVO;
                    final /* synthetic */ MetaAudienceConsumerPublishManagerImpl this$0;
                    final /* synthetic */ String $accessToken;
                    final /* synthetic */ String $customAudienceId;
                    final /* synthetic */ DfcaPublisherSession $session;
                    {
                        this.$publishAudienceVO = $publishAudienceVO;
                        this.this$0 = $receiver;
                        this.$accessToken = $accessToken;
                        this.$customAudienceId = $customAudienceId;
                        this.$session = $session;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var9_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                v0 = this.$publishAudienceVO;
                                if (v0 == null || (v0 = v0.getAddedRecords()) == null) ** GOTO lbl-1000
                                var2_3 = v0;
                                var3_4 = this.this$0;
                                var4_5 = this.$accessToken;
                                var5_6 = this.$customAudienceId;
                                var6_7 = this.$session;
                                it = var2_3;
                                $i$a$-let-MetaAudienceConsumerPublishManagerImpl$publishAudience$addResultDeferred$1$1 = false;
                                this.label = 1;
                                v1 = MetaAudienceConsumerPublishManagerImpl.access$getDfcaClient$p(var3_4).addAudience(var4_5, var5_6, var6_7, (List<MetaAudienceRecordVO>)it, (Continuation<? super DfcaApiResponse<Boolean>>)this);
                                if (v1 == var9_2) {
                                    return var9_2;
                                }
                                ** GOTO lbl23
                            }
                            case 1: {
                                $i$a$-let-MetaAudienceConsumerPublishManagerImpl$publishAudience$addResultDeferred$1$1 = false;
                                ResultKt.throwOnFailure((Object)$result);
                                v1 = $result;
lbl23:
                                // 2 sources

                                v2 = (Boolean)((DfcaApiResponse)v1).getSuccess();
                                v0 = v2;
                                if (v2 != null) {
                                    v3 = v0.booleanValue();
                                } else lbl-1000:
                                // 2 sources

                                {
                                    v3 = true;
                                }
                                return Boxing.boxBoolean((boolean)v3);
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
                removeResultDeferred = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(publishAudienceVO, this, accessToken, customAudienceId, null){
                    int label;
                    final /* synthetic */ PublishAudienceVO $publishAudienceVO;
                    final /* synthetic */ MetaAudienceConsumerPublishManagerImpl this$0;
                    final /* synthetic */ String $accessToken;
                    final /* synthetic */ String $customAudienceId;
                    {
                        this.$publishAudienceVO = $publishAudienceVO;
                        this.this$0 = $receiver;
                        this.$accessToken = $accessToken;
                        this.$customAudienceId = $customAudienceId;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                v0 = this.$publishAudienceVO;
                                if (v0 == null || (v0 = v0.getRemovedRecords()) == null) ** GOTO lbl-1000
                                var2_3 = v0;
                                var3_4 = this.this$0;
                                var4_5 = this.$accessToken;
                                var5_6 = this.$customAudienceId;
                                it = var2_3;
                                $i$a$-let-MetaAudienceConsumerPublishManagerImpl$publishAudience$removeResultDeferred$1$1 = false;
                                this.label = 1;
                                v1 = MetaAudienceConsumerPublishManagerImpl.access$getDfcaClient$p(var3_4).removeAudience(var4_5, var5_6, (List<MetaAudienceRecordVO>)it, (Continuation<? super DfcaApiResponse<Boolean>>)this);
                                if (v1 == var8_2) {
                                    return var8_2;
                                }
                                ** GOTO lbl22
                            }
                            case 1: {
                                $i$a$-let-MetaAudienceConsumerPublishManagerImpl$publishAudience$removeResultDeferred$1$1 = false;
                                ResultKt.throwOnFailure((Object)$result);
                                v1 = $result;
lbl22:
                                // 2 sources

                                v2 = (Boolean)((DfcaApiResponse)v1).getSuccess();
                                v0 = v2;
                                if (v2 != null) {
                                    v3 = v0.booleanValue();
                                } else lbl-1000:
                                // 2 sources

                                {
                                    v3 = true;
                                }
                                return Boxing.boxBoolean((boolean)v3);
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
                $continuation.L$4 = removeResultDeferred;
                $continuation.label = 1;
                v4 = addResultDeferred.await((Continuation)$continuation);
                if (v4 == var18_7) {
                    return var18_7;
                }
                ** GOTO lbl65
            }
            case 1: {
                removeResultDeferred = (Deferred)$continuation.L$4;
                audienceConsumerPublishStatusDO = (AudienceConsumerPublishStatusDO)$continuation.L$3;
                consumerId = (String)$continuation.L$2;
                ruleId = (String)$continuation.L$1;
                this = (MetaAudienceConsumerPublishManagerImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl65:
                // 2 sources

                if (!((Boolean)v4).booleanValue()) ** GOTO lbl-1000
                $continuation.L$0 = this;
                $continuation.L$1 = ruleId;
                $continuation.L$2 = consumerId;
                $continuation.L$3 = audienceConsumerPublishStatusDO;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v5 = removeResultDeferred.await((Continuation)$continuation);
                if (v5 == var18_7) {
                    return var18_7;
                }
                ** GOTO lbl83
            }
            case 2: {
                audienceConsumerPublishStatusDO = (AudienceConsumerPublishStatusDO)$continuation.L$3;
                consumerId = (String)$continuation.L$2;
                ruleId = (String)$continuation.L$1;
                this = (MetaAudienceConsumerPublishManagerImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl83:
                // 2 sources

                if (((Boolean)v5).booleanValue()) {
                    v6 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v6 = publishStatus = false;
                }
                if (publishStatus) {
                    this.updatePublishStatus(audienceConsumerPublishStatusDO, ruleId, consumerId);
                }
                return Boxing.boxBoolean((boolean)(publishStatus != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final DfcaPublisherSession createDfcaPublisherSession(CustomPublisherStatusConfig publishConfig) {
        return new DfcaPublisherSession(publishConfig.getSessionId(), publishConfig.getBatchSeq(), publishConfig.getLastBatchFlag());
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
    public Object onNewRuleAdd(@NotNull String ruleId, @NotNull String consumerId, @NotNull Continuation<? super Unit> $completion) {
        String string = "Not yet implemented";
        throw new NotImplementedError("An operation is not implemented: " + string);
    }

    private final boolean isCustomAudienceExists(String ruleId, String consumerId) {
        Object object = this.audienceConsumerPublishDAO.getById(ruleId, consumerId);
        if (object == null || (object = ((AudienceConsumerPublishStatusDO)object).getMetaAudienceConsumerConfig()) == null) {
            return false;
        }
        Object consumerConfig = object;
        String customAudienceId = ((MetaAudienceConsumerConfig)consumerConfig).getCustomAudienceId();
        return customAudienceId != null;
    }

    /*
     * Unable to fully structure code
     */
    private final Object createAndSaveCustomAudience(String var1_1, String var2_2, String var3_3, String var4_4, String var5_5, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof createAndSaveCustomAudience.1)) ** GOTO lbl-1000
        var10_7 = $completion;
        if ((var10_7.label & -2147483648) != 0) {
            var10_7.label -= -2147483648;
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
                final /* synthetic */ MetaAudienceConsumerPublishManagerImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return MetaAudienceConsumerPublishManagerImpl.access$createAndSaveCustomAudience(this.this$0, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = ruleId;
                $continuation.L$2 = consumerId;
                $continuation.L$3 = accessToken;
                $continuation.L$4 = adAccountId;
                $continuation.label = 1;
                v0 = this.dfcaClient.createCustomAudience(accessToken, adAccountId, (String)audienceName, (Continuation<? super DfcaApiResponse<String>>)$continuation);
                if (v0 == var11_9) {
                    return var11_9;
                }
                ** GOTO lbl30
            }
            case 1: {
                adAccountId = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                consumerId = (String)$continuation.L$2;
                ruleId = (String)$continuation.L$1;
                this = (MetaAudienceConsumerPublishManagerImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                v1 = (String)((DfcaApiResponse)v0).getSuccess();
                if (v1 == null) {
                    return Boxing.boxBoolean((boolean)false);
                }
                newCustomAudienceId = v1;
                audienceConsumerPublishStatusDO = this.initPublishStatusDO(ruleId, consumerId, newCustomAudienceId, accessToken, adAccountId);
                this.audienceConsumerPublishDAO.saveOrUpdate(audienceConsumerPublishStatusDO);
                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object ensureCAToSAccepted(String var1_1, String var2_2, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof ensureCAToSAccepted.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ MetaAudienceConsumerPublishManagerImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return MetaAudienceConsumerPublishManagerImpl.access$ensureCAToSAccepted(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = adAccountId;
                $continuation.L$2 = accessToken;
                $continuation.label = 1;
                v0 = this.dfcaClient.checkCAToS(accessToken, adAccountId, (Continuation<? super DfcaApiResponse<Boolean>>)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                accessToken = (String)$continuation.L$2;
                adAccountId = (String)$continuation.L$1;
                this = (MetaAudienceConsumerPublishManagerImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                if ((checkRes = (DfcaApiResponse)v0).getError() != null) {
                    this.logger.error((Function0)new Function0<Object>((DfcaApiResponse<Boolean>)checkRes){
                        final /* synthetic */ DfcaApiResponse<Boolean> $checkRes;
                        {
                            this.$checkRes = $checkRes;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to check CAToS: " + this.$checkRes.getError().getMessage();
                        }
                    });
                    return Boxing.boxBoolean((boolean)false);
                }
                if (Intrinsics.areEqual(checkRes.getSuccess(), (Object)Boxing.boxBoolean((boolean)true))) ** GOTO lbl45
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.dfcaClient.acceptCAToS(accessToken, adAccountId, (Continuation<? super DfcaApiResponse<Boolean>>)$continuation);
                if (v1 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl42
            }
            case 2: {
                this = (MetaAudienceConsumerPublishManagerImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                if ((acceptRes = (DfcaApiResponse)v1).getError() != null) {
                    this.logger.error((Function0)new Function0<Object>((DfcaApiResponse<Boolean>)acceptRes){
                        final /* synthetic */ DfcaApiResponse<Boolean> $acceptRes;
                        {
                            this.$acceptRes = $acceptRes;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to accept CAToS: " + this.$acceptRes.getError().getMessage();
                        }
                    });
                    return Boxing.boxBoolean((boolean)false);
                }
lbl45:
                // 3 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final AudienceConsumerPublishStatusDO initPublishStatusDO(String ruleId, String consumerId, String customAudienceId, String accessToken, String adAccountId) {
        String string = AudienceConsumerTypeVO.META.toString();
        MetaAudienceConsumerConfig metaAudienceConsumerConfig = new MetaAudienceConsumerConfig(accessToken, adAccountId, customAudienceId);
        CustomPublisherStatusConfig customPublisherStatusConfig = new CustomPublisherStatusConfig(null, null, null, null, 8, null);
        return new AudienceConsumerPublishStatusDO(ruleId, consumerId, string, null, null, metaAudienceConsumerConfig, customPublisherStatusConfig);
    }

    @Override
    public void initJobSession(@NotNull String ruleId, @NotNull String consumerId, long sessionId, boolean isBatchRequest) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO = this.audienceConsumerPublishDAO.getById(ruleId, consumerId);
        if (audienceConsumerPublishStatusDO == null) {
            return;
        }
        AudienceConsumerPublishStatusDO currentPublisherStatus = audienceConsumerPublishStatusDO;
        CustomPublisherStatusConfig publisherConfig = currentPublisherStatus.getAudienceConsumerPublisherConfig();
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
        AudienceConsumerPublishStatusDO updatedPublisherStatus = AudienceConsumerPublishStatusDO.copy$default(currentPublisherStatus, null, null, null, null, null, null, new CustomPublisherStatusConfig(sessionId, 1, !isBatchRequest, null, 8, null), 63, null);
        this.audienceConsumerPublishDAO.saveOrUpdate(updatedPublisherStatus);
    }

    /*
     * WARNING - void declaration
     */
    private final PublishAudienceVO convertAudienceList(PaginatedAudienceVO audienceList) {
        void $this$mapTo$iv$iv;
        Collection collection;
        void $this$mapTo$iv$iv2;
        Iterable $this$map$iv = audienceList.getAddedRecords();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Iterable destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv2) {
            void record;
            AudienceRecordVO audienceRecordVO = (AudienceRecordVO)item$iv$iv;
            collection = destination$iv$iv;
            boolean bl = false;
            collection.add(new MetaAudienceRecordVO(record.getEmail(), record.getPhone(), record.getGender(), record.getFirstName(), record.getLastName(), record.getFirstInitial(), record.getState(), record.getCity(), record.getZipCode(), record.getCountry(), record.getMadid(), record.getBirthYear(), record.getBirthMonth(), record.getBirthDay(), record.getExternalId()));
        }
        List addedRecords = (List)destination$iv$iv;
        Iterable $this$map$iv2 = audienceList.getRemovedRecords();
        boolean $i$f$map2 = false;
        destination$iv$iv = $this$map$iv2;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
        boolean $i$f$mapTo2 = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void record;
            AudienceRecordVO bl = (AudienceRecordVO)item$iv$iv;
            collection = destination$iv$iv2;
            boolean bl2 = false;
            collection.add(new MetaAudienceRecordVO(record.getEmail(), record.getPhone(), record.getGender(), record.getFirstName(), record.getLastName(), record.getFirstInitial(), record.getState(), record.getCity(), record.getZipCode(), record.getCountry(), record.getMadid(), record.getBirthYear(), record.getBirthMonth(), record.getBirthDay(), record.getExternalId()));
        }
        List removedRecords = (List)destination$iv$iv2;
        long estimatedTotalRecords = (long)addedRecords.size() + (long)removedRecords.size();
        return new PublishAudienceVO(estimatedTotalRecords, addedRecords, removedRecords);
    }

    @Override
    public void onRuleDeletion(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        this.audienceConsumerPublishDAO.remove(ruleId, consumerId);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object validateSetup(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof validateSetup.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ MetaAudienceConsumerPublishManagerImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.validateSetup(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.audienceConsumerPublishDAO.getById((String)ruleId, (String)consumerId);
                if (v0 == null) {
                    return Boxing.boxBoolean((boolean)true);
                }
                publishStatusDO = v0;
                v1 = publishStatusDO.getMetaAudienceConsumerConfig();
                if (v1 == null) {
                    return Boxing.boxBoolean((boolean)false);
                }
                consumerConfig = v1;
                accessToken = consumerConfig.getAccessToken();
                v2 = consumerConfig.getCustomAudienceId();
                if (v2 == null) {
                    return Boxing.boxBoolean((boolean)true);
                }
                customAudienceId = v2;
                $continuation.label = 1;
                v3 = this.dfcaClient.checkCustomAudienceStatus(accessToken, customAudienceId, (Continuation<? super DfcaApiResponse<Boolean>>)$continuation);
                if (v3 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl33
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl33:
                // 2 sources

                v4 = (Boolean)((DfcaApiResponse)v3).getSuccess();
                return Boxing.boxBoolean((boolean)(v4 != null ? v4 : false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object setupConsumerDestination(@NotNull String var1_1, @NotNull String var2_2, @NotNull AudienceConsumerConfig var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof setupConsumerDestination.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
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
                final /* synthetic */ MetaAudienceConsumerPublishManagerImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setupConsumerDestination(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!(audienceConsumerConfig instanceof MetaAudienceConsumerConfig)) {
                    this.logger.warn("Setup for Meta DFCA consumer has wrong config type.");
                    return Boxing.boxBoolean((boolean)false);
                }
                adAccountId = ((MetaAudienceConsumerConfig)audienceConsumerConfig).getAdAccountId();
                accessToken = ((MetaAudienceConsumerConfig)audienceConsumerConfig).getAccessToken();
                $continuation.L$0 = this;
                $continuation.L$1 = ruleId;
                $continuation.L$2 = consumerId;
                $continuation.L$3 = adAccountId;
                $continuation.L$4 = accessToken;
                $continuation.label = 1;
                v0 = this.ensureCAToSAccepted(adAccountId, accessToken, (Continuation<? super Boolean>)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl35
            }
            case 1: {
                accessToken = (String)$continuation.L$4;
                adAccountId = (String)$continuation.L$3;
                consumerId = (String)$continuation.L$2;
                ruleId = (String)$continuation.L$1;
                this = (MetaAudienceConsumerPublishManagerImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl35:
                // 2 sources

                if (!(canUpdate = ((Boolean)v0).booleanValue())) {
                    this.logger.error("Failed to ensure CAToS accepted for adAccountId: " + adAccountId + " and accessToken: " + StringsKt.take((String)accessToken, (int)4) + "..." + StringsKt.takeLast((String)accessToken, (int)4));
                    return Boxing.boxBoolean((boolean)false);
                }
                if (this.isCustomAudienceExists(ruleId, consumerId)) {
                    this.logger.info("Custom Audience already exists for rule: " + ruleId);
                    return Boxing.boxBoolean((boolean)false);
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v1 = this.createAndSaveCustomAudience(ruleId, var2_2, this.genAudienceName(ruleId), accessToken, adAccountId, (Continuation<? super Boolean>)$continuation);
                if (v1 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl54
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl54:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String genAudienceName(String ruleId) {
        String lastFourDigits = StringsKt.takeLast((String)ruleId, (int)4);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String currentDate = dateFormat.format(new Date());
        String audienceName = "SGW_" + lastFourDigits + "_createdOn_" + currentDate;
        return audienceName;
    }

    @Override
    @Nullable
    public MetaAudienceConsumerConfig fetchConsumerConfig(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO = this.audienceConsumerPublishDAO.getById(ruleId, consumerId);
        if (audienceConsumerPublishStatusDO == null) {
            return null;
        }
        AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO2 = audienceConsumerPublishStatusDO;
        return audienceConsumerPublishStatusDO2.getMetaAudienceConsumerConfig();
    }

    @Override
    @NotNull
    public JsonObject validateSchema(@NotNull String schema, @Nullable List<AudienceRecordVO> audienceRecords, @Nullable CustomPublisherStatusConfig params) {
        Intrinsics.checkNotNullParameter((Object)schema, (String)"schema");
        String string = "Not yet implemented";
        throw new NotImplementedError("An operation is not implemented: " + string);
    }

    @Override
    @Nullable
    public Object testPublishMockAudience(@NotNull String consumerId, @NotNull List<AudienceRecordVO> audienceRecords, @NotNull CustomAudienceConsumerConfig audienceConsumerConfig, @NotNull CustomPublisherStatusConfig publisherConfig, @NotNull AudienceOperationType type, @NotNull Continuation<? super AudienceConsumerApiResponse<Boolean>> $completion) {
        String string = "Not yet implemented";
        throw new NotImplementedError("An operation is not implemented: " + string);
    }

    public static final /* synthetic */ DfcaApiClient access$getDfcaClient$p(MetaAudienceConsumerPublishManagerImpl $this) {
        return $this.dfcaClient;
    }

    public static final /* synthetic */ Object access$createAndSaveCustomAudience(MetaAudienceConsumerPublishManagerImpl $this, String ruleId, String consumerId, String audienceName, String accessToken, String adAccountId, Continuation $completion) {
        return $this.createAndSaveCustomAudience(ruleId, consumerId, audienceName, accessToken, adAccountId, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$ensureCAToSAccepted(MetaAudienceConsumerPublishManagerImpl $this, String adAccountId, String accessToken, Continuation $completion) {
        return $this.ensureCAToSAccepted(adAccountId, accessToken, (Continuation<? super Boolean>)$completion);
    }
}

