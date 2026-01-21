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
package com.facebook.business.audience.consumer.services.interfaces;

import com.facebook.business.audience.consumer.client.AudienceConsumerApiResponse;
import com.facebook.business.audience.consumer.vos.AudienceConsumerTypeVO;
import com.facebook.business.audience.consumer.vos.AudienceConsumerVO;
import com.facebook.business.audience.consumer.vos.AudienceOperationType;
import com.facebook.business.audience.consumer.vos.ConsumerJobSourceTypeVO;
import com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig;
import com.facebook.business.audience.vos.AudienceConsumerConfig;
import com.facebook.business.audience.vos.AudienceRecordVO;
import com.facebook.business.audience.vos.CustomAudienceConsumerConfig;
import io.vertx.core.json.JsonObject;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0007J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0005H&J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00020\u0005H&J\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J&\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0013H\u00a6@\u00a2\u0006\u0002\u0010\u0019JB\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00152\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u00a6@\u00a2\u0006\u0002\u0010#J,\u0010$\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010%\u001a\u00020&H\u00a6@\u00a2\u0006\u0002\u0010'J*\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00052\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00152\b\u0010+\u001a\u0004\u0018\u00010 H&\u00a8\u0006,"}, d2={"Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;", "", "addRule", "", "ruleId", "", "consumerId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkHealth", "createConsumer", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerVO;", "tenantId", "consumerName", "consumerType", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;", "deleteConsumerById", "", "getConsumerById", "getConsumerConfig", "Lcom/facebook/business/audience/vos/AudienceConsumerConfig;", "getConsumersByTenantId", "", "removeRule", "setupConsumer", "audienceConsumerConfig", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/vos/AudienceConsumerConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testConnection", "Lcom/facebook/business/audience/consumer/client/AudienceConsumerApiResponse;", "audienceRecords", "Lcom/facebook/business/audience/vos/AudienceRecordVO;", "Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;", "publisherConfig", "Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "type", "Lcom/facebook/business/audience/consumer/vos/AudienceOperationType;", "(Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;Lcom/facebook/business/audience/consumer/vos/AudienceOperationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "triggerConsumerJob", "source", "Lcom/facebook/business/audience/consumer/vos/ConsumerJobSourceTypeVO;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/consumer/vos/ConsumerJobSourceTypeVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateCustomSchema", "Lio/vertx/core/json/JsonObject;", "schema", "params", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceConsumerService {
    @NotNull
    public AudienceConsumerVO createConsumer(@NotNull String var1, @NotNull String var2, @NotNull AudienceConsumerTypeVO var3);

    public void deleteConsumerById(@NotNull String var1);

    @Nullable
    public Object addRule(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Boolean> var3);

    public void removeRule(@NotNull String var1, @NotNull String var2);

    @Nullable
    public List<AudienceConsumerVO> getConsumersByTenantId(@NotNull String var1);

    @Nullable
    public Object triggerConsumerJob(@NotNull String var1, @Nullable String var2, @NotNull ConsumerJobSourceTypeVO var3, @NotNull Continuation<? super Unit> var4);

    @Nullable
    public AudienceConsumerVO getConsumerById(@NotNull String var1);

    @Nullable
    public Object checkHealth(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Boolean> var3);

    @Nullable
    public Object setupConsumer(@NotNull String var1, @NotNull String var2, @NotNull AudienceConsumerConfig var3, @NotNull Continuation<? super Boolean> var4);

    @Nullable
    public AudienceConsumerConfig getConsumerConfig(@NotNull String var1, @NotNull String var2);

    @NotNull
    public JsonObject validateCustomSchema(@NotNull String var1, @Nullable List<AudienceRecordVO> var2, @Nullable CustomPublisherStatusConfig var3);

    @Nullable
    public Object testConnection(@NotNull String var1, @NotNull List<AudienceRecordVO> var2, @NotNull CustomAudienceConsumerConfig var3, @NotNull CustomPublisherStatusConfig var4, @NotNull AudienceOperationType var5, @NotNull Continuation<? super AudienceConsumerApiResponse<Boolean>> var6);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object triggerConsumerJob$default(AudienceConsumerService audienceConsumerService, String string, String string2, ConsumerJobSourceTypeVO consumerJobSourceTypeVO, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: triggerConsumerJob");
            }
            if ((n & 2) != 0) {
                string2 = null;
            }
            if ((n & 4) != 0) {
                consumerJobSourceTypeVO = ConsumerJobSourceTypeVO.CRON_JOB;
            }
            return audienceConsumerService.triggerConsumerJob(string, string2, consumerJobSourceTypeVO, (Continuation<? super Unit>)continuation);
        }
    }
}

