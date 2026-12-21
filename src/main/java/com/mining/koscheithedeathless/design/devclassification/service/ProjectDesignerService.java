package com.mining.koscheithedeathless.design.devclassification.service;

import com.mining.koscheithedeathless.design.devclassification.model.*;
import com.mining.koscheithedeathless.design.devclassification.repository.*;
import com.mining.koscheithedeathless.organization.model.Organization;
import com.mining.koscheithedeathless.organization.repository.OrganizationRepository;
import com.mining.koscheithedeathless.design.devsupport.repository.MineSupportSchemeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectDesignerService {

    private final OrganizationRepository organizationRepository;
    private final MineSupportSchemeRepository mineSupportSchemeRepository;
    private final MineGeologicalStabilityClassRepository classMineRepository;
    private final GeologicalStabilityClassRepository globalClassRepository;
    private final GeologicalStabilityClassesStabilityPropertyRepository classPropertyRepository;
    private final StabilityPropertyRepository propertyRepository;
    private final StabilityPropertyValueRepository valueRepository;
    private final MinePropertyStabilityValuesRepository mineValueRepository;

    public List<Organization> getAllMines() {
        return organizationRepository.findAll().stream()
                .filter(o -> o.getOrganizationType() != null
                        && "UNDERGROUND_MINE".equals(o.getOrganizationType().getOrganizationTypeCode()))
                .toList();
    }

    // === Классы организации ===
    public List<MineGeologicalStabilityClass> getClassesForMine(Long organizationId) {
        List<MineGeologicalStabilityClass> classes =
                classMineRepository.findByOrganizationId_OrganizationId(organizationId);
        return classes != null ? classes : new ArrayList<>();
    }

    public List<GeologicalStabilityClass> getAllGlobalClasses() {
        return globalClassRepository.findAll();
    }

    @Transactional
    public void addClassToMine(Long organizationId, Long globalClassId, String localCode, String description) {
        Organization organization = organizationRepository.findById(organizationId).orElseThrow();
        GeologicalStabilityClass globalClass = globalClassRepository.findById(globalClassId).orElseThrow();

        MineGeologicalStabilityClass newClassMine = new MineGeologicalStabilityClass();
        newClassMine.setOrganizationId(organization);
        newClassMine.setGeologicalStabilityClassId(globalClass);
        newClassMine.setMineGeologicalStabilityClassCode(localCode);

        // Описание: если передано — используем его, иначе дефолт
        if (description != null && !description.isBlank()) {
            newClassMine.setMineGeologicalStabilityClassDescription(description);
        } else {
            newClassMine.setMineGeologicalStabilityClassDescription("Класс для " + organization.getOrganizationName());
        }

        classMineRepository.save(newClassMine);
    }

    public MineGeologicalStabilityClass getClassMineById(Long id) {
        return classMineRepository.findById(id).orElseThrow();
    }

    @Transactional
    public void deleteClassMine(Long classMineId) {
        MineGeologicalStabilityClass classMine = classMineRepository.findById(classMineId)
                .orElseThrow(() -> new RuntimeException("Класс не найден"));

        // Проверка: есть ли схемы крепи, ссылающиеся на этот класс устойчивости
        if (mineSupportSchemeRepository
                .existsByMineGeologicalStabilityClass_MineGeologicalStabilityClassId(classMineId)) {
            throw new IllegalArgumentException(
                    "Нельзя удалить класс устойчивости: к нему привязаны схемы крепи. " +
                            "Сначала удалите все схемы крепи, использующие этот класс устойчивости.");
        }

        // Сначала удаляем все значения свойств, привязанные к этому классу
        List<MinePropertyStabilityValues> values =
                mineValueRepository.findByMineGeologicalStabilityClassId_MineGeologicalStabilityClassId(classMineId);
        if (!values.isEmpty()) {
            mineValueRepository.deleteAll(values);
        }

        // Затем удаляем сам класс
        classMineRepository.delete(classMine);
    }

    // === Свойства класса ===
    public List<GeologicalStabilityClassesStabilityProperty> getPropertyLinksForClass(Long globalClassId) {
        return classPropertyRepository.findByGeologicalStabilityClass_GeologicalStabilityClassId(globalClassId);
    }

    public List<StabilityProperty> getPropertiesForClass(Long globalClassId) {
        return getPropertyLinksForClass(globalClassId).stream()
                .map(GeologicalStabilityClassesStabilityProperty::getStabilityPropertyId)
                .collect(Collectors.toList());
    }

    public List<StabilityPropertyValue> getValuesForProperty(Long propertyId) {
        return valueRepository.findByStabilityPropertyId_StabilityPropertyId(propertyId);
    }

    public List<MinePropertyStabilityValues> getSavedValuesForClassMine(Long classMineId) {
        return mineValueRepository.findByMineGeologicalStabilityClassId_MineGeologicalStabilityClassId(classMineId);
    }

    @Transactional
    public void saveValuesForClassMine(Long classMineId, List<Long> propertyIds, List<Long> valueIds) {
        MineGeologicalStabilityClass classMine = classMineRepository.findById(classMineId).orElseThrow();

        for (int i = 0; i < propertyIds.size(); i++) {
            Long propId = propertyIds.get(i);
            Long valId = valueIds.get(i);

            Optional<MinePropertyStabilityValues> existingOpt =
                    mineValueRepository
                            .findByMineGeologicalStabilityClassId_MineGeologicalStabilityClassIdAndPropertyStabilityId_StabilityPropertyId(
                                    classMineId, propId);

            if (valId == null) {
                existingOpt.ifPresent(mineValueRepository::delete);
                continue;
            }

            StabilityProperty property = propertyRepository.findById(propId).orElseThrow();
            StabilityPropertyValue value = valueRepository.findById(valId).orElseThrow();

            if (existingOpt.isPresent()) {
                existingOpt.get().setPropertyStabilityValueId(value);
                mineValueRepository.save(existingOpt.get());
            } else {
                MinePropertyStabilityValues newValue = new MinePropertyStabilityValues();
                newValue.setMineGeologicalStabilityClassId(classMine);
                newValue.setPropertyStabilityId(property);
                newValue.setPropertyStabilityValueId(value);
                mineValueRepository.save(newValue);
            }
        }
    }
    public Optional<GeologicalStabilityClass> getGlobalClassById(Long id) {
        return globalClassRepository.findById(id);
    }
    @Transactional
    public void saveDescription(Long classMineId, String description) {
        MineGeologicalStabilityClass classMine = classMineRepository.findById(classMineId).orElseThrow();
        classMine.setMineGeologicalStabilityClassDescription(description);
        classMineRepository.save(classMine);
    }
}