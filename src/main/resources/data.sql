-- ==========================================
-- ТИПЫ ОРГАНИЗАЦИЙ
-- ==========================================
INSERT INTO organization_types (organization_type_code, organization_type_name) VALUES
                                                                                    ('NO_ORGANIZATION', 'Без организации'),
                                                                                    ('MANAGEMENT_COMPANY', 'Управляющая компания'),
                                                                                    ('UNDERGROUND_MINE', 'Подземный рудник'),
                                                                                    ('RESEARCH_AND_DESIGN_ORGANIZATION', 'Научно-исследовательская или проектная организация')
ON CONFLICT (organization_type_code) DO NOTHING;

-- ==========================================
-- ОРГАНИЗАЦИИ
-- ==========================================
INSERT INTO organizations (organization_type_id, organization_code, organization_name, organization_enabled, organization_address, organization_description)
SELECT ot.organization_type_id, v.code, v.name, v.enabled, v.address, v.description
FROM (VALUES
          ('MANAGEMENT_COMPANY', 'UMMC', 'УГМК', true, 'г. Верхняя Пышма', 'Управляющая компания'),
          ('UNDERGROUND_MINE', 'UB', 'Юбилейный подземный рудник', false, 'Хайбуллинский район Республика Башкортостан', 'Медно-колчеданное месторождение'),
          ('UNDERGROUND_MINE', 'N_U', 'Ново-Учалинский подземный рудник', true, 'г. Учалы', 'Медно-колчеданное месторождение'),
          ('RESEARCH_AND_DESIGN_ORGANIZATION', 'UMBR', 'Уралмеханобр', true, 'г. Екатеринбург', 'Научно-исследовательский институт')
     ) AS v(type_code, code, name, enabled, address, description)
         JOIN organization_types ot ON ot.organization_type_code = v.type_code
ON CONFLICT (organization_code) DO NOTHING;

-- ==========================================
-- РОЛИ
-- ==========================================
INSERT INTO roles (organization_type_id, role_code, role_name)
SELECT ot.organization_type_id, v.role_code, v.role_name
FROM (VALUES
          ('NO_ORGANIZATION', 'ADMIN', 'Администратор'),
          ('NO_ORGANIZATION', 'VIEWER', 'Наблюдатель'),
          ('MANAGEMENT_COMPANY', 'HEAD_OF_DEPARTMENT', 'Руководитель отдела'),
          ('UNDERGROUND_MINE', 'GEOLOGIST', 'Геолог'),
          ('RESEARCH_AND_DESIGN_ORGANIZATION', 'DESIGNER', 'Проектировщик')
     ) AS v(type_code, role_code, role_name)
         JOIN organization_types ot ON ot.organization_type_code = v.type_code
ON CONFLICT (role_code) DO NOTHING;

