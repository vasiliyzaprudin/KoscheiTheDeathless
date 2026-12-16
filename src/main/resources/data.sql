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
-- ГЕОЛОГИЧЕСКИЕ КЛАССЫ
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
-- СВОЙСТВА УСТОЙЧИВОСТИ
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
-- ДИАПАЗОНЫ ЗНАЧЕНИЙ
-- ==========================================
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
          ('Very strong', 'Весьма прочные', 'strength'),
          ('Strong', 'Прочные', 'strength'),
          ('Weak', 'Непрочные', 'strength'),
          ('Very weak', 'Весьма непрочные', 'strength'),
          ('Regular', 'Правильная', 'block_shape'),
          ('Angular', 'Остроугольная', 'block_shape'),
          ('Rounded', 'Округлая', 'block_shape'),
          ('Large blocks', 'Крупные', 'block_size'),
          ('Medium blocks', 'Средние', 'block_size'),
          ('Small blocks', 'Мелкие', 'block_size'),
          ('Well cohesive', 'Хорошо сцепленные', 'block_cohesion'),
          ('Moderately cohesive', 'Умеренно сцепленные', 'block_cohesion'),
          ('Poorly cohesive', 'Плохо сцепленные', 'block_cohesion'),
          ('Confined', 'Зажатые', 'block_interlocking'),
          ('Unconfined', 'Не зажатые', 'block_interlocking'),
          ('Splitting', 'Раскалываются', 'brittleness'),
          ('Non splitting', 'Не раскалываются', 'brittleness'),
          ('Hard', 'Твердый', 'plasticity'),
          ('Soft', 'Мягкий', 'plasticity'),
          ('Viscous', 'Вязкий', 'viscosity'),
          ('Non viscous', 'Невязкий', 'viscosity'),
          ('Elongated', 'Вытянутая', 'fragment_shape'),
          ('Platy', 'Пластинчатая', 'fragment_shape'),
          ('Crumpled', 'Мятая', 'fragment_shape'),
          ('Scaly', 'Чешуйчатая', 'fragment_shape'),
          ('Large fragments', 'Крупные', 'fragment_size'),
          ('Medium fragments', 'Средние', 'fragment_size'),
          ('Small fragments', 'Мелкие', 'fragment_size'),
          ('Well separated', 'Хорошо разделяются', 'fragment_connectivity'),
          ('Poorly separated', 'Плохо разделяются', 'fragment_connectivity'),
          ('Heavily crumbling', 'Сильно осыпаются', 'slaking_under_impact'),
          ('Moderately crumbling', 'Умеренно осыпаются', 'slaking_under_impact'),
          ('Slightly crumbling', 'Слабо осыпаются', 'slaking_under_impact'),
          ('Steep', 'Крутой', 'angle_of_repose'),
          ('Moderate', 'Обычный', 'angle_of_repose'),
          ('Gentle', 'Пологий', 'angle_of_repose'),
          ('Needle shaped', 'Игольчатая', 'grain_shape'),
          ('Angular', 'Угловатая', 'grain_shape'),
          ('Rounded', 'Окатанная', 'grain_shape'),
          ('Caking', 'Слеживаются', 'caking_tendency'),
          ('Non caking', 'Не слеживаются', 'caking_tendency'),
          ('Water saturated', 'Водонасыщенный', 'water_content'),
          ('Wet', 'Мокрый', 'water_content'),
          ('Moist', 'Влажный', 'water_content'),
          ('Dry', 'Сухой', 'water_content'),
          ('Fresh', 'Свежая', 'weathering_degree'),
          ('Slightly weathered', 'Слабо выветрелая', 'weathering_degree'),
          ('Moderately weathered', 'Средне выветрелая', 'weathering_degree'),
          ('Highly weathered', 'Сильно выветрелая', 'weathering_degree'),
          ('Completely weathered', 'Полностью выветрелая', 'weathering_degree'),
          ('Sticky', 'Липкий', 'stickiness'),
          ('Non sticky', 'Нелипкий', 'stickiness'),
          ('Slaking', 'Размокает', 'stickiness'),
          ('Volume increasing', 'Увеличивается в объеме', 'volume_increase_upon_wetting'),
          ('Volume stable', 'Не изменяется в объеме', 'volume_increase_upon_wetting')
     ) AS v(name_en, name_ru, prop_name)
         JOIN stability_properties p ON p.stability_property_name_en = v.prop_name
