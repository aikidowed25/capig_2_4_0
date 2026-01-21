/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy
 *  dagger.Binds
 *  dagger.Module
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.updates;

import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.PhasedSolutionRolloutPolicy;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigReadManager;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.S3ConfigReadService;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH'\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/PhasedRolloutUpdateModule;", "", "bindPhasedRolloutPolicy", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionRolloutPolicy;", "policy", "Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/PhasedSolutionRolloutPolicy;", "bindRolloutConfigReadManager", "Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfigReadManager;", "impl", "Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/S3ConfigReadService;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface PhasedRolloutUpdateModule {
    @Binds
    @NotNull
    public RolloutConfigReadManager bindRolloutConfigReadManager(@NotNull S3ConfigReadService var1);

    @Binds
    @NotNull
    public SolutionRolloutPolicy bindPhasedRolloutPolicy(@NotNull PhasedSolutionRolloutPolicy var1);
}