-- ==========================================
-- ПОЛЬЗОВАТЕЛИ
-- ==========================================
INSERT INTO users (username, surname, name, patronymic, user_email, password, enabled, role_id, organization_id) VALUES
                                                                                                                     ('admin', 'Администраторов', 'Администратор', 'Администраторович', 'admin@mail.ru', '$2a$12$UpJOUgZvx47F6ILY1AwwHOleEU4v3E1mEpHlHrmPzIkUlBZFxYJwO', true,
                                                                                                                      (SELECT role_id FROM roles WHERE role_code = 'ADMIN'), NULL),
                                                                                                                     ('petrov', 'Петров', 'Петр', 'Петрович', 'petrov@mail.ru', '$2a$10$iw2qnLmWFvEH/VdLT067iu6g6YKGAltoCGroG4w8pvxAQZW26wE5O', true,
                                                                                                                      (SELECT role_id FROM roles WHERE role_code = 'VIEWER'), NULL),
                                                                                                                     ('vasin', 'Васин', 'Василий', 'Васильевич', 'vasin@gmail.com', '$2a$10$dphzWJcfhPDwxb5tR03UdOFZ6kSLKcW71RXGkHj3rbBtrIIt5NIJu', true,
                                                                                                                      (SELECT role_id FROM roles WHERE role_code = 'HEAD_OF_DEPARTMENT'),
                                                                                                                      (SELECT organization_id FROM organizations WHERE organization_code = 'UMMC')),
                                                                                                                     ('alexandrov', 'Александров', 'Александр', 'Александрович', 'alexandrov@yandex.ru', '$2a$10$TltmbSmbY0eqAkR9rwonZeiJMt69zzUSWvdDJdxayBb80qDZTYEwG', true,
                                                                                                                      (SELECT role_id FROM roles WHERE role_code = 'GEOLOGIST'),
                                                                                                                      (SELECT organization_id FROM organizations WHERE organization_code = 'UB')),
                                                                                                                     ('pavlov', 'Павлов', 'Павел', 'Павлович', 'pavlov@gmail.com', '$2a$10$Iv1MbrAWs01iuhEBlRfjpOXa51pwIULhr6JQWAv6L0OfwK7OzuVXa', true,
                                                                                                                      (SELECT role_id FROM roles WHERE role_code = 'GEOLOGIST'),
                                                                                                                      (SELECT organization_id FROM organizations WHERE organization_code = 'N_U')),
                                                                                                                     ('alexeev', 'Алексеев', 'Алексей', 'Алексеевич', 'alexeev@gmail.com', '$2a$10$lCI7SjADG4PpfhFg0LXAr.M5xV48EoW1aufwfDf4xjSVRb.orfGQ.', true,
                                                                                                                      (SELECT role_id FROM roles WHERE role_code = 'DESIGNER'),
                                                                                                                      (SELECT organization_id FROM organizations WHERE organization_code = 'UMBR'))
ON CONFLICT (username) DO UPDATE SET
                                     role_id = EXCLUDED.role_id,
                                     organization_id = EXCLUDED.organization_id;

-- ==========================================
-- 1. ГЕОЛОГИЧЕСКИЕ КЛАССЫ
-- ==========================================
INSERT INTO geological_stability_classes (
    geological_stability_class_code_en,
    geological_stability_class_code_ru,
    geological_stability_class_code_description
) VALUES
      ('1b', '1х', '(Описание класса 1b)'),
      ('2b', '2х', '(Описание класса 2b)'),
      ('3b', '3х', '(Описание класса 3b)'),
      ('4b', '4х', '(Описание класса 4b)'),
      ('5b', '5х', '(Описание класса 5b)'),
      ('1p', '1п', '(Описание класса 1p)'),
      ('2p', '2п', '(Описание класса 2p)'),
      ('3p', '3п', '(Описание класса 3p)'),
      ('4p', '4п', '(Описание класса 4p)'),
      ('5p', '5п', '(Описание класса 5p)'),
      ('1s', '1с', '(Описание класса 1s)'),
      ('2s', '2с', '(Описание класса 2s)'),
      ('3s', '3с', '(Описание класса 3s)'),
      ('4s', '4с', '(Описание класса 4s)'),
      ('5s', '5с', '(Описание класса 5s)')
ON CONFLICT (geological_stability_class_code_en) DO NOTHING;

-- ==========================================
-- 2. СВОЙСТВА УСТОЙЧИВОСТИ
-- ==========================================
INSERT INTO stability_properties (
    stability_property_name_en,
    stability_property_name_ru,
    stability_property_description)
