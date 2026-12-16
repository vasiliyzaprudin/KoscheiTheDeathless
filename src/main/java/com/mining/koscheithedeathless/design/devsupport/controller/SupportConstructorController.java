package com.mining.koscheithedeathless.design.devsupport.controller;

import com.mining.koscheithedeathless.design.devsupport.dto.*;
import com.mining.koscheithedeathless.design.devsupport.service.SupportConstructorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Контроллер конструктора крепи горных выработок — REST API для страницы support.html
@RestController
@RequestMapping("/api/devsupport/constructor")
@RequiredArgsConstructor
public class SupportConstructorController {

    private final SupportConstructorService supportConstructorService;

    // ============================================================
    // КОНТЕКСТ СТРАНИЦЫ
    // ============================================================

    // Загружает контекст страницы конструктора: классы устойчивости, схемы назначения,
    // типы крепи и список существующих схем рудника
    @GetMapping("/context/{organizationId}")
    public ResponseEntity<SupportConstructorContextDto> getContext(
            @PathVariable Long organizationId) {
        return ResponseEntity.ok(supportConstructorService.getContext(organizationId));
    }

    // ============================================================
    // РАЗНОВИДНОСТИ ПО ТИПУ КРЕПИ
    // ============================================================

    // Возвращает разновидности крепи для выбранного типа
    @GetMapping("/varieties/by-type/{supportTypeId}")
    public ResponseEntity<List<SupportVarietyDto>> getVarietiesByType(
            @PathVariable Long supportTypeId) {
        return ResponseEntity.ok(supportConstructorService.getVarietiesByType(supportTypeId));
    }

    // ============================================================
    // ПРИВЯЗКИ РАЗНОВИДНОСТИ
    // ============================================================

    // Возвращает значения характеристик, привязанные к разновидности
    @GetMapping("/varieties/{supportVarietyId}/attributes")
    public ResponseEntity<List<SupportVarietyAttributeValueDto>> getVarietyAttributeValues(
            @PathVariable Long supportVarietyId) {
        return ResponseEntity.ok(
                supportConstructorService.getVarietyAttributeValues(supportVarietyId));
    }

    // Возвращает параметры, привязанные к разновидности
    @GetMapping("/varieties/{supportVarietyId}/parameters")
    public ResponseEntity<List<SupportVarietyParameterDto>> getVarietyParameters(
            @PathVariable Long supportVarietyId) {
        return ResponseEntity.ok(
                supportConstructorService.getVarietyParameters(supportVarietyId));
    }

    // ============================================================
    // СОХРАНЕНИЕ СХЕМЫ
    // ============================================================

    // Сохраняет схему крепи (создание или обновление)
    @PostMapping("/schemes")
    public ResponseEntity<Long> saveScheme(
            @Valid @RequestBody MineSupportSchemeSaveRequest request) {
        Long schemeId = supportConstructorService.saveScheme(request);
        return ResponseEntity.ok(schemeId);
    }

    // ============================================================
    // ДЕТАЛИ СХЕМЫ
    // ============================================================

    // Возвращает детали схемы для редактирования
    @GetMapping("/schemes/{mineSupportSchemeId}")
    public ResponseEntity<MineSupportSchemeDetailDto> getSchemeDetail(
            @PathVariable Long mineSupportSchemeId) {
        return ResponseEntity.ok(supportConstructorService.getSchemeDetail(mineSupportSchemeId));
    }

    // ============================================================
    // УДАЛЕНИЕ СХЕМЫ
    // ============================================================

    // Удаляет схему крепи
    @DeleteMapping("/schemes/{mineSupportSchemeId}")
    public ResponseEntity<Void> deleteScheme(@PathVariable Long mineSupportSchemeId) {
        supportConstructorService.deleteScheme(mineSupportSchemeId);
        return ResponseEntity.noContent().build();
    }

    // ============================================================
    // ОБРАБОТКА ОШИБОК
    // ============================================================

    // IllegalArgumentException из сервиса → 400 Bad Request с сообщением
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}