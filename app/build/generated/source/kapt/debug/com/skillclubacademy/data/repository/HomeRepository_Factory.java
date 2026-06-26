package com.skillclubacademy.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class HomeRepository_Factory implements Factory<HomeRepository> {
  private final Provider<CourseRepository> courseRepositoryProvider;

  private final Provider<BranchRepository> branchRepositoryProvider;

  public HomeRepository_Factory(Provider<CourseRepository> courseRepositoryProvider,
      Provider<BranchRepository> branchRepositoryProvider) {
    this.courseRepositoryProvider = courseRepositoryProvider;
    this.branchRepositoryProvider = branchRepositoryProvider;
  }

  @Override
  public HomeRepository get() {
    return newInstance(courseRepositoryProvider.get(), branchRepositoryProvider.get());
  }

  public static HomeRepository_Factory create(Provider<CourseRepository> courseRepositoryProvider,
      Provider<BranchRepository> branchRepositoryProvider) {
    return new HomeRepository_Factory(courseRepositoryProvider, branchRepositoryProvider);
  }

  public static HomeRepository newInstance(CourseRepository courseRepository,
      BranchRepository branchRepository) {
    return new HomeRepository(courseRepository, branchRepository);
  }
}
