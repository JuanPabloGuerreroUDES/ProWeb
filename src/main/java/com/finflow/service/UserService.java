package com.finflow.service;

import com.finflow.dto.auth.CambiarPasswordDto;
import com.finflow.dto.auth.RegistroDto;
import com.finflow.dto.user.ActualizarPerfilDto;
import com.finflow.model.User;

/**
 * Contrato del servicio de usuarios.
 *
 * Los controladores dependen de esta interfaz, no de la implementación concreta
 * (Dependency Inversion Principle — U11 §2.5).
 * Esto permite:
 *   - Cambiar la implementación sin modificar los controladores.
 *   - Crear implementaciones mock en pruebas (@MockBean del contrato).
 */
public interface UserService {
    User registrar(RegistroDto dto);
    User buscarPorEmail(String email);
    User buscarPorId(Long id);
    User actualizarPerfil(Long userId, ActualizarPerfilDto dto);
    void cambiarPassword(Long userId, CambiarPasswordDto dto);
    void desactivarCuenta(Long userId);
}
