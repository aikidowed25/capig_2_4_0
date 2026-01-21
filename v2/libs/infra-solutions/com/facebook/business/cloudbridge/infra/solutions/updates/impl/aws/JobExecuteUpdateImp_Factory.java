/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.JobExecuteUpdateImp;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class JobExecuteUpdateImp_Factory
implements Factory<JobExecuteUpdateImp> {
    public JobExecuteUpdateImp get() {
        return JobExecuteUpdateImp_Factory.newInstance();
    }

    public static JobExecuteUpdateImp_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static JobExecuteUpdateImp newInstance() {
        return new JobExecuteUpdateImp();
    }

    private static final class InstanceHolder {
        private static final JobExecuteUpdateImp_Factory INSTANCE = new JobExecuteUpdateImp_Factory();

        private InstanceHolder() {
        }
    }
}

