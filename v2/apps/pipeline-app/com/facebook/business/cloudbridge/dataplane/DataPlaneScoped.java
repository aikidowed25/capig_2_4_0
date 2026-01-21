/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Scope
 *  kotlin.Metadata
 *  kotlin.annotation.AnnotationRetention
 *  kotlin.annotation.MustBeDocumented
 *  kotlin.annotation.Retention
 */
package com.facebook.business.cloudbridge.dataplane;

import java.lang.annotation.Documented;
import java.lang.annotation.RetentionPolicy;
import javax.inject.Scope;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.MustBeDocumented;
import kotlin.annotation.Retention;

@MustBeDocumented
@Retention(value=AnnotationRetention.RUNTIME)
@Scope
@Documented
@java.lang.annotation.Retention(value=RetentionPolicy.RUNTIME)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000\u00a8\u0006\u0002"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/DataPlaneScoped;", "", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
public @interface DataPlaneScoped {
}

