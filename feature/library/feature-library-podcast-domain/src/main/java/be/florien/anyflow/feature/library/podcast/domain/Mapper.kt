package be.florien.anyflow.feature.library.podcast.domain

import be.florien.anyflow.common.utils.TimeOperations
import be.florien.anyflow.feature.library.domain.model.FilterItem
import be.florien.anyflow.feature.library.domain.model.IdText
import be.florien.anyflow.management.podcast.model.PodcastDisplay
import be.florien.anyflow.management.podcast.model.PodcastEpisodeDisplay
import be.florien.anyflow.urls.UrlRepository

internal fun PodcastDisplay.toFilterItem(
    urlRepository: UrlRepository
) = FilterItem(
    id = id,
    title = name,
    section = name.first().uppercase(),
    artUrl = urlRepository.getArtUrl("podcast", id),
)

internal fun PodcastEpisodeDisplay.toFilterItem(
    urlRepository: UrlRepository
) = (FilterItem(
    id = id,
    title = title,
    section = TimeOperations.toDisplayMonthDate(publicationDate),
    artUrl = urlRepository.getArtUrl("podcast", podcastId),
    duration = TimeOperations.toShortDuration(time),
    subtitle = podcast
))

internal fun PodcastDisplay.toIdText() = IdText(id, name)

internal fun PodcastEpisodeDisplay.toIdText() = IdText(id, title)