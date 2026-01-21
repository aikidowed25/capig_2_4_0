/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.lettuce.core.cluster.ClusterClientOptions
 *  io.lettuce.core.cluster.ClusterTopologyRefreshOptions
 *  io.lettuce.core.cluster.RedisClusterClient
 *  io.lettuce.core.cluster.api.StatefulRedisClusterConnection
 *  io.lettuce.core.cluster.api.reactive.RedisAdvancedClusterReactiveCommands
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.ratelimit.cache;

import io.lettuce.core.cluster.ClusterClientOptions;
import io.lettuce.core.cluster.ClusterTopologyRefreshOptions;
import io.lettuce.core.cluster.RedisClusterClient;
import io.lettuce.core.cluster.api.StatefulRedisClusterConnection;
import io.lettuce.core.cluster.api.reactive.RedisAdvancedClusterReactiveCommands;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/ratelimit/cache/RedisClusterFactory;", "", "()V", "redisUriPrefix", "", "create", "Lio/lettuce/core/cluster/api/reactive/RedisAdvancedClusterReactiveCommands;", "redisDiscoveryEndpoint", "signals.cloudbridge.v2.libs.cb-ratelimit.jar-java17"})
public final class RedisClusterFactory {
    @NotNull
    public static final RedisClusterFactory INSTANCE = new RedisClusterFactory();
    @NotNull
    private static final String redisUriPrefix = "redis://";

    private RedisClusterFactory() {
    }

    @NotNull
    public final RedisAdvancedClusterReactiveCommands<String, String> create(@NotNull String redisDiscoveryEndpoint) {
        Intrinsics.checkNotNullParameter((Object)redisDiscoveryEndpoint, (String)"redisDiscoveryEndpoint");
        ClusterTopologyRefreshOptions refreshOpts = ClusterTopologyRefreshOptions.builder().enablePeriodicRefresh(Duration.ofMinutes(1L)).enableAllAdaptiveRefreshTriggers().adaptiveRefreshTriggersTimeout(Duration.ofSeconds(30L)).closeStaleConnections(true).build();
        ClusterClientOptions clientOpts = ClusterClientOptions.builder().topologyRefreshOptions(refreshOpts).validateClusterNodeMembership(false).build();
        RedisClusterClient redisClusterClient = RedisClusterClient.create((String)(redisUriPrefix + redisDiscoveryEndpoint));
        Intrinsics.checkNotNullExpressionValue((Object)redisClusterClient, (String)"create(...)");
        RedisClusterClient client = redisClusterClient;
        client.setOptions(clientOpts);
        StatefulRedisClusterConnection statefulRedisClusterConnection = client.connect();
        Intrinsics.checkNotNullExpressionValue((Object)statefulRedisClusterConnection, (String)"connect(...)");
        StatefulRedisClusterConnection connection = statefulRedisClusterConnection;
        RedisAdvancedClusterReactiveCommands redisAdvancedClusterReactiveCommands = connection.reactive();
        Intrinsics.checkNotNullExpressionValue((Object)redisAdvancedClusterReactiveCommands, (String)"reactive(...)");
        return redisAdvancedClusterReactiveCommands;
    }
}

