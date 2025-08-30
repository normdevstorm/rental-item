package com.renting.item_service.controller;

import com.renting.item_service.dto.item.ItemRequestDto;
import com.renting.item_service.dto.item.ItemResponseDto;
import com.renting.item_service.model.response.GenericResponse;
import com.renting.item_service.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping("/add")
    public ResponseEntity<GenericResponse<ItemResponseDto>> addItem(@RequestBody ItemRequestDto itemRequestDto) {
        ItemResponseDto itemResponseDto = itemService.addItem(itemRequestDto);
        return ResponseEntity.ok( GenericResponse.<ItemResponseDto>builder().data(itemResponseDto).message("Item added successfully").success(true).build());
    }

    @GetMapping("/all")
    public ResponseEntity<GenericResponse<List<ItemResponseDto>>> getAllItems() {
        List<ItemResponseDto> items = itemService.getAllItems();
        return ResponseEntity.ok(GenericResponse.<List<ItemResponseDto>>builder().data(items).message("All items retrieved successfully").success(true).build());
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'OWNER') and @postSecurity.isItemOwner(#itemId, authentication.principal.id)")
    @GetMapping("/{itemId}")
    public ResponseEntity<GenericResponse<ItemResponseDto>> getItemById(@PathVariable String itemId) {
        ItemResponseDto item = itemService.getItemById(itemId);
        return ResponseEntity.ok(GenericResponse.<ItemResponseDto>builder().data(item).message("Item retrieved successfully").success(true).build());
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'OWNER') and @postSecurity.isItemOwner(#itemId, authentication.principal.id)")
    @DeleteMapping("/{itemId}")
    public ResponseEntity<GenericResponse<Void>> deleteItem(@PathVariable String itemId) {
        itemService.deleteItem(itemId);
        return ResponseEntity.ok(GenericResponse.<Void>builder().message("Item deleted successfully").success(true).build());
    }

}