VALUES
    ('strength', 'Прочность', 'Предел прочности горной породы'),
    ('block_shape', 'Форма блоков', 'Геометрическая форма структурных блоков'),
    ('block_size', 'Размер блоков', 'Средний размер структурных блоков'),
    ('block_cohesion', 'Сцепленность блоков', 'Степень сцепления между блоками'),
    ('block_interlocking', 'Зажатость блоков', 'Степень зажатости блоков в массиве'),
    ('brittleness', 'Хрупкость', 'Способность породы разрушаться без пластических деформаций'),
    ('plasticity', 'Пластичность', 'Способность породы к пластическим деформациям'),
    ('viscosity', 'Вязкость', 'Сопротивление породы сдвигу'),
    ('fragment_shape', 'Форма кусков', 'Форма кусков породы при разрушении'),
    ('fragment_size', 'Размер кусков', 'Средний размер кусков породы'),
    ('fragment_connectivity', 'Связность кусков', 'Степень связности между кусками'),
    ('slaking_under_impact', 'Осыпаемость при ударе', 'Способность породы осыпаться при динамическом воздействии'),
    ('angle_of_repose', 'Угол откоса насыпи', 'Естественный угол откоса раздробленной породы'),
    ('grain_shape', 'Форма зерен', 'Форма отдельных минеральных зерен'),
    ('caking_tendency', 'Слеживаемость', 'Способность породы слеживаться при хранении'),
    ('water_content', 'Обводненность', 'Степень насыщения породы водой'),
    ('strike_azimuth_of_bedding', 'Азимут падения слоистости', 'Направление падения слоев'),
    ('dip_angle_of_bedding', 'Угол падения слоистости', 'Угол наклона слоев'),
    ('weathering_degree', 'Выветрелость', 'Степень разрушения породы под действием факторов выветривания'),
    ('stickiness', 'Липкость', 'Способность породы прилипать к рабочим органам машин'),
    ('volume_increase_upon_wetting', 'Увеличение объема при намокании', 'Способность породы увеличиваться в объеме при увлажнении'),
    ('creep', 'Ползучесть', 'Способность породы деформироваться во времени под нагрузкой')
ON CONFLICT (stability_property_name_en) DO NOTHING;

-- ==========================================
-- 7. ДИАПАЗОНЫ ЗНАЧЕНИЙ
-- ==========================================
-- ИСПРАВЛЕНО: ON CONFLICT без указания колонок,
-- т.к. в таблице нет уникального индекса на (property_stability_id, stability_property_value_name_en)
INSERT INTO stability_property_values (stability_property_value_name_en,
                                       stability_property_value_name_ru,
                                       stability_property_value_description,
                                       property_stability_id)
SELECT
    v.name_en,
    v.name_ru,
    'Описание свойства',
    p.stability_property_id
