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
public final class CourseRepository_Factory implements Factory<CourseRepository> {
  @Override
  public CourseRepository get() {
    return newInstance();
  }

  public static CourseRepository_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CourseRepository newInstance() {
    return new CourseRepository();
  }

  private static final class InstanceHolder {
    private static final CourseRepository_Factory INSTANCE = new CourseRepository_Factory();
  }
}
