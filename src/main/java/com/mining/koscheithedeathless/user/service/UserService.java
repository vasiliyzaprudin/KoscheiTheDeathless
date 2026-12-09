package com.mining.koscheithedeathless.user.service;

import com.mining.koscheithedeathless.organization.model.Organization;
import com.mining.koscheithedeathless.organization.repository.OrganizationRepository;
import com.mining.koscheithedeathless.role.model.Role;
import com.mining.koscheithedeathless.role.repository.RoleRepository;
import com.mining.koscheithedeathless.user.dto.CreateUserRequest;
import com.mining.koscheithedeathless.user.dto.RegisterRequest;
import com.mining.koscheithedeathless.user.dto.UpdateUserRequest;
import com.mining.koscheithedeathless.user.dto.UserResponse;
import com.mining.koscheithedeathless.user.model.User;
import com.mining.koscheithedeathless.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final OrganizationRepository organizationRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(UserResponse::new).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));
        return new UserResponse(user);
    }

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByUsername(request.getUsername().trim())) {
            throw new IllegalArgumentException("Пользователь с таким логином уже существует");
        }
        User user = new User();
        fillUserFields(user, request.getUsername(), request.getSurname(), request.getName(), request.getPatronymic(), request.getUserEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);
        assignRoleAndOrganization(user, request.getRoleId(), request.getOrganizationId());
        return new UserResponse(userRepository.save(user));
    }

    @Transactional
    public void registerSelf(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername().trim())) {
            throw new IllegalArgumentException("Пользователь с таким логином уже существует");
        }
        User user = new User();
        fillUserFields(user, request.getUsername(), request.getSurname(), request.getName(), request.getPatronymic(), request.getUserEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(false);
        assignRoleAndOrganization(user, request.getRoleId(), request.getOrganizationId());
        userRepository.save(user);
    }

    @Transactional
    public void approveUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));
        user.setEnabled(true);
        userRepository.save(user);
    }

    @Transactional
    public UserResponse updateUser(Long userId, UpdateUserRequest request) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));
        String newUsername = request.getUsername().trim();
        if (!user.getUsername().equals(newUsername)) {
            if (userRepository.existsByUsername(newUsername)) {
                throw new IllegalArgumentException("Этот логин уже занят");
            }
            user.setUsername(newUsername);
        }
        fillUserFields(user, newUsername, request.getSurname(), request.getName(), request.getPatronymic(), request.getUserEmail());
        assignRoleAndOrganization(user, request.getRoleId(), request.getOrganizationId());
        return new UserResponse(userRepository.save(user));
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));
        user.setEnabled(false);
        userRepository.save(user);
    }

    private void fillUserFields(User user, String username, String surname, String name, String patronymic, String userEmail) {
        user.setUsername(username.trim());
        user.setSurname(surname.trim());
        user.setName(name.trim());
        user.setPatronymic(StringUtils.hasText(patronymic) ? patronymic.trim() : "");
        user.setUserEmail(userEmail.trim());
    }

    private void assignRoleAndOrganization(User user, Long roleId, Long organizationId) {
        if (roleId == null) {
            throw new IllegalArgumentException("Роль обязательна для выбора");
        }

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("Роль не найдена"));
        user.setRole(role);

        // Проверяем тип организации у роли
        // Если у роли нет типа организации или тип = 'NO_ORGANIZATION', значит организация не нужна
        boolean requiresOrganization = role.getOrganizationType() != null
                && !"NO_ORGANIZATION".equals(role.getOrganizationType().getOrganizationTypeCode());

        if (requiresOrganization) {
            if (organizationId == null) {
                throw new IllegalArgumentException("Для должности '" + role.getRoleName() + "' необходимо выбрать организацию");
            }
            Organization org = organizationRepository.findById(organizationId)
                    .orElseThrow(() -> new IllegalArgumentException("Организация не найдена"));

            // Дополнительная проверка: совпадает ли тип выбранной организации с типом роли
            if (!org.getOrganizationType().getOrganizationTypeId()
                    .equals(role.getOrganizationType().getOrganizationTypeId())) {
                throw new IllegalArgumentException("Выбранная организация не соответствует типу должности");
            }

            user.setOrganization(org);
        } else {
            // Роль не требует организации (Админ, Наблюдатель)
            if (organizationId != null) {
                throw new IllegalArgumentException("Для должности '" + role.getRoleName() + "' организация не предусмотрена");
            }
            user.setOrganization(null);
        }
    }
}