FROM (VALUES
          -- 1. Прочность (strength)
          ('Very strong', 'Весьма прочные', 'strength'),
          ('Strong', 'Прочные', 'strength'),
          ('Weak', 'Непрочные', 'strength'),
          ('Very weak', 'Весьма непрочные', 'strength'),
          -- 2. Форма блоков (block_shape)
          ('Regular', 'Правильная', 'block_shape'),
          ('Angular', 'Остроугольная', 'block_shape'),
          ('Rounded', 'Округлая', 'block_shape'),
          -- 3. Размер блоков (block_size)
          ('Large blocks', 'Крупные', 'block_size'),
          ('Medium blocks', 'Средние', 'block_size'),
          ('Small blocks', 'Мелкие', 'block_size'),
          -- 4. Сцепленность блоков (block_cohesion)
          ('Well cohesive', 'Хорошо сцепленные', 'block_cohesion'),
          ('Moderately cohesive', 'Умеренно сцепленные', 'block_cohesion'),
          ('Poorly cohesive', 'Плохо сцепленные', 'block_cohesion'),
          -- 5. Зажатость блоков (block_interlocking)
          ('Confined', 'Зажатые', 'block_interlocking'),
          ('Unconfined', 'Не зажатые', 'block_interlocking'),
          -- 6. Хрупкость (brittleness)
          ('Splitting', 'Раскалываются', 'brittleness'),
          ('Non splitting', 'Не раскалываются', 'brittleness'),
          -- 7. Пластичность (plasticity)
          ('Hard', 'Твердый', 'plasticity'),
          ('Soft', 'Мягкий', 'plasticity'),
          -- 8. Вязкость (viscosity)
          ('Viscous', 'Вязкий', 'viscosity'),
          ('Non viscous', 'Невязкий', 'viscosity'),
          -- 9. Форма кусков (fragment_shape)
          ('Elongated', 'Вытянутая', 'fragment_shape'),
          ('Platy', 'Пластинчатая', 'fragment_shape'),
          ('Crumpled', 'Мятая', 'fragment_shape'),
          ('Scaly', 'Чешуйчатая', 'fragment_shape'),
          -- 10. Размер кусков (fragment_size)
          ('Large fragments', 'Крупные', 'fragment_size'),
          ('Medium fragments', 'Средние', 'fragment_size'),
          ('Small fragments', 'Мелкие', 'fragment_size'),
          -- 11. Связность кусков (fragment_connectivity)
          ('Well separated', 'Хорошо разделяются', 'fragment_connectivity'),
          ('Poorly separated', 'Плохо разделяются', 'fragment_connectivity'),
          -- 12. Осыпаемость при ударе (slaking_under_impact)
          ('Heavily crumbling', 'Сильно осыпаются', 'slaking_under_impact'),
          ('Moderately crumbling', 'Умеренно осыпаются', 'slaking_under_impact'),
          ('Slightly crumbling', 'Слабо осыпаются', 'slaking_under_impact'),
          -- 13. Угол откоса насыпи (angle_of_repose)
          ('Steep', 'Крутой', 'angle_of_repose'),
          ('Moderate', 'Обычный', 'angle_of_repose'),
          ('Gentle', 'Пологий', 'angle_of_repose'),
          -- 14. Форма зерен (grain_shape)
          ('Needle shaped', 'Игольчатая', 'grain_shape'),
          ('Angular', 'Угловатая', 'grain_shape'),
          ('Rounded', 'Окатанная', 'grain_shape'),
          -- 15. Слеживаемость (caking_tendency)
          ('Caking', 'Слеживаются', 'caking_tendency'),
          ('Non caking', 'Не слеживаются', 'caking_tendency'),
          -- 16. Обводненность (water_content)
          ('Water saturated', 'Водонасыщенный', 'water_content'),
          ('Wet', 'Мокрый', 'water_content'),
          ('Moist', 'Влажный', 'water_content'),
          ('Dry', 'Сухой', 'water_content'),
          -- 19. Выветрелость (weathering_degree)
          ('Fresh', 'Свежая', 'weathering_degree'),
          ('Slightly weathered', 'Слабо выветрелая', 'weathering_degree'),
          ('Moderately weathered', 'Средне выветрелая', 'weathering_degree'),
          ('Highly weathered', 'Сильно выветрелая', 'weathering_degree'),
          ('Completely weathered', 'Полностью выветрелая', 'weathering_degree'),
          -- 20. Липкость (stickiness)
          ('Sticky', 'Липкий', 'stickiness'),
          ('Non sticky', 'Нелипкий', 'stickiness'),
          ('Slaking', 'Размокает', 'stickiness'),
          -- 21. Увеличение объема при намокании (volume_increase_upon_wetting)
          ('Volume increasing', 'Увеличивается в объеме', 'volume_increase_upon_wetting'),
          ('Volume stable', 'Не изменяется в объеме', 'volume_increase_upon_wetting')
     ) AS v(name_en, name_ru, prop_name)
         JOIN stability_properties p ON p.stability_property_name_en = v.prop_name
ON CONFLICT DO NOTHING;

