package com.skillclubacademy;

import com.skillclubacademy.data.repository.BranchRepository;
import com.skillclubacademy.data.repository.CourseRepository;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<CourseRepository> courseRepositoryProvider;

  private final Provider<BranchRepository> branchRepositoryProvider;

  public MainActivity_MembersInjector(Provider<CourseRepository> courseRepositoryProvider,
      Provider<BranchRepository> branchRepositoryProvider) {
    this.courseRepositoryProvider = courseRepositoryProvider;
    this.branchRepositoryProvider = branchRepositoryProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<CourseRepository> courseRepositoryProvider,
      Provider<BranchRepository> branchRepositoryProvider) {
    return new MainActivity_MembersInjector(courseRepositoryProvider, branchRepositoryProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectCourseRepository(instance, courseRepositoryProvider.get());
    injectBranchRepository(instance, branchRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.skillclubacademy.MainActivity.courseRepository")
  public static void injectCourseRepository(MainActivity instance,
      CourseRepository courseRepository) {
    instance.courseRepository = courseRepository;
  }

  @InjectedFieldSignature("com.skillclubacademy.MainActivity.branchRepository")
  public static void injectBranchRepository(MainActivity instance,
      BranchRepository branchRepository) {
    instance.branchRepository = branchRepository;
  }
}
