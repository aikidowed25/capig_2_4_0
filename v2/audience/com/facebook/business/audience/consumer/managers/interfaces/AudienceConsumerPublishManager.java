/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.managers.interfaces;

import com.facebook.business.audience.consumer.client.AudienceConsumerApiResponse;
import com.facebook.business.audience.consumer.vos.AudienceOperationType;
import com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig;
import com.facebook.business.audience.vos.AudienceConsumerConfig;
import com.facebook.business.audience.vos.AudienceRecordVO;
import com.facebook.business.audience.vos.CustomAudienceConsumerConfig;
import com.facebook.business.audience.vos.PaginatedAudienceVO;
import io.vertx.core.json.JsonObject;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u001e\u0010\r\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J(\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00a6@\u00a2\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0016JB\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0015\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u00a6@\u00a2\u0006\u0002\u0010!J*\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00052\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u001eH&J\u001e\u0010&\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006'"}, d2={"Lcom/facebook/business/audience/consumer/managers/interfaces/AudienceConsumerPublishManager;", "", "fetchConsumerConfig", "Lcom/facebook/business/audience/vos/AudienceConsumerConfig;", "ruleId", "", "consumerId", "initJobSession", "", "sessionId", "", "isBatchRequest", "", "onNewRuleAdd", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRuleDeletion", "publishAudience", "paginatedAudienceVO", "Lcom/facebook/business/audience/vos/PaginatedAudienceVO;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/vos/PaginatedAudienceVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setupConsumerDestination", "audienceConsumerConfig", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/vos/AudienceConsumerConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testPublishMockAudience", "Lcom/facebook/business/audience/consumer/client/AudienceConsumerApiResponse;", "audienceRecords", "", "Lcom/facebook/business/audience/vos/AudienceRecordVO;", "Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;", "publisherConfig", "Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "type", "Lcom/facebook/business/audience/consumer/vos/AudienceOperationType;", "(Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;Lcom/facebook/business/audience/consumer/vos/AudienceOperationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateSchema", "Lio/vertx/core/json/JsonObject;", "schema", "params", "validateSetup", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceConsumerPublishManager {
    @Nullable
    public Object publishAudience(@NotNull String var1, @NotNull String var2, @Nullable PaginatedAudienceVO var3, @NotNull Continuation<? super Boolean> var4);

    @Nullable
    public Object onNewRuleAdd(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Unit> var3);

    public void onRuleDeletion(@NotNull String var1, @NotNull String var2);

    public void initJobSession(@NotNull String var1, @NotNull String var2, long var3, boolean var5);

    @Nullable
    public Object validateSetup(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Boolean> var3);

    @Nullable
    public Object setupConsumerDestination(@NotNull String var1, @NotNull String var2, @NotNull AudienceConsumerConfig var3, @NotNull Continuation<? super Boolean> var4);

    @Nullable
    public AudienceConsumerConfig fetchConsumerConfig(@NotNull String var1, @NotNull String var2);

    @NotNull
    public JsonObject validateSchema(@NotNull String var1, @Nullable List<AudienceRecordVO> var2, @Nullable CustomPublisherStatusConfig var3);

    @Nullable
    public Object testPublishMockAudience(@NotNull String var1, @NotNull List<AudienceRecordVO> var2, @NotNull CustomAudienceConsumerConfig var3, @NotNull CustomPublisherStatusConfig var4, @NotNull AudienceOperationType var5, @NotNull Continuation<? super AudienceConsumerApiResponse<Boolean>> var6);
}

