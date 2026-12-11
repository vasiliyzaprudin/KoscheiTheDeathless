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
                                                                                                                      (SELECT role_id FROM roles WHERE role_code = 'ADMIN'),
                                                                                                                      NULL),

                                                                                                                     ('petrov', 'Петров', 'Петр', 'Петрович', 'petrov@mail.ru', '$2a$10$iw2qnLmWFvEH/VdLT067iu6g6YKGAltoCGroG4w8pvxAQZW26wE5O', true,
                                                                                                                      (SELECT role_id FROM roles WHERE role_code = 'VIEWER'),
                                                                                                                      NULL),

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
-- ГЕОЛОГИЧЕСКИЕ КЛАССЫ
-- ==========================================
INSERT INTO geological_stability_classes (geological_stability_class_code) VALUES
                                                                               ('1b'), ('2b'), ('3b'), ('4b'), ('5b'),
                                                                               ('1p'), ('2p'), ('3p'), ('4p'), ('5p'),
                                                                               ('1s'), ('2s'), ('3s'), ('4s'), ('5s')
ON CONFLICT (geological_stability_class_code) DO NOTHING;

-- ==========================================
-- СВОЙСТВА
-- ==========================================
INSERT INTO property_stabilities (property_stability_name, property_stability_name_ru, unit, data_type) VALUES
                                                                                                            ('strength', 'Прочность', 'МПа', 'число'),
                                                                                                            ('block_shape', 'Форма блоков', '-', 'текст'),
                                                                                                            ('block_size', 'Размер блоков', 'м', 'число'),
                                                                                                            ('block_cohesion', 'Сцепленность блоков', '-', 'текст'),
                                                                                                            ('block_interlocking', 'Зажатость блоков', '-', 'текст'),
                                                                                                            ('brittleness', 'Хрупкость', '-', 'текст'),
                                                                                                            ('plasticity', 'Пластичность', '-', 'текст'),
                                                                                                            ('viscosity', 'Вязкость', '-', 'текст'),
                                                                                                            ('fragment_shape', 'Форма кусков', '-', 'текст'),
                                                                                                            ('fragment_size', 'Размер кусков', 'м', 'число'),
                                                                                                            ('fragment_connectivity', 'Связность кусков', '-', 'текст'),
                                                                                                            ('slaking_under_impact', 'Осыпаемость при ударе', '-', 'текст'),
                                                                                                            ('angle_of_repose', 'Угол откоса насыпи', 'градусы', 'число'),
                                                                                                            ('grain_shape', 'Форма зерен', '-', 'текст'),
                                                                                                            ('caking_tendency', 'Слеживаемость', '-', 'текст'),
                                                                                                            ('water_content', 'Обводненность', '-', 'текст'),
                                                                                                            ('strike_azimuth_of_bedding', 'Азимут падения слоистости', 'градусы', 'число'),
                                                                                                            ('dip_angle_of_bedding', 'Угол падения слоистости', 'градусы', 'число'),
                                                                                                            ('weathering_degree', 'Выветрелость', '-', 'текст'),
                                                                                                            ('stickiness', 'Липкость', '-', 'текст'),
                                                                                                            ('volume_increase_upon_wetting', 'Увеличение объема при намокании', '-', 'текст'),
                                                                                                            ('creep', 'Ползучесть', '-', '-')
ON CONFLICT (property_stability_name) DO NOTHING;

