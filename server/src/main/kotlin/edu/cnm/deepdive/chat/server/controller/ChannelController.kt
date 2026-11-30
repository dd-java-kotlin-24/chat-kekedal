package edu.cnm.deepdive.chat.server.controller

import edu.cnm.deepdive.chat.server.model.entity.Channel
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/channels")
class ChannelController {

    // TODO: Add properties w/ constructor parameters for a channel service.

    @GetMapping(produces = [MediaType.APPLICATION_JSON_VALUE])
    fun list(): List<Channel> {
        TODO("Not yet implemented")
    }

    @PostMapping(
        consumes = [MediaType.APPLICATION_JSON_VALUE],
        produces = [MediaType.APPLICATION_JSON_VALUE],
    )
    fun add(@RequestBody channel: Channel): ResponseEntity<Channel> {
        TODO("Not yet implemented")
    }

    @PutMapping(
        path = ["/{key}"], 
        consumes = [MediaType.APPLICATION_JSON_VALUE],
        produces = [MediaType.APPLICATION_JSON_VALUE],
    )
    fun update(@PathVariable key: UUID, @RequestBody channel: Channel) {
        TODO("Not yet implemented")
    }

    @DeleteMapping(path = ["/{key}"])
    fun delete(@PathVariable key: UUID){
        TODO("Not yet implemented")
    }
    
}