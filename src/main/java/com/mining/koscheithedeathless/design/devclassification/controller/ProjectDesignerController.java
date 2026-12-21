package com.mining.koscheithedeathless.design.devclassification.controller;

import com.mining.koscheithedeathless.organization.dto.OrganizationResponse;
import com.mining.koscheithedeathless.design.devclassification.dto.*;
import com.mining.koscheithedeathless.design.devclassification.model.GeologicalStabilityClassesStabilityProperty;
import com.mining.koscheithedeathless.design.devclassification.model.MineGeologicalStabilityClass;
import com.mining.koscheithedeathless.design.devclassification.model.StabilityProperty;
import com.mining.koscheithedeathless.design.devclassification.model.MinePropertyStabilityValues;
import com.mining.koscheithedeathless.design.devclassification.service.ProjectDesignerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/designer")
@RequiredArgsConstructor
public class ProjectDesignerController {

    private final ProjectDesignerService designerService;

    // 1. Список всех рудников (организаций)
    @GetMapping("/mines")
    public List<OrganizationResponse> getMines() {
        return designerService.getAllMines().stream().map(m -> {
            OrganizationResponse dto = new OrganizationResponse();
            dto.setOrganizationId(m.getOrganizationId());
            dto.setOrganizationName(m.getOrganizationName());
            return dto;
        }).toList();
    }

    // 2. Список всех глобальных классов
    @GetMapping("/global-classes")
    public List<GeologicalStabilityClassDto> getGlobalClasses() {
        return designerService.getAllGlobalClasses().stream().map(gc -> {
            GeologicalStabilityClassDto dto = new GeologicalStabilityClassDto();
            dto.setGeologicalStabilityClassId(gc.getGeologicalStabilityClassId());
            // Если в DTO одно поле кода, берем русский
            dto.setGeologicalStabilityClassCodeRu(gc.getGeologicalStabilityClassCodeRu());
            return dto;
        }).toList();
    }

    // 3. Классы, добавленные на конкретный рудник
    @GetMapping("/mines/{mineId}/classes")
    public List<MineGeologicalStabilityClassDto> getClassesForMine(@PathVariable Long mineId) {
        return designerService.getClassesForMine(mineId).stream().map(cm -> {
            MineGeologicalStabilityClassDto dto = new MineGeologicalStabilityClassDto();
            dto.setMineGeologicalStabilityClassId(cm.getMineGeologicalStabilityClassId());
            dto.setMineGeologicalStabilityClassCode(cm.getMineGeologicalStabilityClassCode());
            dto.setGeologicalStabilityClassId(cm.getGeologicalStabilityClassId().getGeologicalStabilityClassId());
            dto.setGeologicalStabilityClassCodeRu(cm.getGeologicalStabilityClassId().getGeologicalStabilityClassCodeRu());
            dto.setOrganizationId(cm.getOrganizationId().getOrganizationId());
            dto.setOrganizationName(cm.getOrganizationId().getOrganizationName());
            dto.setMineGeologicalStabilityClassDescription(cm.getMineGeologicalStabilityClassDescription());
            return dto;
        }).toList();
    }

    // 4. Добавить класс на рудник
    @PostMapping("/mines/{mineId}/classes")
    public ResponseEntity<Void> addClassToMine(@PathVariable Long mineId,
                                               @RequestParam Long globalClassId,
                                               @RequestParam String localCode,
                                               @RequestParam(required = false) String description) {
        designerService.addClassToMine(mineId, globalClassId, localCode, description);
        return ResponseEntity.ok().build();
    }

