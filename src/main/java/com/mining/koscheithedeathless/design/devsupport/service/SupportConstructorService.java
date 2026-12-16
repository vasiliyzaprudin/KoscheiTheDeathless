package com.mining.koscheithedeathless.design.devsupport.service;

import com.mining.koscheithedeathless.design.devclassification.dto.MineGeologicalStabilityClassDto;
import com.mining.koscheithedeathless.design.devclassification.model.MineGeologicalStabilityClass;
import com.mining.koscheithedeathless.design.devclassification.repository.MineGeologicalStabilityClassRepository;
import com.mining.koscheithedeathless.design.devsupport.dto.*;
import com.mining.koscheithedeathless.design.devsupport.model.*;
import com.mining.koscheithedeathless.design.devsupport.repository.*;
import com.mining.koscheithedeathless.design.devworkingpurpose.dto.MineWorkingPurposeDto;
import com.mining.koscheithedeathless.design.devworkingpurpose.dto.MineWorkingPurposeSchemeDto;
import com.mining.koscheithedeathless.design.devworkingpurpose.model.MineWorkingPurposeScheme;
import com.mining.koscheithedeathless.design.devworkingpurpose.repository.MineWorkingPurposeSchemeRepository;
import com.mining.koscheithedeathless.organization.model.Organization;
import com.mining.koscheithedeathless.organization.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SupportConstructorService {

    private final OrganizationRepository organizationRepository;
    private final MineGeologicalStabilityClassRepository stabilityClassRepository;
    private final MineWorkingPurposeSchemeRepository workingPurposeSchemeRepository;

    private final SupportTypeRepository supportTypeRepository;
    private final SupportVarietyRepository supportVarietyRepository;
    private final SupportAttributeRepository supportAttributeRepository;
    private final SupportAttributeValueRepository supportAttributeValueRepository;
    private final SupportParameterRepository supportParameterRepository;
    private final SupportVarietyAttributeValueRepository supportVarietyAttributeValueRepository;
    private final SupportVarietyParameterRepository supportVarietyParameterRepository;

    private final MineSupportSchemeRepository mineSupportSchemeRepository;
    private final MineSupportTypeRepository mineSupportTypeRepository;
    private final MineSupportVarietyRepository mineSupportVarietyRepository;
    private final MineSupportAttributeValueRepository mineSupportAttributeValueRepository;
    private final MineSupportParameterValueRepository mineSupportParameterValueRepository;
    private final MineSupportLagRepository mineSupportLagRepository;

    // ============================================================
    // КОНТЕКСТ СТРАНИЦЫ
    // ============================================================

    // Загружает всё для инициализации support.html: плитки классов устойчивости,
    // плитки схем назначения (с назначениями), кнопки типов крепи и список существующих схем рудника
    @Transactional(readOnly = true)
    public SupportConstructorContextDto getContext(Long organizationId) {
        SupportConstructorContextDto context = new SupportConstructorContextDto();

        // Классы устойчивости рудника
        context.setStabilityClasses(
                stabilityClassRepository.findByOrganizationId_OrganizationId(organizationId)
                        .stream()
                        .map(this::toStabilityClassDto)
                        .collect(Collectors.toList()));

        // Схемы назначения горной выработки (с purposes)
        context.setWorkingPurposeSchemes(
                workingPurposeSchemeRepository.findByOrganization_OrganizationId(organizationId)
                        .stream()
                        .map(this::toWorkingPurposeSchemeDto)
                        .collect(Collectors.toList()));

        // Типы крепи — все из справочника
        context.setSupportTypes(
                supportTypeRepository.findAll()
                        .stream()
                        .map(this::toSupportTypeDto)
                        .collect(Collectors.toList()));

        // Существующие схемы крепи рудника
        // Организация определяется через схему назначения (MineSupportScheme не хранит organization)
        context.setSchemes(
                mineSupportSchemeRepository
                        .findByMineWorkingPurposeScheme_Organization_OrganizationId(organizationId)
                        .stream()
                        .map(this::toSchemeListItemDto)
                        .collect(Collectors.toList()));

        return context;
    }

    // ============================================================
    // РАЗНОВИДНОСТИ ПО ТИПУ КРЕПИ
    // ============================================================

    // Возвращает разновидности крепи для выбранного типа — для выпадающего списка на форме
    @Transactional(readOnly = true)
    public List<SupportVarietyDto> getVarietiesByType(Long supportTypeId) {
        return supportVarietyRepository.findBySupportType_SupportTypeId(supportTypeId)
                .stream()
                .map(this::toSupportVarietyDto)
                .collect(Collectors.toList());
    }

    // ============================================================
    // ПРИВЯЗКИ РАЗНОВИДНОСТИ
    // ============================================================

    // Возвращает значения характеристик, привязанные к разновидности — какие поля показывать на форме
    @Transactional(readOnly = true)
    public List<SupportVarietyAttributeValueDto> getVarietyAttributeValues(Long supportVarietyId) {
        List<SupportVarietyAttributeValue> links =
                supportVarietyAttributeValueRepository
                        .findBySupportVariety_SupportVarietyId(supportVarietyId);

        if (links.isEmpty()) {
            return Collections.emptyList();
        }

        Set<Long> valueIds = links.stream()
                .map(l -> l.getSupportAttributeValue().getSupportAttributeValueId())
                .collect(Collectors.toSet());

        Map<Long, SupportAttributeValue> valueMap = supportAttributeValueRepository
                .findAllById(valueIds)
                .stream()
                .collect(Collectors.toMap(SupportAttributeValue::getSupportAttributeValueId, v -> v));

        return links.stream().map(link -> {
            SupportAttributeValue value = valueMap.get(
                    link.getSupportAttributeValue().getSupportAttributeValueId());
            SupportAttribute attribute = value.getSupportAttribute();
            SupportVarietyAttributeValueDto dto = new SupportVarietyAttributeValueDto();
            dto.setSupportAttributeId(attribute.getSupportAttributeId());
            dto.setSupportAttributeCodeEn(attribute.getSupportAttributeCodeEn());
            dto.setSupportAttributeNameRu(attribute.getSupportAttributeNameRu());
            dto.setSupportAttributeValueId(value.getSupportAttributeValueId());
            dto.setSupportAttributeValueCodeEn(value.getSupportAttributeValueCodeEn());
            dto.setSupportAttributeValueNameRu(value.getSupportAttributeValueNameRu());
            return dto;
        }).collect(Collectors.toList());
    }

    // Возвращает параметры, привязанные к разновидности — какие поля ввода показывать на форме
    @Transactional(readOnly = true)
    public List<SupportVarietyParameterDto> getVarietyParameters(Long supportVarietyId) {
        List<SupportVarietyParameter> links =
                supportVarietyParameterRepository
                        .findBySupportVariety_SupportVarietyId(supportVarietyId);

        if (links.isEmpty()) {
            return Collections.emptyList();
        }

        Set<Long> parameterIds = links.stream()
                .map(l -> l.getSupportParameter().getSupportParameterId())
                .collect(Collectors.toSet());

        Map<Long, SupportParameter> parameterMap = supportParameterRepository
                .findAllById(parameterIds)
                .stream()
                .collect(Collectors.toMap(SupportParameter::getSupportParameterId, p -> p));

        return links.stream().map(link -> {
            SupportParameter parameter = parameterMap.get(
                    link.getSupportParameter().getSupportParameterId());
            SupportVarietyParameterDto dto = new SupportVarietyParameterDto();
            dto.setSupportParameterId(parameter.getSupportParameterId());
            dto.setParameterCodeEn(parameter.getParameterCodeEn());
            dto.setParameterNameRu(parameter.getParameterNameRu());
            if (parameter.getUnit() != null) {
                dto.setUnitId(parameter.getUnit().getUnitId());
                dto.setUnitCodeEn(parameter.getUnit().getUnitCodeEn());
                dto.setUnitNameRu(parameter.getUnit().getUnitNameRu());
            }
            return dto;
        }).collect(Collectors.toList());
    }

    // ============================================================
    // СОХРАНЕНИЕ СХЕМЫ (СОЗДАНИЕ / ОБНОВЛЕНИЕ)
    // ============================================================

    // Сохраняет схему крепи рудника:
    // - если передан mineSupportSchemeId — обновляет существующую схему (очищает дочерние и пересоздаёт);
    // - если mineSupportSchemeId == null — создаёт новую схему (на пару «класс + назначение» может быть несколько).
    @Transactional
    public Long saveScheme(MineSupportSchemeSaveRequest request) {
        Organization organization = organizationRepository.findById(request.getOrganizationId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Организация не найдена: " + request.getOrganizationId()));

        MineGeologicalStabilityClass stabilityClass =
                stabilityClassRepository.findById(request.getMineGeologicalStabilityClassId())
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Класс устойчивости не найден: " + request.getMineGeologicalStabilityClassId()));

        MineWorkingPurposeScheme purposeScheme =
                workingPurposeSchemeRepository.findById(request.getMineWorkingPurposeSchemeId())
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Схема назначения не найдена: " + request.getMineWorkingPurposeSchemeId()));

        // Проверка: схема назначения принадлежит руднику
        if (!purposeScheme.getOrganization().getOrganizationId()
                .equals(organization.getOrganizationId())) {
            throw new IllegalArgumentException(
                    "Схема назначения не принадлежит выбранному руднику");
        }

        // Проверка: класс устойчивости принадлежит руднику
        if (!stabilityClass.getOrganizationId().getOrganizationId()
                .equals(organization.getOrganizationId())) {
            throw new IllegalArgumentException(
                    "Класс устойчивости не принадлежит выбранному руднику");
        }

        MineSupportScheme scheme;
        if (request.getMineSupportSchemeId() != null) {
            // --- Обновление существующей схемы ---
            scheme = mineSupportSchemeRepository.findById(request.getMineSupportSchemeId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Схема крепи не найдена: " + request.getMineSupportSchemeId()));

            Long schemeOrgId = scheme.getMineWorkingPurposeScheme()
                    .getOrganization().getOrganizationId();
            if (!schemeOrgId.equals(organization.getOrganizationId())) {
                throw new IllegalArgumentException(
                        "Схема крепи не принадлежит выбранному руднику");
            }

            deleteSchemeChildren(scheme);

            scheme.setMineGeologicalStabilityClass(stabilityClass);
            scheme.setMineWorkingPurposeScheme(purposeScheme);
        } else {
            // --- Создание новой схемы (на пару может быть несколько) ---
            scheme = new MineSupportScheme();
            scheme.setMineGeologicalStabilityClass(stabilityClass);
            scheme.setMineWorkingPurposeScheme(purposeScheme);
            scheme = mineSupportSchemeRepository.save(scheme);
        }

        // Сохраняем типы крепи
        for (MineSupportTypeSaveRequest typeReq : request.getSupportTypes()) {
            SupportType supportType = supportTypeRepository.findById(typeReq.getSupportTypeId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Тип крепи не найден: " + typeReq.getSupportTypeId()));

            MineSupportType mineSupportType = new MineSupportType();
            mineSupportType.setMineSupportScheme(scheme);
            mineSupportType.setSupportType(supportType);
            mineSupportType.setSequenceNumber(typeReq.getSequenceNumber());
            mineSupportType = mineSupportTypeRepository.save(mineSupportType);

            // Отставание на тип
            MineSupportLag lag = new MineSupportLag();
            lag.setMineSupportType(mineSupportType);
            lag.setMineSupportLagDistance(typeReq.getLagDistance());
            lag.setMineSupportLagTime(typeReq.getLagTime());
            mineSupportLagRepository.save(lag);

            // Разновидность (одна на тип)
            MineSupportVarietySaveRequest varietyReq = typeReq.getVariety();
            SupportVariety supportVariety =
                    supportVarietyRepository.findById(varietyReq.getSupportVarietyId())
                            .orElseThrow(() -> new IllegalArgumentException(
                                    "Разновидность крепи не найдена: " + varietyReq.getSupportVarietyId()));

            // Проверка: разновидность принадлежит выбранному типу
            if (!supportVariety.getSupportType().getSupportTypeId()
                    .equals(supportType.getSupportTypeId())) {
                throw new IllegalArgumentException(
                        "Разновидность не принадлежит выбранному типу крепи");
            }

            MineSupportVariety mineSupportVariety = new MineSupportVariety();
            mineSupportVariety.setMineSupportType(mineSupportType);
            mineSupportVariety.setSupportVariety(supportVariety);
            mineSupportVariety = mineSupportVarietyRepository.save(mineSupportVariety);

            // Значения характеристик
            validateAndSaveAttributeValues(mineSupportVariety, varietyReq.getAttributeValues());

            // Значения параметров
            validateAndSaveParameterValues(mineSupportVariety, varietyReq.getParameterValues());
        }

        return scheme.getMineSupportSchemeId();
    }

    // ============================================================
    // ДЕТАЛИ СХЕМЫ (ДЛЯ РЕДАКТИРОВАНИЯ)
    // ============================================================

    // Возвращает детали схемы для заполнения формы при редактировании
    @Transactional(readOnly = true)
    public MineSupportSchemeDetailDto getSchemeDetail(Long mineSupportSchemeId) {
        MineSupportScheme scheme = mineSupportSchemeRepository.findById(mineSupportSchemeId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Схема крепи не найдена: " + mineSupportSchemeId));

        MineSupportSchemeDetailDto dto = new MineSupportSchemeDetailDto();
        dto.setMineSupportSchemeId(scheme.getMineSupportSchemeId());
        // Организация — через схему назначения
        dto.setOrganizationId(
                scheme.getMineWorkingPurposeScheme().getOrganization().getOrganizationId());
        dto.setMineGeologicalStabilityClassId(
                scheme.getMineGeologicalStabilityClass().getMineGeologicalStabilityClassId());
        dto.setMineWorkingPurposeSchemeId(
                scheme.getMineWorkingPurposeScheme().getMineWorkingPurposeSchemeId());

        List<MineSupportType> types =
                mineSupportTypeRepository.findByMineSupportScheme_MineSupportSchemeId(mineSupportSchemeId);
        types.sort(Comparator.comparing(MineSupportType::getSequenceNumber));

        List<MineSupportTypeDetailDto> typeDtos = new ArrayList<>();
        for (MineSupportType type : types) {
            MineSupportTypeDetailDto typeDto = new MineSupportTypeDetailDto();
            typeDto.setMineSupportTypeId(type.getMineSupportTypeId());
            typeDto.setSupportTypeId(type.getSupportType().getSupportTypeId());
            typeDto.setSequenceNumber(type.getSequenceNumber());

            // Отставание
            mineSupportLagRepository
                    .findByMineSupportType_MineSupportTypeId(type.getMineSupportTypeId())
                    .ifPresent(lag -> {
                        typeDto.setLagDistance(lag.getMineSupportLagDistance());
                        typeDto.setLagTime(lag.getMineSupportLagTime());
                    });

            // Разновидность (одна на тип)
            List<MineSupportVariety> varieties =
                    mineSupportVarietyRepository
                            .findByMineSupportType_MineSupportTypeId(type.getMineSupportTypeId());
            if (!varieties.isEmpty()) {
                MineSupportVariety variety = varieties.get(0);
                typeDto.setSupportVarietyId(variety.getSupportVariety().getSupportVarietyId());

                // Значения характеристик
                typeDto.setAttributeValues(
                        mineSupportAttributeValueRepository
                                .findByMineSupportVariety_MineSupportVarietyId(
                                        variety.getMineSupportVarietyId())
                                .stream()
                                .map(av -> {
                                    MineSupportAttributeValueDetailDto avDto =
                                            new MineSupportAttributeValueDetailDto();
                                    avDto.setSupportAttributeId(
                                            av.getSupportAttribute().getSupportAttributeId());
                                    avDto.setSupportAttributeValueId(
                                            av.getSupportAttributeValue().getSupportAttributeValueId());
                                    return avDto;
                                })
                                .collect(Collectors.toList()));

                // Значения параметров
                typeDto.setParameterValues(
                        mineSupportParameterValueRepository
                                .findByMineSupportVariety_MineSupportVarietyId(
                                        variety.getMineSupportVarietyId())
                                .stream()
                                .map(pv -> {
                                    MineSupportParameterValueDetailDto pvDto =
                                            new MineSupportParameterValueDetailDto();
                                    pvDto.setSupportParameterId(
                                            pv.getSupportParameter().getSupportParameterId());
                                    pvDto.setValue(pv.getValue());
                                    return pvDto;
                                })
                                .collect(Collectors.toList()));
            }

            typeDtos.add(typeDto);
        }

        dto.setSupportTypes(typeDtos);
        return dto;
    }

    // ============================================================
    // УДАЛЕНИЕ СХЕМЫ
    // ============================================================

    // Удаляет схему крепи и все её дочерние записи
    @Transactional
    public void deleteScheme(Long mineSupportSchemeId) {
        MineSupportScheme scheme = mineSupportSchemeRepository.findById(mineSupportSchemeId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Схема крепи не найдена: " + mineSupportSchemeId));

        deleteSchemeChildren(scheme);
        mineSupportSchemeRepository.delete(scheme);
    }

    // ============================================================
    // ВНУТРЕННИЕ МЕТОДЫ
    // ============================================================

    // Удаляет все дочерние записи схемы (типы, разновидности, значения, отставания)
    private void deleteSchemeChildren(MineSupportScheme scheme) {
        List<MineSupportType> types =
                mineSupportTypeRepository.findByMineSupportScheme_MineSupportSchemeId(
                        scheme.getMineSupportSchemeId());

        for (MineSupportType type : types) {
            // Удаляем отставания
            mineSupportLagRepository.deleteByMineSupportType_MineSupportTypeId(
                    type.getMineSupportTypeId());

            // Удаляем разновидности и их значения
            List<MineSupportVariety> varieties =
                    mineSupportVarietyRepository
                            .findByMineSupportType_MineSupportTypeId(type.getMineSupportTypeId());

            for (MineSupportVariety variety : varieties) {
                mineSupportAttributeValueRepository
                        .deleteByMineSupportVariety_MineSupportVarietyId(
                                variety.getMineSupportVarietyId());
                mineSupportParameterValueRepository
                        .deleteByMineSupportVariety_MineSupportVarietyId(
                                variety.getMineSupportVarietyId());
                mineSupportVarietyRepository.delete(variety);
            }

            mineSupportTypeRepository.delete(type);
        }

        // Принудительный flush: DELETE уходят в БД до последующих INSERT
        mineSupportTypeRepository.flush();
    }

    // Проверяет и сохраняет значения характеристик разновидности.
    // В справочнике support_varieties_attribute_values у разновидности для одной характеристики
    // может быть несколько допустимых значений-вариантов (например, 12 размеров ячеи для MS).
    // На форме выбирается ОДНО значение на характеристику, поэтому сверка идёт по характеристикам.
    private void validateAndSaveAttributeValues(
            MineSupportVariety mineSupportVariety,
            List<AttributeValueSaveRequest> attributeValues) {

        // Ожидаемые привязки из справочника
        List<SupportVarietyAttributeValue> expectedLinks =
                supportVarietyAttributeValueRepository
                        .findBySupportVariety_SupportVarietyId(
                                mineSupportVariety.getSupportVariety().getSupportVarietyId());

        if (expectedLinks.isEmpty()) {
            if (attributeValues != null && !attributeValues.isEmpty()) {
                throw new IllegalArgumentException(
                        "У разновидности нет привязанных характеристик, значения не должны передаваться");
            }
            return;
        }

        // Группируем привязки по характеристике: attributeId → множество допустимых valueId
        Map<Long, Set<Long>> allowedValuesByAttribute = new HashMap<>();
        for (SupportVarietyAttributeValue link : expectedLinks) {
            Long attrId = link.getSupportAttributeValue()
                    .getSupportAttribute().getSupportAttributeId();
            Long valId = link.getSupportAttributeValue().getSupportAttributeValueId();
            allowedValuesByAttribute
                    .computeIfAbsent(attrId, k -> new HashSet<>())
                    .add(valId);
        }

        // На каждую характеристику должно быть ровно одно значение
        if (attributeValues == null || attributeValues.size() != allowedValuesByAttribute.size()) {
            throw new IllegalArgumentException(
                    "Не заполнены обязательные значения характеристик");
        }

        Set<Long> providedAttributeIds = new HashSet<>();
        for (AttributeValueSaveRequest avReq : attributeValues) {
            Long attrId = avReq.getSupportAttributeId();
            Long valId = avReq.getSupportAttributeValueId();

            if (!allowedValuesByAttribute.containsKey(attrId)) {
                throw new IllegalArgumentException(
                        "Характеристика не привязана к разновидности: " + attrId);
            }
            if (!allowedValuesByAttribute.get(attrId).contains(valId)) {
                throw new IllegalArgumentException(
                        "Значение характеристики не соответствует привязкам разновидности");
            }
            if (!providedAttributeIds.add(attrId)) {
                throw new IllegalArgumentException(
                        "Дублирующееся значение для характеристики: " + attrId);
            }

            SupportAttribute attribute = supportAttributeRepository
                    .findById(attrId)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Характеристика не найдена: " + attrId));

            SupportAttributeValue value = supportAttributeValueRepository
                    .findById(valId)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Значение характеристики не найдено: " + valId));

            // Проверка: значение принадлежит указанной характеристике
            if (!value.getSupportAttribute().getSupportAttributeId().equals(attrId)) {
                throw new IllegalArgumentException(
                        "Значение характеристики не принадлежит указанной характеристике");
            }

            MineSupportAttributeValue entity = new MineSupportAttributeValue();
            entity.setMineSupportVariety(mineSupportVariety);
            entity.setSupportAttribute(attribute);
            entity.setSupportAttributeValue(value);
            mineSupportAttributeValueRepository.save(entity);
        }
    }

    // Проверяет и сохраняет значения параметров разновидности
    private void validateAndSaveParameterValues(
            MineSupportVariety mineSupportVariety,
            List<ParameterValueSaveRequest> parameterValues) {

        List<SupportVarietyParameter> expectedLinks =
                supportVarietyParameterRepository
                        .findBySupportVariety_SupportVarietyId(
                                mineSupportVariety.getSupportVariety().getSupportVarietyId());

        if (expectedLinks.isEmpty()) {
            if (parameterValues != null && !parameterValues.isEmpty()) {
                throw new IllegalArgumentException(
                        "У разновидности нет привязанных параметров, значения не должны передаваться");
            }
            return;
        }

        if (parameterValues == null || parameterValues.size() != expectedLinks.size()) {
            throw new IllegalArgumentException(
                    "Не заполнены обязательные значения параметров");
        }

        Set<Long> expectedParameterIds = expectedLinks.stream()
                .map(l -> l.getSupportParameter().getSupportParameterId())
                .collect(Collectors.toSet());

        Set<Long> providedParameterIds = parameterValues.stream()
                .map(ParameterValueSaveRequest::getSupportParameterId)
                .collect(Collectors.toSet());

        if (!expectedParameterIds.equals(providedParameterIds)) {
            throw new IllegalArgumentException(
                    "Значения параметров не соответствуют привязкам разновидности");
        }

        for (ParameterValueSaveRequest pvReq : parameterValues) {
            SupportParameter parameter = supportParameterRepository
                    .findById(pvReq.getSupportParameterId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Параметр не найден: " + pvReq.getSupportParameterId()));

            MineSupportParameterValue entity = new MineSupportParameterValue();
            entity.setMineSupportVariety(mineSupportVariety);
            entity.setSupportParameter(parameter);
            entity.setValue(pvReq.getValue());
            mineSupportParameterValueRepository.save(entity);
        }
    }

    // ============================================================
    // МАППЕРЫ
    // ============================================================

    private MineGeologicalStabilityClassDto toStabilityClassDto(
            MineGeologicalStabilityClass entity) {
        MineGeologicalStabilityClassDto dto = new MineGeologicalStabilityClassDto();
        dto.setMineGeologicalStabilityClassId(entity.getMineGeologicalStabilityClassId());
        dto.setMineGeologicalStabilityClassCode(entity.getMineGeologicalStabilityClassCode());
        dto.setMineGeologicalStabilityClassDescription(
                entity.getMineGeologicalStabilityClassDescription());
        dto.setGeologicalStabilityClassId(
                entity.getGeologicalStabilityClassId().getGeologicalStabilityClassId());
        dto.setGeologicalStabilityClassCodeRu(
                entity.getGeologicalStabilityClassId().getGeologicalStabilityClassCodeRu());
        dto.setOrganizationId(entity.getOrganizationId().getOrganizationId());
        dto.setOrganizationName(entity.getOrganizationId().getOrganizationName());
        return dto;
    }

    private MineWorkingPurposeSchemeDto toWorkingPurposeSchemeDto(
            MineWorkingPurposeScheme entity) {
        MineWorkingPurposeSchemeDto dto = new MineWorkingPurposeSchemeDto();
        dto.setMineWorkingPurposeSchemeId(entity.getMineWorkingPurposeSchemeId());
        dto.setOrganizationId(entity.getOrganization().getOrganizationId());
        dto.setMineWorkingPurposeSchemeCode(entity.getMineWorkingPurposeSchemeCode());
        dto.setMineWorkingPurposeSchemeDescription(
                entity.getMineWorkingPurposeSchemeDescription());

        if (entity.getPurposes() != null) {
            dto.setPurposes(entity.getPurposes().stream()
                    .map(p -> {
                        MineWorkingPurposeDto pDto = new MineWorkingPurposeDto();
                        pDto.setWorkingCategoryId(
                                p.getWorkingCategory() != null
                                        ? p.getWorkingCategory().getWorkingCategoryId()
                                        : null);
                        pDto.setWorkingCategoryName(
                                p.getWorkingCategory() != null
                                        ? p.getWorkingCategory().getWorkingCategoryName()
                                        : null);
                        pDto.setWorkingPurposeId(
                                p.getWorkingPurpose() != null
                                        ? p.getWorkingPurpose().getWorkingPurposeId()
                                        : null);
                        pDto.setWorkingPurposeName(
                                p.getWorkingPurpose() != null
                                        ? p.getWorkingPurpose().getWorkingPurposeName()
                                        : null);
                        pDto.setSequenceNumber(p.getSequenceNumber());
                        return pDto;
                    })
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    private SupportTypeDto toSupportTypeDto(SupportType entity) {
        SupportTypeDto dto = new SupportTypeDto();
        dto.setSupportTypeId(entity.getSupportTypeId());
        dto.setSupportTypeCodeEn(entity.getSupportTypeCodeEn());
        dto.setSupportTypeCodeRu(entity.getSupportTypeCodeRu());
        dto.setSupportTypeNameEn(entity.getSupportTypeNameEn());
        dto.setSupportTypeNameRu(entity.getSupportTypeNameRu());
        return dto;
    }

    private SupportVarietyDto toSupportVarietyDto(SupportVariety entity) {
        SupportVarietyDto dto = new SupportVarietyDto();
        dto.setSupportVarietyId(entity.getSupportVarietyId());
        dto.setSupportTypeId(entity.getSupportType().getSupportTypeId());
        dto.setSupportVarietyCodeEn(entity.getSupportVarietyCodeEn());
        dto.setSupportVarietyCodeRu(entity.getSupportVarietyCodeRu());
        dto.setSupportVarietyNameEn(entity.getSupportVarietyNameEn());
        dto.setSupportVarietyNameRu(entity.getSupportVarietyNameRu());
        dto.setSupportVarietyDescription(entity.getSupportVarietyDescription());
        dto.setSupportVarietyInstallationProcessDescription(
                entity.getSupportVarietyInstallationProcessDescription());
        return dto;
    }

    private MineSupportSchemeListItemDto toSchemeListItemDto(MineSupportScheme entity) {
        MineSupportSchemeListItemDto dto = new MineSupportSchemeListItemDto();
        dto.setMineSupportSchemeId(entity.getMineSupportSchemeId());

        MineGeologicalStabilityClass sc = entity.getMineGeologicalStabilityClass();
        dto.setMineGeologicalStabilityClassId(sc.getMineGeologicalStabilityClassId());
        dto.setMineGeologicalStabilityClassCode(sc.getMineGeologicalStabilityClassCode());
        if (sc.getGeologicalStabilityClassId() != null) {
            dto.setGeologicalStabilityClassCodeRu(
                    sc.getGeologicalStabilityClassId().getGeologicalStabilityClassCodeRu());
        }

        MineWorkingPurposeScheme ps = entity.getMineWorkingPurposeScheme();
        dto.setMineWorkingPurposeSchemeId(ps.getMineWorkingPurposeSchemeId());
        dto.setMineWorkingPurposeSchemeCode(ps.getMineWorkingPurposeSchemeCode());
        dto.setMineWorkingPurposeSchemeDescription(ps.getMineWorkingPurposeSchemeDescription());
        return dto;
    }
}