-- ==========================================
-- 7. ДИАПАЗОНЫ ЗНАЧЕНИЙ
-- ==========================================
INSERT INTO range_value_property_stability_name (range_value_property_stability_name, range_value_property_stability_name_ru, min_value_property_stability, max_value_property_stability, property_stability_id)
SELECT v.name, v.name_ru, v.min_val, v.max_val, p.property_stability_id
FROM (VALUES
          ('very_strong', 'Весьма прочные', 150.0, 300.0, 'strength'),
          ('strong', 'Прочные', 50.0, 149.999, 'strength'),
          ('weak', 'Непрочные', 5.0, 49.999, 'strength'),
          ('very_weak', 'Весьма непрочные', 0.0, 4.999, 'strength'),
          ('regular', 'Правильная', null, null, 'block_shape'),
          ('acute_angled', 'Остроугольная', null, null, 'block_shape'),
          ('rounded', 'Округлая', null, null, 'block_shape'),
          ('large_blocks', 'Крупные', 1.0, 10.0, 'block_size'),
          ('medium_blocks', 'Средние', 0.1, 0.999, 'block_size'),
          ('small_blocks', 'Мелкие', 0.0, 0.0999, 'block_size'),
          ('well_cohesive', 'Хорошо сцепленные', null, null, 'block_cohesion'),
          ('moderately_cohesive', 'Умеренно сцепленные', null, null, 'block_cohesion'),
          ('poorly_cohesive', 'Плохо сцепленные', null, null, 'block_cohesion'),
          ('confined', 'Зажатые', null, null, 'block_interlocking'),
          ('unconfined', 'Не зажатые', null, null, 'block_interlocking'),
          ('splitting', 'Раскалываются', null, null, 'brittleness'),
          ('non_splitting', 'Не раскалываются', null, null, 'brittleness'),
          ('hard', 'Твердый', null, null, 'plasticity'),
          ('soft', 'Мягкий', null, null, 'plasticity'),
          ('viscous', 'Вязкий', null, null, 'viscosity'),
          ('non_viscous', 'Невязкий', null, null, 'viscosity'),
          ('elongated', 'Вытянутая', null, null, 'fragment_shape'),
          ('platy', 'Пластинчатая', null, null, 'fragment_shape'),
          ('crumpled', 'Мятая', null, null, 'fragment_shape'),
          ('scaly', 'Чешуйчатая', null, null, 'fragment_shape'),
          ('large_fragments', 'Крупные', 1.0, 10.0, 'fragment_size'),
          ('medium_fragments', 'Средние', 0.1, 0.999, 'fragment_size'),
          ('small_fragments', 'Мелкие', 0.0, 0.0999, 'fragment_size'),
          ('well_separated', 'Хорошо разделяются', null, null, 'fragment_connectivity'),
          ('poorly_separated', 'Плохо разделяются', null, null, 'fragment_connectivity'),
          ('heavily_crumbling', 'Сильно осыпаются', null, null, 'slaking_under_impact'),
          ('moderately_crumbling', 'Умеренно осыпаются', null, null, 'slaking_under_impact'),
          ('slightly_crumbling', 'Слабо осыпаются', null, null, 'slaking_under_impact'),
          ('steep', 'Крутой', 45.0, 90.0, 'angle_of_repose'),
          ('moderate', 'Обычный', 25.0, 44.999, 'angle_of_repose'),
          ('gentle', 'Пологий', 0.0, 24.999, 'angle_of_repose'),
          ('needle_shaped', 'Игольчатая', null, null, 'grain_shape'),
          ('angular_grain', 'Угловатая', null, null, 'grain_shape'),
          ('rounded_grain', 'Окатанная', null, null, 'grain_shape'),
          ('caking', 'Слеживаются', null, null, 'caking_tendency'),
          ('non_caking', 'Не слеживаются', null, null, 'caking_tendency'),
          ('water_saturated', 'Водонасыщенный', null, null, 'water_content'),
          ('wet', 'Мокрый', null, null, 'water_content'),
          ('moist', 'Влажный', null, null, 'water_content'),
          ('dry', 'Сухой', null, null, 'water_content'),
          ('fresh', 'Свежая', null, null, 'weathering_degree'),
          ('slightly_weathered', 'Слабо выветрелая', null, null, 'weathering_degree'),
          ('moderately_weathered', 'Средне выветрелая', null, null, 'weathering_degree'),
          ('highly_weathered', 'Сильно выветрелая', null, null, 'weathering_degree'),
          ('completely_weathered', 'Полностью выветрелая', null, null, 'weathering_degree'),
          ('sticky', 'Липкий', null, null, 'stickiness'),
          ('non_sticky', 'Нелипкий', null, null, 'stickiness'),
          ('slaking', 'Размокает', null, null, 'stickiness'),
          ('volume_increasing', 'Увеличивается в объеме', null, null, 'volume_increase_upon_wetting'),
          ('volume_stable', 'Не изменяется в объеме', null, null, 'volume_increase_upon_wetting')
     ) AS v(name, name_ru, min_val, max_val, prop_name)
         JOIN property_stabilities p ON p.property_stability_name = v.prop_name
ON CONFLICT (property_stability_id, range_value_property_stability_name) DO NOTHING;

-- ==========================================
-- 8. СВЯЗЬ КЛАССОВ И СВОЙСТВ (class_property_stability)
-- ==========================================
INSERT INTO class_property_stability (geological_stability_class_id, property_stability_id, is_required) VALUES
-- Класс 1 (1b): strength (1), brittleness (6)
(1, 1, true),
(1, 6, true),

-- Класс 2 (2b): strength (1), block_shape (2), block_size (3), block_cohesion (4), block_interlocking (5)
(2, 1, true),
(2, 2, true),
(2, 3, false),
(2, 4, false),
(2, 5, false),

-- Класс 3 (3b): strength (1), block_shape (2), block_size (3), block_cohesion (4), block_interlocking (5)
(3, 1, true),
(3, 2, true),
(3, 3, false),
(3, 4, false),
(3, 5, false),

