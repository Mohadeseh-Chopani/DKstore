package com.example.digikala.domain.models.home

sealed interface HomeScreenEvent {
    object OnRetryClicked : HomeScreenEvent
}