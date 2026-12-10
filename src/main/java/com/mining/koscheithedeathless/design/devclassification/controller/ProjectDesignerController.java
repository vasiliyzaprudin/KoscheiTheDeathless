package com.mining.koscheithedeathless.design.devclassification.controller;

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

    // researchdesignorg. Список всех рудников
    @GetMapping("/mines")
    public List<MineDto> getMines() {
        return designerService.getAllMines().stream().map(m -> {
            MineDto dto = new MineDto();
            dto.setMineId(m.getOrganizationId());
            dto.setMineName(m.getOrganizationName());
            return dto;
        }).toList();
    }

    // 2. Список всех глобальных классов (для выпадающего списка)
    @GetMapping("/global-classes")
    public List<GlobalClassDto> getGlobalClasses() {
        return designerService.getAllGlobalClasses().stream().map(gc -> {
            GlobalClassDto dto = new GlobalClassDto();
            dto.setGeologicalStabilityClassId(gc.getGeologicalStabilityClassId());
            dto.setGeologicalStabilityClassCode(gc.getGeologicalStabilityClassCode());
            return dto;
        }).toList();
    }

    // 3. Классы, добавленные на конкретный рудник
    @GetMapping("/mines/{mineId}/classes")
    public List<ClassMineDto> getClassesForMine(@PathVariable Long mineId) {
        return designerService.getClassesForMine(mineId).stream().map(cm -> {
            ClassMineDto dto = new ClassMineDto();
            dto.setGeologicalStabilityClassMineId(cm.getMineGeologicalStabilityClassId());
            dto.setGeologicalStabilityClassMineCode(cm.getMineGeologicalStabilityClassCode());
            dto.setGlobalClassId(cm.getGeologicalStabilityClassId().getGeologicalStabilityClassId());
            dto.setGlobalClassCode(cm.getGeologicalStabilityClassId().getGeologicalStabilityClassCode());
            dto.setMineId(cm.getOrganizationId().getOrganizationId());
            dto.setMineName(cm.getOrganizationId().getOrganizationName());
            return dto;
        }).toList();
    }

    // 4. Добавить класс на рудник
    @PostMapping("/mines/{mineId}/classes")
    public ResponseEntity<Void> addClassToMine(@PathVariable Long mineId,
                                               @RequestParam Long globalClassId,
                                               @RequestParam String localCode) {
        designerService.addClassToMine(mineId, globalClassId, localCode);
        return ResponseEntity.ok().build();
    }

    // 5. Удалить класс
    @DeleteMapping("/classes/{classMineId}")
    public ResponseEntity<Void> deleteClass(@PathVariable Long classMineId) {
        designerService.deleteClassMine(classMineId);
        return ResponseEntity.noContent().build();
    }

    // 6. Данные для страницы настройки свойств
    @GetMapping("/classes/{classMineId}/properties")
    public ClassPropertiesResponse getClassProperties(@PathVariable Long classMineId) {
        MineGeologicalStabilityClass classMine = designerService.getClassMineById(classMineId);
        Long globalClassId = classMine.getGeologicalStabilityClassId().getGeologicalStabilityClassId();

        // Забираем связи класса и свойств (там есть isRequired)
        List<GeologicalStabilityClassesStabilityProperty> links = designerService.getPropertyLinksForClass(globalClassId);

        List<StabilityProperty> properties = links.stream()
                .map(GeologicalStabilityClassesStabilityProperty::getStabilityPropertyId)
                .toList();

        List<MinePropertyStabilityValues> saved = designerService.getSavedValuesForClassMine(classMineId);

        // Доступные значения
        Map<Long, List<RangeValueDto>> availableValues = properties.stream()
                .collect(Collectors.toMap(
                        StabilityProperty::getStabilityPropertyId,
                        prop -> designerService.getValuesForProperty(prop.getStabilityPropertyId())
                                .stream().map(v -> {
                                    RangeValueDto dto = new RangeValueDto();
                                    dto.setValuePropertyStabilityId(v.getStabilityPropertyValueId());
                                    dto.setRangeValuePropertyStabilityNameRu(v.getRangeValuePropertyStabilityNameRu());
                                    return dto;
                                }).toList()
                ));

        ClassPropertiesResponse response = new ClassPropertiesResponse();
        response.setGeologicalStabilityClassMineId(classMine.getMineGeologicalStabilityClassId());
        response.setGeologicalStabilityClassMineCode(classMine.getMineGeologicalStabilityClassCode());
        response.setGlobalClassCode(classMine.getGeologicalStabilityClassId().getGeologicalStabilityClassCode());
        response.setMineId(classMine.getOrganizationId().getOrganizationId());

        // Собираем PropertyDto с isRequired из связи
        response.setProperties(links.stream().map(link -> {
            StabilityProperty p = link.getStabilityPropertyId();
            PropertyDto dto = new PropertyDto();
            dto.setPropertyStabilityId(p.getStabilityPropertyId());
            dto.setPropertyStabilityNameRu(p.getStabilityPropertyDescription());
            dto.setUnit(p.getUnit());
            dto.setRequired(link.isRequired());
            return dto;
        }).toList());

        response.setAvailableValues(availableValues);

        response.setSavedValues(saved.stream().map(s -> {
            SavedValueDto dto = new SavedValueDto();
            dto.setPropertyStabilityId(s.getPropertyStabilityId().getStabilityPropertyId());
            dto.setValuePropertyStabilityId(s.getPropertyStabilityValueId() != null ?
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
}