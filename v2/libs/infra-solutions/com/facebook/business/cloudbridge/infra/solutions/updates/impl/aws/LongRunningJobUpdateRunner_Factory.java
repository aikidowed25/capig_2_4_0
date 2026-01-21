/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.CodeBuildEnvironmentVariables;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.LongRunningJobUpdateRunner;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LongRunningJobUpdateRunner_Factory
implements Factory<LongRunningJobUpdateRunner> {
    private final Provider<CodeBuildEnvironmentVariables> environmentVariablesProvider;
    private final Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider;

    public LongRunningJobUpdateRunner_Factory(Provider<CodeBuildEnvironmentVariables> environmentVariablesProvider, Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider) {
        this.environmentVariablesProvider = environmentVariablesProvider;
        this.asyncJobTriggerServiceProvider = asyncJobTriggerServiceProvider;
    }

    public LongRunningJobUpdateRunner get() {
        return LongRunningJobUpdateRunner_Factory.newInstance((CodeBuildEnvironmentVariables)this.environmentVariablesProvider.get(), (AsyncJobTriggerService)this.asyncJobTriggerServiceProvider.get());
    }

    public static LongRunningJobUpdateRunner_Factory create(Provider<CodeBuildEnvironmentVariables> environmentVariablesProvider, Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider) {
        return new LongRunningJobUpdateRunner_Factory(environmentVariablesProvider, asyncJobTriggerServiceProvider);
    }

    public static LongRunningJobUpdateRunner newInstance(CodeBuildEnvironmentVariables environmentVariables, AsyncJobTriggerService asyncJobTriggerService) {
        return new LongRunningJobUpdateRunner(environmentVariables, asyncJobTriggerService);
    }
}

