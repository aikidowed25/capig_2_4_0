/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.audience.managers.impls;

import com.facebook.business.audience.managers.impls.EventNameConditionEvaluator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventNameConditionEvaluator_Factory
implements Factory<EventNameConditionEvaluator> {
    public EventNameConditionEvaluator get() {
        return EventNameConditionEvaluator_Factory.newInstance();
    }

    public static EventNameConditionEvaluator_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EventNameConditionEvaluator newInstance() {
        return new EventNameConditionEvaluator();
    }

    private static final class InstanceHolder {
        private static final EventNameConditionEvaluator_Factory INSTANCE = new EventNameConditionEvaluator_Factory();

        private InstanceHolder() {
        }
    }
}

