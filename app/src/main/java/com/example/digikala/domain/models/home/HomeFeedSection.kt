package com.example.digikala.domain.models.home

import androidx.compose.runtime.Immutable

enum class HomeSectionContentType {
    IMAGE_SLIDER,
    HORIZONTAL_PAGER_PRODUCTS,
    PROMO_GRID,
    PRODUCT_ROW
}

@Immutable
sealed interface HomeFeedSection {
    val id: String
    val contentType: HomeSectionContentType
    val showSpacerAfter: Boolean
    val showDividerAfter: Boolean

    @Immutable
    data class BannerSlider(
        override val id: String,
        val banners: List<MainBanner>,
        val intervalMillis: Long = 5000L,
        val disableIndicator: Boolean = false,
        override val showSpacerAfter: Boolean = false,
        override val showDividerAfter: Boolean = false
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.IMAGE_SLIDER
    }

    @Immutable
    data class TrendingProducts(
        override val id: String,
        val title: String,
        val products: List<Product>,
        override val showSpacerAfter: Boolean = true,
        override val showDividerAfter: Boolean = false
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.HORIZONTAL_PAGER_PRODUCTS
    }

    @Immutable
    data class PromoGrid(
        override val id: String,
        val imageUrls: List<String>,
        override val showSpacerAfter: Boolean = false,
        override val showDividerAfter: Boolean = false
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.PROMO_GRID
    }

    @Immutable
    data class SellingAndSalesProducts(
        override val id: String,
        val title: String,
        val products: List<Product2>,
        override val showSpacerAfter: Boolean = true,
        override val showDividerAfter: Boolean = true
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.HORIZONTAL_PAGER_PRODUCTS
    }

    @Immutable
    data class Home1Section(
        override val id: String,
        val data: Home1,
        override val showSpacerAfter: Boolean = true,
        override val showDividerAfter: Boolean = true
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.PRODUCT_ROW
    }

    @Immutable
    data class Home2Section(
        override val id: String,
        val data: Home2,
        override val showSpacerAfter: Boolean = true,
        override val showDividerAfter: Boolean = false
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.PRODUCT_ROW
    }

    @Immutable
    data class Home3Section(
        override val id: String,
        val data: Home3,
        override val showSpacerAfter: Boolean = true,
        override val showDividerAfter: Boolean = true
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.PRODUCT_ROW
    }

    @Immutable
    data class Home4Section(
        override val id: String,
        val data: Home4,
        override val showSpacerAfter: Boolean = true,
        override val showDividerAfter: Boolean = true
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.PRODUCT_ROW
    }

    @Immutable
    data class Home5Section(
        override val id: String,
        val data: Home5,
        override val showSpacerAfter: Boolean = true,
        override val showDividerAfter: Boolean = false
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.PRODUCT_ROW
    }

    @Immutable
    data class Home6Section(
        override val id: String,
        val data: Home6,
        override val showSpacerAfter: Boolean = true,
        override val showDividerAfter: Boolean = true
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.PRODUCT_ROW
    }

    @Immutable
    data class Home7Section(
        override val id: String,
        val data: Home7,
        override val showSpacerAfter: Boolean = true,
        override val showDividerAfter: Boolean = false
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.PRODUCT_ROW
    }

    @Immutable
    data class Home8Section(
        override val id: String,
        val data: Home8,
        override val showSpacerAfter: Boolean = true,
        override val showDividerAfter: Boolean = false
    ) : HomeFeedSection {
        override val contentType: HomeSectionContentType
            get() = HomeSectionContentType.PRODUCT_ROW
    }
}
