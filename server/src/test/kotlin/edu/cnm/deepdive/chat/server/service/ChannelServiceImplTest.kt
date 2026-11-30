package edu.cnm.deepdive.chat.server.service

import edu.cnm.deepdive.chat.server.model.entity.Channel
import edu.cnm.deepdive.chat.server.repository.ChannelRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotSame
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.ArgumentCaptor
import org.mockito.ArgumentMatchers.any
import org.mockito.Mockito.mock
import org.mockito.Mockito.never
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import org.springframework.data.domain.Sort
import java.util.UUID

class ChannelServiceImplTest {

    private lateinit var repository: ChannelRepository
    private lateinit var service: ChannelServiceImpl

    @BeforeEach
    fun setUp() {
        repository = mock(ChannelRepository::class.java)
        service = ChannelServiceImpl(repository)
    }

    @Test
    fun get_existingChannel_returnsIt() {
        val key = UUID.randomUUID()
        val existing = Channel("general")
        `when`(repository.getChannelByExternalKey(key)).thenReturn(existing)

        val result = service.get(key)

        assertSame(existing, result)
    }

    @Test
    fun get_missingChannel_throwsNoSuchElementException() {
        val key = UUID.randomUUID()
        `when`(repository.getChannelByExternalKey(key)).thenReturn(null)

        assertThrows<NoSuchElementException> {
            service.get(key)
        }
    }

    @Test
    fun list_requestsCaseInsensitiveSortByName() {
        val channels = listOf(Channel("alpha"), Channel("Beta"))
        `when`(repository.findAll(any(Sort::class.java))).thenReturn(channels)

        val result = service.list()

        assertSame(channels, result)
        val captor = ArgumentCaptor.forClass(Sort::class.java)
        verify(repository).findAll(captor.capture())
        val order = captor.value.getOrderFor("name")!!
        assertEquals(Sort.Direction.ASC, order.direction)
        assertEquals(true, order.isIgnoreCase)
    }

    @Test
    fun add_savesNewChannelWithOnlyNameAndDescription() {
        val input = Channel("general", "General chat").apply {
            id = 99L
            externalKey = UUID.randomUUID()
        }
        `when`(repository.save(any(Channel::class.java))).thenAnswer { it.getArgument<Channel>(0) }

        val result = service.add(input)

        assertNotSame(input, result)
        assertEquals("general", result.name)
        assertEquals("General chat", result.description)
        assertNull(result.id)
        assertNull(result.externalKey)
        verify(repository).save(result)
    }

    @Test
    fun update_existingChannel_copiesNameAndDescriptionAndSaves() {
        val key = UUID.randomUUID()
        val existing = Channel("old name", "old description")
        `when`(repository.getChannelByExternalKey(key)).thenReturn(existing)
        `when`(repository.save(existing)).thenReturn(existing)

        val result = service.update(key, Channel("new name", "new description"))

        assertSame(existing, result)
        assertEquals("new name", result.name)
        assertEquals("new description", result.description)
        verify(repository).save(existing)
    }

    @Test
    fun update_missingChannel_throwsNoSuchElementException() {
        val key = UUID.randomUUID()
        `when`(repository.getChannelByExternalKey(key)).thenReturn(null)

        assertThrows<NoSuchElementException> {
            service.update(key, Channel("name"))
        }
        verify(repository, never()).save(any(Channel::class.java))
    }

    @Test
    fun delete_existingChannel_deletesIt() {
        val key = UUID.randomUUID()
        val existing = Channel("doomed")
        `when`(repository.getChannelByExternalKey(key)).thenReturn(existing)

        service.delete(key)

        verify(repository).delete(existing)
    }

    @Test
    fun delete_missingChannel_throwsNoSuchElementException() {
        val key = UUID.randomUUID()
        `when`(repository.getChannelByExternalKey(key)).thenReturn(null)

        assertThrows<NoSuchElementException> {
            service.delete(key)
        }
        verify(repository, never()).delete(any(Channel::class.java))
    }

}
