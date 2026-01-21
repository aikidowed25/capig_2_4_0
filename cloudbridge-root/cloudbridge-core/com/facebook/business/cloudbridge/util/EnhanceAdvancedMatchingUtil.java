/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.util;

import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig;
import com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil;
import com.facebook.business.cloudbridge.util.EventEnrichmentDTO;
import com.facebook.business.cloudbridge.util.SendFBLoginIDDTO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0086@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/util/EnhanceAdvancedMatchingUtil;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "(Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;)V", "getEventEnrichmentDTO", "Lcom/facebook/business/cloudbridge/util/EventEnrichmentDTO;", "tenantId", "", "eventEnrichmentInput", "", "(Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSendFBLoginIDDTO", "Lcom/facebook/business/cloudbridge/util/SendFBLoginIDDTO;", "sendFBLoginIDInput", "signals.cloudbridge.cloudbridge-root.cloudbridge-core.jar-java17"})
public final class EnhanceAdvancedMatchingUtil {
    @NotNull
    private final TenantAwareConfigDao configDao;

    @Inject
    public EnhanceAdvancedMatchingUtil(@NotNull TenantAwareConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.configDao = configDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getEventEnrichmentDTO(@NotNull String var1_1, @Nullable Boolean var2_2, @NotNull Continuation<? super EventEnrichmentDTO> $completion) {
        if (!($completion instanceof getEventEnrichmentDTO.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ EnhanceAdvancedMatchingUtil this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getEventEnrichmentDTO(null, null, (Continuation<? super EventEnrichmentDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = tenantId;
                $continuation.L$1 = eventEnrichmentInput;
                $continuation.label = 1;
                v0 = this.configDao.forTenant(tenantId).readConfig(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Continuation)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                eventEnrichmentInput = (Boolean)$continuation.L$1;
                tenantId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                eventBridgeConfig = (EventBridgeConfig)v0;
                v1 = eventEnrichmentInput;
                eventEnrichment = v1 != null ? v1.booleanValue() : eventBridgeConfig.getEventEnrichment();
                eventEnrichmentStatus = eventEnrichment != false ? "Yes" : "No";
                return new EventEnrichmentDTO(tenantId + ":enrichment", eventEnrichmentStatus);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getEventEnrichmentDTO$default(EnhanceAdvancedMatchingUtil enhanceAdvancedMatchingUtil, String string, Boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            bl = null;
        }
        return enhanceAdvancedMatchingUtil.getEventEnrichmentDTO(string, bl, (Continuation<? super EventEnrichmentDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getSendFBLoginIDDTO(@NotNull String var1_1, @Nullable Boolean var2_2, @NotNull Continuation<? super SendFBLoginIDDTO> $completion) {
        if (!($completion instanceof getSendFBLoginIDDTO.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ EnhanceAdvancedMatchingUtil this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getSendFBLoginIDDTO(null, null, (Continuation<? super SendFBLoginIDDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = tenantId;
                $continuation.L$1 = sendFBLoginIDInput;
                $continuation.label = 1;
                v0 = this.configDao.forTenant(tenantId).readConfig(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Continuation)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                sendFBLoginIDInput = (Boolean)$continuation.L$1;
                tenantId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                eventBridgeConfig = (EventBridgeConfig)v0;
                v1 = sendFBLoginIDInput;
                if (v1 == null) {
                    v1 = eventBridgeConfig.getFbLoginIDFlag();
                }
                sendFBLoginIDStatus = Intrinsics.areEqual((Object)(sendFBLoginID = v1), (Object)Boxing.boxBoolean((boolean)true)) != false ? "Yes" : (Intrinsics.areEqual((Object)sendFBLoginID, (Object)Boxing.boxBoolean((boolean)false)) != false ? "No" : "Null");
                return new SendFBLoginIDDTO(tenantId + ":sendFBLoginID", sendFBLoginIDStatus);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getSendFBLoginIDDTO$default(EnhanceAdvancedMatchingUtil enhanceAdvancedMatchingUtil, String string, Boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            bl = null;
        }
        return enhanceAdvancedMatchingUtil.getSendFBLoginIDDTO(string, bl, (Continuation<? super SendFBLoginIDDTO>)continuation);
    }
}

