package com.mining.koscheithedeathless.user.service;

import com.mining.koscheithedeathless.mine.model.Mine;
import com.mining.koscheithedeathless.mine.repository.MineRepository;
import com.mining.koscheithedeathless.role.Role;
import com.mining.koscheithedeathless.role.RoleRepository;
import com.mining.koscheithedeathless.user.repository.UserRepository;
import com.mining.koscheithedeathless.user.dto.CreateUserRequest;
import com.mining.koscheithedeathless.user.dto.RegisterRequest;
import com.mining.koscheithedeathless.user.dto.UpdateUserRequest;
import com.mining.koscheithedeathless.user.dto.UserResponse;
import com.mining.koscheithedeathless.user.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final MineRepository mineRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserResponse::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден: " + userId));
        return new UserResponse(user);
    }

    // researchdesignorg. Создание пользователя администратором (пользователь сразу активен)
    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        // Валидация уникальности логина
        if (userRepository.existsByUsername(request.getUsername().trim())) {
            throw new IllegalArgumentException("Пользователь с таким логином уже существует");
        }

        User user = new User();
        user.setUsername(request.getUsername().trim());
        user.setSurname(request.getSurname().trim());
        user.setName(request.getName().trim());
        user.setPatronymic(StringUtils.hasText(request.getPatronymic()) ? request.getPatronymic().trim() : null);
        user.setUserEmail(request.getUserEmail().trim());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);

        // Установка роли и рудника
        assignRoleAndMine(user, request.getRoleId(), request.getMineId());

        return new UserResponse(userRepository.save(user));
    }

    // 2. Самостоятельная регистрация (требует модерации)
    @Transactional
    public void registerSelf(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername().trim())) {
            throw new IllegalArgumentException("Пользователь с таким логином уже существует");
        }

        User user = new User();
        user.setUsername(request.getUsername().trim());
        user.setSurname(request.getSurname().trim());
        user.setName(request.getName().trim());
        // Безопасная установка отчества
        user.setPatronymic(StringUtils.hasText(request.getPatronymic()) ? request.getPatronymic().trim() : null);
        user.setUserEmail(request.getUserEmail().trim());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setEnabled(false);

        // Установка роли и рудника
        assignRoleAndMine(user, request.getRoleId(), request.getMineId());

        userRepository.save(user);
    }

    // 3. Утверждение пользователя администратором
    @Transactional
    public void approveUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        user.setEnabled(true);
        userRepository.save(user);
    }

    // 4. Обновление
    @Transactional
    public UserResponse updateUser(Long userId, UpdateUserRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        String newUsername = request.getUsername().trim();
        if (!user.getUsername().equals(newUsername)) {
            if (userRepository.existsByUsername(newUsername)) {
                throw new IllegalArgumentException("Этот логин уже занят другим пользователем");
            }
            user.setUsername(newUsername);
        }

        user.setSurname(request.getSurname().trim());
        user.setName(request.getName().trim());
        user.setPatronymic(StringUtils.hasText(request.getPatronymic()) ? request.getPatronymic().trim() : null);
        user.setUserEmail(request.getUserEmail().trim());

        assignRoleAndMine(user, request.getRoleId(), request.getMineId());

        return new UserResponse(userRepository.save(user));
    }

    // 5. Блокировка (Soft Delete)
    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        user.setEnabled(false);
        userRepository.save(user);
    }


    /**
     * Метод устанавливает роль и рудник пользователю с проверкой бизнес-логики.
     */
    private void assignRoleAndMine(User user, Long roleId, Long mineId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("Роль не найдена"));

        Set<Role> roles = new HashSet<>();
        roles.add(role);
        user.setRoles(roles);

        if (mineId != null) {
            Mine mine = mineRepository.findById(mineId)
                    .orElseThrow(() -> new IllegalArgumentException("Рудник не найден"));
            user.setMine(mine);
        } else {
            if (!role.isHoldingRole()) {
                throw new IllegalArgumentException("Для должности '" + role.getRoleName() + "' необходимо выбрать рудник");
            }
            user.setMine(null);
        }
    }
}