    // 5. Удалить класс 
    @DeleteMapping("/classes/{classMineId}")
    public ResponseEntity<?> deleteClass(@PathVariable Long classMineId) {
        try {
            designerService.deleteClassMine(classMineId);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 6. Данные для страницы настройки свойств
    @GetMapping("/classes/{classMineId}/properties")
    public GeologicalStabilityClassesStabilityPropertyDto getClassProperties(@PathVariable Long classMineId) {
        MineGeologicalStabilityClass classMine = designerService.getClassMineById(classMineId);
        Long globalClassId = classMine.getGeologicalStabilityClassId().getGeologicalStabilityClassId();

        // Забираем связи класса и свойств (там есть isRequired)
        List<GeologicalStabilityClassesStabilityProperty> links = designerService.getPropertyLinksForClass(globalClassId);

        List<StabilityProperty> properties = links.stream()
                .map(GeologicalStabilityClassesStabilityProperty::getStabilityPropertyId)
                .toList();

        List<MinePropertyStabilityValues> saved = designerService.getSavedValuesForClassMine(classMineId);

        // Доступные значения
        Map<Long, List<StabilityPropertyValueDto>> availableValues = properties.stream()
                .collect(Collectors.toMap(
                        StabilityProperty::getStabilityPropertyId,
                        prop -> designerService.getValuesForProperty(prop.getStabilityPropertyId())
                                .stream().map(v -> {
                                    StabilityPropertyValueDto dto = new StabilityPropertyValueDto();
                                    dto.setStabilityPropertyValueId(v.getStabilityPropertyValueId());
                                    dto.setStabilityPropertyValueNameRu(v.getStabilityPropertyValueNameRu());
                                    return dto;
                                }).toList()
                ));

        GeologicalStabilityClassesStabilityPropertyDto response = new GeologicalStabilityClassesStabilityPropertyDto();

        // Заполняем контекст
        response.setMineGeologicalStabilityClassId(classMine.getMineGeologicalStabilityClassId());
        response.setMineGeologicalStabilityClassCode(classMine.getMineGeologicalStabilityClassCode());
        response.setMineGeologicalStabilityClassDescription(classMine.getMineGeologicalStabilityClassDescription());
        response.setGeologicalStabilityClassId(classMine.getGeologicalStabilityClassId().getGeologicalStabilityClassId());
        response.setGeologicalStabilityClassCodeRu(classMine.getGeologicalStabilityClassId().getGeologicalStabilityClassCodeRu());
        response.setOrganizationId(classMine.getOrganizationId().getOrganizationId());
        response.setOrganizationName(classMine.getOrganizationId().getOrganizationName());

        // Собираем PropertyDto с isRequired из связи
        // ВНИМАНИЕ: В твоем 7-м DTO список называется List<StabilityPropertyDto> properties (если ты оставил его)
        // Но так как мы решили использовать GeologicalStabilityClassesStabilityPropertyDto как контейнер,
        // я предполагаю, что там поля свойств называются так:
        response.setProperties(links.stream().map(link -> {
            StabilityProperty p = link.getStabilityPropertyId();
            StabilityPropertyDto dto = new StabilityPropertyDto();
            dto.setStabilityPropertyId(p.getStabilityPropertyId());
            dto.setStabilityPropertyNameRu(p.getStabilityPropertyNameRu());
            dto.setStabilityPropertyDescription(p.getStabilityPropertyDescription());
            dto.setRequired(link.isRequired());
            return dto;
        }).toList());

        response.setAvailableValues(availableValues);

        response.setSavedValues(saved.stream().map(s -> {
            MinePropertyStabilityValuesDto dto = new MinePropertyStabilityValuesDto();
            dto.setStabilityPropertyId(s.getPropertyStabilityId().getStabilityPropertyId());
            dto.setStabilityPropertyValueId(s.getPropertyStabilityValueId() != null ?
                    s.getPropertyStabilityValueId().getStabilityPropertyValueId() : null);
            return dto;
        }).toList());

        return response;
    }

    // 7. Сохранить значения свойств
    @PostMapping("/classes/{classMineId}/properties")
    public ResponseEntity<Void> saveClassProperties(@PathVariable Long classMineId,
                                                    @RequestBody Map<String, List<Long>> payload) {
        List<Long> propertyIds = payload.get("propertyIds");
        List<Long> valueIds = payload.get("valueIds");
        if (propertyIds != null && valueIds != null) {
            designerService.saveValuesForClassMine(classMineId, propertyIds, valueIds);
        }
        return ResponseEntity.ok().build();
    }
    // 8. Свойства глобального класса (для предпросмотра при создании класса рудника)
    @GetMapping("/global-classes/{globalClassId}/properties")
    public GeologicalStabilityClassesStabilityPropertyDto getGlobalClassProperties(@PathVariable Long globalClassId) {
        // Получаем связи класса и свойств
        List<GeologicalStabilityClassesStabilityProperty> links = designerService.getPropertyLinksForClass(globalClassId);

        List<StabilityProperty> properties = links.stream()
                .map(GeologicalStabilityClassesStabilityProperty::getStabilityPropertyId)
                .toList();

        // Доступные значения
        Map<Long, List<StabilityPropertyValueDto>> availableValues = properties.stream()
                .collect(Collectors.toMap(
                        StabilityProperty::getStabilityPropertyId,
                        prop -> designerService.getValuesForProperty(prop.getStabilityPropertyId())
                                .stream().map(v -> {
                                    StabilityPropertyValueDto dto = new StabilityPropertyValueDto();
                                    dto.setStabilityPropertyValueId(v.getStabilityPropertyValueId());
                                    dto.setStabilityPropertyValueNameRu(v.getStabilityPropertyValueNameRu());
                                    dto.setStabilityPropertyValueDescription(v.getStabilityPropertyValueDescription());
                                    return dto;
                                }).toList()
                ));

        GeologicalStabilityClassesStabilityPropertyDto response = new GeologicalStabilityClassesStabilityPropertyDto();

        response.setGeologicalStabilityClassId(globalClassId);
        // Получаем код и описание глобального класса
        designerService.getGlobalClassById(globalClassId).ifPresent(gc -> {
            response.setGeologicalStabilityClassCodeRu(gc.getGeologicalStabilityClassCodeRu());
            response.setGeologicalStabilityClassCodeDescription(gc.getGeologicalStabilityClassCodeDescription());
        });

        response.setProperties(links.stream().map(link -> {
            StabilityProperty p = link.getStabilityPropertyId();
            StabilityPropertyDto dto = new StabilityPropertyDto();
            dto.setStabilityPropertyId(p.getStabilityPropertyId());
            dto.setStabilityPropertyNameRu(p.getStabilityPropertyNameRu());
            dto.setStabilityPropertyDescription(p.getStabilityPropertyDescription());
            dto.setRequired(link.isRequired());
            return dto;
        }).toList());

        response.setAvailableValues(availableValues);
        response.setSavedValues(List.of()); // при создании сохранённых значений нет

        return response;
    }
    @PutMapping("/classes/{classMineId}/properties/description")
    public ResponseEntity<Void> saveDescription(@PathVariable Long classMineId,
                                                @RequestBody Map<String, String> payload) {
        String description = payload.get("description");
        if (description != null) {
            designerService.saveDescription(classMineId, description);
        }
        return ResponseEntity.ok().build();
    }
}