-- ==========================================
-- 8. СВЯЗЬ КЛАССОВ И СВОЙСТВ
-- ==========================================
-- ИСПРАВЛЕНО: убран дублирующий INSERT в class_property_stability с жёсткими ID.
-- Оставлен один корректный блок через подзапросы по кодам.
INSERT INTO geological_stability_classes_stability_properties (geological_stability_class_id, property_stability_id, is_required)
SELECT c.geological_stability_class_id, p.stability_property_id, v.is_req
FROM (VALUES
          -- Класс 1b
          ('1b', 'strength', true),
          ('1b', 'brittleness', true),
          -- Класс 2b
          ('2b', 'strength', true),
          ('2b', 'block_shape', true),
          ('2b', 'block_size', false),
          ('2b', 'block_cohesion', false),
          ('2b', 'block_interlocking', false),
          -- Класс 3b
          ('3b', 'strength', true),
          ('3b', 'block_shape', true),
          ('3b', 'block_size', false),
          ('3b', 'block_cohesion', false),
          ('3b', 'block_interlocking', false),
          -- Класс 4b
          ('4b', 'strength', true),
          ('4b', 'block_shape', true),
          ('4b', 'block_size', false),
          ('4b', 'block_cohesion', false),
          ('4b', 'block_interlocking', false),
          ('4b', 'slaking_under_impact', false),
          -- Класс 5b
          ('5b', 'strength', true),
          ('5b', 'block_shape', true),
          ('5b', 'block_size', false),
          ('5b', 'block_cohesion', false),
          ('5b', 'block_interlocking', false),
          ('5b', 'slaking_under_impact', false),
          ('5b', 'water_content', false),
          ('5b', 'plasticity', false),
          ('5b', 'viscosity', false),
          -- Класс 1p
          ('1p', 'plasticity', true),
          ('1p', 'viscosity', true),
          ('1p', 'water_content', false),
          ('1p', 'fragment_size', false),
          ('1p', 'fragment_shape', false),
          ('1p', 'fragment_connectivity', false),
          ('1p', 'stickiness', false),
          ('1p', 'volume_increase_upon_wetting', false),
          -- Класс 2p
          ('2p', 'plasticity', true),
          ('2p', 'water_content', true),
          ('2p', 'fragment_size', false),
          ('2p', 'fragment_shape', false),
          ('2p', 'fragment_connectivity', false),
          ('2p', 'volume_increase_upon_wetting', false),
          ('2p', 'stickiness', false),
          ('2p', 'viscosity', false),
          -- Класс 3p
          ('3p', 'plasticity', true),
          ('3p', 'viscosity', true),
          ('3p', 'water_content', false),
          ('3p', 'fragment_connectivity', false),
          ('3p', 'stickiness', false),
          ('3p', 'volume_increase_upon_wetting', false),
          ('3p', 'fragment_shape', false),
          ('3p', 'fragment_size', false),
          -- Класс 4p
          ('4p', 'plasticity', true),
          ('4p', 'viscosity', true),
          ('4p', 'water_content', false),
          ('4p', 'fragment_connectivity', false),
          ('4p', 'stickiness', false),
          ('4p', 'volume_increase_upon_wetting', false),
          ('4p', 'fragment_shape', false),
          ('4p', 'fragment_size', false),
          ('4p', 'slaking_under_impact', false),
          -- Класс 5p
          ('5p', 'plasticity', true),
          ('5p', 'viscosity', true),
          ('5p', 'water_content', false),
          ('5p', 'fragment_connectivity', false),
          ('5p', 'stickiness', false),
          ('5p', 'volume_increase_upon_wetting', false),
          ('5p', 'fragment_shape', false),
          ('5p', 'fragment_size', false),
          ('5p', 'slaking_under_impact', false),
          -- Класс 1s
          ('1s', 'plasticity', true),
          ('1s', 'strike_azimuth_of_bedding', true),
          ('1s', 'dip_angle_of_bedding', false),
          ('1s', 'fragment_size', false),
          ('1s', 'fragment_shape', false),
          ('1s', 'fragment_connectivity', false),
          ('1s', 'volume_increase_upon_wetting', false),
          ('1s', 'stickiness', false),
          ('1s', 'block_shape', false),
          ('1s', 'water_content', false),
          -- Класс 2s
          ('2s', 'plasticity', true),
          ('2s', 'water_content', true),
          ('2s', 'fragment_size', false),
          ('2s', 'fragment_shape', false),
          ('2s', 'fragment_connectivity', false),
          ('2s', 'slaking_under_impact', false),
          ('2s', 'volume_increase_upon_wetting', false),
          ('2s', 'stickiness', false),
          ('2s', 'block_shape', false),
          ('2s', 'block_size', false),
          -- Класс 3s
          ('3s', 'slaking_under_impact', true),
          ('3s', 'angle_of_repose', true),
          ('3s', 'grain_shape', false),
          ('3s', 'caking_tendency', false),
          ('3s', 'water_content', false),
          -- Класс 4s
          ('4s', 'slaking_under_impact', true),
          ('4s', 'angle_of_repose', true),
          ('4s', 'grain_shape', false),
          ('4s', 'caking_tendency', false),
          ('4s', 'water_content', false),
          ('4s', 'plasticity', false),
          ('4s', 'block_shape', false),
          ('4s', 'fragment_shape', false),
          ('4s', 'fragment_connectivity', false),
          ('4s', 'stickiness', false),
          ('4s', 'volume_increase_upon_wetting', false),
          -- Класс 5s
          ('5s', 'slaking_under_impact', true),
          ('5s', 'angle_of_repose', true),
          ('5s', 'grain_shape', false),
          ('5s', 'caking_tendency', false),
          ('5s', 'water_content', false),
          ('5s', 'block_shape', false),
          ('5s', 'block_size', false),
          ('5s', 'block_cohesion', false),
          ('5s', 'fragment_shape', false),
          ('5s', 'fragment_connectivity', false)
     ) AS v(class_code, prop_name, is_req)
         JOIN geological_stability_classes c ON c.geological_stability_class_code_en = v.class_code
         JOIN stability_properties p ON p.stability_property_name_en = v.prop_name
