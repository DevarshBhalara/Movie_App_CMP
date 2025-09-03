package org.movie_app_cmp.project.di

import org.koin.core.module.Module
import org.koin.dsl.module
import org.movie_app_cmp.project.core.data.HttpClientFactory
import org.movie_app_cmp.project.core.network.RemoteMovieDataSource
import org.movie_app_cmp.project.core.network.KtorRemoteMovieDataSource
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.bind
import org.movie_app_cmp.project.ui.cast_crew_screen.CastCrewViewModel
import org.movie_app_cmp.project.ui.home_screen.HomeViewModel
import org.movie_app_cmp.project.ui.movie_detail.MovieDetailViewModel
import org.movie_app_cmp.project.ui.movie_review.MovieReviewViewModel
import org.movie_app_cmp.project.ui.profile_screen.PersonDetailViewModel

expect val platformModule: Module

val sharedModules = module {

    single {  }

    single {
        HttpClientFactory.create(get())
    }

    singleOf(::KtorRemoteMovieDataSource).bind<RemoteMovieDataSource>()

    viewModel {
        HomeViewModel(get())
    }

    viewModel {
        MovieDetailViewModel(get(), get())
    }

    viewModel {
        PersonDetailViewModel(get(), get())
    }

    viewModel {
        CastCrewViewModel(get())
    }

    viewModel {
        MovieReviewViewModel(get(), get())
    }

}