/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.RedisClusterConfig
 *  dagger.Module
 *  dagger.Provides
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.ratelimit;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.ratelimit.RateLimiter;
import com.facebook.business.cloudbridge.ratelimit.RateLimiterImpl;
import com.facebook.business.cloudbridge.ratelimit.cache.NoOpRateLimiter;
import com.facebook.business.cloudbridge.ratelimit.cache.RedisClusterFactory;
import com.facebook.business.cloudbridge.ratelimit.cache.RedisRateLimitService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.RedisClusterConfig;
import dagger.Module;
import dagger.Provides;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/ratelimit/RateLimitModule;", "", "()V", "provideRateLimiter", "Lcom/facebook/business/cloudbridge/ratelimit/RateLimiter;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "configImageCacheWrapper", "Lcom/facebook/business/cloudbridge/dao/cache/ConfigImageCacheWrapper;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "signals.cloudbridge.v2.libs.cb-ratelimit.jar-java17"})
public final class RateLimitModule {
    @Provides
    @NotNull
    public final RateLimiter provideRateLimiter(@NotNull ConfigDao configDao, @NotNull ConfigImageCacheWrapper configImageCacheWrapper, @NotNull Meters meters, @NotNull ClusterMetadata clusterMetadata, @NotNull ClusterDataService clusterDataService) {
        String discoveryEndpoint2;
        String string;
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)configImageCacheWrapper, (String)"configImageCacheWrapper");
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        if (clusterMetadata.getClusterType() == ClusterType.GCP_GKE) {
            redisClusterConfig = (Map)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends String>>, Object>(clusterDataService, null){
                int label;
                final /* synthetic */ ClusterDataService $clusterDataService;
                {
                    this.$clusterDataService = $clusterDataService;
                    super(2, $completion);
                }

                /*
                 * WARNING - void declaration
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public final Object invokeSuspend(Object object) {
                    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)object);
                            this.label = 1;
                            Object object3 = this.$clusterDataService.getDataEntry(new RedisClusterConfig(null, 1, null).getKey(), (Continuation)this);
                            if (object3 != object2) return object3;
                            return object2;
                        }
                        case 1: {
                            void $result;
                            ResultKt.throwOnFailure((Object)$result);
                            Object object3 = $result;
                            return object3;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                }

                public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, String>> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
            string = (String)redisClusterConfig.get("discoveryEndpoint");
            if (string == null) {
                string = "";
            }
        } else {
            redisClusterConfig = (RedisClusterConfig)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super RedisClusterConfig>, Object>(configDao, null){
                int label;
                final /* synthetic */ ConfigDao $configDao;
                {
                    this.$configDao = $configDao;
                    super(2, $completion);
                }

                /*
                 * WARNING - void declaration
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public final Object invokeSuspend(Object object) {
                    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)object);
                            this.label = 1;
                            Object object3 = this.$configDao.readConfig(Reflection.getOrCreateKotlinClass(RedisClusterConfig.class), (Continuation)this);
                            if (object3 != object2) return object3;
                            return object2;
                        }
                        case 1: {
                            void $result;
                            ResultKt.throwOnFailure((Object)$result);
                            Object object3 = $result;
                            return object3;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                }

                public final Object invoke(CoroutineScope p1, Continuation<? super RedisClusterConfig> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
            string = redisClusterConfig.getDiscoveryEndpoint();
        }
        if (((CharSequence)(discoveryEndpoint2 = string)).length() > 0) {
            RedisRateLimitService rateLimitService = new RedisRateLimitService(meters, RedisClusterFactory.INSTANCE.create(discoveryEndpoint2));
            return new RateLimiterImpl(rateLimitService, configImageCacheWrapper);
        }
        return new NoOpRateLimiter();
    }
}

