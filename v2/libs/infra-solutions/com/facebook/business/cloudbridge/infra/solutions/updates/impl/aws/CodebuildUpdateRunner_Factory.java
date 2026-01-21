/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.CodeBuildEnvironmentVariables;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.CodebuildUpdateRunner;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CodebuildUpdateRunner_Factory
implements Factory<CodebuildUpdateRunner> {
    private final Provider<CodeBuildEnvironmentVariables> environmentVariablesProvider;

    public CodebuildUpdateRunner_Factory(Provider<CodeBuildEnvironmentVariables> environmentVariablesProvider) {
        this.environmentVariablesProvider = environmentVariablesProvider;
    }

    public CodebuildUpdateRunner get() {
        return CodebuildUpdateRunner_Factory.newInstance((CodeBuildEnvironmentVariables)this.environmentVariablesProvider.get());
    }

    public static CodebuildUpdateRunner_Factory create(Provider<CodeBuildEnvironmentVariables> environmentVariablesProvider) {
        return new CodebuildUpdateRunner_Factory(environmentVariablesProvider);
    }

    public static CodebuildUpdateRunner newInstance(CodeBuildEnvironmentVariables environmentVariables) {
        return new CodebuildUpdateRunner(environmentVariables);
    }
}

