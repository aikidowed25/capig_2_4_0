/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cdn.CDNInvalidationResult
 *  com.facebook.business.cloudbridge.cdn.CDNService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.AWSCDNUtils;
import com.facebook.business.cloudbridge.cdn.CDNInvalidationResult;
import com.facebook.business.cloudbridge.cdn.CDNService;
import com.facebook.business.cloudbridge.cdn.EKSCDNService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/cdn/EKSCDNService;", "Lcom/facebook/business/cloudbridge/cdn/CDNService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "cdnUtils", "Lcom/facebook/business/cloudbridge/cdn/AWSCDNUtils;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/cdn/AWSCDNUtils;)V", "invalidateCDN", "Lcom/facebook/business/cloudbridge/cdn/CDNInvalidationResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-cdn.jar-java17"})
public final class EKSCDNService
implements CDNService {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AWSCDNUtils cdnUtils;

    @Inject
    public EKSCDNService(@NotNull ConfigDao configDao, @NotNull AWSCDNUtils cdnUtils) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)cdnUtils, (String)"cdnUtils");
        this.configDao = configDao;
        this.cdnUtils = cdnUtils;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object invalidateCDN(@NotNull Continuation<? super CDNInvalidationResult> $completion) {
        if (!($completion instanceof invalidateCDN.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSCDNService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.invalidateCDN((Continuation<? super CDNInvalidationResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (EKSCDNService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                cloudfrontDomain = ((DomainConfig)v0).getFallbackDomainName();
                return this.cdnUtils.awsInvalidateCDN(cloudfrontDomain);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