ON CONFLICT (geological_stability_class_id, property_stability_id) DO NOTHING;

-- ==========================================
-- СПРАВОЧНИК КАТЕГОРИЙ ГОРНЫХ ВЫРАБОТОК
-- ==========================================
INSERT INTO working_categories (working_category_name, working_category_description) VALUES
                                                                                         ('Капитальная',       'Описание категории'),
                                                                                         ('Подготовительная',  'Описание категории'),
                                                                                         ('Нарезная',          'Описание категории')
ON CONFLICT (working_category_name) DO NOTHING;

-- ==========================================
-- СПРАВОЧНИК НАЗНАЧЕНИЙ ГОРНЫХ ВЫРАБОТОК
-- ==========================================
-- ВАЖНО: ON CONFLICT (working_category_id, working_purpose_name) требует
-- составного уникального ключа в таблице working_purposes.
-- Если его нет — замените строку на: ON CONFLICT DO NOTHING;
INSERT INTO working_purposes (working_category_id, working_purpose_name, working_purpose_description)
SELECT wc.working_category_id, v.purpose_name, v.purpose_description
FROM (VALUES
          ('Подготовительная', 'Транспортная',    'Описание назначения'),
          ('Подготовительная', 'Вентиляционная',  'Описание назначения'),
          ('Подготовительная', 'Закладочная',     'Описание назначения'),
          ('Подготовительная', 'Разведочная',     'Описание назначения'),
          ('Нарезная',         'Вентиляционная',  'Описание назначения'),
          ('Нарезная',         'Закладочная',     'Описание назначения'),
          ('Нарезная',         'Буровая',         'Описание назначения')
     ) AS v(category_name, purpose_name, purpose_description)
         JOIN working_categories wc ON wc.working_category_name = v.category_name
ON CONFLICT (working_category_id, working_purpose_name) DO NOTHING;