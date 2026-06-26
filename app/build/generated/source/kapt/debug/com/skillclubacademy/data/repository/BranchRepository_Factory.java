package com.skillclubacademy.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class BranchRepository_Factory implements Factory<BranchRepository> {
  @Override
  public BranchRepository get() {
    return newInstance();
  }

  public static BranchRepository_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static BranchRepository newInstance() {
    return new BranchRepository();
  }

  private static final class InstanceHolder {
    private static final BranchRepository_Factory INSTANCE = new BranchRepository_Factory();
  }
}
