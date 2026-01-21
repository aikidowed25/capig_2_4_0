/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureRolloutsManager
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureRolloutsManagerImpl
 *  dagger.Binds
 *  dagger.Module
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureRolloutsManager;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureRolloutsManagerImpl;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/PlatformGraphQLBindsModule;", "", "bindFeatureRolloutsManager", "Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/FeatureRolloutsManager;", "impl", "Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/FeatureRolloutsManagerImpl;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public interface PlatformGraphQLBindsModule {
    @Binds
    @NotNull
    public FeatureRolloutsManager bindFeatureRolloutsManager(@NotNull FeatureRolloutsManagerImpl var1);
}

