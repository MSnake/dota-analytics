package com.analytics.dota.controller;

import com.analytics.dota.db.model.Item;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.request.ItemRequestDto;
import com.analytics.dota.model.response.ItemResponseDto;
import com.analytics.dota.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Контроллер для работы с сущностью "Item"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/item")
@Tag(name = "Item", description = "API для работы со справочником про предметов")
public class ItemController {
    private final ItemService service;
    private final ModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новом предмете")
    public ItemResponseDto create(@Parameter(description = "информация о новом предмете", required = true) @RequestBody ItemRequestDto data) {
        Item createData = mapper.itemRequestDtoToItem(data);
        return mapper.itemToItemResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о предмете")
    public ItemResponseDto findById(@Parameter(description = "идентификатор предмета", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.itemToItemResponseDto(service.findById(id));
    }


    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о предметах")
    public List<ItemResponseDto> findAll() {
        return service.findAll().stream().map(data -> mapper.itemToItemResponseDto(data)).collect(Collectors.toList());
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление информации о предмете")
    public void removeById(@Parameter(description = "идентификатор предмета", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
