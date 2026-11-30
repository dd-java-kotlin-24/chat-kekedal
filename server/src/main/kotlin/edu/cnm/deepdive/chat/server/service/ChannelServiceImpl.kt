package edu.cnm.deepdive.chat.server.service

import edu.cnm.deepdive.chat.server.model.entity.Channel
import edu.cnm.deepdive.chat.server.repository.ChannelRepository
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

/**
 * Implements [ChannelService], using [ChannelRepository] for all persistence operations.
 */
@Service
class ChannelServiceImpl(
    private val repository: ChannelRepository
) : ChannelService {

    override fun list(): List<Channel> =
        repository.findAll(Sort.by(Sort.Order.asc("name").ignoreCase()))

    override fun add(channel: Channel): Channel =
        repository.save(Channel(channel.name, channel.description))

    @Transactional
    override fun update(key: UUID, channel: Channel): Channel {
        val existing = repository.getChannelByExternalKey(key)
            ?: throw NoSuchElementException("No channel with key $key")
        existing.name = channel.name
        existing.description = channel.description
        return repository.save(existing)
    }

    @Transactional
    override fun delete(key: UUID) {
        val existing = repository.getChannelByExternalKey(key)
            ?: throw NoSuchElementException("No channel with key $key")
        repository.delete(existing)
    }

}
