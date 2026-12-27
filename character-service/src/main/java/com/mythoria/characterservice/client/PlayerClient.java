package com.mythoria.characterservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(
        name = "${services.player.name:player-service}"
)
public interface PlayerClient {

    @GetMapping("/api/players/{id}")
    Map<String, Object> getPlayerById(
            @PathVariable("id") Long id
    );
}