-- Класс 4 (4b): strength (1), block_shape (2), block_size (3), block_cohesion (4), block_interlocking (5), slaking_under_impact (12)
(4, 1, true),
(4, 2, true),
(4, 3, false),
(4, 4, false),
(4, 5, false),
(4, 12, false),

-- Класс 5 (5b): strength (1), block_shape (2), block_size (3), block_cohesion (4), slaking_under_impact (12), water_content (16), brittleness (6), viscosity (8)
(5, 1, true),
(5, 2, true),
(5, 3, false),
(5, 4, false),
(5, 12, false),
(5, 16, false),
(5, 7, false),
(5, 8, false),

-- Класс 6 (1p): viscosity (8), brittleness (6), fragment_size (10), fragment_shape (9), fragment_connectivity (11), volume_increase_upon_wetting (21)
(6, 8, true),
(6, 6, true),
(6, 10, false),
(6, 9, false),
(6, 11, false),
(6, 21, false),

-- Класс 7 (2p): viscosity (8), water_content (16), fragment_size (10), fragment_shape (9), fragment_connectivity (11), volume_increase_upon_wetting (21), brittleness (6), block_interlocking (5)
(7, 8, true),
(7, 16, true),
(7, 10, false),
(7, 9, false),
(7, 11, false),
(7, 21, false),
(7, 6, false),
(7, 5, false),

-- Класс 8 (3p): viscosity (8), water_content (16), fragment_connectivity (11), volume_increase_upon_wetting (21), slaking_under_impact (12), brittleness (6)
(8, 8, true),
(8, 16, true),
(8, 11, false),
(8, 21, false),
(8, 12, false),
(8, 6, false),

-- Класс 9 (4p): viscosity (8), strike_azimuth_of_bedding (17), dip_angle_of_bedding (18), fragment_size (10), fragment_shape (9), fragment_connectivity (11), volume_increase_upon_wetting (21), block_interlocking (5), water_content (16)
(9, 8, true),
(9, 17, true),
(9, 18, false),
(9, 10, false),
(9, 9, false),
(9, 11, false),
(9, 21, false),
(9, 5, false),
(9, 16, false),

-- Класс 10 (5p): brittleness (6), water_content (16), fragment_size (10), fragment_shape (9), slaking_under_impact (12), fragment_connectivity (11), volume_increase_upon_wetting (21), stickiness (20), viscosity (8)
(10, 6, true),
(10, 16, true),
(10, 10, false),
(10, 9, false),
(10, 12, false),
(10, 11, false),
(10, 21, false),
(10, 20, false),
(10, 8, false),

-- Класс 11 (1s): slaking_under_impact (12), angle_of_repose (13), grain_shape (14), caking_tendency (15), water_content (16)
(11, 12, true),
(11, 13, true),
(11, 14, false),
(11, 15, false),
(11, 16, false),

-- Класс 12 (2s): slaking_under_impact (12), angle_of_repose (13), grain_shape (14), caking_tendency (15), water_content (16), brittleness (6), viscosity (8), fragment_connectivity (11), stickiness (20), volume_increase_upon_wetting (21)
(12, 12, true),
(12, 13, true),
(12, 14, false),
(12, 15, false),
(12, 16, false),
(12, 7, false),
(12, 8, false),
(12, 11, false),
(12, 20, false),
(12, 21, false),

-- Класс 13 (3s): slaking_under_impact (12), angle_of_repose (13), grain_shape (14), caking_tendency (15), water_content (16), block_shape (2), block_size (3), block_cohesion (4), block_interlocking (5)
(13, 12, true),
(13, 13, true),
(13, 14, false),
(13, 15, false),
(13, 16, false),
(13, 2, false),
(13, 3, false),
(13, 4, false),
(13, 5, false),

-- Класс 14 (4s): viscosity (8), slaking_under_impact (12), grain_shape (14), water_content (16), stickiness (20), volume_increase_upon_wetting (21), weathering_degree (19)
(14, 8, true),
(14, 12, true),
(14, 14, false),
(14, 16, false),
(14, 20, false),
(14, 21, false),
(14, 19, false),

-- Класс 15 (5s): viscosity (8), slaking_under_impact (12), grain_shape (14), block_shape (2), block_size (3), block_cohesion (4), caking_tendency (15), water_content (16)
(15, 8, true),
(15, 12, true),
(15, 14, false),
(15, 2, false),
(15, 3, false),
(15, 4, false),
(15, 15, false),
(15, 16, false)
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
-- FK на категорию, поэтому подтягиваем id по имени через подзапрос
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