ON CONFLICT DO NOTHING;

-- ==========================================
-- СВЯЗЬ КЛАССОВ И СВОЙСТВ
-- ==========================================
INSERT INTO geological_stability_classes_stability_properties (geological_stability_class_id, property_stability_id, is_required)
SELECT c.geological_stability_class_id, p.stability_property_id, v.is_req
FROM (VALUES
          ('1b', 'strength', true),
          ('1b', 'brittleness', true),
          ('2b', 'strength', true),
          ('2b', 'block_shape', true),
          ('2b', 'block_size', false),
          ('2b', 'block_cohesion', false),
          ('2b', 'block_interlocking', false),
          ('3b', 'strength', true),
          ('3b', 'block_shape', true),
          ('3b', 'block_size', false),
          ('3b', 'block_cohesion', false),
          ('3b', 'block_interlocking', false),
          ('4b', 'strength', true),
          ('4b', 'block_shape', true),
          ('4b', 'block_size', false),
          ('4b', 'block_cohesion', false),
          ('4b', 'block_interlocking', false),
          ('4b', 'slaking_under_impact', false),
          ('5b', 'strength', true),
          ('5b', 'block_shape', true),
          ('5b', 'block_size', false),
          ('5b', 'block_cohesion', false),
          ('5b', 'block_interlocking', false),
          ('5b', 'slaking_under_impact', false),
          ('5b', 'water_content', false),
          ('5b', 'plasticity', false),
          ('5b', 'viscosity', false),
          ('1p', 'plasticity', true),
          ('1p', 'viscosity', true),
          ('1p', 'water_content', false),
          ('1p', 'fragment_size', false),
          ('1p', 'fragment_shape', false),
          ('1p', 'fragment_connectivity', false),
          ('1p', 'stickiness', false),
          ('1p', 'volume_increase_upon_wetting', false),
          ('2p', 'plasticity', true),
          ('2p', 'water_content', true),
          ('2p', 'fragment_size', false),
          ('2p', 'fragment_shape', false),
          ('2p', 'fragment_connectivity', false),
          ('2p', 'volume_increase_upon_wetting', false),
          ('2p', 'stickiness', false),
          ('2p', 'viscosity', false),
          ('3p', 'plasticity', true),
          ('3p', 'viscosity', true),
          ('3p', 'water_content', false),
          ('3p', 'fragment_connectivity', false),
          ('3p', 'stickiness', false),
          ('3p', 'volume_increase_upon_wetting', false),
          ('3p', 'fragment_shape', false),
          ('3p', 'fragment_size', false),
          ('4p', 'plasticity', true),
          ('4p', 'viscosity', true),
          ('4p', 'water_content', false),
          ('4p', 'fragment_connectivity', false),
          ('4p', 'stickiness', false),
          ('4p', 'volume_increase_upon_wetting', false),
          ('4p', 'fragment_shape', false),
          ('4p', 'fragment_size', false),
          ('4p', 'slaking_under_impact', false),
          ('5p', 'plasticity', true),
          ('5p', 'viscosity', true),
          ('5p', 'water_content', false),
          ('5p', 'fragment_connectivity', false),
          ('5p', 'stickiness', false),
          ('5p', 'volume_increase_upon_wetting', false),
          ('5p', 'fragment_shape', false),
          ('5p', 'fragment_size', false),
          ('5p', 'slaking_under_impact', false),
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
          ('3s', 'slaking_under_impact', true),
          ('3s', 'angle_of_repose', true),
          ('3s', 'grain_shape', false),
          ('3s', 'caking_tendency', false),
          ('3s', 'water_content', false),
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
                                                                                         ('Капитальная', 'Описание категории'),
                                                                                         ('Подготовительная', 'Описание категории'),
                                                                                         ('Нарезная', 'Описание категории')
ON CONFLICT (working_category_name) DO NOTHING;

-- ==========================================
-- СПРАВОЧНИК НАЗНАЧЕНИЙ ГОРНЫХ ВЫРАБОТОК
-- ==========================================
INSERT INTO working_purposes (working_category_id, working_purpose_name, working_purpose_description)
SELECT wc.working_category_id, v.purpose_name, v.purpose_description
FROM (VALUES
          ('Капитальная', 'Транспортная', 'Описание назначения'),
          ('Капитальная', 'Вентиляционная', 'Описание назначения'),
          ('Подготовительная', 'Транспортная', 'Описание назначения'),
          ('Подготовительная', 'Вентиляционная', 'Описание назначения'),
          ('Подготовительная', 'Закладочная', 'Описание назначения'),
          ('Подготовительная', 'Разведочная', 'Описание назначения'),
          ('Нарезная', 'Вентиляционная', 'Описание назначения'),
          ('Нарезная', 'Закладочная', 'Описание назначения'),
          ('Нарезная', 'Буровая', 'Описание назначения')
     ) AS v(category_name, purpose_name, purpose_description)
         JOIN working_categories wc ON wc.working_category_name = v.category_name
ON CONFLICT (working_category_id, working_purpose_name) DO NOTHING;

-- ==========================================
-- СПРАВОЧНИК ЕДИНИЦ ИЗМЕРЕНИЯ   ← ПЕРЕМЕЩЁН СЮДА (до support_parameters)
-- ==========================================
INSERT INTO units (
    unit_code_en,
    unit_code_ru,
    unit_name_en,
    unit_name_ru
) VALUES
      ('M', 'М', 'Meter', 'Метр'),
      ('MM', 'ММ', 'Millimeter', 'Миллиметр'),
      ('KN', 'КН', 'Kilonewton', 'Килоньютон'),
      ('KG_M3', 'КГ_М3', 'Kilogram per cubic meter', 'Килограмм на кубический метр'),
      ('PCS_M', 'ШТ_М', 'Pieces per meter', 'Штук на метр')
ON CONFLICT DO NOTHING;

-- ==========================================
-- СПРАВОЧНИК ТИПОВ КРЕПИ
-- ==========================================
INSERT INTO support_types (
    support_type_code_en,
    support_type_code_ru,
    support_type_name_en,
    support_type_name_ru,
    support_type_description
) VALUES
      ('B', 'АНК', 'Bolt', 'Анкер', 'Описание типа'),
      ('PL', 'Ш', 'Plate', 'Шайба', 'Описание типа'),
      ('M', 'С', 'Mesh', 'Сетка', 'Описание типа'),
      ('WF', 'АРМ', 'Welded frame', 'Армокаркас', 'Описание типа'),
      ('STR', 'П', 'Strap', 'Подхват', 'Описание типа'),
      ('SH', 'Н', 'Shotcrete', 'Набрызгбетон', 'Описание типа'),
      ('ARCH', 'Р', 'Arch', 'Рама', 'Описание типа'),
      ('C', 'Б', 'Concrete', 'Бетон', 'Описание типа')
ON CONFLICT DO NOTHING;

-- ==========================================
-- СПРАВОЧНИК РАЗНОВИДНОСТЕЙ КРЕПИ
-- ==========================================
INSERT INTO support_varieties (
    support_type_id,
    support_variety_code_en,
    support_variety_code_ru,
    support_variety_name_en,
    support_variety_name_ru,
    support_variety_description,
    support_variety_installation_process_description
)
SELECT
    st.support_type_id,
    v.code_en,
    v.code_ru,
    v.name_en,
    v.name_ru,
    v.description,
    v.installation_process
FROM (VALUES
          ('B', 'CEM', 'ЖБ', 'Cement', 'Железобетонный', 'Описание разновидности', 'Описание процесса установки'),
          ('B', 'R', 'СП', 'Resin', 'Сталеполимерный', 'Описание разновидности', 'Описание процесса установки'),
          ('B', 'M', 'СМ', 'Mineral', 'Сталеминеральный', 'Описание разновидности', 'Описание процесса установки'),
          ('B', 'S', 'ГР', 'Swellex', 'Гидрораспорный', 'Описание разновидности', 'Описание процесса установки'),
          ('B', 'SS', 'Ф', 'Split set', 'Фрикционный', 'Описание разновидности', 'Описание процесса установки'),
          ('B', 'CAB', 'Т', 'Cable', 'Тросовый', 'Описание разновидности', 'Описание процесса установки'),
          ('PL', 'S', 'М', 'Steel', 'Металлическая', 'Описание разновидности', 'Описание процесса установки'),
          ('PL', 'C', 'К', 'Composite', 'Композитная', 'Описание разновидности', 'Описание процесса установки'),
          ('M', 'S', 'М', 'Steel', 'Металлическая', 'Описание разновидности', 'Описание процесса установки'),
          ('M', 'C', 'К', 'Composite', 'Композитная', 'Описание разновидности', 'Описание процесса установки'),
          ('WF', 'S', 'М', 'Steel', 'Металлический', 'Описание разновидности', 'Описание процесса установки'),
          ('STR', 'F', 'П', 'Flat', 'Полосовой', 'Описание разновидности', 'Описание процесса установки'),
          ('STR', 'C', 'К', 'Cable', 'Канатный', 'Описание разновидности', 'Описание процесса установки'),
          ('SH', 'F', 'М', 'Fine-grained', 'Мелкозернистый', 'Описание разновидности', 'Описание процесса установки'),
          ('SH', 'FGF', 'МСФ', 'Fine-grained fiber', 'Мелкозернистый со стальной фиброй', 'Описание разновидности', 'Описание процесса установки'),
          ('SH', 'FGP', 'МПФ', 'Fine-grained polymer', 'Мелкозернистый с полимерной фиброй', 'Описание разновидности', 'Описание процесса установки'),
          ('ARCH', 'T', 'Д', 'Timber', 'Деревянная', 'Описание разновидности', 'Описание процесса установки'),
          ('ARCH', 'YS3', 'СВП3', 'Yielded standard 3', 'Податливая СВП трехзвенная', 'Описание разновидности', 'Описание процесса установки'),
          ('ARCH', 'YS5', 'СВП5', 'Yielded standard 5', 'Податливая СВП пятизвенная', 'Описание разновидности', 'Описание процесса установки'),
          ('ARCH', 'Y3', 'СВПП3', 'Yielded 3', 'Податливая СВПП трехзвенная', 'Описание разновидности', 'Описание процесса установки'),
          ('ARCH', 'Y5', 'СВПП5', 'Yielded 5', 'Податливая СВПП пятизвенная', 'Описание разновидности', 'Описание процесса установки'),
          ('ARCH', 'RS', 'МЖ', 'Rigid steel', 'Металлическая жёсткая', 'Описание разновидности', 'Описание процесса установки'),
          ('C', 'NC', 'ТБ', 'Normal concrete', 'Тяжёлый', 'Описание разновидности', 'Описание процесса установки')
     ) AS v(type_code_en, code_en, code_ru, name_en, name_ru, description, installation_process)
         JOIN support_types st ON st.support_type_code_en = v.type_code_en
ON CONFLICT DO NOTHING;

-- ==========================================
-- СПРАВОЧНИК ХАРАКТЕРИСТИК КРЕПИ
-- ==========================================
INSERT INTO support_attributes (
    support_attribute_code_en,
    support_attribute_code_ru,
    support_attribute_name_en,
    support_attribute_name_ru,
    support_attribute_description
) VALUES
      ('PT', 'ТП', 'Profile type', 'Тип профиля', 'Описание характеристики'),
      ('SSZ', 'ТР', 'Standard size', 'Типоразмер', 'Описание характеристики'),
      ('BT', 'ТЗ', 'Backfill type', 'Тип забутовки', 'Описание характеристики'),
      ('CG', 'КЛБ', 'Concrete grade', 'Класс бетона', 'Описание характеристики'),
      ('MS', 'РЯ', 'Mesh size', 'Размер ячеи сетки', 'Описание характеристики')
ON CONFLICT DO NOTHING;

-- ==========================================
-- СПРАВОЧНИК ЗНАЧЕНИЙ ХАРАКТЕРИСТИК КРЕПИ
-- ==========================================
INSERT INTO support_attribute_values (
    support_attribute_id,
    support_attribute_value_code_en,
    support_attribute_value_code_ru,
    support_attribute_value_name_en,
    support_attribute_value_name_ru,
    support_attribute_value_description
)
SELECT
    sa.support_attribute_id,
    v.code_en,
    v.code_ru,
    v.name_en,
    v.name_ru,
    v.description
FROM (VALUES
          ('SSZ', '17', '17', 'Size 17', 'Размер 17', 'Описание значения характеристики'),
          ('SSZ', '19', '19', 'Size 19', 'Размер 19', 'Описание значения характеристики'),
          ('SSZ', '22', '22', 'Size 22', 'Размер 22', 'Описание значения характеристики'),
          ('SSZ', '27', '27', 'Size 27', 'Размер 27', 'Описание значения характеристики'),
          ('SSZ', '33', '33', 'Size 33', 'Размер 33', 'Описание значения характеристики'),
          ('CG', 'B10', 'B10', 'Concrete B10', 'Бетон B10', 'Описание значения характеристики'),
          ('CG', 'B15', 'B15', 'Concrete B15', 'Бетон B15', 'Описание значения характеристики'),
          ('CG', 'B20', 'B20', 'Concrete B20', 'Бетон B20', 'Описание значения характеристики'),
          ('CG', 'B22,5', 'B22,5', 'Concrete B22,5', 'Бетон B22,5', 'Описание значения характеристики'),
          ('CG', 'B25', 'B25', 'Concrete B25', 'Бетон B25', 'Описание значения характеристики'),
          ('CG', 'B30', 'B30', 'Concrete B30', 'Бетон B30', 'Описание значения характеристики'),
          ('MS', '30х30', '30х30', 'Mesh 30х30', 'Ячея 30х30', 'Описание значения характеристики'),
          ('MS', '40х40', '40х40', 'Mesh 40х40', 'Ячея 40х40', 'Описание значения характеристики'),
          ('MS', '50х50', '50х50', 'Mesh 50х50', 'Ячея 50х50', 'Описание значения характеристики'),
          ('MS', '60х60', '60х60', 'Mesh 60х60', 'Ячея 60х60', 'Описание значения характеристики'),
          ('MS', '80х80', '80х80', 'Mesh 80х80', 'Ячея 80х80', 'Описание значения характеристики'),
          ('MS', '100х100', '100х100', 'Mesh 100х100', 'Ячея 100х100', 'Описание значения характеристики'),
          ('MS', '150х150', '150х150', 'Mesh 150х150', 'Ячея 150х150', 'Описание значения характеристики'),
          ('MS', '200х200', '200х200', 'Mesh 200х200', 'Ячея 200х200', 'Описание значения характеристики'),
          ('MS', '250х250', '250х250', 'Mesh 250х250', 'Ячея 250х250', 'Описание значения характеристики'),
          ('MS', '50х100', '50х100', 'Mesh 50х100', 'Ячея 50х100', 'Описание значения характеристики'),
          ('MS', '100х150', '100х150', 'Mesh 100х150', 'Ячея 100х150', 'Описание значения характеристики'),
          ('MS', '150х200', '150х200', 'Mesh 150х200', 'Ячея 150х200', 'Описание значения характеристики'),
          ('BT', 'WD', 'ЛС', 'Wood', 'Лесоматериал', 'Описание значения характеристики'),
          ('BT', 'RCK', 'ПР', 'Rock', 'Порода', 'Описание значения характеристики'),
          ('BT', 'FM', 'СМ', 'Foam', 'Смолы (пена)', 'Описание значения характеристики')
     ) AS v(attribute_code_en, code_en, code_ru, name_en, name_ru, description)
         JOIN support_attributes sa ON sa.support_attribute_code_en = v.attribute_code_en
ON CONFLICT DO NOTHING;

-- ==========================================
-- СПРАВОЧНИК ПАРАМЕТРОВ КРЕПИ
-- ==========================================
INSERT INTO support_parameters (
    parameter_code_en,
    parameter_code_ru,
    parameter_name_en,
    parameter_name_ru,
    unit_id
)
SELECT
    v.code_en,
    v.code_ru,
    v.name_en,
    v.name_ru,
    u.unit_id
FROM (VALUES
          ('RS', 'ШР', 'Row spacing', 'Шаг в ряду', 'M'),
          ('BRS', 'ШМ', 'Between row spacing', 'Шаг между рядами', 'M'),
          ('L', 'ДЛ', 'Length', 'Длина', 'M'),
          ('D', 'Д', 'Diameter', 'Диаметр', 'MM'),
          ('LC', 'НС', 'Load capacity', 'Несущая способность', 'KN'),
          ('W', 'Ш', 'Width', 'Ширина', 'MM'),
          ('TH', 'Т', 'Thickness', 'Толщина', 'MM'),
          ('MVC', 'РМО', 'Mass to volume consumption', 'Расход по массе к объему', 'KG_M3'),
          ('QLC', 'РКД', 'Quantity to length consumption', 'Расход по количеству на длину', 'PCS_M')
     ) AS v(code_en, code_ru, name_en, name_ru, unit_code_en)
         JOIN units u ON u.unit_code_en = v.unit_code_en
ON CONFLICT DO NOTHING;

-- ==========================================
-- СПРАВОЧНИК СВЯЗИ РАЗНОВИДНОСТЕЙ И ЗНАЧЕНИЙ ХАРАКТЕРИСТИК КРЕПИ
-- ==========================================
INSERT INTO support_varieties_attribute_values (
    support_variety_id,
    support_attribute_value_id
)
SELECT
    sv.support_variety_id,
    sav.support_attribute_value_id
FROM (VALUES
          ('M', 'S', 'MS', '30х30'),
          ('M', 'S', 'MS', '40х40'),
          ('M', 'S', 'MS', '50х50'),
          ('M', 'S', 'MS', '60х60'),
          ('M', 'S', 'MS', '80х80'),
          ('M', 'S', 'MS', '100х100'),
          ('M', 'S', 'MS', '150х150'),
          ('M', 'S', 'MS', '200х200'),
          ('M', 'S', 'MS', '250х250'),
          ('M', 'S', 'MS', '50х100'),
          ('M', 'S', 'MS', '100х150'),
          ('M', 'S', 'MS', '150х200'),
          ('M', 'C', 'MS', '30х30'),
          ('M', 'C', 'MS', '40х40'),
          ('M', 'C', 'MS', '50х50'),
          ('M', 'C', 'MS', '60х60'),
          ('M', 'C', 'MS', '80х80'),
          ('M', 'C', 'MS', '100х100'),
          ('M', 'C', 'MS', '150х150'),
          ('M', 'C', 'MS', '200х200'),
          ('M', 'C', 'MS', '250х250'),
          ('M', 'C', 'MS', '50х100'),
          ('M', 'C', 'MS', '100х150'),
          ('M', 'C', 'MS', '150х200'),
          ('SH', 'F', 'CG', 'B20'),
          ('SH', 'F', 'CG', 'B22,5'),
          ('SH', 'F', 'CG', 'B25'),
          ('SH', 'F', 'CG', 'B30'),
          ('SH', 'FGF', 'CG', 'B20'),
          ('SH', 'FGF', 'CG', 'B22,5'),
          ('SH', 'FGF', 'CG', 'B25'),
          ('SH', 'FGF', 'CG', 'B30'),
          ('SH', 'FGP', 'CG', 'B20'),
          ('SH', 'FGP', 'CG', 'B22,5'),
          ('SH', 'FGP', 'CG', 'B25'),
          ('SH', 'FGP', 'CG', 'B30'),
          ('ARCH', 'YS3', 'SSZ', '17'),
          ('ARCH', 'YS3', 'SSZ', '19'),
          ('ARCH', 'YS3', 'SSZ', '22'),
          ('ARCH', 'YS3', 'SSZ', '27'),
          ('ARCH', 'YS3', 'SSZ', '33'),
          ('ARCH', 'YS5', 'SSZ', '17'),
          ('ARCH', 'YS5', 'SSZ', '19'),
          ('ARCH', 'YS5', 'SSZ', '22'),
          ('ARCH', 'YS5', 'SSZ', '27'),
          ('ARCH', 'YS5', 'SSZ', '33'),
          ('ARCH', 'Y3', 'SSZ', '17'),
          ('ARCH', 'Y3', 'SSZ', '19'),
          ('ARCH', 'Y3', 'SSZ', '22'),
          ('ARCH', 'Y3', 'SSZ', '27'),
          ('ARCH', 'Y3', 'SSZ', '33'),
          ('ARCH', 'Y5', 'SSZ', '17'),
          ('ARCH', 'Y5', 'SSZ', '19'),
          ('ARCH', 'Y5', 'SSZ', '22'),
          ('ARCH', 'Y5', 'SSZ', '27'),
          ('ARCH', 'Y5', 'SSZ', '33'),
          ('C', 'NC', 'CG', 'B10'),
          ('C', 'NC', 'CG', 'B15'),
          ('C', 'NC', 'CG', 'B20')
     ) AS v(type_code_en, variety_code_en, attribute_code_en, value_code_en)
         JOIN support_types st ON st.support_type_code_en = v.type_code_en
         JOIN support_varieties sv
              ON sv.support_type_id = st.support_type_id
                  AND sv.support_variety_code_en = v.variety_code_en
         JOIN support_attributes sa ON sa.support_attribute_code_en = v.attribute_code_en
         JOIN support_attribute_values sav
              ON sav.support_attribute_id = sa.support_attribute_id
                  AND sav.support_attribute_value_code_en = v.value_code_en
ON CONFLICT DO NOTHING;

-- ==========================================
-- СПРАВОЧНИК СВЯЗИ РАЗНОВИДНОСТЕЙ КРЕПИ С ПАРАМЕТРАМИ
-- ==========================================
INSERT INTO support_varieties_parameters (
    support_variety_id,
    support_parameter_id
)
SELECT
    sv.support_variety_id,
    sp.support_parameter_id
FROM (VALUES
          ('B', 'CEM', 'RS'),
          ('B', 'CEM', 'BRS'),
          ('B', 'CEM', 'L'),
          ('B', 'CEM', 'D'),
          ('B', 'R', 'RS'),
          ('B', 'R', 'BRS'),
          ('B', 'R', 'L'),
          ('B', 'R', 'D'),
          ('B', 'M', 'RS'),
          ('B', 'M', 'BRS'),
          ('B', 'M', 'L'),
          ('B', 'M', 'D'),
          ('B', 'S', 'RS'),
          ('B', 'S', 'BRS'),
          ('B', 'S', 'L'),
          ('B', 'S', 'D'),
          ('B', 'SS', 'RS'),
          ('B', 'SS', 'BRS'),
          ('B', 'SS', 'L'),
          ('B', 'SS', 'D'),
          ('B', 'CAB', 'RS'),
          ('B', 'CAB', 'BRS'),
          ('B', 'CAB', 'L'),
          ('B', 'CAB', 'D'),
          ('PL', 'S', 'W'),
          ('PL', 'S', 'TH'),
          ('PL', 'C', 'W'),
          ('PL', 'C', 'TH'),
          ('M', 'S', 'D'),
          ('M', 'C', 'LC'),
          ('WF', 'S', 'D'),
          ('SH', 'F', 'TH'),
          ('SH', 'FGF', 'TH'),
          ('SH', 'FGF', 'MVC'),
          ('SH', 'FGP', 'TH'),
          ('SH', 'FGP', 'MVC'),
          ('ARCH', 'T', 'BRS'),
          ('ARCH', 'T', 'D'),
          ('ARCH', 'YS3', 'BRS'),
          ('ARCH', 'YS5', 'BRS'),
          ('ARCH', 'Y3', 'BRS'),
          ('ARCH', 'Y5', 'BRS'),
          ('ARCH', 'RS', 'TH'),
          ('C', 'NC', 'TH')
     ) AS v(type_code_en, variety_code_en, parameter_code_en)
         JOIN support_types st ON st.support_type_code_en = v.type_code_en
         JOIN support_varieties sv
              ON sv.support_type_id = st.support_type_id
                  AND sv.support_variety_code_en = v.variety_code_en
         JOIN support_parameters sp ON sp.parameter_code_en = v.parameter_code_en
ON CONFLICT DO NOTHING;