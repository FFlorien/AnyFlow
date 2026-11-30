package be.florien.anyflow.feature.library.tags.domain

import be.florien.anyflow.common.utils.TimeOperations
import be.florien.anyflow.feature.library.domain.model.FilterItem
import be.florien.anyflow.feature.library.domain.model.IdText
import be.florien.anyflow.management.playlist.model.Playlist
import be.florien.anyflow.management.playlist.model.PlaylistWithCount
import be.florien.anyflow.tags.model.Album
import be.florien.anyflow.tags.model.Artist
import be.florien.anyflow.tags.model.DownloadedCount
import be.florien.anyflow.tags.model.Genre
import be.florien.anyflow.tags.model.SongDisplayDomain
import be.florien.anyflow.urls.UrlRepository


internal fun SongDisplayDomain.toFilterItem(
    urlRepository: UrlRepository
) = FilterItem(
    id = id,
    title = title,
    section = section,
    artUrl = urlRepository.getAlbumArtUrl(albumId),
    subtitle = artistName,
    subsubtitle = albumName,
    duration = TimeOperations.toShortDuration(time)
)

internal fun Artist.toFilterItem(
    urlRepository: UrlRepository
) = FilterItem(
    id = id,
    title = name,
    section = basename.first().uppercase(),
    artUrl = urlRepository.getArtistArtUrl(id)
)

internal fun Album.toFilterItem(
    urlRepository: UrlRepository
) = FilterItem(
    id = id,
    title = name,
    section = section,
    artUrl = urlRepository.getAlbumArtUrl(id),
    subtitle = albumArtistName
)

internal fun Genre.toFilterItem() = FilterItem(
    id = id,
    title = name,
    section = name.first().uppercase(),
)

internal fun Playlist.toFilterItem(
    urlRepository: UrlRepository
) = FilterItem(
    id = id,
    title = name,
    section = name.first().uppercase(),
    artUrl = urlRepository.getPlaylistArtUrl(id)
)

internal fun PlaylistWithCount.toFilterItem(
    urlRepository: UrlRepository
) = FilterItem(
    id = id,
    title = name,
    section = name.first().uppercase(),
    artUrl = urlRepository.getPlaylistArtUrl(id)
)

internal fun DownloadedCount.toFilterItem(
    isDownloadedName: String,
    isNotDownloadedName: String,
): FilterItem {
    val name = if (isDownloaded) {
        isDownloadedName
    } else {
        isNotDownloadedName
    } + count
    val id = if (isDownloaded) 1L else 0L
    return FilterItem(
        id = id,
        title = name,
        section = name.first().uppercase(),
    )
}

internal fun SongDisplayDomain.toIdText() = IdText(id, title)

internal fun Artist.toIdText() = IdText(id, name)

internal fun Album.toIdText() = IdText(id, name)

internal fun Genre.toIdText() = IdText(id, name)

internal fun PlaylistWithCount.toIdText() = IdText(id, name)
